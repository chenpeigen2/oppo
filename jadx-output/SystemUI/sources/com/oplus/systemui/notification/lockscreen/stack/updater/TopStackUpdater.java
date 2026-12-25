package com.oplus.systemui.notification.lockscreen.stack.updater;

import android.os.SystemProperties;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeView;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt;
import com.oplus.systemui.notification.lockscreen.stack.IStackViewUpdater;
import com.oplus.systemui.notification.lockscreen.stack.StackCardControl;
import com.oplus.systemui.notification.lockscreen.stack.algorithm.StackAlgorithmManager;
import com.oplus.systemui.notification.lockscreen.stack.algorithm.StaticStackDebugMetrics;
import com.oplus.systemui.notification.lockscreen.stack.algorithm.StaticStackEvaluation;
import com.oplus.systemui.notification.row.overlay.OplusNotificationOverlayInteractor;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TopStackUpdater implements IStackViewUpdater {
    public static final Companion Companion = new Companion();
    private static final String TAG = "TopStackUpdater";
    public boolean isStacked;
    private final LogBuffer logBuffer;
    private final Lazy nsslExt;
    private final OplusNotificationOverlayInteractor overlayInteractor;
    private final OplusLockscreenShadeTransitionControllerEx shadeTransitionControllerEx;
    private final StackAlgorithmManager stackAlgorithmManager;
    private StackCardControl.StackType stackType = StackCardControl.StackType.NOT_STACK;
    private final ArrayList<ExpandableView> seedlingViews = new ArrayList<>();
    private final ArrayList<ExpandableView> notificationViews = new ArrayList<>();
    private final GroupExpansionStackPolicy groupExpansionStackPolicy = new GroupExpansionStackPolicy();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GroupExpansionStackPolicy {
        public boolean shouldUseDynamic;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean shouldUseDynamicStack(java.util.List<? extends com.android.systemui.statusbar.notification.row.ExpandableView> r10, float r11) {
            /*
                r9 = this;
                int r0 = r10.size()
                java.util.ListIterator r0 = r10.listIterator(r0)
            L8:
                boolean r1 = r0.hasPrevious()
                r2 = 0
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L3e
                java.lang.Object r1 = r0.previous()
                com.android.systemui.statusbar.notification.row.ExpandableView r1 = (com.android.systemui.statusbar.notification.row.ExpandableView) r1
                boolean r5 = r1 instanceof com.android.systemui.statusbar.notification.row.ExpandableNotificationRow
                if (r5 == 0) goto L1e
                com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r1 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r1
                goto L1f
            L1e:
                r1 = r2
            L1f:
                if (r1 != 0) goto L23
            L21:
                r1 = r3
                goto L37
            L23:
                boolean r5 = r1.mIsSummaryWithChildren
                if (r5 == 0) goto L2c
                boolean r1 = r1.isGroupExpanded()
                goto L37
            L2c:
                boolean r5 = r1.isExpanded(r3)
                if (r5 == 0) goto L21
                boolean r1 = r1.mHasUserChangedExpansion
                if (r1 == 0) goto L21
                r1 = r4
            L37:
                if (r1 == 0) goto L8
                int r0 = r0.nextIndex()
                goto L3f
            L3e:
                r0 = -1
            L3f:
                java.lang.Object r1 = kotlin.collections.CollectionsKt___CollectionsKt.getOrNull(r10, r0)
                com.android.systemui.statusbar.notification.row.ExpandableView r1 = (com.android.systemui.statusbar.notification.row.ExpandableView) r1
                int r10 = r10.size()
                int r0 = r0 + r4
                int r10 = r10 - r0
                r0 = 8
                java.lang.String r5 = "TopStackUpdater"
                java.lang.String r6 = "Notification"
                if (r1 == 0) goto L9d
                com.android.systemui.statusbar.notification.stack.ExpandableViewState r7 = r1.getViewState()
                float r7 = r7.getYTranslation()
                int r1 = r1.getIntrinsicHeight()
                float r1 = (float) r1
                float r7 = r7 + r1
                if (r10 == 0) goto L7a
                if (r10 == r4) goto L73
                com.oplus.systemui.notification.lockscreen.stack.algorithm.StaticStackAlgorithm$Companion r1 = com.oplus.systemui.notification.lockscreen.stack.algorithm.StaticStackAlgorithm.Companion
                float r8 = r1.getFirstStackedNotificationVisibleHeight()
                float r8 = r8 + r7
                float r1 = r1.getSecondStackedNotificationVisibleHeight()
                float r7 = r1 + r8
                goto L7a
            L73:
                com.oplus.systemui.notification.lockscreen.stack.algorithm.StaticStackAlgorithm$Companion r1 = com.oplus.systemui.notification.lockscreen.stack.algorithm.StaticStackAlgorithm.Companion
                float r1 = r1.getFirstStackedNotificationVisibleHeight()
                float r7 = r7 + r1
            L7a:
                int r11 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
                if (r11 >= 0) goto L7f
                r3 = r4
            L7f:
                r11 = r3 ^ 1
                boolean r1 = r9.shouldUseDynamic
                if (r1 == r11) goto La9
                java.lang.String r3 = " -> "
                java.lang.String r4 = ", bottomRemainingNotificationCount: "
                java.lang.String r7 = "update shouldUseDynamic, "
                java.lang.StringBuilder r1 = androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0.m(r7, r3, r4, r1, r11)
                r1.append(r10)
                java.lang.String r10 = r1.toString()
                com.oplusos.systemui.common.util.LogUtil.i$default(r6, r5, r10, r2, r0)
                r9.shouldUseDynamic = r11
                goto La9
            L9d:
                boolean r10 = r9.shouldUseDynamic
                if (r10 == 0) goto La9
                java.lang.String r10 = "update shouldUseDynamic to false"
                com.oplusos.systemui.common.util.LogUtil.i$default(r6, r5, r10, r2, r0)
                r9.shouldUseDynamic = r3
            La9:
                boolean r9 = r9.shouldUseDynamic
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.stack.updater.TopStackUpdater.GroupExpansionStackPolicy.shouldUseDynamicStack(java.util.List, float):boolean");
        }
    }

    public TopStackUpdater(OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionControllerEx, OplusNotificationOverlayInteractor oplusNotificationOverlayInteractor, StackAlgorithmManager stackAlgorithmManager, Lazy lazy, LogBuffer logBuffer) {
        this.shadeTransitionControllerEx = oplusLockscreenShadeTransitionControllerEx;
        this.overlayInteractor = oplusNotificationOverlayInteractor;
        this.stackAlgorithmManager = stackAlgorithmManager;
        this.nsslExt = lazy;
        this.logBuffer = logBuffer;
    }

    @Override // com.oplus.systemui.notification.lockscreen.stack.IStackViewUpdater
    public boolean getHasNotificationStacked() {
        return this.isStacked;
    }

    @Override // com.oplus.systemui.notification.lockscreen.stack.IStackViewUpdater
    public StackCardControl.StackType getStackType() {
        return this.stackType;
    }

    @Override // com.oplus.systemui.notification.lockscreen.stack.IStackViewUpdater
    public int getToExtState() {
        return 0;
    }

    @Override // com.oplus.systemui.notification.lockscreen.stack.IStackViewUpdater
    public void setStackType(StackCardControl.StackType stackType) {
        this.stackType = stackType;
    }

    @Override // com.oplus.systemui.notification.lockscreen.stack.IStackViewUpdater
    public void updateToExt(List<? extends ExpandableView> list) {
        float stackedBottomBorder = ((NotificationStackScrollLayoutExtImpl) this.nsslExt.get()).getStackedBottomBorder();
        boolean zShouldUseDynamicStack = this.groupExpansionStackPolicy.shouldUseDynamicStack(list, stackedBottomBorder);
        for (ExpandableView expandableView : list) {
            if (!expandableView.getViewState().hidden && !(expandableView instanceof EmptyShadeView)) {
                if (expandableView instanceof OplusCustomRow) {
                    this.seedlingViews.add(expandableView);
                } else {
                    this.notificationViews.add(expandableView);
                }
            }
        }
        float lockscreenNotificationDisplayHeight = ((NotificationStackScrollLayoutExtImpl) ((NotificationStackScrollLayoutExt) this.nsslExt.get())).getLockscreenNotificationDisplayHeight(false);
        StaticStackEvaluation staticStackEvaluationEvaluateTopStackStaticStackFit = !this.seedlingViews.isEmpty() ? this.stackAlgorithmManager.evaluateTopStackStaticStackFit(this.notificationViews, this.seedlingViews, lockscreenNotificationDisplayHeight) : null;
        boolean z = zShouldUseDynamicStack || !(staticStackEvaluationEvaluateTopStackStaticStackFit == null || staticStackEvaluationEvaluateTopStackStaticStackFit.getCanStaticStack());
        StackAlgorithmManager stackAlgorithmManager = this.stackAlgorithmManager;
        if (z) {
            this.isStacked = stackAlgorithmManager.applyDynamic(list, stackedBottomBorder);
            setStackType(StackCardControl.StackType.DYNAMIC_STACK);
        } else {
            boolean zApplyStatic = stackAlgorithmManager.applyStatic(list, stackedBottomBorder, this.shadeTransitionControllerEx.getNotificationDragAmount());
            if (zApplyStatic) {
                StackCardControl.SummaryInfo summaryInfoUpdateKgNotificationSummaryInfo = StackCardControl.Companion.updateKgNotificationSummaryInfo(list);
                this.overlayInteractor.setOverlayInfo(summaryInfoUpdateKgNotificationSummaryInfo != null ? summaryInfoUpdateKgNotificationSummaryInfo.getExpandableView() : null, summaryInfoUpdateKgNotificationSummaryInfo != null ? summaryInfoUpdateKgNotificationSummaryInfo.getInfo() : null);
            }
            this.isStacked = zApplyStatic;
            setStackType(zApplyStatic ? StackCardControl.StackType.STATIC_STACK : StackCardControl.StackType.NOT_STACK);
        }
        StackCardControl.Companion.getClass();
        if (SystemProperties.getBoolean("ro.oplus.dailyota", false) || StringsKt__StringsKt.contains((CharSequence) SystemProperties.get("ro.build.version.ota"), (CharSequence) "PRE", false)) {
            float f = stackedBottomBorder - lockscreenNotificationDisplayHeight;
            StaticStackDebugMetrics debugMetrics = staticStackEvaluationEvaluateTopStackStaticStackFit != null ? staticStackEvaluationEvaluateTopStackStaticStackFit.getDebugMetrics() : null;
            String str = !z ? "static" : "dynamic";
            int size = this.seedlingViews.size();
            int size2 = this.notificationViews.size();
            Boolean boolValueOf = staticStackEvaluationEvaluateTopStackStaticStackFit != null ? Boolean.valueOf(staticStackEvaluationEvaluateTopStackStaticStackFit.getCanStaticStack()) : null;
            Float fValueOf = debugMetrics != null ? Float.valueOf(debugMetrics.getStaticArea()) : null;
            Float fValueOf2 = debugMetrics != null ? Float.valueOf(debugMetrics.getSeedlingNeededHeight()) : null;
            Float fValueOf3 = staticStackEvaluationEvaluateTopStackStaticStackFit != null ? Float.valueOf(staticStackEvaluationEvaluateTopStackStaticStackFit.getGapBetweenSeedlingAndNotif()) : null;
            Float fValueOf4 = debugMetrics != null ? Float.valueOf(debugMetrics.getTotalStaticNeeded()) : null;
            StringBuilder sbM = ConstraintSet$$ExternalSyntheticOutline0.m("[TopStack] branch=", str, ",bottomBorder=", stackedBottomBorder, ", topBorder=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f, ", displayArea=", lockscreenNotificationDisplayHeight, ", seedling=");
            RectList$$ExternalSyntheticOutline0.m(size, size2, ", notif=", ", canStatic=", sbM);
            sbM.append(boolValueOf);
            sbM.append(", staticArea=");
            sbM.append(fValueOf);
            sbM.append(", seedlingFitH=");
            sbM.append(fValueOf2);
            sbM.append(", gap=");
            sbM.append(fValueOf3);
            sbM.append(", totalStatic=");
            sbM.append(fValueOf4);
            this.logBuffer.log(TAG, LogLevel.DEBUG, sbM.toString(), (Throwable) null);
        }
        this.seedlingViews.clear();
        this.notificationViews.clear();
    }
}
