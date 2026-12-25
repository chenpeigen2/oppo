package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.service.vr.IVrManager;
import android.service.vr.IVrStateCallbacks;
import android.util.ArrayMap;
import android.util.Slog;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.DependencyEx;
import com.android.systemui.InitController;
import com.android.systemui.R;
import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.model.SysUiState;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.QuickSettingsController;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.LockscreenShadeTransitionController;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.NotificationPresenter;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.AboveShelfObserver;
import com.android.systemui.statusbar.notification.DynamicPrivacyController;
import com.android.systemui.statusbar.notification.RemoteInputControllerLogger;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.render.NotifShadeEventSource;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationAlertsInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionType;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.RemoteInputUriController;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class StatusBarNotificationPresenter implements NotificationPresenter, CommandQueue.Callbacks {
    public final AboveShelfObserver mAboveShelfObserver;
    public final ActivityStarter mActivityStarter;
    public final AnonymousClass4 mAlertsDisabledCondition;
    public final IStatusBarService mBarService;
    public final CommandQueue mCommandQueue;
    public final DozeScrimController mDozeScrimController;
    public final NotificationGutsManager mGutsManager;
    public final HeadsUpManager mHeadsUpManager;
    public final KeyguardStateController mKeyguardStateController;
    public final NotificationLockscreenUserManager mLockscreenUserManager;
    public final NotificationMediaManager mMediaManager;
    public final AnonymousClass6 mNeedsRedactionFilter;
    public final NotificationListContainer mNotifListContainer;
    public final NotifShadeEventSource mNotifShadeEventSource;
    public final NotificationAlertsInteractor mNotificationAlertsInteractor;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public final NotificationStackScrollLayoutController mNsslController;
    public final AnonymousClass2 mOnSettingsClickListener;
    public final PanelExpansionInteractor mPanelExpansionInteractor;
    public final AnonymousClass4 mPanelsDisabledCondition;
    public final PowerInteractor mPowerInteractor;
    public final QuickSettingsController mQsController;
    public final LockscreenShadeTransitionController mShadeTransitionController;
    public final SysuiStatusBarStateController mStatusBarStateController;
    public final SysUiState mSysUiState;
    public boolean mVrMode;
    public final AnonymousClass4 mVrModeCondition;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 {
        public /* synthetic */ StatusBarNotificationPresenter this$0;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$4] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$6] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$4] */
    public StatusBarNotificationPresenter(Context context, ShadeViewController shadeViewController, PanelExpansionInteractor panelExpansionInteractor, QuickSettingsController quickSettingsController, HeadsUpManager headsUpManager, NotificationShadeWindowView notificationShadeWindowView, ActivityStarter activityStarter, NotificationStackScrollLayoutController notificationStackScrollLayoutController, DozeScrimController dozeScrimController, NotificationShadeWindowController notificationShadeWindowController, DynamicPrivacyController dynamicPrivacyController, KeyguardStateController keyguardStateController, NotificationAlertsInteractor notificationAlertsInteractor, LockscreenShadeTransitionController lockscreenShadeTransitionController, PowerInteractor powerInteractor, CommandQueue commandQueue, NotificationLockscreenUserManager notificationLockscreenUserManager, SysuiStatusBarStateController sysuiStatusBarStateController, NotifShadeEventSource notifShadeEventSource, NotificationMediaManager notificationMediaManager, NotificationGutsManager notificationGutsManager, InitController initController, VisualInterruptionDecisionProvider visualInterruptionDecisionProvider, NotificationRemoteInputManager notificationRemoteInputManager, NotificationRemoteInputManager.Callback callback, NotificationListContainer notificationListContainer, SysUiState sysUiState, DeviceUnlockedInteractor deviceUnlockedInteractor) {
        IVrStateCallbacks.Stub stub = new IVrStateCallbacks.Stub() { // from class: com.android.systemui.statusbar.phone.StatusBarNotificationPresenter.1
            public void onVrStateChanged(boolean z) {
                StatusBarNotificationPresenter.this.mVrMode = z;
            }
        };
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnSettingsClickListener = anonymousClass2;
        VisualInterruptionType visualInterruptionType = VisualInterruptionType.PEEK;
        VisualInterruptionType visualInterruptionType2 = VisualInterruptionType.PULSE;
        VisualInterruptionType visualInterruptionType3 = VisualInterruptionType.BUBBLE;
        this.mAlertsDisabledCondition = new VisualInterruptionCondition(this, Set.of(visualInterruptionType, visualInterruptionType2, visualInterruptionType3), 0) { // from class: com.android.systemui.statusbar.phone.StatusBarNotificationPresenter.4
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ StatusBarNotificationPresenter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(set, "notification alerts disabled");
                this.$r8$classId = i;
                switch (i) {
                    case 1:
                        this.this$0 = this;
                        super(set, "device is in VR mode");
                        break;
                    case 2:
                        this.this$0 = this;
                        super(set, "disabled panel");
                        break;
                    default:
                        this.this$0 = this;
                        break;
                }
            }

            @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition
            public final boolean shouldSuppress() {
                boolean zAreNotificationAlertsEnabled;
                int i = this.$r8$classId;
                StatusBarNotificationPresenter statusBarNotificationPresenter = this.this$0;
                switch (i) {
                    case 0:
                        zAreNotificationAlertsEnabled = statusBarNotificationPresenter.mNotificationAlertsInteractor.areNotificationAlertsEnabled();
                        break;
                    case 1:
                        return statusBarNotificationPresenter.mVrMode;
                    default:
                        zAreNotificationAlertsEnabled = statusBarNotificationPresenter.mCommandQueue.panelsEnabled();
                        break;
                }
                return !zAreNotificationAlertsEnabled;
            }
        };
        this.mVrModeCondition = new VisualInterruptionCondition(this, Set.of(visualInterruptionType, visualInterruptionType3), 1) { // from class: com.android.systemui.statusbar.phone.StatusBarNotificationPresenter.4
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ StatusBarNotificationPresenter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(set, "notification alerts disabled");
                this.$r8$classId = i;
                switch (i) {
                    case 1:
                        this.this$0 = this;
                        super(set, "device is in VR mode");
                        break;
                    case 2:
                        this.this$0 = this;
                        super(set, "disabled panel");
                        break;
                    default:
                        this.this$0 = this;
                        break;
                }
            }

            @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition
            public final boolean shouldSuppress() {
                boolean zAreNotificationAlertsEnabled;
                int i = this.$r8$classId;
                StatusBarNotificationPresenter statusBarNotificationPresenter = this.this$0;
                switch (i) {
                    case 0:
                        zAreNotificationAlertsEnabled = statusBarNotificationPresenter.mNotificationAlertsInteractor.areNotificationAlertsEnabled();
                        break;
                    case 1:
                        return statusBarNotificationPresenter.mVrMode;
                    default:
                        zAreNotificationAlertsEnabled = statusBarNotificationPresenter.mCommandQueue.panelsEnabled();
                        break;
                }
                return !zAreNotificationAlertsEnabled;
            }
        };
        this.mNeedsRedactionFilter = new VisualInterruptionFilter(Set.of(visualInterruptionType)) { // from class: com.android.systemui.statusbar.phone.StatusBarNotificationPresenter.6
            @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
            public final boolean shouldSuppress(NotificationEntry notificationEntry) {
                StatusBarNotificationPresenter statusBarNotificationPresenter = StatusBarNotificationPresenter.this;
                NotificationLockscreenUserManager notificationLockscreenUserManager2 = statusBarNotificationPresenter.mLockscreenUserManager;
                if (((KeyguardStateControllerImpl) statusBarNotificationPresenter.mKeyguardStateController).mOccluded && ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager2).getRedactionType(notificationEntry) != 0) {
                    return ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager2).isLockscreenPublicMode(notificationLockscreenUserManager2.getCurrentUserId()) || ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager2).isLockscreenPublicMode(notificationEntry.getSbn().getUserId());
                }
                return false;
            }
        };
        this.mPanelsDisabledCondition = new VisualInterruptionCondition(this, Set.of(visualInterruptionType), 2) { // from class: com.android.systemui.statusbar.phone.StatusBarNotificationPresenter.4
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ StatusBarNotificationPresenter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(set, "notification alerts disabled");
                this.$r8$classId = i;
                switch (i) {
                    case 1:
                        this.this$0 = this;
                        super(set, "device is in VR mode");
                        break;
                    case 2:
                        this.this$0 = this;
                        super(set, "disabled panel");
                        break;
                    default:
                        this.this$0 = this;
                        break;
                }
            }

            @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition
            public final boolean shouldSuppress() {
                boolean zAreNotificationAlertsEnabled;
                int i = this.$r8$classId;
                StatusBarNotificationPresenter statusBarNotificationPresenter = this.this$0;
                switch (i) {
                    case 0:
                        zAreNotificationAlertsEnabled = statusBarNotificationPresenter.mNotificationAlertsInteractor.areNotificationAlertsEnabled();
                        break;
                    case 1:
                        return statusBarNotificationPresenter.mVrMode;
                    default:
                        zAreNotificationAlertsEnabled = statusBarNotificationPresenter.mCommandQueue.panelsEnabled();
                        break;
                }
                return !zAreNotificationAlertsEnabled;
            }
        };
        this.mActivityStarter = activityStarter;
        this.mKeyguardStateController = keyguardStateController;
        this.mPanelExpansionInteractor = panelExpansionInteractor;
        this.mQsController = quickSettingsController;
        this.mHeadsUpManager = headsUpManager;
        this.mNotificationAlertsInteractor = notificationAlertsInteractor;
        this.mNsslController = notificationStackScrollLayoutController;
        this.mShadeTransitionController = lockscreenShadeTransitionController;
        this.mPowerInteractor = powerInteractor;
        this.mCommandQueue = commandQueue;
        this.mLockscreenUserManager = notificationLockscreenUserManager;
        this.mStatusBarStateController = sysuiStatusBarStateController;
        this.mNotifShadeEventSource = notifShadeEventSource;
        this.mMediaManager = notificationMediaManager;
        this.mGutsManager = notificationGutsManager;
        notificationStackScrollLayoutController.getView();
        AboveShelfObserver aboveShelfObserver = new AboveShelfObserver();
        VarHandle.storeStoreFence();
        this.mAboveShelfObserver = aboveShelfObserver;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        aboveShelfObserver.setListener((AboveShelfObserver.HasViewAboveShelfChangedListener) notificationShadeWindowView.findViewById(R.id.notification_container_parent));
        this.mDozeScrimController = dozeScrimController;
        this.mBarService = IStatusBarService.Stub.asInterface(ServiceManager.getService(ClockSecondsStatisticsUtil.SOURCE_STATUSBAR));
        this.mNotifListContainer = notificationListContainer;
        this.mSysUiState = sysUiState;
        IVrManager iVrManagerAsInterface = IVrManager.Stub.asInterface(ServiceManager.getService("vrmanager"));
        if (iVrManagerAsInterface != null) {
            try {
                iVrManagerAsInterface.registerListener(stub);
            } catch (RemoteException e) {
                Slog.e("StatusBarNotificationPresenter", "Failed to register VR mode state listener: " + e);
            }
        }
        NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = this.mNsslController;
        notificationStackScrollLayoutController2.getClass();
        NotificationStackScrollLayoutController.AnonymousClass8 anonymousClass8 = new NotificationStackScrollLayoutController.AnonymousClass8();
        anonymousClass8.this$0 = notificationStackScrollLayoutController2;
        VarHandle.storeStoreFence();
        notificationRemoteInputManager.mCallback = callback;
        RemoteInputUriController remoteInputUriController = notificationRemoteInputManager.mRemoteInputUriController;
        RemoteInputControllerLogger remoteInputControllerLogger = notificationRemoteInputManager.mRemoteInputControllerLogger;
        RemoteInputController remoteInputController = new RemoteInputController();
        remoteInputController.mOpen = new ArrayList();
        remoteInputController.mSpinning = new ArrayMap();
        remoteInputController.mCallbacks = new ArrayList(3);
        remoteInputController.mLastAppliedRemoteInputActive = null;
        remoteInputController.mDelegate = anonymousClass8;
        remoteInputController.mRemoteInputUriController = remoteInputUriController;
        remoteInputController.mLogger = remoteInputControllerLogger;
        VarHandle.storeStoreFence();
        notificationRemoteInputManager.mRemoteInputController = remoteInputController;
        NotificationRemoteInputManager.RemoteInputListener remoteInputListener = notificationRemoteInputManager.mRemoteInputListener;
        if (remoteInputListener != null) {
            remoteInputListener.setRemoteInputController(remoteInputController);
        }
        for (RemoteInputController.Callback callback2 : notificationRemoteInputManager.mControllerCallbacks) {
            RemoteInputController remoteInputController2 = notificationRemoteInputManager.mRemoteInputController;
            remoteInputController2.getClass();
            Objects.requireNonNull(callback2);
            remoteInputController2.mCallbacks.add(callback2);
        }
        notificationRemoteInputManager.mControllerCallbacks.clear();
        RemoteInputController remoteInputController3 = notificationRemoteInputManager.mRemoteInputController;
        NotificationRemoteInputManager.AnonymousClass2 anonymousClass22 = new NotificationRemoteInputManager.AnonymousClass2();
        anonymousClass22.this$0 = notificationRemoteInputManager;
        VarHandle.storeStoreFence();
        remoteInputController3.getClass();
        remoteInputController3.mCallbacks.add(anonymousClass22);
        StatusBarNotificationPresenter$$ExternalSyntheticLambda0 statusBarNotificationPresenter$$ExternalSyntheticLambda0 = new StatusBarNotificationPresenter$$ExternalSyntheticLambda0();
        statusBarNotificationPresenter$$ExternalSyntheticLambda0.f$0 = this;
        statusBarNotificationPresenter$$ExternalSyntheticLambda0.f$1 = visualInterruptionDecisionProvider;
        VarHandle.storeStoreFence();
        initController.addPostInitTask(statusBarNotificationPresenter$$ExternalSyntheticLambda0);
    }

    public final boolean isCollapsing() {
        return this.mPanelExpansionInteractor.isCollapsing() || ((NotificationShadeWindowControllerImpl) this.mNotificationShadeWindowController).mCurrentState.launchingActivityFromNotification;
    }

    public final void onExpandClicked(ExpandableNotificationRow expandableNotificationRow, EntryAdapter entryAdapter, boolean z) {
        this.mHeadsUpManager.setExpanded(entryAdapter.getKey(), expandableNotificationRow, z);
        this.mPowerInteractor.wakeUpIfDozing("NOTIFICATION_CLICK", 4);
        SysuiStatusBarStateController sysuiStatusBarStateController = this.mStatusBarStateController;
        if (sysuiStatusBarStateController.getState() == 1) {
            this.mNsslController.getExt().onLockScreenExpandClicked(expandableNotificationRow, z);
        }
        if (z) {
            if (sysuiStatusBarStateController.getState() == 1) {
                ((ILockScreenExtStateController) DependencyEx.sDependency.getDependency(ILockScreenExtStateController.class)).tryGotoShadeLockState(true, "onExpandClicked", 0.0f, null, expandableNotificationRow);
                return;
            }
            if (((Boolean) entryAdapter.isSensitive().getValue()).booleanValue()) {
                NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mShadeTransitionController.nsslController;
                if (notificationStackScrollLayoutController == null) {
                    notificationStackScrollLayoutController = null;
                }
                if (notificationStackScrollLayoutController.isInLockedDownShade()) {
                    sysuiStatusBarStateController.setLeaveOpenOnKeyguardHide(true);
                    this.mActivityStarter.dismissKeyguardThenExecute(new StatusBarNotificationPresenter$$ExternalSyntheticLambda3(), null, false);
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        super.setBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
        super.setQsTiles(strArr);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
        super.setSplitscreenFocus(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
        super.setTopAppHidesStatusBar(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
    }
}
