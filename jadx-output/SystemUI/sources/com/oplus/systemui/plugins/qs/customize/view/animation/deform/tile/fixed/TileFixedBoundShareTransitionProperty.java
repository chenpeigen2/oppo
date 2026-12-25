package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.deformation.DeformationFrameLayout;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplus.systemui.qs.base.shareanimation.ViewOverlayManagerKt;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileFixedBoundShareTransitionProperty extends TileFixedShareTransitionProperty {
    public static final Companion Companion = new Companion();
    private static final String TAG = "TileFixedBoundShareTransitionProperty";
    private final Rect endRect;
    public final boolean isNestedBoundShare;
    private BaseDeformationAnimationController.OnAnimateListener onAnimateListener;
    private TileFixedShareTransitionProperty.SpringAnimParam springAnimParam;
    private final Lazy springAnimation$delegate;
    private final Rect startRect;
    private final Rect tmpRect;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static COUISpringAnimation $r8$lambda$xNFJ7wrsvtMKMOb6MKqGkGSdPeU(TileFixedBoundShareTransitionProperty tileFixedBoundShareTransitionProperty) {
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation = tileFixedBoundShareTransitionProperty.createSpringAnimation("开关固定形变胶囊宽度动画", tileFixedBoundShareTransitionProperty.springAnimParam.getValue(), 0.17f, 0.35f, OliveLinkConnector.SEP_QS_SERVER_NAME);
        TileFixedBoundShareTransitionProperty$springAnimation$2$1$1 tileFixedBoundShareTransitionProperty$springAnimation$2$1$1 = new TileFixedBoundShareTransitionProperty$springAnimation$2$1$1();
        tileFixedBoundShareTransitionProperty$springAnimation$2$1$1.this$0 = tileFixedBoundShareTransitionProperty;
        VarHandle.storeStoreFence();
        cOUISpringAnimationCreateSpringAnimation.addUpdateListener(tileFixedBoundShareTransitionProperty$springAnimation$2$1$1);
        TileFixedBoundShareTransitionProperty$springAnimation$2$1$2 tileFixedBoundShareTransitionProperty$springAnimation$2$1$2 = new TileFixedBoundShareTransitionProperty$springAnimation$2$1$2();
        tileFixedBoundShareTransitionProperty$springAnimation$2$1$2.this$0 = tileFixedBoundShareTransitionProperty;
        VarHandle.storeStoreFence();
        cOUISpringAnimationCreateSpringAnimation.addEndListener(tileFixedBoundShareTransitionProperty$springAnimation$2$1$2);
        return cOUISpringAnimationCreateSpringAnimation;
    }

    public TileFixedBoundShareTransitionProperty(ViewGroup viewGroup, int i, boolean z) {
        super(viewGroup, i, new Rect(), new Rect());
        this.isNestedBoundShare = z;
        this.startRect = new Rect();
        this.endRect = new Rect();
        this.tmpRect = new Rect();
        this.springAnimParam = new TileFixedShareTransitionProperty.SpringAnimParam();
        TileFixedBoundShareTransitionProperty$$ExternalSyntheticLambda0 tileFixedBoundShareTransitionProperty$$ExternalSyntheticLambda0 = new TileFixedBoundShareTransitionProperty$$ExternalSyntheticLambda0();
        tileFixedBoundShareTransitionProperty$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.springAnimation$delegate = LazyKt__LazyJVMKt.lazy(tileFixedBoundShareTransitionProperty$$ExternalSyntheticLambda0);
    }

    private final COUISpringAnimation getSpringAnimation() {
        return (COUISpringAnimation) this.springAnimation$delegate.getValue();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        super.captureValues(list);
        for (ViewGroup viewGroup : list) {
            if (viewGroup instanceof OplusQSResizeableTileView) {
                SpanSize tileViewSize = ((OplusQSResizeableTileView) viewGroup).getTileViewSize();
                TileFixedShareTransitionProperty.Companion companion = TileFixedShareTransitionProperty.Companion;
                if (Intrinsics.areEqual(tileViewSize, companion.getSIZE_1X1())) {
                    this.startRect.set((Rect) getValueFrom(viewGroup));
                } else if (Intrinsics.areEqual(tileViewSize, companion.getSIZE_2X1())) {
                    this.endRect.set((Rect) getValueFrom(viewGroup));
                    Rect rect = this.endRect;
                    if (rect.top <= 0) {
                        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                        rect.top = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
                        Rect rect2 = this.endRect;
                        rect2.bottom += rect2.top;
                    }
                }
            }
        }
        this.springAnimParam.setValue(Intrinsics.areEqual(getCurSpanSize(), TileFixedShareTransitionProperty.Companion.getSIZE_1X1()) ? 1.0f : 0.0f);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public TileFixedShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        TileFixedBoundShareTransitionProperty tileFixedBoundShareTransitionProperty = new TileFixedBoundShareTransitionProperty(viewGroup, getSharedElementId(), false);
        tileFixedBoundShareTransitionProperty.setValue(getValue());
        tileFixedBoundShareTransitionProperty.startRect.set(this.startRect);
        tileFixedBoundShareTransitionProperty.endRect.set(this.endRect);
        TileFixedShareTransitionProperty.SpringAnimParam springAnimParam = this.springAnimParam;
        tileFixedBoundShareTransitionProperty.springAnimParam = springAnimParam.copy(springAnimParam.value, springAnimParam.velocity, Intrinsics.areEqual(DeformationFrameLayout.Companion.getSize(viewGroup), TileFixedShareTransitionProperty.Companion.getSIZE_1X1()) ? 0.0f : 1.0f);
        if (this.springAnimParam.getValue() == tileFixedBoundShareTransitionProperty.springAnimParam.getFinalPosition()) {
            return tileFixedBoundShareTransitionProperty;
        }
        COUISpringAnimation springAnimation = tileFixedBoundShareTransitionProperty.getSpringAnimation();
        springAnimation.setStartValue(tileFixedBoundShareTransitionProperty.springAnimParam.getValue());
        springAnimation.setStartVelocity(tileFixedBoundShareTransitionProperty.springAnimParam.getVelocity());
        springAnimation.animateToFinalPosition(tileFixedBoundShareTransitionProperty.springAnimParam.getFinalPosition());
        return tileFixedBoundShareTransitionProperty;
    }

    public final BaseDeformationAnimationController.OnAnimateListener getOnAnimateListener() {
        return this.onAnimateListener;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Rect getValue(View view) {
        Rect rect = new Rect();
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        return rect;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public final void initPreView() {
        SpanSize curSpanSize = getCurSpanSize();
        TileFixedShareTransitionProperty.Companion companion = TileFixedShareTransitionProperty.Companion;
        if (Intrinsics.areEqual(curSpanSize, companion.getSIZE_1X1())) {
            this.tmpRect.set(this.endRect);
        } else if (Intrinsics.areEqual(getCurSpanSize(), companion.getSIZE_2X1())) {
            this.tmpRect.set(this.startRect);
        }
        setValue(this.tmpRect);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        View viewFindViewByIdUseCache;
        super.onTransitionEnd(false);
        ViewGroup targetViewHost = getTargetViewHost();
        if (targetViewHost != null) {
            if (targetViewHost instanceof OplusQSResizeableTileView) {
                SpanSize tileViewSize = ((OplusQSResizeableTileView) targetViewHost).getTileViewSize();
                TileFixedShareTransitionProperty.Companion companion = TileFixedShareTransitionProperty.Companion;
                if (Intrinsics.areEqual(tileViewSize, companion.getSIZE_1X1())) {
                    this.tmpRect.set((Rect) getValueFrom(targetViewHost));
                } else if (Intrinsics.areEqual(tileViewSize, companion.getSIZE_2X1())) {
                    this.tmpRect.set((Rect) getValueFrom(targetViewHost));
                    Rect rect = this.tmpRect;
                    if (rect.top <= 0) {
                        ViewGroup.LayoutParams layoutParams = targetViewHost.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                        rect.top = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
                        Rect rect2 = this.tmpRect;
                        rect2.bottom += rect2.top;
                    }
                }
            }
            if (!this.isNestedBoundShare && (viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(targetViewHost, getSharedElementId(), true)) != null) {
                ViewOverlayManagerKt.minusBoundsDiff(viewFindViewByIdUseCache, this.tmpRect);
            }
            setValue(this.tmpRect);
            if (this.isCreateSpringAnimation) {
                getSpringAnimation().cancel();
            }
            this.onAnimateListener = null;
            ShareTransitionProperty.Companion.clearIdCache(targetViewHost, getSharedElementId());
        }
    }

    public final void setOnAnimateListener(BaseDeformationAnimationController.OnAnimateListener onAnimateListener) {
        this.onAnimateListener = onAnimateListener;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void setValue(View view, Rect rect) {
        if (view.getParent() == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "TileFixedBoundShareTransitionProperty-->target.parent is null, return");
                return;
            }
            return;
        }
        int iWidth = rect.width();
        int iRoundToInt = MathKt.roundToInt((((View) view.getParent()).getWidth() - iWidth) / 2.0f);
        int i = rect.top;
        view.setLeftTopRightBottom(iRoundToInt, i, iWidth + iRoundToInt, rect.height() + i);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public void startTransition(Rect rect, Rect rect2, float f, float f2) {
        float f3 = Intrinsics.areEqual(rect2, this.endRect) ? 1.0f : 0.0f;
        this.springAnimParam.setFinalPosition(f3);
        getSpringAnimation().animateToFinalPosition(f3);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("startTransition finalPosition = ", f3, "TileFixedBoundShareTransitionProperty-->", "SystemUi--QuickSettings");
        }
    }
}
