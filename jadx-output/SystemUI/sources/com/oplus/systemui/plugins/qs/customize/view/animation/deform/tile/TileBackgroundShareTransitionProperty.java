package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplus.systemui.qs.base.widget.QsTileViewInfoProvider;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileBackgroundShareTransitionProperty extends TileShareTransitionProperty {
    private QsTileViewInfoProvider qsTileViewInfoProvider;
    private TileShareTransitionProperty.SpringAnimParam springAnimParam;
    private final Lazy springAnimation$delegate;

    public static COUISpringAnimation $r8$lambda$9RBmUsvIt4K0HiuGx6dh0wnlUpk(TileBackgroundShareTransitionProperty tileBackgroundShareTransitionProperty) {
        float f = Intrinsics.areEqual(tileBackgroundShareTransitionProperty.getCurSpanSize(), TileShareTransitionProperty.Companion.getSIZE_1X1()) ? 0.0f : 1.0f;
        tileBackgroundShareTransitionProperty.springAnimParam.setValue(f);
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation = tileBackgroundShareTransitionProperty.createSpringAnimation("开关形变背景渐变动画", f, OliveLinkConnector.SEP_QS_SERVER_NAME);
        TileBackgroundShareTransitionProperty$springAnimation$2$1$1 tileBackgroundShareTransitionProperty$springAnimation$2$1$1 = new TileBackgroundShareTransitionProperty$springAnimation$2$1$1();
        tileBackgroundShareTransitionProperty$springAnimation$2$1$1.this$0 = tileBackgroundShareTransitionProperty;
        VarHandle.storeStoreFence();
        cOUISpringAnimationCreateSpringAnimation.addUpdateListener(tileBackgroundShareTransitionProperty$springAnimation$2$1$1);
        return cOUISpringAnimationCreateSpringAnimation;
    }

    public TileBackgroundShareTransitionProperty(ViewGroup viewGroup, int i) {
        super(viewGroup, i, 0, 0);
        getTargetViewHost();
        this.springAnimParam = new TileShareTransitionProperty.SpringAnimParam();
        TileBackgroundShareTransitionProperty$$ExternalSyntheticLambda0 tileBackgroundShareTransitionProperty$$ExternalSyntheticLambda0 = new TileBackgroundShareTransitionProperty$$ExternalSyntheticLambda0();
        tileBackgroundShareTransitionProperty$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.springAnimation$delegate = LazyKt__LazyJVMKt.lazy(tileBackgroundShareTransitionProperty$$ExternalSyntheticLambda0);
    }

    private final COUISpringAnimation getSpringAnimation() {
        return (COUISpringAnimation) this.springAnimation$delegate.getValue();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        SpanSize size_1x1;
        super.captureValues(list);
        getValuesOfDiffState().clear();
        for (ViewGroup viewGroup : list) {
            getValuesOfDiffState().put(new WeakReference<>(viewGroup), 0);
            OplusQSResizeableTileView oplusQSResizeableTileView = viewGroup instanceof OplusQSResizeableTileView ? (OplusQSResizeableTileView) viewGroup : null;
            if (oplusQSResizeableTileView == null || (size_1x1 = oplusQSResizeableTileView.getTileViewSize()) == null) {
                size_1x1 = TileShareTransitionProperty.Companion.getSIZE_1X1();
            }
            Intrinsics.areEqual(size_1x1, TileShareTransitionProperty.Companion.getSIZE_1X1());
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty
    public TileShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        TileBackgroundShareTransitionProperty tileBackgroundShareTransitionProperty = new TileBackgroundShareTransitionProperty(viewGroup, getSharedElementId());
        TileShareTransitionProperty.SpringAnimParam springAnimParam = this.springAnimParam;
        tileBackgroundShareTransitionProperty.springAnimParam = springAnimParam.copy(springAnimParam.value, springAnimParam.velocity, springAnimParam.finalPosition);
        if (this.springAnimParam.getValue() == this.springAnimParam.getFinalPosition()) {
            return tileBackgroundShareTransitionProperty;
        }
        COUISpringAnimation springAnimation = tileBackgroundShareTransitionProperty.getSpringAnimation();
        springAnimation.setStartValue(this.springAnimParam.getValue());
        springAnimation.setStartVelocity(this.springAnimParam.getVelocity());
        springAnimation.animateToFinalPosition(this.springAnimParam.getFinalPosition());
        return tileBackgroundShareTransitionProperty;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Integer getValue(View view) {
        ColorStateList color;
        Drawable foreground = view.getForeground();
        if (foreground == null) {
            foreground = view.getBackground();
        }
        GradientDrawable gradientDrawable = foreground instanceof GradientDrawable ? (GradientDrawable) foreground : null;
        return Integer.valueOf((gradientDrawable == null || (color = gradientDrawable.getColor()) == null) ? 0 : color.getDefaultColor());
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        super.onTransitionEnd(false);
        if (this.isCreateSpringAnimation) {
            getSpringAnimation().cancel();
        }
        ViewGroup targetViewHost = getTargetViewHost();
        if (targetViewHost != null) {
            setValue(getValueFrom(targetViewHost));
            ShareTransitionProperty.Companion.clearIdCache(targetViewHost, getSharedElementId());
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty
    public void setProgress(SpanSize spanSize, SpanSize spanSize2, float f, float f2) {
        if (Intrinsics.areEqual(spanSize, spanSize2)) {
            return;
        }
        float f3 = Intrinsics.areEqual(spanSize2, TileShareTransitionProperty.Companion.getSIZE_1X1()) ? 0.0f : 1.0f;
        this.springAnimParam.setFinalPosition(f3);
        getSpringAnimation().animateToFinalPosition(f3);
    }

    public void setValue(View view, int i) {
        Drawable foreground = view.getForeground();
        if (foreground == null) {
            foreground = view.getBackground();
        }
        GradientDrawable gradientDrawable = foreground instanceof GradientDrawable ? (GradientDrawable) foreground : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(i);
        }
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final /* bridge */ /* synthetic */ void setValue(View view, Object obj) {
        setValue(view, ((Number) obj).intValue());
    }
}
