package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiFunction;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ThreeStageLayoutBoundShareTransitionProperty extends ThreeStageBoundSharedTransitionProperty {
    public boolean transitionEnd;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageLayoutBoundShareTransitionProperty$captureValues$1, reason: invalid class name */
    public final class AnonymousClass1 implements BiFunction {
        public /* synthetic */ Rect $tempRect;

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            Rect rect = (Rect) obj2;
            return rect.isEmpty() ? new Rect(this.$tempRect) : rect;
        }
    }

    public ThreeStageLayoutBoundShareTransitionProperty(ViewGroup viewGroup, int i) {
        super(viewGroup, i, true);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageBoundSharedTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void captureValues(List<? extends ViewGroup> list) throws NoSuchFieldException {
        super.captureValues(list);
        Iterator<T> it = getValuesOfDiffState().values().iterator();
        while (it.hasNext()) {
            Rect rect = (Rect) it.next();
            if (!rect.isEmpty()) {
                HashMap<WeakReference<ViewGroup>, Object> valuesOfDiffState = getValuesOfDiffState();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$tempRect = rect;
                VarHandle.storeStoreFence();
                valuesOfDiffState.replaceAll(anonymousClass1);
                return;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Collection contains no element matching the predicate.");
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageBoundSharedTransitionProperty, com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public ThreeStageShareTransitionProperty createShareTransitionCopy(ViewGroup viewGroup) {
        return new ThreeStageLayoutBoundShareTransitionProperty(viewGroup, getSharedElementId());
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public final void onTransitionEnd(boolean z) throws NoSuchFieldException {
        super.onTransitionEnd(false);
        this.transitionEnd = true;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageBoundSharedTransitionProperty, com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty
    public void setValue(View view, Rect rect) {
        int iRoundToInt;
        if (this.transitionEnd) {
            super.setValue(view, rect);
            return;
        }
        if (getInOverlay()) {
            iRoundToInt = MathKt.roundToInt((getTargetViewHost().getWidth() - view.getWidth()) / 2.0f);
        } else {
            ViewGroup targetViewHost = getTargetViewHost();
            if (targetViewHost == null) {
                targetViewHost = null;
            }
            if (targetViewHost == null) {
                iRoundToInt = 0;
            } else {
                int iRoundToInt2 = MathKt.roundToInt((targetViewHost.getWidth() - view.getWidth()) / 2.0f);
                Object parent = view.getParent();
                while (true) {
                    View view2 = (View) parent;
                    if (Intrinsics.areEqual(view2, targetViewHost)) {
                        break;
                    }
                    iRoundToInt2 -= view2.getLeft();
                    parent = view2.getParent();
                }
                iRoundToInt = iRoundToInt2;
            }
        }
        view.setLeftTopRightBottom(iRoundToInt, view.getTop(), view.getWidth() + iRoundToInt, view.getBottom());
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageBoundSharedTransitionProperty, com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage.ThreeStageShareTransitionProperty
    public void startTransition(Rect rect, Rect rect2) {
        ThreeStageShareTransitionProperty.createSpringAnimation$default(this, "三段式开关layout形变Bound动画", 0.35f, 0.17f, 0.0f, 24).animateToFinalPosition(1.0f);
    }
}
