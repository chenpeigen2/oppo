package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplus.systemui.qs.base.shareanimation.ViewOverlayManager;
import com.oplus.systemui.qs.base.shareanimation.ViewOverlayManagerKt;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.function.BiFunction;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ThreeStageBoundSharedTransitionProperty extends ThreeStageShareTransitionProperty {
    private final Rect curRect;
    public final boolean isNestedBoundShare;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageBoundSharedTransitionProperty$captureValues$1, reason: invalid class name */
    public final class AnonymousClass1 implements BiFunction {
        public /* synthetic */ ThreeStageBoundSharedTransitionProperty this$0;

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) throws NoSuchFieldException {
            Rect rectApplyBoundsDiff;
            Rect rect = (Rect) obj2;
            ViewGroup viewGroup = (ViewGroup) ((WeakReference) obj).get();
            if (viewGroup != null) {
                View viewFindViewByIdUseCache = ShareTransitionProperty.Companion.findViewByIdUseCache(viewGroup, this.this$0.getSharedElementId(), false);
                if (viewFindViewByIdUseCache != null) {
                    ViewOverlayManager.INSTANCE.captureBoundsInHost(viewFindViewByIdUseCache, viewGroup);
                    rectApplyBoundsDiff = ViewOverlayManagerKt.applyBoundsDiff(viewFindViewByIdUseCache, rect);
                } else {
                    rectApplyBoundsDiff = rect;
                }
                if (rectApplyBoundsDiff != null) {
                    return rectApplyBoundsDiff;
                }
            }
            return rect;
        }
    }

    public ThreeStageBoundSharedTransitionProperty(ViewGroup viewGroup, int i, boolean z) {
        super(viewGroup, i, new Rect(), new Rect());
        this.isNestedBoundShare = z;
        this.curRect = new Rect();
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        super.captureValues(list);
        if (this.isNestedBoundShare) {
            return;
        }
        HashMap<WeakReference<ViewGroup>, Object> valuesOfDiffState = getValuesOfDiffState();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valuesOfDiffState.replaceAll(anonymousClass1);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public ThreeStageShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        return new ThreeStageBoundSharedTransitionProperty(viewGroup, getSharedElementId(), this.isNestedBoundShare);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public Rect getValue(View view) {
        Rect rect = new Rect();
        rect.left = view.getLeft();
        rect.top = view.getTop();
        rect.right = view.getRight();
        rect.bottom = view.getBottom();
        return rect;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public final void onAnimateUpdate(float f) {
        Rect rect = this.curRect;
        rect.left = MathKt.roundToInt(((((Rect) getEndValue()).left - ((Rect) getStartValue()).left) * f) + ((Rect) getStartValue()).left);
        rect.top = MathKt.roundToInt(((((Rect) getEndValue()).top - ((Rect) getStartValue()).top) * f) + ((Rect) getStartValue()).top);
        rect.right = MathKt.roundToInt(((((Rect) getEndValue()).right - ((Rect) getStartValue()).right) * f) + ((Rect) getStartValue()).right);
        rect.bottom = MathKt.roundToInt(((((Rect) getEndValue()).bottom - ((Rect) getStartValue()).bottom) * f) + ((Rect) getStartValue()).bottom);
        ViewGroup targetViewHost = getTargetViewHost();
        View viewFindViewByIdUseCache = targetViewHost != null ? ShareTransitionProperty.Companion.findViewByIdUseCache(targetViewHost, getSharedElementId(), false) : null;
        if (!this.isNestedBoundShare && viewFindViewByIdUseCache != null) {
            ViewOverlayManagerKt.minusBoundsDiff(viewFindViewByIdUseCache, this.curRect);
        }
        setValue(this.curRect);
    }

    @Override // com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void setValue(View view, Rect rect) {
        view.setLeftTopRightBottom(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public void startTransition(Rect rect, Rect rect2) {
        ThreeStageShareTransitionProperty.createSpringAnimation$default(this, "开关形变位置大小动画", 0.4f, 0.0f, 0.0f, 28).animateToFinalPosition(1.0f);
    }
}
