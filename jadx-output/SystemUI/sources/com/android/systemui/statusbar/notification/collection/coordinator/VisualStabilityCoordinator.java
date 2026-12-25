package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.notification.VisibilityLocationProvider;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.VisualStabilityCoordinatorEx;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager;
import com.android.systemui.statusbar.notification.collection.provider.VisualStabilityProvider;
import com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository;
import com.android.systemui.statusbar.notification.domain.interactor.SeenNotificationsInteractor;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.oplus.systemui.notification.mcs.OplusNotificationCommercializeControl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class VisualStabilityCoordinator implements Coordinator, Dumpable {
    protected static final long ALLOW_SECTION_CHANGE_TIMEOUT = 500;
    public final VisualStabilityCoordinator$$ExternalSyntheticLambda1 capsuleAnimatingStateListener;
    public final CommunalSceneInteractor mCommunalSceneInteractor;
    public final DelayableExecutor mDelayableExecutor;
    public boolean mFullyDozed;
    public final HeadsUpRepository mHeadsUpRepository;
    public final JavaAdapter mJavaAdapter;
    public final AnonymousClass1 mKeyguardFadeAwayAnimationCallback;
    public final KeyguardStateController mKeyguardStateController;
    public final VisualStabilityCoordinatorLogger mLogger;
    public final DelayableExecutor mMainExecutor;
    public boolean mNotifPanelCollapsing;
    public boolean mNotifPanelLaunchingActivity;
    public final AnonymousClass2 mNotifStabilityManager;
    public final AnonymousClass3 mOnBeforeRenderListListener;
    public boolean mPanelExpanded;
    public boolean mPipelineRunAllowed;
    public boolean mPulsing;
    public boolean mReorderingAllowed;
    public final SeenNotificationsInteractor mSeenNotificationsInteractor;
    public final ShadeAnimationInteractor mShadeAnimationInteractor;
    public final ShadeInteractor mShadeInteractor;
    public final StatusBarStateController mStatusBarStateController;
    public final AnonymousClass4 mStatusBarStateControllerListener;
    public final VisibilityLocationProvider mVisibilityLocationProvider;
    public final VisualStabilityCoordinatorEx mVisualStabilityCoordinatorEx;
    public final VisualStabilityProvider mVisualStabilityProvider;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final AnonymousClass5 mWakefulnessObserver;
    public boolean mSleepy = true;
    public boolean mCommunalShowing = false;
    public boolean mLockscreenShowing = false;
    public String mLockscreenShowingReason = "unset";
    public final boolean mTrackingHeadsUp = false;
    public boolean mLockscreenInGoneTransition = false;
    public Set mHeadsUpGroupKeys = new HashSet();
    public boolean mIsSuppressingPipelineRun = false;
    public boolean mIsSuppressingParentChange = false;
    public final Set mEntriesWithSuppressedSectionChange = new HashSet();
    public boolean mIsSuppressingEntryReorder = false;
    public final Map mEntriesThatCanChangeSection = new HashMap();
    public final Map mEntriesThatCanMoveFreely = new HashMap();
    public boolean mGroupNeedsPrune = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ VisualStabilityCoordinator this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardFadingAwayChanged() {
            VisualStabilityCoordinator visualStabilityCoordinator = this.this$0;
            boolean z = ((KeyguardStateControllerImpl) visualStabilityCoordinator.mKeyguardStateController).mKeyguardFadingAway;
            if (z == visualStabilityCoordinator.mLockscreenInGoneTransition) {
                return;
            }
            visualStabilityCoordinator.mLockscreenInGoneTransition = z;
            visualStabilityCoordinator.updateAllowedStates("lockscreenInGoneTransition", z, false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 implements OnBeforeRenderListListener {
        public /* synthetic */ VisualStabilityCoordinator this$0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
        public final void onBeforeRenderList(List list) {
            NotificationEntry summary;
            VisualStabilityCoordinator visualStabilityCoordinator = this.this$0;
            HashSet hashSet = new HashSet();
            for (int i = 0; i < list.size(); i++) {
                Object obj = list.get(i);
                if ((obj instanceof GroupEntry) && (summary = ((GroupEntry) obj).getSummary()) != null) {
                    String key = summary.getKey();
                    if (visualStabilityCoordinator.mHeadsUpRepository.isHeadsUpEntry(key)) {
                        hashSet.add(key);
                    }
                }
            }
            visualStabilityCoordinator.setHeadsUpGroupKeys(hashSet);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator$4, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass4 implements StatusBarStateController.StateListener {
        public /* synthetic */ VisualStabilityCoordinator this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozeAmountChanged(float f, float f2) {
            boolean z = f == 1.0f;
            VisualStabilityCoordinator visualStabilityCoordinator = this.this$0;
            visualStabilityCoordinator.mFullyDozed = z;
            visualStabilityCoordinator.updateAllowedStates("fullyDozed", z, false);
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onExpandedChanged(boolean z) {
            VisualStabilityCoordinator visualStabilityCoordinator = this.this$0;
            visualStabilityCoordinator.mPanelExpanded = z;
            visualStabilityCoordinator.updateAllowedStates(OplusNotificationCommercializeControl.KEY_PANEL_EXPANDED, z, false);
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onPulsingChanged(boolean z) {
            VisualStabilityCoordinator visualStabilityCoordinator = this.this$0;
            visualStabilityCoordinator.mPulsing = z;
            visualStabilityCoordinator.updateAllowedStates("pulsing", z, false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator$5, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass5 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ VisualStabilityCoordinator this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            VisualStabilityCoordinator visualStabilityCoordinator = this.this$0;
            visualStabilityCoordinator.mSleepy = true;
            visualStabilityCoordinator.updateAllowedStates("sleepy", true, false);
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            VisualStabilityCoordinator visualStabilityCoordinator = this.this$0;
            visualStabilityCoordinator.mSleepy = false;
            visualStabilityCoordinator.updateAllowedStates("sleepy", false, false);
        }
    }

    public VisualStabilityCoordinator(DelayableExecutor delayableExecutor, DelayableExecutor delayableExecutor2, DumpManager dumpManager, HeadsUpRepository headsUpRepository, ShadeAnimationInteractor shadeAnimationInteractor, JavaAdapter javaAdapter, SeenNotificationsInteractor seenNotificationsInteractor, StatusBarStateController statusBarStateController, VisibilityLocationProvider visibilityLocationProvider, VisualStabilityProvider visualStabilityProvider, WakefulnessLifecycle wakefulnessLifecycle, CommunalSceneInteractor communalSceneInteractor, ShadeInteractor shadeInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardStateController keyguardStateController, VisualStabilityCoordinatorLogger visualStabilityCoordinatorLogger) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardFadeAwayAnimationCallback = anonymousClass1;
        this.mNotifStabilityManager = new AnonymousClass2();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnBeforeRenderListListener = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarStateControllerListener = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = anonymousClass5;
        VisualStabilityCoordinator$$ExternalSyntheticLambda1 visualStabilityCoordinator$$ExternalSyntheticLambda1 = new VisualStabilityCoordinator$$ExternalSyntheticLambda1();
        visualStabilityCoordinator$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.capsuleAnimatingStateListener = visualStabilityCoordinator$$ExternalSyntheticLambda1;
        this.mHeadsUpRepository = headsUpRepository;
        this.mShadeAnimationInteractor = shadeAnimationInteractor;
        this.mJavaAdapter = javaAdapter;
        this.mSeenNotificationsInteractor = seenNotificationsInteractor;
        this.mVisibilityLocationProvider = visibilityLocationProvider;
        this.mVisualStabilityProvider = visualStabilityProvider;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mStatusBarStateController = statusBarStateController;
        this.mDelayableExecutor = delayableExecutor;
        this.mMainExecutor = delayableExecutor2;
        this.mCommunalSceneInteractor = communalSceneInteractor;
        this.mShadeInteractor = shadeInteractor;
        this.mKeyguardStateController = keyguardStateController;
        this.mLogger = visualStabilityCoordinatorLogger;
        this.mVisualStabilityCoordinatorEx = (VisualStabilityCoordinatorEx) DependencyEx.sDependency.getDependency(VisualStabilityCoordinatorEx.class);
        dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        AnonymousClass5 anonymousClass5 = this.mWakefulnessObserver;
        WakefulnessLifecycle wakefulnessLifecycle = this.mWakefulnessLifecycle;
        wakefulnessLifecycle.addObserver(anonymousClass5);
        this.mSleepy = wakefulnessLifecycle.getWakefulness() == 0;
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        this.mFullyDozed = statusBarStateController.getDozeAmount() == 1.0f;
        this.mPanelExpanded = statusBarStateController.isExpanded();
        statusBarStateController.addCallback(this.mStatusBarStateControllerListener);
        this.mPulsing = statusBarStateController.isPulsing();
        ShadeAnimationInteractor shadeAnimationInteractor = this.mShadeAnimationInteractor;
        StateFlow stateFlowIsAnyCloseAnimationRunning = shadeAnimationInteractor.isAnyCloseAnimationRunning();
        VisualStabilityCoordinator$$ExternalSyntheticLambda3 visualStabilityCoordinator$$ExternalSyntheticLambda3 = new VisualStabilityCoordinator$$ExternalSyntheticLambda3(0);
        visualStabilityCoordinator$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapter javaAdapter = this.mJavaAdapter;
        javaAdapter.alwaysCollectFlow(stateFlowIsAnyCloseAnimationRunning, visualStabilityCoordinator$$ExternalSyntheticLambda3);
        StateFlow stateFlowIsLaunchingActivity = shadeAnimationInteractor.isLaunchingActivity();
        VisualStabilityCoordinator$$ExternalSyntheticLambda3 visualStabilityCoordinator$$ExternalSyntheticLambda32 = new VisualStabilityCoordinator$$ExternalSyntheticLambda3(1);
        visualStabilityCoordinator$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(stateFlowIsLaunchingActivity, visualStabilityCoordinator$$ExternalSyntheticLambda32);
        Flow flowAllOf = BooleanFlowOperators.allOf(this.mCommunalSceneInteractor.isIdleOnCommunal(), BooleanFlowOperators.not(this.mShadeInteractor.isAnyFullyExpanded()));
        VisualStabilityCoordinator$$ExternalSyntheticLambda3 visualStabilityCoordinator$$ExternalSyntheticLambda33 = new VisualStabilityCoordinator$$ExternalSyntheticLambda3(2);
        visualStabilityCoordinator$$ExternalSyntheticLambda33.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(flowAllOf, visualStabilityCoordinator$$ExternalSyntheticLambda33);
        notifPipeline.addOnBeforeRenderListListener(this.mOnBeforeRenderListListener);
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        this.mLockscreenShowing = keyguardStateControllerImpl.mShowing;
        this.mLockscreenShowingReason = "attach with flexi off";
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) this.mKeyguardFadeAwayAnimationCallback);
        this.mVisualStabilityCoordinatorEx.setCapsuleAnimatingStateListener(this.capsuleAnimatingStateListener);
        notifPipeline.setVisualStabilityManager(this.mNotifStabilityManager);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("pipelineRunAllowed: "), this.mPipelineRunAllowed, printWriter, "  notifPanelCollapsing: "), this.mNotifPanelCollapsing, printWriter, "  launchingNotifActivity: "), this.mNotifPanelLaunchingActivity, printWriter, "  lockscreenInGoneTransition: "), this.mLockscreenInGoneTransition, printWriter, "reorderingAllowed: "), this.mReorderingAllowed, printWriter, "  sleepy: "), this.mSleepy, printWriter, "  fullyDozed: "), this.mFullyDozed, printWriter, "  panelExpanded: "), this.mPanelExpanded, printWriter, "  lockscreenShowing: "), this.mLockscreenShowing, printWriter);
        printWriter.println("  lockscreenShowingReason: ".concat(this.mLockscreenShowingReason));
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  trackingHeadsUp: "), this.mTrackingHeadsUp, printWriter, "  pulsing: "), this.mPulsing, printWriter, "  communalShowing: "), this.mCommunalShowing, printWriter, "isSuppressingPipelineRun: "), this.mIsSuppressingPipelineRun, printWriter, "isSuppressingGroupChange: "), this.mIsSuppressingParentChange, printWriter, "isSuppressingEntryReorder: "), this.mIsSuppressingEntryReorder, printWriter, "headsUpGroupKeys: ");
        sbM.append(this.mHeadsUpGroupKeys.size());
        printWriter.println(sbM.toString());
        printWriter.println("entriesWithSuppressedSectionChange: " + ((HashSet) this.mEntriesWithSuppressedSectionChange).size());
        Iterator it = ((HashSet) this.mEntriesWithSuppressedSectionChange).iterator();
        while (it.hasNext()) {
            ActionReceiver$$ExternalSyntheticOutline1.m("  ", (String) it.next(), printWriter);
        }
        printWriter.println("entriesThatCanChangeSection: " + this.mEntriesThatCanChangeSection.size());
        Iterator it2 = this.mEntriesThatCanChangeSection.keySet().iterator();
        while (it2.hasNext()) {
            ActionReceiver$$ExternalSyntheticOutline1.m("  ", (String) it2.next(), printWriter);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isReorderingAllowed() {
        /*
            r6 = this;
            boolean r0 = r6.mFullyDozed
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lc
            boolean r0 = r6.mSleepy
            if (r0 == 0) goto Lc
            r0 = r2
            goto Ld
        Lc:
            r0 = r1
        Ld:
            boolean r3 = r6.mPanelExpanded
            com.android.systemui.statusbar.notification.collection.VisualStabilityCoordinatorEx r4 = r6.mVisualStabilityCoordinatorEx
            r4.getClass()
            boolean r5 = r4 instanceof com.oplus.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinatorExImpl
            if (r5 == 0) goto L37
            boolean r0 = r6.mSleepy
            if (r0 == 0) goto L22
            boolean r0 = r4.getStopUpdateUiWhenSleep()
            if (r0 != 0) goto L32
        L22:
            boolean r0 = r6.mPanelExpanded
            com.android.systemui.statusbar.policy.KeyguardStateController r3 = r6.mKeyguardStateController
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r3 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r3
            boolean r3 = r3.mShowing
            com.android.systemui.shade.domain.interactor.ShadeInteractor r5 = r6.mShadeInteractor
            boolean r0 = r4.isPanelExpanded(r5, r0, r3)
            if (r0 != 0) goto L44
        L32:
            boolean r6 = r6.mPulsing
            if (r6 != 0) goto L44
            goto L43
        L37:
            if (r0 != 0) goto L3f
            if (r3 == 0) goto L3f
            boolean r0 = r6.mCommunalShowing
            if (r0 == 0) goto L44
        L3f:
            boolean r6 = r6.mPulsing
            if (r6 != 0) goto L44
        L43:
            return r2
        L44:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator.isReorderingAllowed():boolean");
    }

    public final void maybeInvalidateList() {
        boolean z = this.mPipelineRunAllowed;
        AnonymousClass2 anonymousClass2 = this.mNotifStabilityManager;
        if (z && this.mIsSuppressingPipelineRun) {
            anonymousClass2.invalidateList("pipeline run suppression ended");
            return;
        }
        if (this.mReorderingAllowed) {
            if (this.mIsSuppressingParentChange || !this.mEntriesWithSuppressedSectionChange.isEmpty() || this.mIsSuppressingEntryReorder) {
                StringBuilder sb = new StringBuilder("reorder suppression ended for group=");
                sb.append(this.mIsSuppressingParentChange);
                sb.append(" section=");
                sb.append(!this.mEntriesWithSuppressedSectionChange.isEmpty());
                sb.append(" sort=");
                sb.append(this.mIsSuppressingEntryReorder);
                anonymousClass2.invalidateList(sb.toString());
            }
        }
    }

    public void setGroupNeedsPrune(boolean z) {
        this.mGroupNeedsPrune = z;
    }

    public void setHeadsUpGroupKeys(Set<String> set) {
        boolean z;
        if (set == null) {
            set = new HashSet<>();
        }
        Iterator it = this.mHeadsUpGroupKeys.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (!set.contains((String) it.next())) {
                z = true;
                break;
            }
        }
        this.mHeadsUpGroupKeys = set;
        if (z) {
            updateAllowedStates("headsUpGroupEntryChange", set.isEmpty(), true);
        }
    }

    public final void temporarilyAllowFreeMovement(NotificationEntry notificationEntry, long j) {
        String key = notificationEntry.getKey();
        Runnable runnable = (Runnable) this.mEntriesThatCanMoveFreely.get(key);
        boolean z = runnable != null;
        if (z) {
            runnable.run();
        }
        Map map = this.mEntriesThatCanMoveFreely;
        VisualStabilityCoordinator$$ExternalSyntheticLambda2 visualStabilityCoordinator$$ExternalSyntheticLambda2 = new VisualStabilityCoordinator$$ExternalSyntheticLambda2(0);
        visualStabilityCoordinator$$ExternalSyntheticLambda2.f$0 = this;
        visualStabilityCoordinator$$ExternalSyntheticLambda2.f$1 = key;
        VarHandle.storeStoreFence();
        map.put(key, this.mDelayableExecutor.executeAtTime(visualStabilityCoordinator$$ExternalSyntheticLambda2, j + 500));
        if (z) {
            return;
        }
        this.mNotifStabilityManager.invalidateList("temporarilyAllowFreeMovement");
    }

    public final void temporarilyAllowSectionChanges(NotificationEntry notificationEntry, long j) {
        String key = notificationEntry.getKey();
        AnonymousClass2 anonymousClass2 = this.mNotifStabilityManager;
        boolean zIsSectionChangeAllowed = anonymousClass2.isSectionChangeAllowed(notificationEntry);
        if (this.mEntriesThatCanChangeSection.containsKey(key)) {
            ((Runnable) this.mEntriesThatCanChangeSection.get(key)).run();
        }
        Map map = this.mEntriesThatCanChangeSection;
        VisualStabilityCoordinator$$ExternalSyntheticLambda2 visualStabilityCoordinator$$ExternalSyntheticLambda2 = new VisualStabilityCoordinator$$ExternalSyntheticLambda2(1);
        visualStabilityCoordinator$$ExternalSyntheticLambda2.f$0 = this;
        visualStabilityCoordinator$$ExternalSyntheticLambda2.f$1 = key;
        VarHandle.storeStoreFence();
        map.put(key, this.mDelayableExecutor.executeAtTime(visualStabilityCoordinator$$ExternalSyntheticLambda2, j + 500));
        if (zIsSectionChangeAllowed) {
            return;
        }
        anonymousClass2.invalidateList("temporarilyAllowSectionChanges");
    }

    public final void updateAllowedStates(String str, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = this.mPipelineRunAllowed;
        boolean z5 = this.mReorderingAllowed;
        this.mPipelineRunAllowed = (this.mNotifPanelCollapsing || this.mNotifPanelLaunchingActivity || this.mLockscreenInGoneTransition || this.mVisualStabilityCoordinatorEx.isCapsuleDisallowUpdate(this.mPanelExpanded)) ? false : true;
        boolean zIsReorderingAllowed = isReorderingAllowed();
        this.mReorderingAllowed = zIsReorderingAllowed;
        boolean z6 = this.mPipelineRunAllowed;
        if (z4 == z6 && z5 == zIsReorderingAllowed) {
            z3 = z2;
        } else {
            z3 = z2;
            this.mLogger.logAllowancesChanged(z4, z6, z5, zIsReorderingAllowed, str, z, z3);
        }
        if (z3) {
            VisualStabilityCoordinator$$ExternalSyntheticLambda0 visualStabilityCoordinator$$ExternalSyntheticLambda0 = new VisualStabilityCoordinator$$ExternalSyntheticLambda0();
            visualStabilityCoordinator$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) this.mMainExecutor).execute(visualStabilityCoordinator$$ExternalSyntheticLambda0);
        } else {
            maybeInvalidateList();
        }
        this.mVisualStabilityProvider.setReorderingAllowed(this.mReorderingAllowed);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator$2, reason: invalid class name */
    public final class AnonymousClass2 extends NotifStabilityManager {
        public AnonymousClass2() {
            super("VisualStabilityCoordinator");
        }

        public final boolean canMoveForHeadsUp(NotificationEntry notificationEntry) {
            VisualStabilityCoordinator visualStabilityCoordinator = VisualStabilityCoordinator.this;
            SeenNotificationsInteractor seenNotificationsInteractor = visualStabilityCoordinator.mSeenNotificationsInteractor;
            if (notificationEntry == null) {
                return false;
            }
            if (seenNotificationsInteractor.isTopUnseenNotification(notificationEntry) || seenNotificationsInteractor.isTopOngoingNotification(notificationEntry) || visualStabilityCoordinator.mHeadsUpRepository.isHeadsUpEntry(notificationEntry.getKey())) {
                return !visualStabilityCoordinator.mVisibilityLocationProvider.isInVisibleLocation(notificationEntry);
            }
            return false;
        }

        public final boolean canReorderNotificationEntry(NotificationEntry notificationEntry) {
            NotificationEntry summary;
            if (notificationEntry != null) {
                VisualStabilityCoordinator visualStabilityCoordinator = VisualStabilityCoordinator.this;
                if (visualStabilityCoordinator.mReorderingAllowed) {
                    PipelineEntry parent = notificationEntry.getParent();
                    if (!((parent == null || !(parent instanceof GroupEntry) || (summary = ((GroupEntry) parent).getSummary()) == null) ? false : visualStabilityCoordinator.mHeadsUpRepository.isHeadsUpEntry(summary.getKey()))) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        public final boolean isEntryReorderingAllowed(PipelineEntry pipelineEntry) {
            ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
            NotificationEntry representativeEntry = listEntryAsListEntry == null ? null : listEntryAsListEntry.getRepresentativeEntry();
            if (isEveryChangeAllowed() || canReorderNotificationEntry(representativeEntry) || canMoveForHeadsUp(representativeEntry)) {
                return true;
            }
            return representativeEntry != null && VisualStabilityCoordinator.this.mEntriesThatCanMoveFreely.containsKey(representativeEntry.getKey());
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        public final boolean isEveryChangeAllowed() {
            VisualStabilityCoordinator visualStabilityCoordinator = VisualStabilityCoordinator.this;
            return visualStabilityCoordinator.mReorderingAllowed && visualStabilityCoordinator.mHeadsUpGroupKeys.isEmpty();
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean isGroupPruneAllowed(com.android.systemui.statusbar.notification.collection.GroupEntry r3) {
            /*
                r2 = this;
                boolean r0 = r2.isEveryChangeAllowed()
                com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator r2 = com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator.this
                if (r0 != 0) goto L28
                r0 = 0
                if (r3 == 0) goto L24
                boolean r1 = r2.mReorderingAllowed
                if (r1 == 0) goto L24
                com.android.systemui.statusbar.notification.collection.NotificationEntry r3 = r3.getSummary()
                if (r3 != 0) goto L17
                r3 = r0
                goto L21
            L17:
                com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository r1 = r2.mHeadsUpRepository
                java.lang.String r3 = r3.getKey()
                boolean r3 = r1.isHeadsUpEntry(r3)
            L21:
                if (r3 != 0) goto L24
                goto L28
            L24:
                boolean r3 = r2.mGroupNeedsPrune
                if (r3 == 0) goto L29
            L28:
                r0 = 1
            L29:
                boolean r3 = r2.mIsSuppressingParentChange
                r1 = r0 ^ 1
                r3 = r3 | r1
                r2.mIsSuppressingParentChange = r3
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator.AnonymousClass2.isGroupPruneAllowed(com.android.systemui.statusbar.notification.collection.GroupEntry):boolean");
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        public final boolean isParentChangeAllowed(NotificationEntry notificationEntry) {
            VisualStabilityCoordinator visualStabilityCoordinator = VisualStabilityCoordinator.this;
            VisualStabilityCoordinatorEx visualStabilityCoordinatorEx = visualStabilityCoordinator.mVisualStabilityCoordinatorEx;
            boolean z = ((visualStabilityCoordinator.mReorderingAllowed || visualStabilityCoordinatorEx.isPanoramicAodShowAllDay()) && visualStabilityCoordinator.mHeadsUpGroupKeys.isEmpty()) || canReorderNotificationEntry(notificationEntry) || canMoveForHeadsUp(notificationEntry) || visualStabilityCoordinator.mEntriesThatCanMoveFreely.containsKey(notificationEntry.getKey());
            boolean z2 = visualStabilityCoordinatorEx.isOplusViewGroupChangeAllow(z, notificationEntry, this) ? z : false;
            visualStabilityCoordinator.mIsSuppressingParentChange |= !z2;
            return z2;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        public final boolean isPipelineRunAllowed() {
            VisualStabilityCoordinator visualStabilityCoordinator = VisualStabilityCoordinator.this;
            boolean z = visualStabilityCoordinator.mIsSuppressingPipelineRun;
            boolean z2 = visualStabilityCoordinator.mPipelineRunAllowed;
            visualStabilityCoordinator.mIsSuppressingPipelineRun = z | (!z2);
            return z2;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        public final boolean isSectionChangeAllowed(NotificationEntry notificationEntry) {
            boolean zIsEveryChangeAllowed = isEveryChangeAllowed();
            VisualStabilityCoordinator visualStabilityCoordinator = VisualStabilityCoordinator.this;
            boolean z = zIsEveryChangeAllowed || canReorderNotificationEntry(notificationEntry) || canMoveForHeadsUp(notificationEntry) || visualStabilityCoordinator.mVisualStabilityCoordinatorEx.isEntrySectionReorderAllowed(notificationEntry) || visualStabilityCoordinator.mEntriesThatCanChangeSection.containsKey(notificationEntry.getKey()) || visualStabilityCoordinator.mEntriesThatCanMoveFreely.containsKey(notificationEntry.getKey());
            if (!z) {
                visualStabilityCoordinator.mEntriesWithSuppressedSectionChange.add(notificationEntry.getKey());
            }
            return z;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        public final void onBeginRun$1() {
            VisualStabilityCoordinator visualStabilityCoordinator = VisualStabilityCoordinator.this;
            visualStabilityCoordinator.mIsSuppressingPipelineRun = false;
            visualStabilityCoordinator.mIsSuppressingParentChange = false;
            visualStabilityCoordinator.mEntriesWithSuppressedSectionChange.clear();
            visualStabilityCoordinator.mIsSuppressingEntryReorder = false;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        public final void onEntryReorderSuppressed() {
            VisualStabilityCoordinator.this.mIsSuppressingEntryReorder = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean isParentChangeAllowed(com.android.systemui.statusbar.notification.collection.GroupEntry r3) {
            /*
                r2 = this;
                boolean r0 = r2.isEveryChangeAllowed()
                com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator r2 = com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator.this
                if (r0 != 0) goto L1d
                com.android.systemui.statusbar.notification.collection.NotificationEntry r3 = r3.getRepresentativeEntry()
                r0 = 0
                if (r3 != 0) goto L11
                r3 = r0
                goto L1b
            L11:
                java.util.Map r1 = r2.mEntriesThatCanMoveFreely
                java.lang.String r3 = r3.getKey()
                boolean r3 = r1.containsKey(r3)
            L1b:
                if (r3 == 0) goto L1e
            L1d:
                r0 = 1
            L1e:
                boolean r3 = r2.mIsSuppressingParentChange
                r1 = r0 ^ 1
                r3 = r3 | r1
                r2.mIsSuppressingParentChange = r3
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator.AnonymousClass2.isParentChangeAllowed(com.android.systemui.statusbar.notification.collection.GroupEntry):boolean");
        }
    }
}
