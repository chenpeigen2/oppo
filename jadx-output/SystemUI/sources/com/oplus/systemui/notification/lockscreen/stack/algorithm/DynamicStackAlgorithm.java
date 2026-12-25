package com.oplus.systemui.notification.lockscreen.stack.algorithm;

import android.content.Context;
import android.util.MathUtils;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.SectionHeaderView;
import com.oplus.systemui.notification.stackednotification.NotificationStackedRuler;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequencesKt__SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DynamicStackAlgorithm {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DynamicStackAlgorithm";
    private final Context context;
    public DynamicStackDimensCache dimensCache;
    private final Lazy lockscreenShadeTransitionController$delegate;
    public float smallScale = 1.0f;
    private final Lazy statusBarStateController$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DampedStackLayout {
        public final float scale;
        public final float scaleFraction;
        public final float translationY;

        public DampedStackLayout(float f, float f2, float f3) {
            this.translationY = f;
            this.scale = f2;
            this.scaleFraction = f3;
        }

        public final DampedStackLayout copy(float f, float f2, float f3) {
            return new DampedStackLayout(f, f2, f3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DampedStackLayout)) {
                return false;
            }
            DampedStackLayout dampedStackLayout = (DampedStackLayout) obj;
            return Float.compare(this.translationY, dampedStackLayout.translationY) == 0 && Float.compare(this.scale, dampedStackLayout.scale) == 0 && Float.compare(this.scaleFraction, dampedStackLayout.scaleFraction) == 0;
        }

        public final float getScale() {
            return this.scale;
        }

        public final float getScaleFraction() {
            return this.scaleFraction;
        }

        public final float getTranslationY() {
            return this.translationY;
        }

        public final int hashCode() {
            return Float.hashCode(this.scaleFraction) + ChangeSize$$ExternalSyntheticOutline0.m(this.scale, Float.hashCode(this.translationY) * 31, 31);
        }

        public String toString() {
            return DpCornerSize$$ExternalSyntheticOutline0.m(this.scaleFraction, ")", MonoSpline$$ExternalSyntheticOutline0.m("DampedStackLayout(translationY=", this.translationY, ", scale=", this.scale, ", scaleFraction="));
        }
    }

    public DynamicStackAlgorithm(Context context) {
        this.context = context;
        final int i = 0;
        this.lockscreenShadeTransitionController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.notification.lockscreen.stack.algorithm.DynamicStackAlgorithm$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return (OplusLockscreenShadeTransitionControllerEx) DependencyEx.sDependency.getDependency(OplusLockscreenShadeTransitionControllerEx.class);
                    default:
                        return (StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class);
                }
            }
        });
        final int i2 = 1;
        this.statusBarStateController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.notification.lockscreen.stack.algorithm.DynamicStackAlgorithm$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return (OplusLockscreenShadeTransitionControllerEx) DependencyEx.sDependency.getDependency(OplusLockscreenShadeTransitionControllerEx.class);
                    default:
                        return (StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class);
                }
            }
        });
    }

    public static float computeDampedTranslationY(float f, float f2, float f3, DynamicStackDimens dynamicStackDimens, boolean z) {
        float translationDampingBaseHeight = z ? f3 - f2 : f3 - (dynamicStackDimens.getTranslationDampingBaseHeight() + f2);
        return f <= translationDampingBaseHeight ? f : MathUtils.lerp(translationDampingBaseHeight, f3 - f2, RangesKt___RangesKt.coerceIn((f - translationDampingBaseHeight) / (dynamicStackDimens.getTranslationDampingBaseHeight() + f2), 0.0f, 1.0f));
    }

    private final OplusLockscreenShadeTransitionControllerEx getLockscreenShadeTransitionController() {
        return (OplusLockscreenShadeTransitionControllerEx) this.lockscreenShadeTransitionController$delegate.getValue();
    }

    private final StatusBarStateController getStatusBarStateController() {
        return (StatusBarStateController) this.statusBarStateController$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean shouldRestartStack(int r3, java.util.List r4, com.android.systemui.statusbar.notification.stack.ExpandableViewState r5, com.android.systemui.statusbar.notification.row.ExpandableView r6, boolean r7, com.oplus.systemui.notification.lockscreen.stack.algorithm.DynamicStackDimens r8) {
        /*
            boolean r0 = r6.isChildInGroup()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L15
            int r4 = r4.size()
            int r4 = r4 - r2
            if (r3 != r4) goto L13
            if (r7 == 0) goto L13
        L11:
            r3 = r2
            goto L1d
        L13:
            r3 = r1
            goto L1d
        L15:
            int r4 = r4.size()
            int r4 = r4 - r2
            if (r3 != r4) goto L13
            goto L11
        L1d:
            int r4 = r5.height
            int r5 = r8.getLargeNotificationHeight()
            if (r4 <= r5) goto L27
            r4 = r2
            goto L28
        L27:
            r4 = r1
        L28:
            boolean r5 = r6 instanceof com.android.systemui.statusbar.notification.stack.SectionHeaderView
            boolean r7 = r6 instanceof com.android.systemui.statusbar.notification.row.ExpandableNotificationRow
            if (r7 == 0) goto L3c
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r6 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r6
            boolean r7 = r6.mIsSummaryWithChildren
            if (r7 == 0) goto L3c
            boolean r6 = r6.isGroupExpanded()
            if (r6 == 0) goto L3c
            r6 = r2
            goto L3d
        L3c:
            r6 = r1
        L3d:
            if (r3 != 0) goto L47
            if (r4 != 0) goto L47
            if (r5 != 0) goto L47
            if (r6 == 0) goto L46
            goto L47
        L46:
            return r1
        L47:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.stack.algorithm.DynamicStackAlgorithm.shouldRestartStack(int, java.util.List, com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.row.ExpandableView, boolean, com.oplus.systemui.notification.lockscreen.stack.algorithm.DynamicStackDimens):boolean");
    }

    public static float stableHeightOf(ExpandableView expandableView) {
        Object next;
        int i = expandableView.getViewState().height;
        if (i > 0) {
            return i;
        }
        Iterator<Object> it = SequencesKt__SequencesKt.sequenceOf((Object[]) new Integer[]{Integer.valueOf(expandableView.getIntrinsicHeight()), Integer.valueOf(expandableView.getActualHeight()), Integer.valueOf(expandableView.getMeasuredHeight()), Integer.valueOf(expandableView.getMinHeight())}).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Number) next).intValue() > 0) {
                break;
            }
        }
        float fIntValue = ((Integer) next) != null ? r2.intValue() : 0.0f;
        if (i <= 0 && fIntValue > 0.0f) {
            LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, "[StaticStack] stableHeightOf: viewStateHeight <= 0, fallback=" + fIntValue + ", view=" + expandableView, null, 8);
        }
        return fIntValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void updateStackedProgress(com.android.systemui.statusbar.notification.stack.ExpandableViewState r5, float r6, float r7, com.android.systemui.statusbar.notification.row.ExpandableView r8, com.oplus.systemui.notification.lockscreen.stack.algorithm.DynamicStackDimens r9) {
        /*
            com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx r0 = r5.mExpandableViewStateEx
            if (r0 == 0) goto L53
            r1 = 0
            int r2 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r2 != 0) goto La
            goto L50
        La:
            boolean r2 = r8 instanceof com.android.systemui.statusbar.notification.row.ExpandableNotificationRow
            if (r2 == 0) goto L2b
            r3 = r8
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r3 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r3
            boolean r4 = r3.isChildInGroup()
            if (r4 == 0) goto L2b
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r3 = r3.getNotificationParent()
            com.android.systemui.statusbar.notification.stack.ExpandableViewState r3 = r3.getViewState()
            float r6 = r6 + r7
            float r7 = r5.getYTranslation()
            float r6 = r6 - r7
            float r7 = r3.getYTranslation()
        L29:
            float r6 = r6 - r7
            goto L31
        L2b:
            float r6 = r6 + r7
            float r7 = r5.getYTranslation()
            goto L29
        L31:
            if (r2 == 0) goto L3f
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r8 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r8
            boolean r7 = r8.mIsSummaryWithChildren
            if (r7 == 0) goto L3f
            int r5 = r9.getStackedLargeNotificationLimitedHeight()
            float r5 = (float) r5
            goto L49
        L3f:
            int r7 = r5.height
            int r5 = r5.clipBottomAmount
            int r7 = r7 - r5
            r5 = 1
            if (r7 >= r5) goto L48
            r7 = r5
        L48:
            float r5 = (float) r7
        L49:
            float r6 = r6 / r5
            r5 = 1065353216(0x3f800000, float:1.0)
            float r1 = kotlin.ranges.RangesKt___RangesKt.coerceIn(r6, r1, r5)
        L50:
            r0.setNotificationStackedProgress(r1)
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.stack.algorithm.DynamicStackAlgorithm.updateStackedProgress(com.android.systemui.statusbar.notification.stack.ExpandableViewState, float, float, com.android.systemui.statusbar.notification.row.ExpandableView, com.oplus.systemui.notification.lockscreen.stack.algorithm.DynamicStackDimens):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0164 A[PHI: r24
  0x0164: PHI (r24v3 float) = (r24v1 float), (r24v4 float) binds: [B:55:0x0162, B:52:0x015d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0219  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean apply(com.oplus.systemui.notification.lockscreen.stack.algorithm.DynamicStackRequest r38) {
        /*
            Method dump skipped, instructions count: 1604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.stack.algorithm.DynamicStackAlgorithm.apply(com.oplus.systemui.notification.lockscreen.stack.algorithm.DynamicStackRequest):boolean");
    }

    public final DampedStackLayout computeDampedStackLayout(float f, float f2, float f3, DynamicStackDimens dynamicStackDimens, boolean z) {
        float fComputeDampedTranslationY = computeDampedTranslationY(f, f2, f3, dynamicStackDimens, z);
        float scaleDampingBaseHeight = z ? f3 - f2 : f3 - (dynamicStackDimens.getScaleDampingBaseHeight() + f2);
        float fCoerceIn = f <= scaleDampingBaseHeight ? 0.0f : RangesKt___RangesKt.coerceIn((f - scaleDampingBaseHeight) / ((dynamicStackDimens.getScaleDampingBaseHeight() + f2) * 1.5f), 0.0f, 1.0f);
        if (fCoerceIn > 0.0f) {
            fLerp = MathUtils.lerp(isOrGoingToKeyguard() ? 0.95f : 1.0f, 0.8f, fCoerceIn);
        }
        return new DampedStackLayout(fComputeDampedTranslationY, fLerp, fCoerceIn);
    }

    public final DynamicStackDimens currentDynamicStackDimens() {
        DynamicStackDimensCache dynamicStackDimensCache = this.dimensCache;
        if (dynamicStackDimensCache == null) {
            dynamicStackDimensCache = null;
        }
        return dynamicStackDimensCache.getDimens();
    }

    public final void initializeDimensCache() {
        this.dimensCache = new DynamicStackDimensCache(this.context);
    }

    public final boolean isOrGoingToKeyguard() {
        return (getStatusBarStateController().getState() == 1 && !getLockscreenShadeTransitionController().isAnimatingToExpand()) || getLockscreenShadeTransitionController().isAnimatingToCollapse();
    }

    public final float stackViewHeight(ExpandableViewState expandableViewState, DynamicStackDimens dynamicStackDimens) {
        int stackedLargeNotificationLimitedHeight;
        if (isOrGoingToKeyguard()) {
            return expandableViewState.height;
        }
        int i = expandableViewState.height;
        int largeNotificationHeight = dynamicStackDimens.getLargeNotificationHeight();
        int i2 = expandableViewState.height;
        if (i > largeNotificationHeight && i2 > (stackedLargeNotificationLimitedHeight = dynamicStackDimens.getStackedLargeNotificationLimitedHeight())) {
            i2 = stackedLargeNotificationLimitedHeight;
        }
        return i2;
    }

    public final void stackedForSectionHeader(ExpandableView expandableView, ExpandableViewState expandableViewState, float f, float f2, float f3, ExpandableView expandableView2) {
        if (expandableView instanceof SectionHeaderView) {
            ExpandableViewState viewState = ((SectionHeaderView) expandableView).getViewState();
            float yTranslation = (expandableView2 != null && expandableView2.isSummaryWithChildren() && expandableView2.isGroupExpanded()) ? ((1.0f - f) * expandableViewState.height * 0.5f) + expandableViewState.getYTranslation() + expandableView2.getViewState().getYTranslation() : ((1.0f - f) * expandableViewState.height * 0.5f) + expandableViewState.getYTranslation();
            float f4 = (viewState.height + f3) * 0.8f;
            float yTranslation2 = viewState.getYTranslation();
            float f5 = yTranslation - f4;
            if (yTranslation2 > f5) {
                yTranslation2 = f5;
            }
            viewState.setYTranslation(yTranslation2, "DynamicStackAlgorithm.stackedForSectionHeader");
            viewState.setAlpha(getLockscreenShadeTransitionController().isAnimatingToExpand() ? 1.0f : RangesKt___RangesKt.coerceIn(MathUtils.lerp(1.0f, 0.0f, ((f2 + f3) - viewState.getYTranslation()) / f4), 0.0f, 1.0f), "DynamicStackAlgorithm.stackedForSectionHeader");
        }
    }

    public final float updateScale(boolean z, ExpandableView expandableView, float f, DynamicStackDimens dynamicStackDimens) {
        float yTranslation;
        ExpandableViewState viewState = expandableView.getViewState();
        float fStackViewHeight = stackViewHeight(viewState, dynamicStackDimens);
        if (expandableView.isChildInGroup() && (expandableView instanceof ExpandableNotificationRow)) {
            yTranslation = viewState.getYTranslation() + ((ExpandableNotificationRow) expandableView).getNotificationParent().getViewState().getYTranslation();
        } else {
            yTranslation = viewState.getYTranslation();
        }
        DampedStackLayout dampedStackLayoutComputeDampedStackLayout = computeDampedStackLayout(yTranslation, fStackViewHeight, f, dynamicStackDimens, z);
        NotificationStackedRuler.Companion.requestStackedScale(viewState, dampedStackLayoutComputeDampedStackLayout.getScale());
        return dampedStackLayoutComputeDampedStackLayout.getScale();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateStackedViewAlpha(boolean r5, com.android.systemui.statusbar.notification.row.ExpandableView r6, float r7, float r8, boolean r9, boolean r10, com.oplus.systemui.notification.lockscreen.stack.algorithm.DynamicStackDimens r11, com.android.systemui.statusbar.notification.row.ExpandableView r12) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.stack.algorithm.DynamicStackAlgorithm.updateStackedViewAlpha(boolean, com.android.systemui.statusbar.notification.row.ExpandableView, float, float, boolean, boolean, com.oplus.systemui.notification.lockscreen.stack.algorithm.DynamicStackDimens, com.android.systemui.statusbar.notification.row.ExpandableView):void");
    }

    public final void updateTranslationY(boolean z, ExpandableViewState expandableViewState, float f, ExpandableView expandableView, DynamicStackDimens dynamicStackDimens) {
        float fStackViewHeight = stackViewHeight(expandableViewState, dynamicStackDimens);
        float yTranslation = (expandableView.isChildInGroup() && (expandableView instanceof ExpandableNotificationRow)) ? expandableViewState.getYTranslation() + ((ExpandableNotificationRow) expandableView).getNotificationParent().getViewState().getYTranslation() : expandableViewState.getYTranslation();
        if (yTranslation <= (z ? f - fStackViewHeight : f - (dynamicStackDimens.getTranslationDampingBaseHeight() + fStackViewHeight))) {
            return;
        }
        float fComputeDampedTranslationY = computeDampedTranslationY(yTranslation, fStackViewHeight, f, dynamicStackDimens, z);
        if (!expandableView.isChildInGroup() || !(expandableView instanceof ExpandableNotificationRow)) {
            expandableViewState.setYTranslation(fComputeDampedTranslationY, "DynamicStackAlgorithm.updateTranslationY");
            return;
        }
        float yTranslation2 = fComputeDampedTranslationY - ((ExpandableNotificationRow) expandableView).getNotificationParent().getViewState().getYTranslation();
        if (yTranslation2 < 0.0f) {
            yTranslation2 = 0.0f;
        }
        expandableViewState.setYTranslation(yTranslation2, "DynamicStackAlgorithm.updateTranslationY.isChildInGroup");
    }
}
