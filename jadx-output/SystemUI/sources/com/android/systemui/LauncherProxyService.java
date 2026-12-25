package com.android.systemui;

import android.annotation.Nullable;
import android.app.ActivityTaskManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.hardware.input.InputManagerGlobal;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.IRemoteCallback;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.Trace;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import android.view.DisplayInfo;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodManager;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.app.AssistUtils;
import com.android.internal.app.IVoiceInteractionSessionListener;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.util.ScreenshotHelper;
import com.android.internal.util.ScreenshotRequest;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.OplusSystemUIApplicationUtils;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.contextualeducation.GestureType;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.ui.view.InWindowLauncherUnlockAnimationManager;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.navigationbar.NavigationBarController;
import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import com.android.systemui.navigationbar.NavigationBarDependencyEx;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.UtilsStaticToolsEx;
import com.android.systemui.navigationbar.views.NavigationBar;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.navigationbar.views.buttons.KeyButtonView;
import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.recents.ScreenPinningRequest;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy;
import com.android.systemui.shade.display.domain.interactor.ShadeExpansionTargetDisplayInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shared.recents.ILauncherProxy;
import com.android.systemui.shared.recents.ISystemUiProxy;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.phone.StatusBarWindowCallback;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.statusbar.seedling.ReceiveLauncherNotifyEx;
import com.android.systemui.unfold.progress.UnfoldTransitionProgressForwarder;
import com.android.systemui.user.domain.interactor.HeadlessSystemUserMode;
import com.android.systemui.user.domain.interactor.HeadlessSystemUserModeImpl;
import com.android.systemui.util.JankUtils;
import com.android.wm.shell.back.BackAnimation;
import com.android.wm.shell.recents.IRecentTasks;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInterface;
import com.oplus.transition.ShellContinuousTransitionController;
import com.oplusos.systemui.common.concurrency.OplusUiOffloadThread;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class LauncherProxyService implements CallbackController, NavigationModeController.ModeChangedListener, Dumpable {

    @VisibleForTesting
    static final String ACTION_QUICKSTEP = "android.intent.action.QUICKSTEP_SERVICE";
    public Region mActiveNavBarRegion;
    public final BackAnimation mBackAnimation;
    public boolean mBound;
    public final CommandQueue mCommandQueue;
    public int mConnectionBackoffAttempts;
    public final List mConnectionCallbacks;
    public final LauncherProxyService$$ExternalSyntheticLambda0 mConnectionRunnable;
    public final Context mContext;
    public int mCurrentBoundedUserId;
    public final SysUiState mDefaultDisplaySysUIState;
    public final LauncherProxyService$$ExternalSyntheticLambda0 mDeferredBindAfterTimedOutCleanup;
    public final LauncherProxyService$$ExternalSyntheticLambda0 mDeferredConnectionCallback;
    public final DesktopState mDesktopState;
    public final DisplayRepository mDisplayRepository;
    public final DisplayTracker mDisplayTracker;
    public final Handler mHandler;
    public final HeadlessSystemUserMode mHeadlessSystemUserMode;
    public boolean mIsEnabled;
    public boolean mIsPrevServiceCleanedUp;
    public final boolean mIsSystemOrVisibleBgUser;
    public final Lazy mKeyguardUpdateMonitor;
    public ILauncherProxy mLauncherProxy;
    public final AnonymousClass4 mLauncherServiceConnection;
    public final LauncherProxyService$$ExternalSyntheticLambda4 mLauncherServiceDeathRcpt;
    public final AnonymousClass2 mLauncherStateChangedReceiver;
    public final Executor mMainExecutor;
    public final Lazy mNavBarControllerLazy;
    public int mNavBarMode;
    public final PerDisplayRepository mPerDisplaySysUiStateRepository;
    public final Intent mQuickStepIntent;
    public final ComponentName mRecentsComponentName;
    public final ScreenPinningRequest mScreenPinningRequest;
    public final ScreenshotHelper mScreenshotHelper;
    public final Lazy mSeparateNotificationAndQSEx;
    public final StatusBarTouchShadeDisplayPolicy mShadeDisplayPolicy;
    public final ShadeExpansionTargetDisplayInteractor mShadeExpansionTargetDisplayInteractor;
    public final ShadeModeInteractor mShadeModeInteractor;
    public final Lazy mShadeViewControllerLazy;
    public final ShellInterface mShellInterface;
    public final NotificationShadeWindowController mStatusBarWinController;
    public final StatusBarWindowCallback mStatusBarWindowCallback;

    @VisibleForTesting
    public ISystemUiProxy mSysUiProxy;
    public final AnonymousClass7 mSysUiStateCallback;
    public final KeyguardUnlockAnimationController mSysuiUnlockAnimationController;
    public final UiEventLogger mUiEventLogger;
    public final Optional mUnfoldTransitionProgressForwarder;
    public final UserTracker.Callback mUserChangedCallback;
    public final AnonymousClass2 mUserEventReceiver;
    public final UserTracker mUserTracker;
    public final AnonymousClass10 mWakefulnessLifecycleObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.LauncherProxyService$10, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass10 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ LauncherProxyService this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            LauncherProxyService launcherProxyService = this.this$0;
            ((SysUiStateImpl) launcherProxyService.mDefaultDisplaySysUIState.setFlag(268435456L, false).setFlag(536870912L, false)).commitUpdate(launcherProxyService.mContext.getDisplayId());
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedWakingUp() {
            LauncherProxyService launcherProxyService = this.this$0;
            ((SysUiStateImpl) launcherProxyService.mDefaultDisplaySysUIState.setFlag(268435456L, true).setFlag(536870912L, false)).commitUpdate(launcherProxyService.mContext.getDisplayId());
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            LauncherProxyService launcherProxyService = this.this$0;
            ((SysUiStateImpl) launcherProxyService.mDefaultDisplaySysUIState.setFlag(268435456L, false).setFlag(536870912L, true)).commitUpdate(launcherProxyService.mContext.getDisplayId());
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            LauncherProxyService launcherProxyService = this.this$0;
            ((SysUiStateImpl) launcherProxyService.mDefaultDisplaySysUIState.setFlag(268435456L, true).setFlag(536870912L, true)).commitUpdate(launcherProxyService.mContext.getDisplayId());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.LauncherProxyService$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass4 implements ServiceConnection {
        public /* synthetic */ LauncherProxyService this$0;

        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
            Log.w("LauncherProxyService", "Binding died of '" + componentName + "', try reconnecting");
            LauncherProxyService launcherProxyService = this.this$0;
            launcherProxyService.mCurrentBoundedUserId = -1;
            launcherProxyService.retryConnectionWithBackoff();
        }

        @Override // android.content.ServiceConnection
        public final void onNullBinding(ComponentName componentName) {
            Log.w("LauncherProxyService", "Null binding of '" + componentName + "', try reconnecting");
            LauncherProxyService launcherProxyService = this.this$0;
            launcherProxyService.mCurrentBoundedUserId = -1;
            launcherProxyService.retryConnectionWithBackoff();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            Region region;
            Log.d("LauncherProxyService", "Launcher proxy service connected");
            LauncherProxyService launcherProxyService = this.this$0;
            launcherProxyService.mConnectionBackoffAttempts = 0;
            launcherProxyService.mHandler.removeCallbacks(launcherProxyService.mDeferredConnectionCallback);
            try {
                iBinder.linkToDeath(this.this$0.mLauncherServiceDeathRcpt, 0);
                this.this$0.mLauncherProxy = ILauncherProxy.Stub.asInterface(iBinder);
                Bundle bundle = new Bundle();
                QuickStepContract.addInterface(this.this$0.mSysUiProxy, bundle);
                QuickStepContract.addInterface(this.this$0.mSysuiUnlockAnimationController, bundle);
                QuickStepContract.addInterface((IInterface) this.this$0.mUnfoldTransitionProgressForwarder.orElse(null), bundle);
                this.this$0.mShellInterface.createExternalInterfaces(bundle);
                Log.d("LauncherProxyService", "createExternalInterfaces done, IRecentTasks=" + bundle.getBinder(IRecentTasks.DESCRIPTOR));
                FeatureOption.INSTANCE.getClass();
                if (FeatureOption.isFoldDevice() && FeatureOption.isFoldRemapDisabled()) {
                    ((SecondaryHomeServiceEx) DependencyEx.sDependency.getDependency(SecondaryHomeServiceEx.class)).setBundle(bundle);
                }
                try {
                    Log.d("LauncherProxyService", "LauncherProxyService connected, initializing launcher proxy");
                    this.this$0.mLauncherProxy.onInitialize(bundle);
                } catch (RemoteException e) {
                    this.this$0.mCurrentBoundedUserId = -1;
                    Log.e("LauncherProxyService", "Failed to call onInitialize()", e);
                }
                LauncherProxyService launcherProxyService2 = this.this$0;
                ILauncherProxy iLauncherProxy = launcherProxyService2.mLauncherProxy;
                if (iLauncherProxy != null && (region = launcherProxyService2.mActiveNavBarRegion) != null) {
                    try {
                        iLauncherProxy.onActiveNavBarRegionChanges(region);
                    } catch (RemoteException e2) {
                        Log.e("LauncherProxyService", "Failed to call onActiveNavBarRegionChanges()", e2);
                    }
                }
                LauncherProxyService launcherProxyService3 = this.this$0;
                Iterator it = ((Set) launcherProxyService3.mDisplayRepository.getDisplayIds().getValue()).iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Integer) it.next()).intValue();
                    Lazy lazy = launcherProxyService3.mNavBarControllerLazy;
                    NavigationBar navigationBar = ((NavigationBarControllerImpl) ((NavigationBarController) lazy.get())).getNavigationBar(iIntValue);
                    NavigationBarView navigationBarView = ((NavigationBarControllerImpl) ((NavigationBarController) lazy.get())).getNavigationBarView(iIntValue);
                    SysUiState sysUiState = (SysUiState) launcherProxyService3.mPerDisplaySysUiStateRepository.get(iIntValue);
                    if (sysUiState != null) {
                        if (navigationBar != null) {
                            navigationBar.updateSystemUiStateFlags();
                        }
                        if (navigationBarView != null) {
                            navigationBarView.updateDisabledSystemUiStateFlags(sysUiState);
                        }
                        sysUiState.setFlag(137438953472L, !((NavigationBarControllerImpl) ((NavigationBarController) lazy.get())).canCreateNavBarOrTaskBar(iIntValue)).commitUpdate();
                    }
                }
                launcherProxyService3.mDefaultDisplaySysUIState.setFlag(274877906944L, launcherProxyService3.mShadeModeInteractor.isDualShade());
                ((ShadeViewController) launcherProxyService3.mShadeViewControllerLazy.get()).updateSystemUiStateFlags();
                NotificationShadeWindowController notificationShadeWindowController = launcherProxyService3.mStatusBarWinController;
                if (notificationShadeWindowController != null) {
                    ((NotificationShadeWindowControllerImpl) notificationShadeWindowController).notifyStateChangedCallbacks();
                }
                this.this$0.notifySysUiStateFlagsForAllDisplays();
                try {
                    ((ReceiveLauncherNotifyEx) DependencyEx.sDependency.getDependency(ReceiveLauncherNotifyEx.class)).onOverviewProxyServiceInit();
                } catch (Exception unused) {
                    Log.e("LauncherProxyService", "Failed to notify seedling initialize!");
                }
                this.this$0.notifyConnectionChanged();
            } catch (RemoteException e3) {
                Log.e("LauncherProxyService", "Lost connection to launcher service", e3);
                this.this$0.disconnectFromLauncherService("Lost connection to launcher service");
                this.this$0.retryConnectionWithBackoff();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.w("LauncherProxyService", "Service disconnected");
            this.this$0.mCurrentBoundedUserId = -1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.LauncherProxyService$5, reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass5 extends IVoiceInteractionSessionListener.Stub {
        public AnonymousClass5() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onVoiceSessionWindowVisibilityChanged$0(boolean z) {
            LauncherProxyService launcherProxyService = LauncherProxyService.this;
            ((SysUiStateImpl) launcherProxyService.mDefaultDisplaySysUIState.setFlag(33554432L, z)).commitUpdate(launcherProxyService.mContext.getDisplayId());
        }

        public void onSetInvocationEffectEnabled(boolean z) {
        }

        public void onSetUiHints(Bundle bundle) {
        }

        public void onVoiceSessionHidden() {
        }

        public void onVoiceSessionShown() {
        }

        public void onVoiceSessionWindowVisibilityChanged(boolean z) {
            Executor mainExecutor = LauncherProxyService.this.mContext.getMainExecutor();
            LauncherProxyService$5$$ExternalSyntheticLambda0 launcherProxyService$5$$ExternalSyntheticLambda0 = new LauncherProxyService$5$$ExternalSyntheticLambda0(0);
            launcherProxyService$5$$ExternalSyntheticLambda0.f$0 = this;
            launcherProxyService$5$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            mainExecutor.execute(launcherProxyService$5$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.LauncherProxyService$7, reason: invalid class name */
    public final class AnonymousClass7 implements SysUiState.SysUiStateCallback {
        public /* synthetic */ LauncherProxyService this$0;

        @Override // com.android.systemui.model.SysUiState.SysUiStateCallback
        public final void onSystemUiStateChanged(long j, int i) {
            this.this$0.notifySystemUiStateFlags(i, j);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.LauncherProxyService$8, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass8 implements CommandQueue.Callbacks {
        public /* synthetic */ LauncherProxyService this$0;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void moveFocusedTaskToStageSplit(int i, boolean z) {
            LauncherProxyService launcherProxyService = this.this$0;
            if (launcherProxyService.mLauncherProxy != null) {
                try {
                    if (!launcherProxyService.mDesktopState.canEnterDesktopMode() || (launcherProxyService.mDefaultDisplaySysUIState.getFlags() & 67108864) == 0) {
                        launcherProxyService.mLauncherProxy.enterStageSplitFromRunningApp(i, z);
                    }
                } catch (RemoteException unused) {
                    Log.w("LauncherProxyService", "Unable to enter stage split from the current running app");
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public interface LauncherProxyListener {
        default void animateNavBarLongPress(boolean z, boolean z2, long j) {
        }

        default void changeBottomGestureAreaRatio(float f) {
        }

        default void notifyInjectAllEvent(MotionEvent motionEvent, MotionEvent motionEvent2, List list) {
        }

        default void notifyInjectEvent(MotionEvent motionEvent, MotionEvent motionEvent2) {
        }

        default void notifyKeyEvent(int i) {
        }

        default void onAssistantGestureCompletion(float f) {
        }

        default void onAssistantProgress(float f) {
        }

        default void onConnectionChanged(boolean z) {
        }

        default void onHomeRotationEnabled(boolean z) {
        }

        default void onLauncherUnlockAnimationEnd() {
        }

        default void onOverviewShown() {
        }

        default void onPrioritizedRotation(int i) {
        }

        default void onTaskbarAutohideSuspend$1(boolean z) {
        }

        default void onTaskbarStatusUpdated$1(boolean z, boolean z2) {
        }

        default void onToggleRecentApps() {
        }

        default void setAssistantOverridesRequested(int[] iArr) {
        }

        default void setOverrideHomeButtonLongPress(long j, float f, boolean z) {
        }

        default void startAssistant(Bundle bundle) {
        }

        default void updateContextualEduStats(boolean z, GestureType gestureType) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.content.BroadcastReceiver, com.android.systemui.LauncherProxyService$2] */
    /* JADX WARN: Type inference failed for: r9v4, types: [android.content.BroadcastReceiver, com.android.systemui.LauncherProxyService$2] */
    public LauncherProxyService(Context context, Executor executor, CommandQueue commandQueue, ShellInterface shellInterface, Lazy lazy, Lazy lazy2, ScreenPinningRequest screenPinningRequest, NavigationModeController navigationModeController, NotificationShadeWindowController notificationShadeWindowController, PerDisplayRepository perDisplayRepository, Provider provider, StatusBarTouchShadeDisplayPolicy statusBarTouchShadeDisplayPolicy, ShadeExpansionTargetDisplayInteractor shadeExpansionTargetDisplayInteractor, UserTracker userTracker, UserManager userManager, WakefulnessLifecycle wakefulnessLifecycle, UiEventLogger uiEventLogger, DisplayTracker displayTracker, KeyguardUnlockAnimationController keyguardUnlockAnimationController, InWindowLauncherUnlockAnimationManager inWindowLauncherUnlockAnimationManager, AssistUtils assistUtils, DumpManager dumpManager, Optional<UnfoldTransitionProgressForwarder> optional, BroadcastDispatcher broadcastDispatcher, Lazy lazy3, Lazy lazy4, Optional<BackAnimation> optional2, ProcessWrapper processWrapper, DisplayRepository displayRepository, DesktopState desktopState, HeadlessSystemUserMode headlessSystemUserMode, ShadeModeInteractor shadeModeInteractor) {
        boolean z;
        IVoiceInteractionSessionListener iVoiceInteractionSessionListener;
        final int i = 0;
        LauncherProxyService$$ExternalSyntheticLambda0 launcherProxyService$$ExternalSyntheticLambda0 = new LauncherProxyService$$ExternalSyntheticLambda0(i);
        launcherProxyService$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mConnectionRunnable = launcherProxyService$$ExternalSyntheticLambda0;
        this.mConnectionCallbacks = new ArrayList();
        final int i2 = 1;
        this.mIsPrevServiceCleanedUp = true;
        this.mCurrentBoundedUserId = -1;
        this.mNavBarMode = 0;
        this.mSysUiProxy = new AnonymousClass1();
        LauncherProxyService$$ExternalSyntheticLambda0 launcherProxyService$$ExternalSyntheticLambda02 = new LauncherProxyService$$ExternalSyntheticLambda0(i2);
        launcherProxyService$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDeferredConnectionCallback = launcherProxyService$$ExternalSyntheticLambda02;
        LauncherProxyService$$ExternalSyntheticLambda0 launcherProxyService$$ExternalSyntheticLambda03 = new LauncherProxyService$$ExternalSyntheticLambda0(2);
        launcherProxyService$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDeferredBindAfterTimedOutCleanup = launcherProxyService$$ExternalSyntheticLambda03;
        ?? r9 = new BroadcastReceiver(this) { // from class: com.android.systemui.LauncherProxyService.2
            public final /* synthetic */ LauncherProxyService this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String[] stringArrayExtra;
                switch (i) {
                    case 0:
                        if (Objects.equals(intent.getAction(), "android.intent.action.USER_UNLOCKED") && this.this$0.getProxy() == null) {
                            this.this$0.startConnectionToCurrentUser();
                            break;
                        }
                        break;
                    default:
                        try {
                            stringArrayExtra = intent.getStringArrayExtra("android.intent.extra.changed_component_name_list");
                        } catch (Exception e) {
                            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("getStringArrayExtra: "), "IntentUtils");
                            stringArrayExtra = null;
                        }
                        if (stringArrayExtra != null) {
                            for (String str : stringArrayExtra) {
                                if ("com.android.launcher.powersave.SuperPowerSaveModeLauncher".equals(str)) {
                                    Log.d("LauncherProxyService", "compsList contains super power saving components");
                                    break;
                                }
                            }
                        }
                        this.this$0.updateEnabledAndBinding();
                        break;
                }
            }
        };
        this.mUserEventReceiver = r9;
        ?? r10 = new BroadcastReceiver(this) { // from class: com.android.systemui.LauncherProxyService.2
            public final /* synthetic */ LauncherProxyService this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String[] stringArrayExtra;
                switch (i2) {
                    case 0:
                        if (Objects.equals(intent.getAction(), "android.intent.action.USER_UNLOCKED") && this.this$0.getProxy() == null) {
                            this.this$0.startConnectionToCurrentUser();
                            break;
                        }
                        break;
                    default:
                        try {
                            stringArrayExtra = intent.getStringArrayExtra("android.intent.extra.changed_component_name_list");
                        } catch (Exception e) {
                            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("getStringArrayExtra: "), "IntentUtils");
                            stringArrayExtra = null;
                        }
                        if (stringArrayExtra != null) {
                            for (String str : stringArrayExtra) {
                                if ("com.android.launcher.powersave.SuperPowerSaveModeLauncher".equals(str)) {
                                    Log.d("LauncherProxyService", "compsList contains super power saving components");
                                    break;
                                }
                            }
                        }
                        this.this$0.updateEnabledAndBinding();
                        break;
                }
            }
        };
        this.mLauncherStateChangedReceiver = r10;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLauncherServiceConnection = anonymousClass4;
        LauncherProxyService$$ExternalSyntheticLambda3 launcherProxyService$$ExternalSyntheticLambda3 = new LauncherProxyService$$ExternalSyntheticLambda3();
        launcherProxyService$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarWindowCallback = launcherProxyService$$ExternalSyntheticLambda3;
        LauncherProxyService$$ExternalSyntheticLambda4 launcherProxyService$$ExternalSyntheticLambda4 = new LauncherProxyService$$ExternalSyntheticLambda4();
        launcherProxyService$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLauncherServiceDeathRcpt = launcherProxyService$$ExternalSyntheticLambda4;
        IVoiceInteractionSessionListener anonymousClass5 = new AnonymousClass5();
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass6;
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSysUiStateCallback = anonymousClass7;
        AnonymousClass10 anonymousClass10 = new AnonymousClass10();
        anonymousClass10.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessLifecycleObserver = anonymousClass10;
        this.mHeadlessSystemUserMode = headlessSystemUserMode;
        processWrapper.getClass();
        boolean zIsSystemUser = ProcessWrapper.isSystemUser();
        boolean z2 = userManager.isVisibleBackgroundUsersSupported() && !userManager.isUserForeground();
        if (zIsSystemUser || !z2) {
            z = zIsSystemUser;
        } else {
            z = zIsSystemUser;
            Log.d("LauncherProxyService", "Initialization for visibleBackgroundUser");
        }
        boolean z3 = z || z2;
        this.mIsSystemOrVisibleBgUser = z3;
        if (z3) {
            iVoiceInteractionSessionListener = anonymousClass5;
        } else {
            iVoiceInteractionSessionListener = anonymousClass5;
            Log.wtf("LauncherProxyService", "Unexpected initialization for non-system foreground user", new Throwable());
        }
        this.mContext = context;
        this.mSeparateNotificationAndQSEx = lazy3;
        this.mKeyguardUpdateMonitor = lazy4;
        this.mMainExecutor = executor;
        this.mShellInterface = shellInterface;
        this.mShadeViewControllerLazy = lazy2;
        this.mHandler = new Handler();
        this.mNavBarControllerLazy = lazy;
        this.mScreenPinningRequest = screenPinningRequest;
        this.mStatusBarWinController = notificationShadeWindowController;
        this.mShadeDisplayPolicy = statusBarTouchShadeDisplayPolicy;
        this.mShadeExpansionTargetDisplayInteractor = shadeExpansionTargetDisplayInteractor;
        this.mUserTracker = userTracker;
        this.mConnectionBackoffAttempts = 0;
        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(context.getString(android.R.string.default_sms_application));
        this.mRecentsComponentName = componentNameUnflattenFromString;
        this.mQuickStepIntent = new Intent(ACTION_QUICKSTEP).setPackage(componentNameUnflattenFromString.getPackageName());
        this.mPerDisplaySysUiStateRepository = perDisplayRepository;
        this.mDisplayRepository = displayRepository;
        SysUiState sysUiState = (SysUiState) perDisplayRepository.get(0);
        this.mDefaultDisplaySysUIState = sysUiState;
        sysUiState.addCallback(anonymousClass7);
        this.mUiEventLogger = uiEventLogger;
        this.mDisplayTracker = displayTracker;
        this.mUnfoldTransitionProgressForwarder = optional;
        this.mBackAnimation = optional2.orElse(null);
        this.mDesktopState = desktopState;
        this.mShadeModeInteractor = shadeModeInteractor;
        this.mSysuiUnlockAnimationController = keyguardUnlockAnimationController;
        dumpManager.registerDumpable(getClass().getSimpleName(), this);
        this.mNavBarMode = navigationModeController.addListener(this);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        intentFilter.addDataSchemeSpecificPart(componentNameUnflattenFromString.getPackageName(), 0);
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        context.registerReceiver(r10, intentFilter);
        broadcastDispatcher.registerReceiver(r9, new IntentFilter("android.intent.action.USER_UNLOCKED"), null, UserHandle.ALL);
        ((NotificationShadeWindowControllerImpl) notificationShadeWindowController).registerCallback(launcherProxyService$$ExternalSyntheticLambda3);
        this.mScreenshotHelper = new ScreenshotHelper(context);
        AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        anonymousClass8.this$0 = this;
        VarHandle.storeStoreFence();
        commandQueue.addCallback((CommandQueue.Callbacks) anonymousClass8);
        this.mCommandQueue = commandQueue;
        userTracker.addCallback(anonymousClass6, executor);
        wakefulnessLifecycle.mObservers.add(anonymousClass10);
        updateEnabledAndBinding();
        assistUtils.registerVoiceInteractionSessionListener(iVoiceInteractionSessionListener);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(LauncherProxyListener launcherProxyListener) {
        if (!this.mConnectionCallbacks.contains(launcherProxyListener)) {
            this.mConnectionCallbacks.add(launcherProxyListener);
        }
        launcherProxyListener.onConnectionChanged(this.mLauncherProxy != null);
    }

    public final void disconnectFromLauncherService(String str) {
        Log.d("LauncherProxyService", "disconnectFromLauncherService bound?: " + this.mBound + " currentProxy: " + this.mLauncherProxy + " disconnectReason: " + str, new Throwable());
        if (this.mBound) {
            this.mContext.unbindService(this.mLauncherServiceConnection);
            this.mBound = false;
            this.mCurrentBoundedUserId = -1;
            ILauncherProxy iLauncherProxy = this.mLauncherProxy;
            if (iLauncherProxy != null) {
                try {
                    iLauncherProxy.onUnbind(new IRemoteCallback.Stub() { // from class: com.android.systemui.LauncherProxyService.9
                        public void sendResult(Bundle bundle) {
                            LauncherProxyService launcherProxyService = LauncherProxyService.this;
                            launcherProxyService.mIsPrevServiceCleanedUp = true;
                            if (launcherProxyService.mHandler.hasCallbacks(launcherProxyService.mDeferredBindAfterTimedOutCleanup)) {
                                LauncherProxyService launcherProxyService2 = LauncherProxyService.this;
                                launcherProxyService2.mHandler.removeCallbacks(launcherProxyService2.mDeferredBindAfterTimedOutCleanup);
                                LauncherProxyService.this.maybeBindService();
                            }
                        }
                    });
                } catch (RemoteException unused) {
                    Log.w("LauncherProxyService", "disconnectFromLauncherService failed to notify Launcher");
                    this.mIsPrevServiceCleanedUp = true;
                }
            } else {
                this.mHandler.removeCallbacks(this.mDeferredConnectionCallback);
                this.mIsPrevServiceCleanedUp = true;
            }
        }
        ILauncherProxy iLauncherProxy2 = this.mLauncherProxy;
        if (iLauncherProxy2 != null) {
            iLauncherProxy2.asBinder().unlinkToDeath(this.mLauncherServiceDeathRcpt, 0);
            this.mLauncherProxy = null;
            notifyConnectionChanged();
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("LauncherProxyService state:");
        printWriter.print("  isConnected=");
        printWriter.println(this.mLauncherProxy != null);
        printWriter.print("  mIsEnabled=");
        printWriter.println(this.mIsEnabled);
        printWriter.print("  mRecentsComponentName=");
        printWriter.println(this.mRecentsComponentName);
        printWriter.print("  mQuickStepIntent=");
        printWriter.println(this.mQuickStepIntent);
        printWriter.print("  mBound=");
        printWriter.println(this.mBound);
        printWriter.print("  mCurrentBoundedUserId=");
        printWriter.println(this.mCurrentBoundedUserId);
        printWriter.print("  mConnectionBackoffAttempts=");
        printWriter.println(this.mConnectionBackoffAttempts);
        printWriter.print("  mActiveNavBarRegion=");
        printWriter.println(this.mActiveNavBarRegion);
        printWriter.print("  mNavBarMode=");
        printWriter.println(this.mNavBarMode);
        printWriter.print("  mIsPrevServiceCleanedUp=");
        printWriter.println(this.mIsPrevServiceCleanedUp);
        this.mDefaultDisplaySysUIState.dump(printWriter, strArr);
        OplusUiOffloadThread.getInstance().dump(printWriter, strArr);
    }

    public ILauncherProxy getProxy() {
        return this.mLauncherProxy;
    }

    public final void internalConnectToCurrentUser(String str) {
        if (!OplusSystemUIApplicationUtils.isMainSystemUiThread()) {
            Log.w("LauncherProxyService", "Skipping connection to launcher service due to non-system foreground user caller");
            return;
        }
        disconnectFromLauncherService(str);
        if (this.mIsEnabled) {
            this.mHandler.removeCallbacks(this.mConnectionRunnable);
            maybeBindService();
        }
    }

    public final void maybeBindService() {
        boolean z = this.mIsPrevServiceCleanedUp;
        LauncherProxyService$$ExternalSyntheticLambda0 launcherProxyService$$ExternalSyntheticLambda0 = this.mDeferredConnectionCallback;
        Handler handler = this.mHandler;
        if (!z) {
            Log.w("LauncherProxyService", "Skipping connection to TouchInteractionService until previous instance is cleaned up.");
            if (handler.hasCallbacks(launcherProxyService$$ExternalSyntheticLambda0)) {
                return;
            }
            handler.postDelayed(this.mDeferredBindAfterTimedOutCleanup, 1000L);
            return;
        }
        UserTracker userTracker = this.mUserTracker;
        UserHandle userHandleOf = UserHandle.of(userTracker.getUserId());
        ((HeadlessSystemUserModeImpl) this.mHeadlessSystemUserMode).getClass();
        if (UserManager.isHeadlessSystemUserMode() && userHandleOf.isSystem()) {
            Log.w("LauncherProxyService", "Skipping connection to TouchInteractionService for the System user in HSUM mode.");
            return;
        }
        try {
            this.mBound = this.mContext.bindServiceAsUser(this.mQuickStepIntent, this.mLauncherServiceConnection, 33554433, userHandleOf);
        } catch (SecurityException e) {
            Log.e("LauncherProxyService", "Unable to bind because of security error", e);
        }
        if (!this.mBound) {
            retryConnectionWithBackoff();
            return;
        }
        this.mCurrentBoundedUserId = userTracker.getUserId();
        this.mIsPrevServiceCleanedUp = false;
        handler.postDelayed(launcherProxyService$$ExternalSyntheticLambda0, 5000L);
    }

    public final void notifyConnectionChanged() {
        for (int size = ((ArrayList) this.mConnectionCallbacks).size() - 1; size >= 0; size--) {
            ((LauncherProxyListener) ((ArrayList) this.mConnectionCallbacks).get(size)).onConnectionChanged(this.mLauncherProxy != null);
        }
    }

    @VisibleForTesting
    public void notifySysUiStateFlagsForAllDisplays() {
        Iterator it = ((Set) this.mDisplayRepository.getDisplayIds().getValue()).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            SysUiState sysUiState = (SysUiState) this.mPerDisplaySysUiStateRepository.get(iIntValue);
            if (sysUiState != null) {
                notifySystemUiStateFlags(iIntValue, sysUiState.getFlags());
            }
        }
    }

    public final void notifySystemUiStateFlags(int i, long j) {
        Log.d("LauncherProxyService", "Notifying sysui state change to launcher service: proxy=" + this.mLauncherProxy + " display=" + i + " flags=" + QuickStepContract.getSystemUiStateString(j));
        try {
            ILauncherProxy iLauncherProxy = this.mLauncherProxy;
            if (iLauncherProxy != null) {
                iLauncherProxy.onSystemUiStateChanged(j, i);
            }
        } catch (RemoteException e) {
            Log.e("LauncherProxyService", "Failed to notify sysui state change", e);
        }
    }

    public final void notifyToggleRecentApps() {
        for (int size = ((ArrayList) this.mConnectionCallbacks).size() - 1; size >= 0; size--) {
            ((LauncherProxyListener) ((ArrayList) this.mConnectionCallbacks).get(size)).onToggleRecentApps();
        }
    }

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        this.mNavBarMode = i;
        UtilsStaticToolsEx utilsStaticToolsExImpl = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getUtilsStaticToolsExImpl();
        Context context = this.mContext;
        int i2 = this.mNavBarMode;
        UserTracker userTracker = this.mUserTracker;
        boolean zIsAssistantAvailable = utilsStaticToolsExImpl.isAssistantAvailable(context, i2, userTracker.getUserId());
        boolean zIsLongPressHomeEnabled = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getUtilsStaticToolsExImpl().isLongPressHomeEnabled(this.mContext, userTracker.getUserId());
        if (getProxy() != null) {
            try {
                Log.d("LauncherProxyService", " assistant availability: available = " + zIsAssistantAvailable);
                getProxy().onAssistantAvailable(zIsAssistantAvailable, zIsLongPressHomeEnabled);
            } catch (RemoteException unused) {
                Log.w("LauncherProxyService", "Unable to send assistant availability data to launcher");
            }
        }
    }

    public final void onOplusSystemBarAttributesChanged(int i, int i2, int i3, String str) {
        try {
            ILauncherProxy iLauncherProxy = this.mLauncherProxy;
            if (iLauncherProxy == null) {
                Log.e("LauncherProxyService", "Failed to get overview proxy for system bar attr change taskbar.");
                return;
            }
            iLauncherProxy.onOplusSystemBarAttributesChanged(i, i2, i3, str);
            Log.i("LauncherProxyService", "onOplusSystemBarAttributesChanged:appearance " + i3 + " packageName " + str + " displayId " + i + " behavior " + i2);
        } catch (RemoteException e) {
            Log.e("LauncherProxyService", "Failed to call onSystemBarAttributesChanged() taskbar ", e);
        }
    }

    public final void onSystemBarAttributesChanged(int i, int i2) {
        try {
            ILauncherProxy iLauncherProxy = this.mLauncherProxy;
            if (iLauncherProxy != null) {
                iLauncherProxy.onSystemBarAttributesChanged(i, i2);
            } else {
                Log.e("LauncherProxyService", "Failed to get launcher proxy for system bar attr change.");
            }
        } catch (RemoteException e) {
            Log.e("LauncherProxyService", "Failed to call onSystemBarAttributesChanged()", e);
        }
    }

    public final void retryConnectionWithBackoff() {
        Handler handler = this.mHandler;
        LauncherProxyService$$ExternalSyntheticLambda0 launcherProxyService$$ExternalSyntheticLambda0 = this.mConnectionRunnable;
        if (handler.hasCallbacks(launcherProxyService$$ExternalSyntheticLambda0)) {
            return;
        }
        long jMin = (long) Math.min(Math.scalb(1000.0f, this.mConnectionBackoffAttempts), 600000.0f);
        handler.postDelayed(launcherProxyService$$ExternalSyntheticLambda0, jMin);
        this.mConnectionBackoffAttempts++;
        StringBuilder sb = new StringBuilder("Failed to connect on attempt ");
        sb.append(this.mConnectionBackoffAttempts);
        sb.append(" will try again in ");
        sb.append(jMin);
        ConstraintSet$$ExternalSyntheticOutline0.m(sb, "ms", "LauncherProxyService");
    }

    public final boolean shouldShowSwipeUpUI() {
        if (!this.mIsEnabled) {
            return false;
        }
        int i = this.mNavBarMode;
        int i2 = QuickStepContract.$r8$clinit;
        return i != 0;
    }

    @VisibleForTesting
    public void shutdownForTest() {
        this.mContext.unregisterReceiver(this.mLauncherStateChangedReceiver);
        this.mIsEnabled = false;
        this.mHandler.removeCallbacks(this.mConnectionRunnable);
        disconnectFromLauncherService("Shutdown for test");
    }

    public final void startConnectionToCurrentUser() {
        Handler handler = this.mHandler;
        if (handler.getLooper() != Looper.myLooper()) {
            handler.post(this.mConnectionRunnable);
        } else {
            internalConnectToCurrentUser("startConnectionToCurrentUser");
        }
    }

    public final void updateContextualEduStats(boolean z, GestureType gestureType) {
        for (int size = ((ArrayList) this.mConnectionCallbacks).size() - 1; size >= 0; size--) {
            ((LauncherProxyListener) ((ArrayList) this.mConnectionCallbacks).get(size)).updateContextualEduStats(z, gestureType);
        }
    }

    public final void updateEnabledAndBinding() {
        this.mIsEnabled = this.mContext.getPackageManager().resolveServiceAsUser(this.mQuickStepIntent, ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE, this.mUserTracker.getUserId()) != null;
        startConnectionToCurrentUser();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.LauncherProxyService$6, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass6 implements UserTracker.Callback {
        public /* synthetic */ LauncherProxyService this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            LauncherProxyService launcherProxyService = this.this$0;
            if (i == launcherProxyService.mCurrentBoundedUserId) {
                return;
            }
            launcherProxyService.mConnectionBackoffAttempts = 0;
            launcherProxyService.internalConnectToCurrentUser("User changed");
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(LauncherProxyListener launcherProxyListener) {
        this.mConnectionCallbacks.remove(launcherProxyListener);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.LauncherProxyService$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass1 extends ISystemUiProxy.Stub {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$animateNavBarLongPress$4(boolean z, boolean z2, long j) {
            LauncherProxyService launcherProxyService = LauncherProxyService.this;
            for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).animateNavBarLongPress(z, z2, j);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$expandNotificationPanel$24() {
            LauncherProxyService.this.mCommandQueue.handleSystemKey(new KeyEvent(0, 281));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$notifyAccessibilityButtonClicked$21(int i) {
            AccessibilityManager.getInstance(LauncherProxyService.this.mContext).notifyAccessibilityButtonClicked(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$notifyAccessibilityButtonLongClicked$22() {
            AccessibilityManager.getInstance(LauncherProxyService.this.mContext).notifyAccessibilityButtonLongClicked(LauncherProxyService.this.mDisplayTracker.getDefaultDisplayId());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$notifyPrioritizedRotation$23(int i) {
            LauncherProxyService launcherProxyService = LauncherProxyService.this;
            for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).onPrioritizedRotation(i);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$notifyRecentsButtonPositionChanged$13(Rect rect) {
            LauncherProxyService launcherProxyService = LauncherProxyService.this;
            for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).getClass();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void lambda$notifySwipeToRecentFinished$27() {
            ((LauncherNotifyEx) DependencyEx.sDependency.getDependency(LauncherNotifyEx.class)).notifySwipeToRecentFinished(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$notifyTaskbarAutohideSuspend$12(boolean z) {
            LauncherProxyService launcherProxyService = LauncherProxyService.this;
            for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).onTaskbarAutohideSuspend$1(z);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$notifyTaskbarStatus$11(boolean z, boolean z2) {
            LauncherProxyService launcherProxyService = LauncherProxyService.this;
            for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).onTaskbarStatusUpdated$1(z, z2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onAssistantGestureCompletion$18(float f) {
            LauncherProxyService launcherProxyService = LauncherProxyService.this;
            for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).onAssistantGestureCompletion(f);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onAssistantProgress$17(float f) {
            LauncherProxyService launcherProxyService = LauncherProxyService.this;
            for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).onAssistantProgress(f);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onKeyEvent$6(int i, int i2) {
            sendEvent(0, i, i2);
            sendEvent(1, i, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onOverviewHidden$16(int i) {
            LauncherProxyService.this.mShellInterface.onOverviewHidden(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onOverviewShown$15(int i) {
            int size = ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).size();
            while (true) {
                size--;
                LauncherProxyService launcherProxyService = LauncherProxyService.this;
                if (size < 0) {
                    launcherProxyService.mShellInterface.onOverviewShown(i);
                    return;
                }
                ((LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).onOverviewShown();
            }
        }

        private /* synthetic */ void lambda$onOverviewShownDeprecated$14() {
            for (int size = ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).get(size)).onOverviewShown();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onStatusBarTouchEvent$2(MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 1) {
                LogUtil.i(LogUtil.TAG_QS, "LauncherProxyService", "onStatusBarTouchEvent event.getActionMasked()=" + motionEvent.getActionMasked());
            }
            if (motionEvent.getActionMasked() == 0) {
                OplusSysUiSchedMgr.getInstance().schedForNotificationShadeExpand(true);
                JankUtils.gfxSceneEnd(LauncherProxyService.this.mContext, JankUtils.IGNORE_EXPAND_TYPE);
            } else if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && ((OplusSeparateNotificationAndQSEx) LauncherProxyService.this.mSeparateNotificationAndQSEx.get()).isFullyCollapsed() && (LauncherProxyService.this.mShadeViewControllerLazy.get() instanceof NotificationPanelViewController) && ((NotificationPanelViewController) LauncherProxyService.this.mShadeViewControllerLazy.get()).isFullyCollapsed()) {
                OplusSysUiSchedMgr.getInstance().schedForNotificationShadeExpand(false);
            }
            if (((KeyguardUpdateMonitor) LauncherProxyService.this.mKeyguardUpdateMonitor.get()).mKeyguardShowing) {
                return;
            }
            ((ShadeViewController) LauncherProxyService.this.mShadeViewControllerLazy.get()).handleExternalTouch(motionEvent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStatusBarTrackpadEvent$3(MotionEvent motionEvent) {
            ((ShadeViewController) LauncherProxyService.this.mShadeViewControllerLazy.get()).handleExternalTouch(motionEvent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$setAssistantOverridesRequested$20(int[] iArr) {
            LauncherProxyService launcherProxyService = LauncherProxyService.this;
            for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).setAssistantOverridesRequested(iArr);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setHomeRotationEnabled$10(boolean z) {
            Handler handler = LauncherProxyService.this.mHandler;
            LauncherProxyService$5$$ExternalSyntheticLambda0 launcherProxyService$5$$ExternalSyntheticLambda0 = new LauncherProxyService$5$$ExternalSyntheticLambda0(2);
            launcherProxyService$5$$ExternalSyntheticLambda0.f$0 = this;
            launcherProxyService$5$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            handler.post(launcherProxyService$5$$ExternalSyntheticLambda0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$setHomeRotationEnabled$9(boolean z) {
            LauncherProxyService launcherProxyService = LauncherProxyService.this;
            for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).onHomeRotationEnabled(z);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$setOverrideHomeButtonLongPress$5(long j, float f, boolean z) {
            LauncherProxyService launcherProxyService = LauncherProxyService.this;
            for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).setOverrideHomeButtonLongPress(j, f, z);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$startAssistant$19(Bundle bundle) {
            LauncherProxyService launcherProxyService = LauncherProxyService.this;
            for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).startAssistant(bundle);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startScreenPinning$0(int i) {
            LauncherProxyService.this.mScreenPinningRequest.showPrompt(i, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$stopScreenPinning$1() {
            try {
                ActivityTaskManager.getService().stopSystemLockTaskMode();
            } catch (RemoteException unused) {
                Log.e("LauncherProxyService", "Failed to stop screen pinning");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$toggleNotificationPanel$25() {
            LauncherProxyService.this.mCommandQueue.toggleNotificationsPanel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$toggleQuickSettingsPanel$26() {
            LauncherProxyService.this.mCommandQueue.toggleQuickSettingsPanel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$updateContextualEduStats$7(boolean z, String str) {
            LauncherProxyService.this.updateContextualEduStats(z, GestureType.valueOf(str));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$updateContextualEduStats$8(boolean z, String str) {
            Handler handler = LauncherProxyService.this.mHandler;
            LauncherProxyService$1$$ExternalSyntheticLambda8 launcherProxyService$1$$ExternalSyntheticLambda8 = new LauncherProxyService$1$$ExternalSyntheticLambda8(0);
            launcherProxyService$1$$ExternalSyntheticLambda8.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda8.f$1 = z;
            launcherProxyService$1$$ExternalSyntheticLambda8.f$2 = str;
            VarHandle.storeStoreFence();
            handler.post(launcherProxyService$1$$ExternalSyntheticLambda8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object lambda$verifyCallerAndClearCallingIdentity$28(Runnable runnable) {
            runnable.run();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Boolean lambda$verifyCallerAndClearCallingIdentityPostMain$29(Runnable runnable) {
            return Boolean.valueOf(LauncherProxyService.this.mHandler.post(runnable));
        }

        private boolean sendEvent(int i, int i2, int i3) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            KeyEvent keyEvent = new KeyEvent(jUptimeMillis, jUptimeMillis, i, i2, 0, 0, -1, 0, 72, 257);
            keyEvent.setDisplayId(i3);
            return InputManagerGlobal.getInstance().injectInputEvent(keyEvent, 0);
        }

        private boolean verifyCaller(String str) {
            int identifier = Binder.getCallingUserHandle().getIdentifier();
            LauncherProxyService launcherProxyService = LauncherProxyService.this;
            if (identifier == launcherProxyService.mCurrentBoundedUserId && launcherProxyService.mLauncherProxy != null) {
                return true;
            }
            Log.w("LauncherProxyService", "Launcher called sysui with invalid user: " + identifier + ", reason: " + str);
            return false;
        }

        private <T> T verifyCallerAndClearCallingIdentity(String str, Supplier<T> supplier) {
            if (!verifyCaller(str)) {
                return null;
            }
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return supplier.get();
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        private void verifyCallerAndClearCallingIdentityPostMain(String str, Runnable runnable) {
            LauncherProxyService$1$$ExternalSyntheticLambda12 launcherProxyService$1$$ExternalSyntheticLambda12 = new LauncherProxyService$1$$ExternalSyntheticLambda12();
            launcherProxyService$1$$ExternalSyntheticLambda12.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda12.f$1 = runnable;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentity(str, launcherProxyService$1$$ExternalSyntheticLambda12);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void animateNavBarLongPress(boolean z, boolean z2, long j) {
            LauncherProxyService$1$$ExternalSyntheticLambda13 launcherProxyService$1$$ExternalSyntheticLambda13 = new LauncherProxyService$1$$ExternalSyntheticLambda13();
            launcherProxyService$1$$ExternalSyntheticLambda13.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda13.f$1 = z;
            launcherProxyService$1$$ExternalSyntheticLambda13.f$2 = z2;
            launcherProxyService$1$$ExternalSyntheticLambda13.f$3 = j;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("animateNavBarLongPress", launcherProxyService$1$$ExternalSyntheticLambda13);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void changeBottomGestureAreaRatio(float f) {
            for (int size = ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).get(size)).changeBottomGestureAreaRatio(f);
            }
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void changeMistouchBarVisiablity(boolean z, boolean z2) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void expandNotificationPanel() {
            LauncherProxyService$1$$ExternalSyntheticLambda6 launcherProxyService$1$$ExternalSyntheticLambda6 = new LauncherProxyService$1$$ExternalSyntheticLambda6(2);
            launcherProxyService$1$$ExternalSyntheticLambda6.f$0 = this;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("expandNotificationPanel", launcherProxyService$1$$ExternalSyntheticLambda6);
        }

        @VisibleForTesting
        public void moveShadeWindowIfNeeded(MotionEvent motionEvent) {
            Trace.beginSection("LauncherProxyService#moveShadeWindowIfNeeded");
            LauncherProxyService.this.mDisplayTracker.getDisplay(motionEvent.getDisplayId()).getDisplayInfo(new DisplayInfo());
            LauncherProxyService.this.mShadeExpansionTargetDisplayInteractor.setExpansionIntentForNotificationElement(motionEvent.getDisplayId());
            Trace.endSection();
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyAccessibilityButtonClicked(int i) {
            LauncherProxyService$1$$ExternalSyntheticLambda3 launcherProxyService$1$$ExternalSyntheticLambda3 = new LauncherProxyService$1$$ExternalSyntheticLambda3(3);
            launcherProxyService$1$$ExternalSyntheticLambda3.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentity("notifyAccessibilityButtonClicked", launcherProxyService$1$$ExternalSyntheticLambda3);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyAccessibilityButtonLongClicked() {
            LauncherProxyService$1$$ExternalSyntheticLambda6 launcherProxyService$1$$ExternalSyntheticLambda6 = new LauncherProxyService$1$$ExternalSyntheticLambda6(3);
            launcherProxyService$1$$ExternalSyntheticLambda6.f$0 = this;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentity("notifyAccessibilityButtonLongClicked", launcherProxyService$1$$ExternalSyntheticLambda6);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyAppTransition(Bundle bundle) {
            ((ReceiveLauncherNotifyEx) DependencyEx.sDependency.getDependency(ReceiveLauncherNotifyEx.class)).notifyAppTransition(bundle);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyInjectAllEvent(MotionEvent motionEvent, MotionEvent motionEvent2, List<MotionEvent> list) {
            for (int size = ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).get(size)).notifyInjectAllEvent(motionEvent, motionEvent2, list);
            }
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyInjectEvent(MotionEvent motionEvent, MotionEvent motionEvent2) {
            Log.d("LauncherProxyService", "notifyInjectEvent");
            for (int size = ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).get(size)).notifyInjectEvent(motionEvent, motionEvent2);
            }
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyKeyEvent(int i) {
            for (int size = ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).get(size)).notifyKeyEvent(i);
            }
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyPrioritizedRotation(int i) {
            LauncherProxyService$1$$ExternalSyntheticLambda3 launcherProxyService$1$$ExternalSyntheticLambda3 = new LauncherProxyService$1$$ExternalSyntheticLambda3(1);
            launcherProxyService$1$$ExternalSyntheticLambda3.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("notifyPrioritizedRotation", launcherProxyService$1$$ExternalSyntheticLambda3);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyRecentsButtonPositionChanged(Rect rect) {
            LauncherProxyService$1$$ExternalSyntheticLambda2 launcherProxyService$1$$ExternalSyntheticLambda2 = new LauncherProxyService$1$$ExternalSyntheticLambda2(1);
            launcherProxyService$1$$ExternalSyntheticLambda2.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda2.f$1 = rect;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("notifyRecentsButtonPositionChanged", launcherProxyService$1$$ExternalSyntheticLambda2);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifySwipeToRecentFinished() {
            LauncherProxyService.this.mHandler.post(new LauncherProxyService$1$$ExternalSyntheticLambda9(1));
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyTaskbarAutohideSuspend(boolean z) {
            LauncherProxyService$5$$ExternalSyntheticLambda0 launcherProxyService$5$$ExternalSyntheticLambda0 = new LauncherProxyService$5$$ExternalSyntheticLambda0(1);
            launcherProxyService$5$$ExternalSyntheticLambda0.f$0 = this;
            launcherProxyService$5$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("notifyTaskbarAutohideSuspend", launcherProxyService$5$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyTaskbarStatus(boolean z, boolean z2) {
            LauncherProxyService$1$$ExternalSyntheticLambda1 launcherProxyService$1$$ExternalSyntheticLambda1 = new LauncherProxyService$1$$ExternalSyntheticLambda1();
            launcherProxyService$1$$ExternalSyntheticLambda1.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda1.f$1 = z;
            launcherProxyService$1$$ExternalSyntheticLambda1.f$2 = z2;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("notifyTaskbarStatus", launcherProxyService$1$$ExternalSyntheticLambda1);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onAssistantGestureCompletion(float f) {
            LauncherProxyService$1$$ExternalSyntheticLambda4 launcherProxyService$1$$ExternalSyntheticLambda4 = new LauncherProxyService$1$$ExternalSyntheticLambda4(1);
            launcherProxyService$1$$ExternalSyntheticLambda4.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda4.f$1 = f;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("onAssistantGestureCompletion", launcherProxyService$1$$ExternalSyntheticLambda4);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onAssistantProgress(float f) {
            LauncherProxyService$1$$ExternalSyntheticLambda4 launcherProxyService$1$$ExternalSyntheticLambda4 = new LauncherProxyService$1$$ExternalSyntheticLambda4(0);
            launcherProxyService$1$$ExternalSyntheticLambda4.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda4.f$1 = f;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("onAssistantProgress", launcherProxyService$1$$ExternalSyntheticLambda4);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onBackEvent(@Nullable KeyEvent keyEvent, int i) {
            if (LauncherProxyService.this.mBackAnimation == null || keyEvent == null) {
                onKeyEvent(4, i);
                return;
            }
            if (keyEvent.isCanceled()) {
                Log.d("NoBackGesture", "Cancel back [launcher key event]: " + keyEvent);
            }
            LauncherProxyService.this.mBackAnimation.setTriggerBack(!keyEvent.isCanceled());
            LauncherProxyService.this.mBackAnimation.onBackMotion(0.0f, 0.0f, keyEvent.getAction(), 2, i);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onGetAppIcon(Bitmap bitmap) {
            for (int size = ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).get(size)).getClass();
            }
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onImeSwitcherLongPress() {
            ((InputMethodManager) LauncherProxyService.this.mContext.getSystemService(InputMethodManager.class)).showInputMethodPickerFromSystem(true, 0, LauncherProxyService.this.mDisplayTracker.getDefaultDisplayId());
            LauncherProxyService.this.mUiEventLogger.log(KeyButtonView.NavBarButtonEvent.NAVBAR_IME_SWITCHER_BUTTON_LONGPRESS);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onImeSwitcherPressed() {
            ((InputMethodManager) LauncherProxyService.this.mContext.getSystemService(InputMethodManager.class)).onImeSwitchButtonClickFromSystem(LauncherProxyService.this.mDisplayTracker.getDefaultDisplayId());
            LauncherProxyService.this.mUiEventLogger.log(KeyButtonView.NavBarButtonEvent.NAVBAR_IME_SWITCHER_BUTTON_TAP);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onKeyEvent(int i, int i2) {
            String str = "onKeyEvent " + KeyEvent.keyCodeToString(i) + " displayId=" + i2;
            LauncherProxyService$1$$ExternalSyntheticLambda10 launcherProxyService$1$$ExternalSyntheticLambda10 = new LauncherProxyService$1$$ExternalSyntheticLambda10();
            launcherProxyService$1$$ExternalSyntheticLambda10.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda10.f$1 = i;
            launcherProxyService$1$$ExternalSyntheticLambda10.f$2 = i2;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain(str, launcherProxyService$1$$ExternalSyntheticLambda10);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onLauncherUnlockAnimationEnd() {
            LogUtil.i(LogUtil.TAG_NAVBAR, "LauncherProxyService", "onLauncherUnlockAnimationEnd");
            for (int size = ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                ((LauncherProxyListener) ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).get(size)).onLauncherUnlockAnimationEnd();
            }
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onOverviewHidden(int i) {
            LauncherProxyService$1$$ExternalSyntheticLambda3 launcherProxyService$1$$ExternalSyntheticLambda3 = new LauncherProxyService$1$$ExternalSyntheticLambda3(2);
            launcherProxyService$1$$ExternalSyntheticLambda3.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("onOverviewHidden", launcherProxyService$1$$ExternalSyntheticLambda3);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onOverviewShown(int i) {
            LauncherProxyService$1$$ExternalSyntheticLambda3 launcherProxyService$1$$ExternalSyntheticLambda3 = new LauncherProxyService$1$$ExternalSyntheticLambda3(4);
            launcherProxyService$1$$ExternalSyntheticLambda3.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("onOverviewShown", launcherProxyService$1$$ExternalSyntheticLambda3);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onOverviewShownDeprecated(boolean z) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onStatusBarTouchEvent(MotionEvent motionEvent) {
            moveShadeWindowIfNeeded(motionEvent);
            if (shouldIgnoreEvent(motionEvent)) {
                Log.d("LauncherProxyService", "Ignoring launcher swipe event for legacy shade due to touch event on display without notification shade");
                return;
            }
            LauncherProxyService$1$$ExternalSyntheticLambda20 launcherProxyService$1$$ExternalSyntheticLambda20 = new LauncherProxyService$1$$ExternalSyntheticLambda20(0);
            launcherProxyService$1$$ExternalSyntheticLambda20.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda20.f$1 = motionEvent;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("onStatusBarTouchEvent", launcherProxyService$1$$ExternalSyntheticLambda20);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onStatusBarTrackpadEvent(MotionEvent motionEvent) {
            moveShadeWindowIfNeeded(motionEvent);
            LauncherProxyService$1$$ExternalSyntheticLambda20 launcherProxyService$1$$ExternalSyntheticLambda20 = new LauncherProxyService$1$$ExternalSyntheticLambda20(1);
            launcherProxyService$1$$ExternalSyntheticLambda20.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda20.f$1 = motionEvent;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("onStatusBarTrackpadEvent", launcherProxyService$1$$ExternalSyntheticLambda20);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void setAssistantOverridesRequested(int[] iArr) {
            LauncherProxyService$1$$ExternalSyntheticLambda2 launcherProxyService$1$$ExternalSyntheticLambda2 = new LauncherProxyService$1$$ExternalSyntheticLambda2(2);
            launcherProxyService$1$$ExternalSyntheticLambda2.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda2.f$1 = iArr;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("setAssistantOverridesRequested", launcherProxyService$1$$ExternalSyntheticLambda2);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void setHomeRotationEnabled(boolean z) {
            LauncherProxyService$5$$ExternalSyntheticLambda0 launcherProxyService$5$$ExternalSyntheticLambda0 = new LauncherProxyService$5$$ExternalSyntheticLambda0(3);
            launcherProxyService$5$$ExternalSyntheticLambda0.f$0 = this;
            launcherProxyService$5$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("setHomeRotationEnabled", launcherProxyService$5$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void setOverrideHomeButtonLongPress(long j, float f, boolean z) {
            LauncherProxyService$1$$ExternalSyntheticLambda19 launcherProxyService$1$$ExternalSyntheticLambda19 = new LauncherProxyService$1$$ExternalSyntheticLambda19();
            launcherProxyService$1$$ExternalSyntheticLambda19.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda19.f$1 = j;
            launcherProxyService$1$$ExternalSyntheticLambda19.f$2 = f;
            launcherProxyService$1$$ExternalSyntheticLambda19.f$3 = z;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("setOverrideHomeButtonLongPress", launcherProxyService$1$$ExternalSyntheticLambda19);
        }

        @VisibleForTesting
        public boolean shouldIgnoreEvent(MotionEvent motionEvent) {
            return motionEvent.getDisplayId() != ((Integer) LauncherProxyService.this.mShadeDisplayPolicy.getDisplayId().getValue()).intValue();
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void startAssistant(Bundle bundle) {
            LauncherProxyService$1$$ExternalSyntheticLambda2 launcherProxyService$1$$ExternalSyntheticLambda2 = new LauncherProxyService$1$$ExternalSyntheticLambda2(0);
            launcherProxyService$1$$ExternalSyntheticLambda2.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda2.f$1 = bundle;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("startAssistant", launcherProxyService$1$$ExternalSyntheticLambda2);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void startScreenPinning(int i) {
            LauncherProxyService$1$$ExternalSyntheticLambda3 launcherProxyService$1$$ExternalSyntheticLambda3 = new LauncherProxyService$1$$ExternalSyntheticLambda3(0);
            launcherProxyService$1$$ExternalSyntheticLambda3.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("startScreenPinning", launcherProxyService$1$$ExternalSyntheticLambda3);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void stopScreenPinning() {
            verifyCallerAndClearCallingIdentityPostMain("stopScreenPinning", new LauncherProxyService$1$$ExternalSyntheticLambda9(0));
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void takeScreenshot(ScreenshotRequest screenshotRequest) {
            LauncherProxyService launcherProxyService = LauncherProxyService.this;
            launcherProxyService.mScreenshotHelper.takeScreenshot(screenshotRequest, launcherProxyService.mHandler, (Consumer) null);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void toggleNotificationPanel() {
            LauncherProxyService$1$$ExternalSyntheticLambda6 launcherProxyService$1$$ExternalSyntheticLambda6 = new LauncherProxyService$1$$ExternalSyntheticLambda6(0);
            launcherProxyService$1$$ExternalSyntheticLambda6.f$0 = this;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("toggleNotificationPanel", launcherProxyService$1$$ExternalSyntheticLambda6);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void toggleQuickSettingsPanel() {
            LauncherProxyService$1$$ExternalSyntheticLambda6 launcherProxyService$1$$ExternalSyntheticLambda6 = new LauncherProxyService$1$$ExternalSyntheticLambda6(1);
            launcherProxyService$1$$ExternalSyntheticLambda6.f$0 = this;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("toggleQuickSettingsPanel", launcherProxyService$1$$ExternalSyntheticLambda6);
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void updateContextualEduStats(boolean z, String str) {
            LauncherProxyService$1$$ExternalSyntheticLambda8 launcherProxyService$1$$ExternalSyntheticLambda8 = new LauncherProxyService$1$$ExternalSyntheticLambda8(1);
            launcherProxyService$1$$ExternalSyntheticLambda8.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda8.f$1 = z;
            launcherProxyService$1$$ExternalSyntheticLambda8.f$2 = str;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain("updateContextualEduStats", launcherProxyService$1$$ExternalSyntheticLambda8);
        }

        private void verifyCallerAndClearCallingIdentity(String str, Runnable runnable) {
            LauncherProxyService$1$$ExternalSyntheticLambda0 launcherProxyService$1$$ExternalSyntheticLambda0 = new LauncherProxyService$1$$ExternalSyntheticLambda0();
            launcherProxyService$1$$ExternalSyntheticLambda0.f$0 = runnable;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentity(str, launcherProxyService$1$$ExternalSyntheticLambda0);
        }
    }
}
