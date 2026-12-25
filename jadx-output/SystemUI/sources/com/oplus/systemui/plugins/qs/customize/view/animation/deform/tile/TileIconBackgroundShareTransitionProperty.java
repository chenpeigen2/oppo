package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.plugins.qs.QSIconView;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileIconBackgroundShareTransitionProperty extends TileShareTransitionProperty {
    public int endColor;
    private TileShareTransitionProperty.SpringAnimParam springAnimParam;
    private final Lazy springAnimation$delegate;
    public int startColor;

    public static COUISpringAnimation $r8$lambda$xHG74UDAzLXj4Ci45u4rS9HUbUQ(TileIconBackgroundShareTransitionProperty tileIconBackgroundShareTransitionProperty) {
        float f = Intrinsics.areEqual(tileIconBackgroundShareTransitionProperty.getCurSpanSize(), TileShareTransitionProperty.Companion.getSIZE_1X1()) ? 0.0f : 1.0f;
        tileIconBackgroundShareTransitionProperty.springAnimParam.setValue(f);
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation = tileIconBackgroundShareTransitionProperty.createSpringAnimation("开关形变图标背景渐变动画", f, OliveLinkConnector.SEP_QS_SERVER_NAME);
        TileIconBackgroundShareTransitionProperty$springAnimation$2$1$1 tileIconBackgroundShareTransitionProperty$springAnimation$2$1$1 = new TileIconBackgroundShareTransitionProperty$springAnimation$2$1$1();
        tileIconBackgroundShareTransitionProperty$springAnimation$2$1$1.this$0 = tileIconBackgroundShareTransitionProperty;
        VarHandle.storeStoreFence();
        cOUISpringAnimationCreateSpringAnimation.addUpdateListener(tileIconBackgroundShareTransitionProperty$springAnimation$2$1$1);
        return cOUISpringAnimationCreateSpringAnimation;
    }

    public TileIconBackgroundShareTransitionProperty(ViewGroup viewGroup, int i) {
        super(viewGroup, i, 0, 0);
        this.springAnimParam = new TileShareTransitionProperty.SpringAnimParam();
        TileIconBackgroundShareTransitionProperty$$ExternalSyntheticLambda0 tileIconBackgroundShareTransitionProperty$$ExternalSyntheticLambda0 = new TileIconBackgroundShareTransitionProperty$$ExternalSyntheticLambda0();
        tileIconBackgroundShareTransitionProperty$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.springAnimation$delegate = LazyKt__LazyJVMKt.lazy(tileIconBackgroundShareTransitionProperty$$ExternalSyntheticLambda0);
    }

    private final COUISpringAnimation getSpringAnimation() {
        return (COUISpringAnimation) this.springAnimation$delegate.getValue();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        SpanSize size_1x1;
        super.captureValues(list);
        for (ViewGroup viewGroup : list) {
            View viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(viewGroup, getSharedElementId(), false);
            Integer value = null;
            QSIconView qSIconView = viewFindViewByIdUseCache instanceof QSIconView ? (QSIconView) viewFindViewByIdUseCache : null;
            OplusQSResizeableTileView oplusQSResizeableTileView = viewGroup instanceof OplusQSResizeableTileView ? (OplusQSResizeableTileView) viewGroup : null;
            if (oplusQSResizeableTileView == null || (size_1x1 = oplusQSResizeableTileView.getTileViewSize()) == null) {
                size_1x1 = TileShareTransitionProperty.Companion.getSIZE_1X1();
            }
            if (qSIconView != null) {
                value = getValue((View) qSIconView);
                value.intValue();
            }
            int iIntValue = value != null ? value.intValue() : 0;
            if (Intrinsics.areEqual(size_1x1, TileShareTransitionProperty.Companion.getSIZE_1X1())) {
                this.startColor = iIntValue;
            } else {
                this.endColor = iIntValue;
            }
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.TileShareTransitionProperty
    public TileShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        TileIconBackgroundShareTransitionProperty tileIconBackgroundShareTransitionProperty = new TileIconBackgroundShareTransitionProperty(viewGroup, getSharedElementId());
        tileIconBackgroundShareTransitionProperty.startColor = this.startColor;
        tileIconBackgroundShareTransitionProperty.endColor = this.endColor;
        TileShareTransitionProperty.SpringAnimParam springAnimParam = this.springAnimParam;
        tileIconBackgroundShareTransitionProperty.springAnimParam = springAnimParam.copy(springAnimParam.value, springAnimParam.velocity, springAnimParam.finalPosition);
        if (this.springAnimParam.getValue() == this.springAnimParam.getFinalPosition()) {
            return tileIconBackgroundShareTransitionProperty;
        }
        COUISpringAnimation springAnimation = tileIconBackgroundShareTransitionProperty.getSpringAnimation();
        springAnimation.setStartValue(this.springAnimParam.getValue());
        springAnimation.setStartVelocity(this.springAnimParam.getVelocity());
        springAnimation.animateToFinalPosition(this.springAnimParam.getFinalPosition());
        return tileIconBackgroundShareTransitionProperty;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Integer getValue(View view) {
        ColorStateList color;
        Drawable background = view.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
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
        QSIconView qSIconView = view instanceof QSIconView ? (QSIconView) view : null;
        if (qSIconView != null) {
            qSIconView.setIconBackgroundColor(i);
        }
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final /* bridge */ /* synthetic */ void setValue(View view, Object obj) {
        setValue(view, ((Number) obj).intValue());
    }
}
