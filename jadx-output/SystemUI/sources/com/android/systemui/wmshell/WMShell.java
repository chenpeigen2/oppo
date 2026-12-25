package com.android.systemui.wmshell;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.Looper;
import android.util.Log;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.CoreStartable;
import com.android.systemui.communal.ui.viewmodel.CommunalTransitionViewModel;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.notetask.NoteTaskInitializer;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.wm.shell.desktopmode.api.DesktopMode;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.onehanded.OneHanded;
import com.android.wm.shell.onehanded.OneHandedEventCallback;
import com.android.wm.shell.onehanded.OneHandedTransitionCallback;
import com.android.wm.shell.pip.Pip;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.recents.RecentTasks;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.sysui.ShellInterface;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WMShell implements CoreStartable, CommandQueue.Callbacks {
    public final CommandQueue mCommandQueue;
    public final CommandRegistry mCommandRegistry;
    public final CommunalTransitionViewModel mCommunalTransitionViewModel;
    public final ConfigurationController mConfigurationController;
    public final AnonymousClass1 mConfigurationListener;
    public final Context mContext;
    public final Optional mDesktopModeOptional;
    public final DisplayTracker mDisplayTracker;
    public final JavaAdapter mJavaAdapter;
    public final AnonymousClass2 mKeyguardStateCallback;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    public final NoteTaskInitializer mNoteTaskInitializer;
    public final Optional mOneHandedOptional;
    public final PerDisplayRepository mPerDisplaySysUiStateRepository;
    public final Optional mPipOptional;
    public final Optional mRecentTasksOptional;
    public final ScreenLifecycle mScreenLifecycle;
    public final ShellInterface mShell;
    public final AnonymousClass5 mShellCommand;
    public final Optional mSplitScreenOptional;
    public final Executor mSysUiMainExecutor;
    public final SysUiState mSysUiState;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public AnonymousClass13 mWakefulnessObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.WMShell$1, reason: invalid class name */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            this.this$0.mShell.onConfigurationChanged(configuration);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.WMShell$10, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass10 implements SplitScreen.SplitInvocationListener, OneHandedEventCallback {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.wm.shell.onehanded.OneHandedEventCallback
        public void notifyExpandNotification() {
            Executor executor = this.this$0.mSysUiMainExecutor;
            WMShell$11$$ExternalSyntheticLambda0 wMShell$11$$ExternalSyntheticLambda0 = new WMShell$11$$ExternalSyntheticLambda0(3);
            wMShell$11$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(wMShell$11$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitInvocationListener
        public void onSplitAnimationInvoked(boolean z) {
            WMShell wMShell = this.this$0;
            ((SysUiStateImpl) wMShell.mSysUiState.setFlag(4096L, z)).commitUpdate(wMShell.mDisplayTracker.getDefaultDisplayId());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.WMShell$11, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass11 implements OneHandedTransitionCallback {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
        public final void onStartFinished(Rect rect) {
            Executor executor = this.this$0.mSysUiMainExecutor;
            WMShell$11$$ExternalSyntheticLambda0 wMShell$11$$ExternalSyntheticLambda0 = new WMShell$11$$ExternalSyntheticLambda0(1);
            wMShell$11$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(wMShell$11$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
        public final void onStartTransition(boolean z) {
            Executor executor = this.this$0.mSysUiMainExecutor;
            WMShell$11$$ExternalSyntheticLambda0 wMShell$11$$ExternalSyntheticLambda0 = new WMShell$11$$ExternalSyntheticLambda0(2);
            wMShell$11$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(wMShell$11$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
        public final void onStopFinished(Rect rect) {
            Executor executor = this.this$0.mSysUiMainExecutor;
            WMShell$11$$ExternalSyntheticLambda0 wMShell$11$$ExternalSyntheticLambda0 = new WMShell$11$$ExternalSyntheticLambda0(0);
            wMShell$11$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(wMShell$11$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.WMShell$13, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass13 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ OneHanded val$oneHanded;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedWakingUp() {
            this.val$oneHanded.setLockedDisabled(false, false);
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            OneHanded oneHanded = this.val$oneHanded;
            oneHanded.stopOneHanded();
            oneHanded.setLockedDisabled(true, false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.WMShell$14, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass14 implements ScreenLifecycle.Observer {
        public /* synthetic */ OneHanded val$oneHanded;

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurningOff() {
            this.val$oneHanded.stopOneHanded(7);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.WMShell$15, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass15 implements CommandQueue.Callbacks {
        public /* synthetic */ WMShell this$0;
        public /* synthetic */ OneHanded val$oneHanded;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void onCameraLaunchGestureDetected(int i) {
            this.val$oneHanded.stopOneHanded();
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
            super.setBiometricContextListener(iBiometricContextListener);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void setImeWindowStatus(int i, int i2, int i3, boolean z) {
            if (i != this.this$0.mDisplayTracker.getDefaultDisplayId() || (i2 & 2) == 0) {
                return;
            }
            this.val$oneHanded.stopOneHanded(3);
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
    /* renamed from: com.android.systemui.wmshell.WMShell$16, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass16 implements DesktopRepository.DeskChangeListener {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
        public final void onActiveDeskChanged(int i, int i2, int i3) {
            SysUiState sysUiState = (SysUiState) this.this$0.mPerDisplaySysUiStateRepository.get(i);
            if (sysUiState == null) {
                return;
            }
            boolean z = i2 != -1 && i3 == -1;
            boolean z2 = i2 == -1 && i3 != -1;
            if (z) {
                sysUiState.setFlag(67108864L, true).commitUpdate();
            } else if (z2) {
                sysUiState.setFlag(67108864L, false).commitUpdate();
            }
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
        public final void onCanCreateDesksChanged(boolean z) {
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
        public final void onDeskAdded(int i, int i2) {
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
        public final void onDeskRemoved(int i, int i2) {
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
        public final void onTaskAppearingInDesk(int i, int i2, int i3) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.WMShell$17, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass17 implements CommandQueue.Callbacks {
        public /* synthetic */ DesktopMode val$desktopMode;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void moveFocusedTaskToDesktop(int i) {
            this.val$desktopMode.moveFocusedTaskToDesktop(i, DesktopModeTransitionSource.KEYBOARD_SHORTCUT);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void moveFocusedTaskToFullscreen(int i) {
            this.val$desktopMode.moveFocusedTaskToFullscreen(i, DesktopModeTransitionSource.KEYBOARD_SHORTCUT);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void moveFocusedTaskToStageSplit(int i, boolean z) {
            this.val$desktopMode.moveFocusedTaskToStageSplit(i, z);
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
    /* renamed from: com.android.systemui.wmshell.WMShell$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements KeyguardStateController.Callback {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            WMShell wMShell = this.this$0;
            ShellInterface shellInterface = wMShell.mShell;
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) wMShell.mKeyguardStateController;
            shellInterface.onKeyguardVisibilityChanged(keyguardStateControllerImpl.mShowing, keyguardStateControllerImpl.mOccluded, ((KeyguardUnlockAnimationController) keyguardStateControllerImpl.mUnlockAnimationControllerLazy.get()).isAnimatingBetweenKeyguardAndSurfaceBehind());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.WMShell$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass3 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardDismissAnimationFinished() {
            this.this$0.mShell.onKeyguardDismissAnimationFinished();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.WMShell$5, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass5 implements Command {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.systemui.statusbar.commandline.Command
        public final void execute(PrintWriter printWriter, List list) {
            ArrayList arrayList = new ArrayList(list);
            arrayList.add(0, "WMShell");
            Log.d("WMShell", "Command with args: " + String.join(", ", arrayList));
            if (this.this$0.mShell.handleCommand((String[]) arrayList.toArray(new String[0]), printWriter)) {
                return;
            }
            printWriter.println("Invalid wm shell command: " + String.join(", ", list));
        }

        @Override // com.android.systemui.statusbar.commandline.Command
        public final void help(PrintWriter printWriter) {
            this.this$0.mShell.handleCommand(new String[]{"WMShell", "help"}, printWriter);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.WMShell$6, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass6 implements CommandQueue.Callbacks {
        public /* synthetic */ Pip val$pip;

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

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void showPictureInPictureMenu() {
            this.val$pip.showPictureInPictureMenu();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.WMShell$7, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass7 implements PipTransitionController.PipTransitionCallback {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
        public final void onPipTransitionCanceled(int i) {
        }

        @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
        public final void onPipTransitionFinished(int i) {
            Log.d("WMShell", "Reset disable_gesture_pip_animating on transition finish");
            this.this$0.mSysUiState.setFlag(17179869184L, false).commitUpdate();
        }

        @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
        public final void onPipTransitionStarted(int i, Rect rect) {
            Log.d("WMShell", "Set disable_gesture_pip_animating on transition start");
            this.this$0.mSysUiState.setFlag(17179869184L, true).commitUpdate();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.WMShell$8, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass8 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ SplitScreen val$splitScreen;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            this.val$splitScreen.onStartedGoingToSleep();
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            this.val$splitScreen.onStartedWakingUp();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.WMShell$9, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass9 implements CommandQueue.Callbacks {
        public /* synthetic */ SplitScreen val$splitScreen;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void moveFocusedTaskToFullscreen(int i) {
            this.val$splitScreen.goToFullscreenFromSplit();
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
        public void setSplitscreenFocus(boolean z) {
            this.val$splitScreen.setSplitscreenFocus(z);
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

    public WMShell(Context context, ShellInterface shellInterface, Optional<Pip> optional, Optional<SplitScreen> optional2, Optional<OneHanded> optional3, Optional<DesktopMode> optional4, Optional<RecentTasks> optional5, CommandQueue commandQueue, CommandRegistry commandRegistry, ConfigurationController configurationController, KeyguardStateController keyguardStateController, KeyguardUpdateMonitor keyguardUpdateMonitor, ScreenLifecycle screenLifecycle, SysUiState sysUiState, WakefulnessLifecycle wakefulnessLifecycle, UserTracker userTracker, DisplayTracker displayTracker, NoteTaskInitializer noteTaskInitializer, CommunalTransitionViewModel communalTransitionViewModel, JavaAdapter javaAdapter, Executor executor, PerDisplayRepository perDisplayRepository) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardStateCallback = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateMonitorCallback = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mShellCommand = anonymousClass5;
        this.mContext = context;
        this.mShell = shellInterface;
        this.mCommandQueue = commandQueue;
        this.mCommandRegistry = commandRegistry;
        this.mConfigurationController = configurationController;
        this.mKeyguardStateController = keyguardStateController;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mScreenLifecycle = screenLifecycle;
        this.mSysUiState = sysUiState;
        this.mPipOptional = optional;
        this.mSplitScreenOptional = optional2;
        this.mOneHandedOptional = optional3;
        this.mDesktopModeOptional = optional4;
        this.mRecentTasksOptional = optional5;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mUserTracker = userTracker;
        this.mDisplayTracker = displayTracker;
        this.mNoteTaskInitializer = noteTaskInitializer;
        this.mCommunalTransitionViewModel = communalTransitionViewModel;
        this.mJavaAdapter = javaAdapter;
        this.mSysUiMainExecutor = executor;
        this.mPerDisplaySysUiStateRepository = perDisplayRepository;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        Log.d("WMShell", "Dumping with args: " + String.join(", ", strArr));
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return;
        }
        if (strArr[0].equals("dependency")) {
            strArr = (String[]) Arrays.copyOfRange(strArr, 1, strArr.length);
        }
        ShellInterface shellInterface = this.mShell;
        if (shellInterface.handleCommand(strArr, printWriter)) {
            return;
        }
        shellInterface.dump(printWriter);
    }

    @VisibleForTesting
    public void initOneHanded(OneHanded oneHanded) {
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        anonymousClass11.this$0 = this;
        VarHandle.storeStoreFence();
        oneHanded.registerTransitionCallback(anonymousClass11);
        AnonymousClass10 anonymousClass10 = new AnonymousClass10();
        anonymousClass10.this$0 = this;
        VarHandle.storeStoreFence();
        oneHanded.registerEventCallback(anonymousClass10);
        AnonymousClass13 anonymousClass13 = new AnonymousClass13();
        anonymousClass13.val$oneHanded = oneHanded;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = anonymousClass13;
        this.mWakefulnessLifecycle.mObservers.add(anonymousClass13);
        AnonymousClass14 anonymousClass14 = new AnonymousClass14();
        anonymousClass14.val$oneHanded = oneHanded;
        VarHandle.storeStoreFence();
        this.mScreenLifecycle.mObservers.add(anonymousClass14);
        AnonymousClass15 anonymousClass15 = new AnonymousClass15();
        anonymousClass15.this$0 = this;
        anonymousClass15.val$oneHanded = oneHanded;
        VarHandle.storeStoreFence();
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) anonymousClass15);
    }

    @VisibleForTesting
    public void initPip(Pip pip) {
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.val$pip = pip;
        VarHandle.storeStoreFence();
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) anonymousClass6);
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        pip.registerPipTransitionCallback(anonymousClass7, this.mSysUiMainExecutor);
        Executor executor = this.mSysUiMainExecutor;
        WMShell$$ExternalSyntheticLambda0 wMShell$$ExternalSyntheticLambda0 = new WMShell$$ExternalSyntheticLambda0(0);
        wMShell$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        pip.addOnIsInPipStateChangedListener(executor, wMShell$$ExternalSyntheticLambda0);
        WMShell$$ExternalSyntheticLambda1 wMShell$$ExternalSyntheticLambda1 = new WMShell$$ExternalSyntheticLambda1();
        wMShell$$ExternalSyntheticLambda1.f$0 = this;
        wMShell$$ExternalSyntheticLambda1.f$1 = pip;
        VarHandle.storeStoreFence();
        this.mSysUiState.addCallback(wMShell$$ExternalSyntheticLambda1);
    }

    @VisibleForTesting
    public void initRecentTasks(RecentTasks recentTasks) {
        Executor executor = this.mSysUiMainExecutor;
        CommandQueue commandQueue = this.mCommandQueue;
        Objects.requireNonNull(commandQueue);
        WMShell$$ExternalSyntheticLambda2 wMShell$$ExternalSyntheticLambda2 = new WMShell$$ExternalSyntheticLambda2(0);
        wMShell$$ExternalSyntheticLambda2.f$0 = commandQueue;
        VarHandle.storeStoreFence();
        recentTasks.addAnimationStateListener(executor, wMShell$$ExternalSyntheticLambda2);
        Flow recentsBackgroundColor = this.mCommunalTransitionViewModel.getRecentsBackgroundColor();
        WMShell$$ExternalSyntheticLambda2 wMShell$$ExternalSyntheticLambda22 = new WMShell$$ExternalSyntheticLambda2(1);
        wMShell$$ExternalSyntheticLambda22.f$0 = recentTasks;
        VarHandle.storeStoreFence();
        this.mJavaAdapter.alwaysCollectFlow(recentsBackgroundColor, wMShell$$ExternalSyntheticLambda22);
    }

    @VisibleForTesting
    public void initSplitScreen(SplitScreen splitScreen) {
        AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        anonymousClass8.val$splitScreen = splitScreen;
        VarHandle.storeStoreFence();
        this.mWakefulnessLifecycle.mObservers.add(anonymousClass8);
        AnonymousClass9 anonymousClass9 = new AnonymousClass9();
        anonymousClass9.val$splitScreen = splitScreen;
        VarHandle.storeStoreFence();
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) anonymousClass9);
        AnonymousClass10 anonymousClass10 = new AnonymousClass10();
        anonymousClass10.this$0 = this;
        VarHandle.storeStoreFence();
        splitScreen.registerSplitAnimationListener(anonymousClass10, this.mSysUiMainExecutor);
    }

    @Override // com.android.systemui.CoreStartable
    public final boolean isDumpCritical() {
        return false;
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

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mShell.onConfigurationChanged(this.mContext.getResources().getConfiguration());
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) this.mKeyguardStateCallback);
        this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateMonitorCallback);
        UserTracker.Callback callback = this.mUserChangedCallback;
        Executor mainExecutor = this.mContext.getMainExecutor();
        UserTracker userTracker = this.mUserTracker;
        userTracker.addCallback(callback, mainExecutor);
        this.mUserChangedCallback.onUserChanged(userTracker.getUserId(), this.mContext.createContextAsUser(userTracker.getUserHandle(), 0));
        this.mUserChangedCallback.onProfilesChanged(userTracker.getUserProfiles());
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
        WMShell$$ExternalSyntheticLambda4 wMShell$$ExternalSyntheticLambda4 = new WMShell$$ExternalSyntheticLambda4();
        wMShell$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCommandRegistry.registerCommand("wmshell-passthrough", wMShell$$ExternalSyntheticLambda4);
        Optional optional = this.mPipOptional;
        WMShell$$ExternalSyntheticLambda0 wMShell$$ExternalSyntheticLambda0 = new WMShell$$ExternalSyntheticLambda0(1);
        wMShell$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(wMShell$$ExternalSyntheticLambda0);
        Optional optional2 = this.mSplitScreenOptional;
        WMShell$$ExternalSyntheticLambda0 wMShell$$ExternalSyntheticLambda02 = new WMShell$$ExternalSyntheticLambda0(2);
        wMShell$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        optional2.ifPresent(wMShell$$ExternalSyntheticLambda02);
        Optional optional3 = this.mOneHandedOptional;
        WMShell$$ExternalSyntheticLambda0 wMShell$$ExternalSyntheticLambda03 = new WMShell$$ExternalSyntheticLambda0(3);
        wMShell$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        optional3.ifPresent(wMShell$$ExternalSyntheticLambda03);
        Optional optional4 = this.mDesktopModeOptional;
        WMShell$$ExternalSyntheticLambda0 wMShell$$ExternalSyntheticLambda04 = new WMShell$$ExternalSyntheticLambda0(4);
        wMShell$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        optional4.ifPresent(wMShell$$ExternalSyntheticLambda04);
        Optional optional5 = this.mRecentTasksOptional;
        WMShell$$ExternalSyntheticLambda0 wMShell$$ExternalSyntheticLambda05 = new WMShell$$ExternalSyntheticLambda0(5);
        wMShell$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        optional5.ifPresent(wMShell$$ExternalSyntheticLambda05);
        this.mNoteTaskInitializer.initialize();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.WMShell$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass4 implements UserTracker.Callback {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onProfilesChanged(List list) {
            this.this$0.mShell.onUserProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            this.this$0.mShell.onUserChanged(i, context);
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
}
