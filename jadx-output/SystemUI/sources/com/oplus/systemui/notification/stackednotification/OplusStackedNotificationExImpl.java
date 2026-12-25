package com.oplus.systemui.notification.stackednotification;

import android.content.Context;
import android.util.IndentingPrintWriter;
import android.util.Property;
import android.view.View;
import androidx.collection.ArraySet;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.notification.stackednotification.StackedNotificationEx;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeView;
import com.android.systemui.statusbar.notification.footer.ui.view.FooterView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.AnimationFilter;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx;
import com.android.systemui.util.kotlin.ActivatableFlowDumperImpl;
import com.android.systemui.util.kotlin.FlowDumper;
import com.oplus.systemui.notification.row.overlay.OplusNotificationOverlayInteractor;
import com.oplus.systemui.notification.stackednotification.ruler.KeyguardNotificationStackedRuler;
import com.oplus.systemui.notification.stackednotification.ruler.ShadeNotificationStackedRuler;
import com.oplus.systemui.notification.utlils.DeviceStateUtils;
import com.oplus.systemui.qs.base.util.DeviceUtil;
import com.oplus.systemui.statusbar.notification.stack.OplusExpandableViewStateExImpl;
import com.oplus.systemui.statusbar.util.KeyguardNotificationUploadUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusStackedNotificationExImpl extends StackedNotificationEx implements FlowDumper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusStackedNotificationExImpl";
    public final /* synthetic */ ActivatableFlowDumperImpl $$delegate_0;
    private Boolean cacheIsStackedNotification;
    private final Lazy capsuleCardControl;
    private final Lazy capsuleContainer;
    private final Context context;
    private final Lazy immersiveCardControl;
    private final KeyguardNotificationStackedRuler keyguardNotificationStackedRuler;
    private final Lazy lockScreenExtStateController;
    private final Lazy lockScreenNotificationRectManager;
    private final Lazy nsslExt;
    private final OplusNotificationOverlayInteractor overlayInteractor;
    private final ShadeNotificationStackedRuler shadeNotificationStackedRuler;
    private final OplusLockscreenShadeTransitionControllerEx shadeTransitionControllerEx;
    private final Lazy stackCardControl;
    private final SysuiStatusBarStateController statusBarStateController;
    public int lastStatusBarState = -1;
    private final MutableStateFlow _isAnyNotificationVisible = (MutableStateFlow) dumpValue(StateFlowKt.MutableStateFlow(Boolean.TRUE), "isAnyNotificationVisible");
    private final kotlin.Lazy tmpExpandableViews$delegate = LazyKt__LazyJVMKt.lazy(new OplusStackedNotificationExImpl$$ExternalSyntheticLambda1());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusStackedNotificationExImpl(Context context, SysuiStatusBarStateController sysuiStatusBarStateController, KeyguardNotificationStackedRuler keyguardNotificationStackedRuler, ShadeNotificationStackedRuler shadeNotificationStackedRuler, OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionControllerEx, OplusNotificationOverlayInteractor oplusNotificationOverlayInteractor, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, DumpManager dumpManager, Lazy lazy7) {
        this.$$delegate_0 = new ActivatableFlowDumperImpl(dumpManager, TAG);
        this.context = context;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.keyguardNotificationStackedRuler = keyguardNotificationStackedRuler;
        this.shadeNotificationStackedRuler = shadeNotificationStackedRuler;
        this.shadeTransitionControllerEx = oplusLockscreenShadeTransitionControllerEx;
        this.overlayInteractor = oplusNotificationOverlayInteractor;
        this.lockScreenExtStateController = lazy;
        this.capsuleCardControl = lazy2;
        this.stackCardControl = lazy3;
        this.immersiveCardControl = lazy4;
        this.nsslExt = lazy5;
        this.capsuleContainer = lazy6;
        this.lockScreenNotificationRectManager = lazy7;
    }

    private final NotificationStackedRuler getCurrentStackRuler() {
        return this.shadeTransitionControllerEx.isOnOrGoingKeyguard(this.statusBarStateController.getState() == 1) ? this.keyguardNotificationStackedRuler : this.shadeNotificationStackedRuler;
    }

    private final List<ExpandableView> getTmpExpandableViews() {
        return (List) this.tmpExpandableViews$delegate.getValue();
    }

    @Override // com.android.systemui.notification.stackednotification.StackedNotificationEx
    public void applyOverlayInfo(AnimationProperties animationProperties) {
        if (this.lastStatusBarState == 0 && this.statusBarStateController.getState() == 1) {
            OplusNotificationOverlayInteractor.applyOverlayInfo$default(this.overlayInteractor, 0L, 1);
        } else {
            OplusNotificationOverlayInteractor.applyOverlayInfo$default(this.overlayInteractor, animationProperties != null ? animationProperties.delay : 0L, 2);
        }
        this.lastStatusBarState = this.statusBarStateController.getState();
    }

    @Override // com.android.systemui.notification.stackednotification.StackedNotificationEx
    public void clearNotificationStackedState(ExpandableView expandableView) {
        List<ExpandableNotificationRow> attachedChildren;
        OplusStackedNotificationExImpl$$ExternalSyntheticLambda0 oplusStackedNotificationExImpl$$ExternalSyntheticLambda0 = new OplusStackedNotificationExImpl$$ExternalSyntheticLambda0();
        oplusStackedNotificationExImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if ((expandableView instanceof ExpandableNotificationRow) && (attachedChildren = ((ExpandableNotificationRow) expandableView).getAttachedChildren()) != null) {
            Iterator<T> it = attachedChildren.iterator();
            while (it.hasNext()) {
                oplusStackedNotificationExImpl$$ExternalSyntheticLambda0.invoke(it.next());
            }
        }
        oplusStackedNotificationExImpl$$ExternalSyntheticLambda0.invoke(expandableView);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    @Override // com.android.systemui.notification.stackednotification.StackedNotificationEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean disallowSwipeExpandableView(android.view.View r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.statusbar.notification.row.ExpandableView
            r1 = 0
            if (r0 == 0) goto L9
            r2 = r5
            com.android.systemui.statusbar.notification.row.ExpandableView r2 = (com.android.systemui.statusbar.notification.row.ExpandableView) r2
            goto La
        L9:
            r2 = r1
        La:
            r3 = 1
            boolean r4 = r4.isKgNotificationSummary(r2, r3)
            if (r4 != 0) goto L4a
            if (r5 != 0) goto L14
            goto L30
        L14:
            boolean r4 = r5 instanceof com.android.systemui.statusbar.notification.row.ExpandableNotificationRow
            if (r4 == 0) goto L30
            r4 = r5
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r4 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r4
            boolean r2 = r4.mIsSummaryWithChildren
            if (r2 == 0) goto L30
            boolean r2 = r4.isGroupExpanded()
            if (r2 == 0) goto L30
            java.util.List r4 = r4.getAttachedChildren()
            int r4 = r4.size()
            if (r4 <= r3) goto L30
            goto L4a
        L30:
            if (r0 == 0) goto L35
            r1 = r5
            com.android.systemui.statusbar.notification.row.ExpandableView r1 = (com.android.systemui.statusbar.notification.row.ExpandableView) r1
        L35:
            if (r1 == 0) goto L40
            com.android.systemui.statusbar.notification.row.OplusExpandableViewEx r4 = r1.mExpandableViewEx
            if (r4 == 0) goto L40
            float r4 = r4.getImmersiveProgress()
            goto L41
        L40:
            r4 = 0
        L41:
            r5 = 1056964608(0x3f000000, float:0.5)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L48
            goto L4a
        L48:
            r4 = 0
            return r4
        L4a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.stackednotification.OplusStackedNotificationExImpl.disallowSwipeExpandableView(android.view.View):boolean");
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        this.$$delegate_0.dump(printWriter, strArr);
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public void dumpFlows(IndentingPrintWriter indentingPrintWriter) {
        this.$$delegate_0.dumpFlows(indentingPrintWriter);
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public <T, F extends SharedFlow> F dumpReplayCache(F f, String str) {
        return (F) this.$$delegate_0.dumpReplayCache(f, str);
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public <T, F extends StateFlow> F dumpValue(F f, String str) {
        return (F) this.$$delegate_0.dumpValue(f, str);
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public <T> Flow dumpWhileCollecting(Flow flow, String str) {
        return this.$$delegate_0.dumpWhileCollecting(flow, str);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.notification.stackednotification.StackedNotificationEx
    public AnimationFilter getFilter() {
        AnimationFilter animationFilter = new AnimationFilter();
        animationFilter.animateAlpha = true;
        animationFilter.animateHideSensitive = true;
        animationFilter.animateHeight = true;
        animationFilter.animateTopInset = true;
        animationFilter.animateY = true;
        animationFilter.animateZ = true;
        animationFilter.animateScale();
        OplusExpandableViewStateExImpl.Companion companion = OplusExpandableViewStateExImpl.Companion;
        Property property = companion.getCLIP_WIDTH_PROPERTY().getProperty();
        ArraySet arraySet = animationFilter.mAnimatedProperties;
        arraySet.add(property);
        arraySet.add(companion.getBLUR_RADIO_PROPERTY().getProperty());
        arraySet.add(companion.getANIMATION_CORNER_RADIUS_PROPERTY().getProperty());
        arraySet.add(companion.getANIMATION_CAPSULE_PROGRESS_PROPERTY().getProperty());
        arraySet.add(companion.getANIMATION_IMMERSIVE_PROGRESS_PROPERTY().getProperty());
        animationFilter.hasDelays = true;
        return animationFilter;
    }

    @Override // com.android.systemui.notification.stackednotification.StackedNotificationEx
    public StateFlow isAnyNotificationVisibleForClock() {
        return this._isAnyNotificationVisible;
    }

    @Override // com.android.systemui.notification.stackednotification.StackedNotificationEx
    public boolean isKgNotificationSummary(ExpandableView expandableView, boolean z) {
        if (expandableView == null) {
            return false;
        }
        return this.overlayInteractor.isOverlayShowing(expandableView, z);
    }

    @Override // com.android.systemui.notification.stackednotification.StackedNotificationEx
    public final boolean isStackedNotification$1() {
        Boolean bool = this.cacheIsStackedNotification;
        return bool != null ? bool.booleanValue() : getCurrentStackRuler().getCurrentIsStackedNotification();
    }

    @Override // com.android.systemui.notification.stackednotification.StackedNotificationEx
    public boolean markAnimateWhenNotificationRemoved(ExpandableView expandableView) {
        return (expandableView == null || expandableView.getVisibility() == 8 || this.statusBarStateController.getCurrentOrUpcomingState() != 1) ? false : true;
    }

    @Override // com.android.systemui.notification.stackednotification.StackedNotificationEx
    public void prepareAddOrRemoveAnimationForOverlay(View view, View view2, boolean z) {
        getCurrentStackRuler().prepareAddOrRemoveAnimationForOverlay(view, view2, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018a  */
    @Override // com.android.systemui.notification.stackednotification.StackedNotificationEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateAppearanceForStackedNotification(kotlin.sequences.Sequence r21, kotlin.sequences.Sequence r22, com.android.systemui.statusbar.NotificationShelf r23) {
        /*
            Method dump skipped, instructions count: 746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.stackednotification.OplusStackedNotificationExImpl.updateAppearanceForStackedNotification(kotlin.sequences.Sequence, kotlin.sequences.Sequence, com.android.systemui.statusbar.NotificationShelf):void");
    }

    @Override // com.android.systemui.notification.stackednotification.StackedNotificationEx
    public void updateShelfStateForStackedNotification(NotificationShelf notificationShelf, AmbientState ambientState, List<? extends ExpandableView> list) {
        if (!isStackedNotification$1()) {
            Context context = this.context;
            if (!DeviceStateUtils.isLandInSmallScreen(context, DeviceUtil.isLandscape(context))) {
                return;
            }
        }
        notificationShelf.getViewState().setYTranslation(getCurrentStackRuler().shelfPosition(ambientState), "OplusStackedNotificationExImpl.updateShelfStateForStackedNotification");
        if (isStackedNotification$1()) {
            return;
        }
        for (ExpandableView expandableView : list) {
            if (!(expandableView instanceof FooterView) && !(expandableView instanceof EmptyShadeView) && !Intrinsics.areEqual(expandableView, ambientState.getTrackedHeadsUpRow()) && ambientState.mExpansionChanging && notificationShelf.getViewState().getYTranslation() <= expandableView.getViewState().getYTranslation()) {
                expandableView.getViewState().hidden = (expandableView.isExpandAnimationRunning() || expandableView.hasExpandingChild()) ? false : true;
            }
        }
    }

    @Override // com.android.systemui.notification.stackednotification.StackedNotificationEx
    public void updateStackedNotification(List<? extends ExpandableView> list, AmbientState ambientState, float f) {
        this.cacheIsStackedNotification = Boolean.valueOf(getCurrentStackRuler().getCurrentIsStackedNotification());
        KeyguardNotificationUploadUtil companion = KeyguardNotificationUploadUtil.Companion.getInstance();
        list.size();
        companion.getClass();
        List<? extends ExpandableView> list2 = list;
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            clearNotificationStackedState((ExpandableView) it.next());
        }
        this.overlayInteractor.setOverlayInfo(null, null);
        getCurrentStackRuler().updateStackedState(list, ambientState, f);
        MutableStateFlow mutableStateFlow = this._isAnyNotificationVisible;
        boolean z = false;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                ExpandableView expandableView = (ExpandableView) it2.next();
                if (!expandableView.getViewState().hidden && !(expandableView instanceof EmptyShadeView) && !(expandableView instanceof NotificationShelf)) {
                    z = true;
                    break;
                }
            }
        }
        mutableStateFlow.setValue(Boolean.valueOf(z));
        this.cacheIsStackedNotification = null;
    }

    @Override // com.android.systemui.notification.stackednotification.StackedNotificationEx
    public void updateStackedStateForChildren(ExpandableNotificationRow expandableNotificationRow, ExpandableViewState expandableViewState, ExpandableViewState expandableViewState2, int i) {
        OplusExpandableViewStateEx oplusExpandableViewStateEx;
        OplusExpandableViewStateEx oplusExpandableViewStateEx2;
        if (expandableViewState2 == null || (oplusExpandableViewStateEx = expandableViewState2.mExpandableViewStateEx) == null) {
            return;
        }
        float notificationStackedProgress = oplusExpandableViewStateEx.getNotificationStackedProgress();
        if (expandableViewState == null || (oplusExpandableViewStateEx2 = expandableViewState.mExpandableViewStateEx) == null) {
            return;
        }
        oplusExpandableViewStateEx2.setNotificationStackedProgress(notificationStackedProgress);
    }
}
