package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.deformation.DeformationFrameLayout;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileFixedIconBackgroundColorShareTransitionProperty extends TileFixedShareTransitionProperty {
    public static final Companion Companion = new Companion();
    private static final String TAG = "TileFixedIconBackgroundColorShareTransitionProperty";
    public int endAlpha;
    private TileFixedShareTransitionProperty.SpringAnimParam springAnimParam;
    private final Lazy springAnimation$delegate;
    public int startAlpha;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$hvc2svQAwPXrHWIJ7G7xs7_sa-4, reason: not valid java name */
    public static COUISpringAnimation m10377$r8$lambda$hvc2svQAwPXrHWIJ7G7xs7_sa4(TileFixedIconBackgroundColorShareTransitionProperty tileFixedIconBackgroundColorShareTransitionProperty) {
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation = tileFixedIconBackgroundColorShareTransitionProperty.createSpringAnimation("开关固定形变Icon背景渐变动画", tileFixedIconBackgroundColorShareTransitionProperty.springAnimParam.getValue(), 0.0f, 0.2f, OliveLinkConnector.SEP_QS_SERVER_NAME);
        TileFixedIconBackgroundColorShareTransitionProperty$springAnimation$2$1$1 tileFixedIconBackgroundColorShareTransitionProperty$springAnimation$2$1$1 = new TileFixedIconBackgroundColorShareTransitionProperty$springAnimation$2$1$1();
        tileFixedIconBackgroundColorShareTransitionProperty$springAnimation$2$1$1.this$0 = tileFixedIconBackgroundColorShareTransitionProperty;
        VarHandle.storeStoreFence();
        cOUISpringAnimationCreateSpringAnimation.addUpdateListener(tileFixedIconBackgroundColorShareTransitionProperty$springAnimation$2$1$1);
        return cOUISpringAnimationCreateSpringAnimation;
    }

    public TileFixedIconBackgroundColorShareTransitionProperty(ViewGroup viewGroup, int i) {
        super(viewGroup, i, 0, 0);
        this.springAnimParam = new TileFixedShareTransitionProperty.SpringAnimParam();
        TileFixedIconBackgroundColorShareTransitionProperty$$ExternalSyntheticLambda0 tileFixedIconBackgroundColorShareTransitionProperty$$ExternalSyntheticLambda0 = new TileFixedIconBackgroundColorShareTransitionProperty$$ExternalSyntheticLambda0();
        tileFixedIconBackgroundColorShareTransitionProperty$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.springAnimation$delegate = LazyKt__LazyJVMKt.lazy(tileFixedIconBackgroundColorShareTransitionProperty$$ExternalSyntheticLambda0);
    }

    private final COUISpringAnimation getSpringAnimation() {
        return (COUISpringAnimation) this.springAnimation$delegate.getValue();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        SpanSize size_1x1;
        super.captureValues(list);
        for (ViewGroup viewGroup : list) {
            OplusQSResizeableTileView oplusQSResizeableTileView = viewGroup instanceof OplusQSResizeableTileView ? (OplusQSResizeableTileView) viewGroup : null;
            if (oplusQSResizeableTileView == null || (size_1x1 = oplusQSResizeableTileView.getTileViewSize()) == null) {
                size_1x1 = TileFixedShareTransitionProperty.Companion.getSIZE_1X1();
            }
            TileFixedShareTransitionProperty.Companion companion = TileFixedShareTransitionProperty.Companion;
            if (Intrinsics.areEqual(size_1x1, companion.getSIZE_1X1())) {
                this.startAlpha = ((Number) getValueFrom(viewGroup)).intValue();
            } else if (Intrinsics.areEqual(size_1x1, companion.getSIZE_2X1())) {
                this.endAlpha = ((Number) getValueFrom(viewGroup)).intValue();
            }
        }
        this.springAnimParam.setValue(Intrinsics.areEqual(getCurSpanSize(), TileFixedShareTransitionProperty.Companion.getSIZE_1X1()) ? 1.0f : 0.0f);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public TileFixedShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        TileFixedIconBackgroundColorShareTransitionProperty tileFixedIconBackgroundColorShareTransitionProperty = new TileFixedIconBackgroundColorShareTransitionProperty(viewGroup, getSharedElementId());
        tileFixedIconBackgroundColorShareTransitionProperty.startAlpha = this.startAlpha;
        tileFixedIconBackgroundColorShareTransitionProperty.endAlpha = this.endAlpha;
        TileFixedShareTransitionProperty.SpringAnimParam springAnimParam = this.springAnimParam;
        tileFixedIconBackgroundColorShareTransitionProperty.springAnimParam = springAnimParam.copy(springAnimParam.value, springAnimParam.velocity, Intrinsics.areEqual(DeformationFrameLayout.Companion.getSize(viewGroup), TileFixedShareTransitionProperty.Companion.getSIZE_1X1()) ? 0.0f : 1.0f);
        if (this.springAnimParam.getValue() == tileFixedIconBackgroundColorShareTransitionProperty.springAnimParam.getFinalPosition()) {
            return tileFixedIconBackgroundColorShareTransitionProperty;
        }
        COUISpringAnimation springAnimation = tileFixedIconBackgroundColorShareTransitionProperty.getSpringAnimation();
        springAnimation.setStartValue(tileFixedIconBackgroundColorShareTransitionProperty.springAnimParam.getValue());
        springAnimation.setStartVelocity(tileFixedIconBackgroundColorShareTransitionProperty.springAnimParam.getVelocity());
        springAnimation.animateToFinalPosition(tileFixedIconBackgroundColorShareTransitionProperty.springAnimParam.getFinalPosition());
        return tileFixedIconBackgroundColorShareTransitionProperty;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Integer getValue(View view) {
        Drawable background = view.getBackground();
        return Integer.valueOf(background != null ? background.getAlpha() : 0);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public final void initPreView() {
        SpanSize curSpanSize = getCurSpanSize();
        TileFixedShareTransitionProperty.Companion companion = TileFixedShareTransitionProperty.Companion;
        if (Intrinsics.areEqual(curSpanSize, companion.getSIZE_1X1())) {
            setValue(Integer.valueOf(this.endAlpha));
        } else if (Intrinsics.areEqual(getCurSpanSize(), companion.getSIZE_2X1())) {
            setValue(Integer.valueOf(this.startAlpha));
        }
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        super.onTransitionEnd(false);
        if (this.isCreateSpringAnimation) {
            getSpringAnimation().cancel();
        }
        ViewGroup targetViewHost = getTargetViewHost();
        if (targetViewHost != null) {
            if (Intrinsics.areEqual(DeformationFrameLayout.Companion.getSize(targetViewHost), TileFixedShareTransitionProperty.Companion.getSIZE_1X1())) {
                View viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(targetViewHost, getSharedElementId(), true);
                if (viewFindViewByIdUseCache != null) {
                    viewFindViewByIdUseCache.setBackground(null);
                }
            } else {
                setValue(getValueFrom(targetViewHost));
            }
            ShareTransitionProperty.Companion.clearIdCache(targetViewHost, getSharedElementId());
        }
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final /* bridge */ /* synthetic */ void setValue(View view, Object obj) {
        setValue(view, ((Number) obj).intValue());
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public final void startTransition(float f, float f2, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        SpanSize curSpanSize = getCurSpanSize();
        TileFixedShareTransitionProperty.Companion companion = TileFixedShareTransitionProperty.Companion;
        float f3 = Intrinsics.areEqual(curSpanSize, companion.getSIZE_2X1()) ? 1.0f : 0.0f;
        if (Intrinsics.areEqual(getCurSpanSize(), companion.getSIZE_2X1())) {
            getSpringAnimation().setSpring(new COUISpringForce().setBounce(0.0f).setResponse(0.2f));
        } else {
            getSpringAnimation().setSpring(new COUISpringForce().setBounce(0.0f).setResponse(0.3f));
        }
        if (getSpringAnimation().mRunning) {
            getSpringAnimation().cancel();
        }
        this.springAnimParam.setFinalPosition(f3);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("startTransition finalPosition = ", f3, "TileFixedIconBackgroundColorShareTransitionProperty-->", "SystemUi--QuickSettings");
        }
        getSpringAnimation().animateToFinalPosition(f3);
    }

    public void setValue(View view, int i) {
        view.setTransitionAlpha(i / 255.0f);
    }
}
