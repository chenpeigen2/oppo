package com.oplus.systemui.notification.lockscreen.statemanager;

import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.NotificationsQSContainerController;
import com.android.systemui.shade.NotificationsQuickSettingsContainer;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.JankUtils;
import com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.LockScreenExpandOriginController;
import com.oplus.systemui.notification.lockscreen.base.OplusCapsuleLog;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleCardControl;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerControllerImpl;
import com.oplus.systemui.notification.lockscreen.capsule.modle.datahandler.CapsuleDataChangeInterceptor;
import com.oplus.systemui.notification.lockscreen.immersive.ImmersiveCardControl;
import com.oplus.systemui.notification.lockscreen.seedling.SeedlingViewModel;
import com.oplus.systemui.notification.lockscreen.stack.StackCardControl;
import com.oplus.systemui.notification.lockscreen.stack.algorithm.StackAlgorithmManager;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplus.systemui.statusbar.notification.helper.NotificationKeyguardHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockScreenNotificationExtStateManager implements ILockScreenExtStateController {
    public static final Companion Companion = new Companion();
    private static final Map<Integer, Integer> STATE_MAPPING = MapsKt__MapsKt.mapOf(TuplesKt.to(0, 1), TuplesKt.to(3, 1), TuplesKt.to(1, 2), TuplesKt.to(2, 7));
    private static final String TAG = "LockScreenExtStateController";
    private final MutableStateFlow _extStateEvent;
    private final Lazy capsuleCardControl;
    private final Lazy capsuleContainerController;
    private final OplusCapsuleLog eventLog;
    private final StateFlow extStateEvent;
    private String focusCardKey;
    private final Lazy immersiveCardControl;
    public boolean isKeyguardState;
    private final LockScreenNotificationExtStateManager$keyguardCallback$1 keyguardCallback;
    private final Lazy keyguardStateController;
    private final Lazy keyguardUnlockAnimationController;
    private final Lazy keyguardUpdateMonitor;
    public int lastExtState;
    public long lastImmersiveSwitchTime;
    public boolean lastKeyguardOccluded;
    public int lastLockScreenNotificationStyle = -1;
    private final Lazy lockScreenSeedingInteractor;
    private final kotlin.Lazy notificationDisplayRectCallbackWrapper$delegate;
    private final Lazy notificationKeyguardHelper;
    private final Lazy notificationsQSContainerController;
    private final Lazy nsslController;
    private Function1 onExtStateChanged;
    private final Lazy oplusImmersiveController;
    private final Lazy oplusLockscreenShadeTransitionController;
    private final Lazy oplusPanoramicAodRepository;
    private final Lazy seedlingViewModel;
    private final Lazy stackAlgorithmManager;
    private final Lazy stackCardControl;
    private final SysuiStatusBarStateController statusBarStateController;
    private final WakefulnessLifecycle wakefulnessLifecycle;
    private final WakefulnessLifecycle.Observer wakefulnessObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager$gotoKeyguardState$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ Runnable $onFinish;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ LockScreenNotificationExtStateManager this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    Runnable runnable = this.$onFinish;
                    if (runnable != null) {
                        runnable.run();
                    }
                    NotificationsQSContainerController notificationsQSContainerController = (NotificationsQSContainerController) this.this$0.notificationsQSContainerController.get();
                    ((NotificationsQuickSettingsContainer) notificationsQSContainerController.mView).setNotificationsMarginBottom(notificationsQSContainerController.calculateBottomSpacing().notificationsMargin);
                    break;
                default:
                    NotificationsQSContainerController notificationsQSContainerController2 = (NotificationsQSContainerController) this.this$0.notificationsQSContainerController.get();
                    ((NotificationsQuickSettingsContainer) notificationsQSContainerController2.mView).setNotificationsMarginBottom(notificationsQSContainerController2.calculateBottomSpacing().notificationsMargin);
                    Runnable runnable2 = this.$onFinish;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager$init$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements StatusBarStateController.StateListener {
        public /* synthetic */ LockScreenNotificationExtStateManager this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager = this.this$0;
            if (i != 0 || ((KeyguardStateControllerImpl) ((KeyguardStateController) lockScreenNotificationExtStateManager.keyguardStateController.get())).mShowing) {
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "LockScreenExtStateController-->[onStateChanged]: handleExitKeyguard");
            }
            LockScreenNotificationExtStateManager.access$handleExitKeyguard(lockScreenNotificationExtStateManager);
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStatePreChange(int i, int i2) {
            super.onStatePreChange(i, i2);
            if (i == 1) {
                if (i2 == 0 || i2 == 2) {
                    ((NotificationCapsuleContainerControllerImpl) this.this$0.capsuleContainerController.get()).getView().unBindToStackView(null, TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "onStatePreChange:", LogUtil.SEPARATOR));
                }
            }
        }
    }

    public LockScreenNotificationExtStateManager(SysuiStatusBarStateController sysuiStatusBarStateController, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9, Lazy lazy10, Lazy lazy11, Lazy lazy12, WakefulnessLifecycle wakefulnessLifecycle, Lazy lazy13, OplusCapsuleLog oplusCapsuleLog, Lazy lazy14, Lazy lazy15, Lazy lazy16) {
        this.statusBarStateController = sysuiStatusBarStateController;
        this.nsslController = lazy;
        this.oplusLockscreenShadeTransitionController = lazy2;
        this.notificationKeyguardHelper = lazy3;
        this.stackCardControl = lazy4;
        this.immersiveCardControl = lazy5;
        this.capsuleCardControl = lazy6;
        this.lockScreenSeedingInteractor = lazy7;
        this.notificationsQSContainerController = lazy8;
        this.keyguardStateController = lazy9;
        this.oplusImmersiveController = lazy10;
        this.capsuleContainerController = lazy11;
        this.keyguardUpdateMonitor = lazy12;
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        this.seedlingViewModel = lazy13;
        this.eventLog = oplusCapsuleLog;
        this.stackAlgorithmManager = lazy14;
        this.oplusPanoramicAodRepository = lazy15;
        this.keyguardUnlockAnimationController = lazy16;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new ILockScreenExtStateController.ExtStateEvent(0, 0, -1, (Bundle) null, false, 56));
        this._extStateEvent = MutableStateFlow;
        this.extStateEvent = MutableStateFlow;
        LockScreenNotificationExtStateManager$$ExternalSyntheticLambda0 lockScreenNotificationExtStateManager$$ExternalSyntheticLambda0 = new LockScreenNotificationExtStateManager$$ExternalSyntheticLambda0(0);
        lockScreenNotificationExtStateManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.notificationDisplayRectCallbackWrapper$delegate = LazyKt__LazyJVMKt.lazy(lockScreenNotificationExtStateManager$$ExternalSyntheticLambda0);
        LockScreenNotificationExtStateManager$wakefulnessObserver$1 lockScreenNotificationExtStateManager$wakefulnessObserver$1 = new LockScreenNotificationExtStateManager$wakefulnessObserver$1();
        lockScreenNotificationExtStateManager$wakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakefulnessObserver = lockScreenNotificationExtStateManager$wakefulnessObserver$1;
        LockScreenNotificationExtStateManager$keyguardCallback$1 lockScreenNotificationExtStateManager$keyguardCallback$1 = new LockScreenNotificationExtStateManager$keyguardCallback$1();
        lockScreenNotificationExtStateManager$keyguardCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardCallback = lockScreenNotificationExtStateManager$keyguardCallback$1;
    }

    public static final void access$handleExitKeyguard(LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager) {
        if (lockScreenNotificationExtStateManager.isKeyguardState) {
            lockScreenNotificationExtStateManager.isKeyguardState = false;
            ((ImmersiveCardControl) lockScreenNotificationExtStateManager.immersiveCardControl.get()).onShadeState();
            ((NotificationCapsuleContainerControllerImpl) lockScreenNotificationExtStateManager.capsuleContainerController.get()).getClass();
            CapsuleDataChangeInterceptor.Companion.getClass();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                KeyguardService$$ExternalSyntheticOutline0.m(CapsuleDataChangeInterceptor.interceptorList.size(), "forceClearAllInterceptors: interceptorList.size=", "CapsuleDataChangeInterceptor-->", "SystemUi--Notification");
            }
            Iterator it = CollectionsKt___CollectionsKt.toList(CapsuleDataChangeInterceptor.interceptorList).iterator();
            while (it.hasNext()) {
                ((CapsuleDataChangeInterceptor) it.next()).unIntercept();
            }
            if (!((CapsuleCardControl) lockScreenNotificationExtStateManager.capsuleCardControl.get()).hasSeedingData()) {
                lockScreenNotificationExtStateManager.gotoDefaultState("handleExitKeyguard");
                lockScreenNotificationExtStateManager.lastLockScreenNotificationStyle = ((NotificationKeyguardHelper) lockScreenNotificationExtStateManager.notificationKeyguardHelper.get()).getLockScreenNotificationStyle();
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "LockScreenExtStateController-->[handleExitKeyguard]:SHADE, but has seeding data, return.");
            }
            if (lockScreenNotificationExtStateManager.isImmersiveState()) {
                FocusCard focusCard = ((ImmersiveCardControl) lockScreenNotificationExtStateManager.immersiveCardControl.get()).getFocusCard();
                lockScreenNotificationExtStateManager.focusCardKey = focusCard != null ? focusCard.getKey() : null;
                lockScreenNotificationExtStateManager.goToExtState(false, lockScreenNotificationExtStateManager.getLastExtState(), "stateChanged:SHADE:immersive:pause", 305, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getExtState() {
        return ((ILockScreenExtStateController.ExtStateEvent) getExtStateEvent().getValue()).getNewState();
    }

    private static /* synthetic */ void getExtState$annotations() {
    }

    public static /* synthetic */ void getLastExtState$annotations() {
    }

    @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
    public final boolean backToKgFirstWhenTouchOnKgNtfCenter() {
        NotificationStackScrollLayout view;
        NotificationStackScrollLayoutExt notificationStackScrollLayoutExt;
        return isLockScreenNtfCenterState() && (view = ((NotificationStackScrollLayoutController) this.nsslController.get()).getView()) != null && (notificationStackScrollLayoutExt = view.mExt) != null && notificationStackScrollLayoutExt.getScrollYWhenDown() == 0;
    }

    @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
    public boolean canAcceptImmersiveToImmersive(String str) {
        if (!isImmersiveState()) {
            return true;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.lastImmersiveSwitchTime;
        if (jUptimeMillis >= 100) {
            return true;
        }
        if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            return false;
        }
        Log.d("SystemUi--Notification", "LockScreenExtStateController-->".concat("canAcceptImmersiveToImmersive: rejected, too fast " + jUptimeMillis + "ms < 100ms, from=" + str));
        return false;
    }

    public final void collapseExpandedNotifications(String str) {
        for (ExpandableView expandableView : ((NotificationStackScrollLayoutController) this.nsslController.get()).getView().getVisibleChildren()) {
            ExpandableNotificationRow expandableNotificationRow = expandableView instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) expandableView : null;
            if (expandableNotificationRow != null) {
                boolean z = expandableNotificationRow.mIsSummaryWithChildren && expandableNotificationRow.isGroupExpanded();
                boolean z2 = !expandableNotificationRow.mIsSummaryWithChildren && expandableNotificationRow.mHasUserChangedExpansion && expandableNotificationRow.isExpanded(false);
                if (z || z2) {
                    LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "collapseExpandedNotifications for ".concat(str), null, 8);
                    expandableNotificationRow.setUserExpanded(false, expandableNotificationRow.mIsSummaryWithChildren);
                }
            }
        }
    }

    @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
    public ExpandableView findSeedingCurrentView(String str) {
        CustomRowEntry data;
        ILockScreenExtStateController.Companion companion = ILockScreenExtStateController.Companion;
        int extState = getExtState();
        companion.getClass();
        if (extState == 0 || extState == 3 || this.statusBarStateController.getState() == 0) {
            return ((StackCardControl) this.stackCardControl.get()).findSeedingView(str);
        }
        if (getExtState() == 2) {
            FocusCard focusCard = ((ImmersiveCardControl) this.immersiveCardControl.get()).getFocusCard();
            SeedlingFocusCard seedlingFocusCard = focusCard instanceof SeedlingFocusCard ? (SeedlingFocusCard) focusCard : null;
            if (Intrinsics.areEqual((seedlingFocusCard == null || (data = seedlingFocusCard.getData()) == null) ? null : data.getServiceId(), str)) {
                FocusCard focusCard2 = ((ImmersiveCardControl) this.immersiveCardControl.get()).getFocusCard();
                SeedlingFocusCard seedlingFocusCard2 = focusCard2 instanceof SeedlingFocusCard ? (SeedlingFocusCard) focusCard2 : null;
                if (seedlingFocusCard2 != null) {
                    return seedlingFocusCard2.getStackRow();
                }
                return null;
            }
        }
        return ((CapsuleCardControl) this.capsuleCardControl.get()).findSeedingView(str);
    }

    public final List getControl(int i) {
        Integer num = STATE_MAPPING.get(Integer.valueOf(i));
        if (num == null) {
            Path$$ExternalSyntheticBUOutline0.m("illegal state");
            return null;
        }
        int iIntValue = num.intValue();
        ArrayList arrayList = new ArrayList();
        Companion.getClass();
        if ((iIntValue & 4) != 0) {
            arrayList.add(this.immersiveCardControl.get());
        }
        if ((iIntValue & 2) != 0) {
            arrayList.add(this.capsuleCardControl.get());
        }
        if ((iIntValue & 1) != 0) {
            arrayList.add(this.stackCardControl.get());
        }
        return arrayList;
    }

    @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
    public int getDefaultExtState() {
        return ((NotificationKeyguardHelper) this.notificationKeyguardHelper.get()).getLockScreenNotificationStyle();
    }

    @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
    public StateFlow getExtStateEvent() {
        return this.extStateEvent;
    }

    @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
    public boolean getHasNotificationStacked() {
        return ((StackCardControl) this.stackCardControl.get()).getHasNotificationStacked();
    }

    @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
    public int getLastExtState() {
        return this.lastExtState;
    }

    public final NotificationDisplayRectCallbackWrapper getNotificationDisplayRectCallbackWrapper() {
        return (NotificationDisplayRectCallbackWrapper) this.notificationDisplayRectCallbackWrapper$delegate.getValue();
    }

    public final Function1 getOnExtStateChanged() {
        return this.onExtStateChanged;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d3  */
    @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void goToExtState(boolean r25, int r26, java.lang.String r27, int r28, android.os.Bundle r29) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager.goToExtState(boolean, int, java.lang.String, int, android.os.Bundle):void");
    }

    public final void gotoDefaultState(String str) {
        goToExtState(false, getDefaultExtState(), "gotoDefaultState-".concat(str), 304, null);
    }

    @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
    public void gotoKeyguardState(boolean z, String str, float f, Runnable runnable) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("[gotoKeyguardState]from:", str, "LockScreenExtStateController-->", "SystemUi--Notification");
        }
        JankUtils.callGcSupression(800);
        ((OplusLockscreenShadeTransitionControllerEx) this.oplusLockscreenShadeTransitionController.get()).gotoKeyguardState(z, str, f);
        OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionControllerEx = (OplusLockscreenShadeTransitionControllerEx) this.oplusLockscreenShadeTransitionController.get();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.$onFinish = runnable;
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        oplusLockscreenShadeTransitionControllerEx.executeRunnableAnimationFinish(anonymousClass2);
    }

    public final void init() {
        gotoDefaultState("init");
        KeyguardUnlockAnimationController keyguardUnlockAnimationController = (KeyguardUnlockAnimationController) this.keyguardUnlockAnimationController.get();
        LockScreenNotificationExtStateManager$listenUnlockAnimation$1 lockScreenNotificationExtStateManager$listenUnlockAnimation$1 = new LockScreenNotificationExtStateManager$listenUnlockAnimation$1();
        lockScreenNotificationExtStateManager$listenUnlockAnimation$1.this$0 = this;
        VarHandle.storeStoreFence();
        keyguardUnlockAnimationController.addKeyguardUnlockAnimationListener(lockScreenNotificationExtStateManager$listenUnlockAnimation$1);
        this.wakefulnessLifecycle.addObserver(this.wakefulnessObserver);
        KeyguardStateController keyguardStateController = (KeyguardStateController) this.keyguardStateController.get();
        LockScreenNotificationExtStateManager$keyguardCallback$1 lockScreenNotificationExtStateManager$keyguardCallback$1 = this.keyguardCallback;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) lockScreenNotificationExtStateManager$keyguardCallback$1);
        SysuiStatusBarStateController sysuiStatusBarStateController = this.statusBarStateController;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        sysuiStatusBarStateController.addCallback(anonymousClass1);
    }

    @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
    public final boolean isLockScreenNtfCenterState() {
        return this.statusBarStateController.getState() == 2;
    }

    public final void onEnterKeyguard() {
        LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager;
        if (this.lastLockScreenNotificationStyle != ((NotificationKeyguardHelper) this.notificationKeyguardHelper.get()).getLockScreenNotificationStyle()) {
            gotoDefaultState("setting change");
            this.lastLockScreenNotificationStyle = ((NotificationKeyguardHelper) this.notificationKeyguardHelper.get()).getLockScreenNotificationStyle();
        }
        this.isKeyguardState = true;
        OplusCustomRow oplusCustomRowFindStackView = ((SeedlingViewModel) this.seedlingViewModel.get()).findStackView(this.focusCardKey);
        if (oplusCustomRowFindStackView != null) {
            CustomRowEntry entry = oplusCustomRowFindStackView.getEntry();
            if ((entry != null ? entry.getImmersiveCardView() : null) == null) {
                this.focusCardKey = null;
                return;
            }
            if (oplusCustomRowFindStackView.getParent() == null) {
                KgdLogUtil.i(TAG, "[onEnterKeyguard]: exitImmersiveWallpaperIfNeed parent null");
                if (getExtState() != 2) {
                    OplusKgdImmersiveController.updateImmersiveLockScreenWallpaper$default((OplusKgdImmersiveController) this.oplusImmersiveController.get(), null, null, 4);
                    return;
                }
                return;
            }
            lockScreenNotificationExtStateManager = this;
            lockScreenNotificationExtStateManager.goToExtState(false, 2, "onEnterKeyguard:immersive:resume", 305, ILockScreenExtStateController.ExtStateEvent.Companion.withImmersiveKey(new Bundle(), this.focusCardKey));
            ((OplusKgdImmersiveController) lockScreenNotificationExtStateManager.oplusImmersiveController.get()).restoreImmersiveForKeyguardShow();
        } else {
            lockScreenNotificationExtStateManager = this;
            if (lockScreenNotificationExtStateManager.getExtState() == 2) {
                ((OplusKgdImmersiveController) lockScreenNotificationExtStateManager.oplusImmersiveController.get()).restoreImmersiveForKeyguardShow();
            } else {
                KgdLogUtil.i(TAG, "[onEnterKeyguard]: exitImmersiveWallpaperIfNeed focusCard null");
                if (lockScreenNotificationExtStateManager.getExtState() != 2) {
                    OplusKgdImmersiveController.updateImmersiveLockScreenWallpaper$default((OplusKgdImmersiveController) lockScreenNotificationExtStateManager.oplusImmersiveController.get(), null, null, 4);
                }
            }
        }
        lockScreenNotificationExtStateManager.focusCardKey = null;
    }

    public void setLastExtState(int i) {
        this.lastExtState = i;
    }

    public final void setOnExtStateChanged(Function1 function1) {
        this.onExtStateChanged = function1;
    }

    @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
    public void tryGotoShadeLockState(boolean z, String str, float f, Runnable runnable, ExpandableNotificationRow expandableNotificationRow) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("[gotoShadeLockState] from:", str, "LockScreenExtStateController-->", "SystemUi--Notification");
        }
        int i = 1;
        if (expandableNotificationRow == null || !((StackAlgorithmManager) this.stackAlgorithmManager.get()).canStayInPlaceOnExpand(expandableNotificationRow) || !"onExpandClicked".equals(str)) {
            JankUtils.callGcSupression(800);
            ((OplusLockscreenShadeTransitionControllerEx) this.oplusLockscreenShadeTransitionController.get()).gotoShadeLockState(z, str, f);
            ((OplusLockscreenShadeTransitionControllerEx) this.oplusLockscreenShadeTransitionController.get()).clearConflictAnimationRunnable();
            OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionControllerEx = (OplusLockscreenShadeTransitionControllerEx) this.oplusLockscreenShadeTransitionController.get();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
            anonymousClass2.this$0 = this;
            anonymousClass2.$onFinish = runnable;
            VarHandle.storeStoreFence();
            oplusLockscreenShadeTransitionControllerEx.executeRunnableAnimationFinish(anonymousClass2);
            return;
        }
        if (getExtState() == 3) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "[gotoShadeLockState] onExpandClicked at sinking, switch to stack", null, 8);
            LockScreenExpandOriginController.Companion companion = LockScreenExpandOriginController.Companion;
            goToExtState(true, 0, "ExpandClicked:sinking_to_stack", 125, companion.withExpandToStackKey(new Bundle(), companion.resolveNotificationKey(expandableNotificationRow)));
            LockScreenStatisticUtil.incrementOneCounter(LockScreenStatisticUtil.KEY_STACK_EXPAND_TOTAL_COUNT);
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            KeyguardService$$ExternalSyntheticOutline0.m(getExtState(), "[gotoShadeLockState] from onExpandClicked, return for extState: ", "LockScreenExtStateController-->", "SystemUi--Notification");
        }
    }

    public final void updateKeyguardFpSuppressionState() {
        if (getExtState() == 1) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportUdfps() && ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).getEx().isKeyguardLowFpHidden() && ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).getEx().canSkipBouncer()) {
                ((KeyguardStateController) this.keyguardStateController.get()).getEx().setKeyguardFpSuppressionFlags(1);
                return;
            }
        }
        ((KeyguardStateController) this.keyguardStateController.get()).getEx().clearKeyguardFpSuppressionFlags(1);
    }

    @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
    public <V extends View> void updateViewStateToCurrentExtState(int i, List<? extends V> list) {
        if (i == 1) {
            ((StackCardControl) this.stackCardControl.get()).updateViewStateToExtState(getExtState(), list);
        } else if (i == 2) {
            ((CapsuleCardControl) this.capsuleCardControl.get()).updateViewStateToExtState(getExtState(), list);
        } else {
            if (i != 4) {
                return;
            }
            ((ImmersiveCardControl) this.immersiveCardControl.get()).updateViewStateToExtState(getExtState(), list);
        }
    }
}
