package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed;

import android.graphics.Rect;
import android.util.MathUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty;
import com.oplus.systemui.plugins.qs.customize.view.deformation.DeformationFrameLayout;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileFixedIconScaleShareTransitionProperty extends TileFixedShareTransitionProperty {
    public static final Companion Companion = new Companion();
    private final Rect curRect;
    private final Rect endRect;
    public float iconHeightChange;
    public float iconWidthChange;
    public int size2x1LeftViewWidth;
    private TileFixedShareTransitionProperty.SpringAnimParam springAnimParam;
    private final Lazy springAnimation$delegate;
    private final Rect startRect;
    private final Rect tmpRect;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static COUISpringAnimation $r8$lambda$k2DfxXvnP9S9XFSGKeYntlL9no4(TileFixedIconScaleShareTransitionProperty tileFixedIconScaleShareTransitionProperty) {
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation = tileFixedIconScaleShareTransitionProperty.createSpringAnimation("开关固定形变图标背景缩放动画", tileFixedIconScaleShareTransitionProperty.springAnimParam.getValue(), 0.0f, 0.35f, OliveLinkConnector.SEP_QS_SERVER_NAME);
        cOUISpringAnimationCreateSpringAnimation.setMinimumVisibleChange(0.002f);
        TileFixedIconScaleShareTransitionProperty$springAnimation$2$1$1 tileFixedIconScaleShareTransitionProperty$springAnimation$2$1$1 = new TileFixedIconScaleShareTransitionProperty$springAnimation$2$1$1();
        tileFixedIconScaleShareTransitionProperty$springAnimation$2$1$1.this$0 = tileFixedIconScaleShareTransitionProperty;
        VarHandle.storeStoreFence();
        cOUISpringAnimationCreateSpringAnimation.addUpdateListener(tileFixedIconScaleShareTransitionProperty$springAnimation$2$1$1);
        return cOUISpringAnimationCreateSpringAnimation;
    }

    public TileFixedIconScaleShareTransitionProperty(ViewGroup viewGroup, int i) {
        super(viewGroup, i, new Rect(), new Rect());
        this.startRect = new Rect();
        this.endRect = new Rect();
        this.curRect = new Rect();
        this.springAnimParam = new TileFixedShareTransitionProperty.SpringAnimParam();
        this.tmpRect = new Rect();
        TileFixedIconScaleShareTransitionProperty$$ExternalSyntheticLambda0 tileFixedIconScaleShareTransitionProperty$$ExternalSyntheticLambda0 = new TileFixedIconScaleShareTransitionProperty$$ExternalSyntheticLambda0();
        tileFixedIconScaleShareTransitionProperty$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.springAnimation$delegate = LazyKt__LazyJVMKt.lazy(tileFixedIconScaleShareTransitionProperty$$ExternalSyntheticLambda0);
    }

    private final COUISpringAnimation getSpringAnimation() {
        return (COUISpringAnimation) this.springAnimation$delegate.getValue();
    }

    public final void calculateTempRect(float f) {
        if (R.id.left_view == getSharedElementId()) {
            this.tmpRect.set(this.endRect);
            return;
        }
        if (R.id.qs_tile_icon_view == getSharedElementId()) {
            Rect rect = this.tmpRect;
            rect.left = MathKt.roundToInt(MathUtils.lerp(this.endRect.left, this.startRect.left, f));
            rect.top = MathKt.roundToInt(MathUtils.lerp(this.endRect.top, this.startRect.top, f));
            rect.right = MathKt.roundToInt(MathUtils.lerp(this.endRect.right, this.startRect.right, f));
            rect.bottom = MathKt.roundToInt(MathUtils.lerp(this.endRect.bottom, this.startRect.bottom, f));
            return;
        }
        int sharedElementId = getSharedElementId();
        Rect rect2 = this.tmpRect;
        if (R.id.oplus_qs_tile_icon_bg == sharedElementId) {
            rect2.set(this.endRect);
            return;
        }
        rect2.left = MathKt.roundToInt(((this.iconWidthChange * f) / 2.0f) + this.endRect.left);
        rect2.top = MathKt.roundToInt(((this.iconHeightChange * f) / 2.0f) + this.endRect.top);
        rect2.right = MathKt.roundToInt(this.endRect.right - ((this.iconWidthChange * f) / 2.0f));
        rect2.bottom = MathKt.roundToInt(this.endRect.bottom - ((this.iconHeightChange * f) / 2.0f));
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        super.captureValues(list);
        TileFixedShareTransitionProperty.Companion companion = TileFixedShareTransitionProperty.Companion;
        OplusQSResizeableTileView tileViewHost = getTileViewHost(companion.getSIZE_1X1());
        if (tileViewHost != null) {
            this.startRect.set((Rect) getValueFrom(tileViewHost));
        }
        OplusQSResizeableTileView tileViewHost2 = getTileViewHost(companion.getSIZE_2X1());
        if (tileViewHost2 != null) {
            this.endRect.set((Rect) getValueFrom(tileViewHost2));
            tileViewHost2.getWidth();
            if (R.id.qs_tile_icon_view == getSharedElementId()) {
                View viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(tileViewHost2, getSharedElementId(), true);
                ViewParent parent = viewFindViewByIdUseCache != null ? viewFindViewByIdUseCache.getParent() : null;
                View view = parent instanceof View ? (View) parent : null;
                this.size2x1LeftViewWidth = view != null ? view.getWidth() : 0;
            }
        }
        if (R.id.qs_tile_icon_view == getSharedElementId()) {
            int iRoundToInt = MathKt.roundToInt((this.startRect.width() - this.endRect.width()) / 2.0f);
            int iRoundToInt2 = MathKt.roundToInt((this.startRect.height() - this.endRect.height()) / 2.0f);
            ViewGroup targetViewHost = getTargetViewHost();
            if (targetViewHost == null || !targetViewHost.isLayoutRtl()) {
                this.startRect.set(iRoundToInt, iRoundToInt2, this.endRect.width() + iRoundToInt, this.endRect.height() + iRoundToInt2);
            } else {
                this.startRect.set((this.size2x1LeftViewWidth - iRoundToInt) - this.endRect.width(), iRoundToInt2, this.size2x1LeftViewWidth - iRoundToInt, this.endRect.height() + iRoundToInt2);
            }
        }
        Rect rect = this.startRect;
        float f = rect.right - rect.left;
        Rect rect2 = this.endRect;
        float f2 = (rect2.right - rect2.left) - f;
        this.iconWidthChange = f2;
        this.iconHeightChange = f2;
        boolean zAreEqual = Intrinsics.areEqual(getCurSpanSize(), companion.getSIZE_1X1());
        TileFixedShareTransitionProperty.SpringAnimParam springAnimParam = this.springAnimParam;
        if (zAreEqual) {
            springAnimParam.setValue(0.0f);
        } else {
            springAnimParam.setValue(1.0f);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public TileFixedShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        TileFixedIconScaleShareTransitionProperty tileFixedIconScaleShareTransitionProperty = new TileFixedIconScaleShareTransitionProperty(viewGroup, getSharedElementId());
        tileFixedIconScaleShareTransitionProperty.startRect.set(this.startRect);
        tileFixedIconScaleShareTransitionProperty.endRect.set(this.endRect);
        tileFixedIconScaleShareTransitionProperty.curRect.set(this.curRect);
        tileFixedIconScaleShareTransitionProperty.size2x1LeftViewWidth = this.size2x1LeftViewWidth;
        tileFixedIconScaleShareTransitionProperty.iconWidthChange = this.iconWidthChange;
        tileFixedIconScaleShareTransitionProperty.iconHeightChange = this.iconHeightChange;
        TileFixedShareTransitionProperty.SpringAnimParam springAnimParam = this.springAnimParam;
        tileFixedIconScaleShareTransitionProperty.springAnimParam = springAnimParam.copy(springAnimParam.value, springAnimParam.velocity, Intrinsics.areEqual(DeformationFrameLayout.Companion.getSize(viewGroup), TileFixedShareTransitionProperty.Companion.getSIZE_1X1()) ? 1.0f : 0.0f);
        if (this.springAnimParam.getValue() == tileFixedIconScaleShareTransitionProperty.springAnimParam.getFinalPosition()) {
            return tileFixedIconScaleShareTransitionProperty;
        }
        COUISpringAnimation springAnimation = tileFixedIconScaleShareTransitionProperty.getSpringAnimation();
        springAnimation.setStartValue(tileFixedIconScaleShareTransitionProperty.springAnimParam.getValue());
        springAnimation.setStartVelocity(tileFixedIconScaleShareTransitionProperty.springAnimParam.getVelocity());
        springAnimation.animateToFinalPosition(tileFixedIconScaleShareTransitionProperty.springAnimParam.getFinalPosition());
        return tileFixedIconScaleShareTransitionProperty;
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Rect getValue(View view) {
        Rect rect = new Rect();
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        return rect;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public final void initPreView() {
        calculateTempRect(this.springAnimParam.getValue());
        setValue(this.tmpRect);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        super.onTransitionEnd(false);
        if (this.isCreateSpringAnimation) {
            getSpringAnimation().cancel();
        }
        ViewGroup targetViewHost = getTargetViewHost();
        if (targetViewHost != null) {
            this.tmpRect.set((Rect) getValueFrom(targetViewHost));
            setValue(this.tmpRect);
            ShareTransitionProperty.Companion.clearIdCache(targetViewHost, getSharedElementId());
        }
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void setValue(View view, Rect rect) {
        ViewGroup targetViewHost = getTargetViewHost();
        if (R.id.left_view != getSharedElementId() || targetViewHost == null) {
            view.setLeftTopRightBottom(rect.left, rect.top, rect.right, rect.bottom);
        } else {
            int width = !view.isLayoutRtl() ? rect.left : targetViewHost.getWidth() - rect.width();
            view.setLeftTopRightBottom(width, rect.top, rect.width() + width, rect.bottom);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedShareTransitionProperty
    public void startTransition(Rect rect, Rect rect2, float f, float f2) {
        this.springAnimParam.setFinalPosition(Intrinsics.areEqual(rect2, this.endRect) ? 0.0f : 1.0f);
        getSpringAnimation().animateToFinalPosition(this.springAnimParam.getFinalPosition());
    }
}
