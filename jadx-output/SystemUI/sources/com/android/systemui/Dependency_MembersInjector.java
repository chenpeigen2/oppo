package com.android.systemui;

import com.android.systemui.dump.DumpManager;
import dagger.Lazy;
import dagger.MembersInjector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class Dependency_MembersInjector implements MembersInjector {
    public static void injectMActivityStarter(Dependency dependency, Lazy lazy) {
        dependency.mActivityStarter = lazy;
    }

    public static void injectMAmbientStateLazy(Dependency dependency, Lazy lazy) {
        dependency.mAmbientStateLazy = lazy;
    }

    public static void injectMAssistManager(Dependency dependency, Lazy lazy) {
        dependency.mAssistManager = lazy;
    }

    public static void injectMBackgroundExecutor(Dependency dependency, Lazy lazy) {
        dependency.mBackgroundExecutor = lazy;
    }

    public static void injectMBgLooper(Dependency dependency, Lazy lazy) {
        dependency.mBgLooper = lazy;
    }

    public static void injectMBluetoothController(Dependency dependency, Lazy lazy) {
        dependency.mBluetoothController = lazy;
    }

    public static void injectMBroadcastDispatcher(Dependency dependency, Lazy lazy) {
        dependency.mBroadcastDispatcher = lazy;
    }

    public static void injectMCommandQueue(Dependency dependency, Lazy lazy) {
        dependency.mCommandQueue = lazy;
    }

    public static void injectMConfigurationController(Dependency dependency, Lazy lazy) {
        dependency.mConfigurationController = lazy;
    }

    public static void injectMDarkIconDispatcher(Dependency dependency, Lazy lazy) {
        dependency.mDarkIconDispatcher = lazy;
    }

    public static void injectMDeviceProvisionedController(Dependency dependency, Lazy lazy) {
        dependency.mDeviceProvisionedController = lazy;
    }

    public static void injectMDialogTransitionAnimatorLazy(Dependency dependency, Lazy lazy) {
        dependency.mDialogTransitionAnimatorLazy = lazy;
    }

    public static void injectMDispatcherBgExecutor(Dependency dependency, Lazy lazy) {
        dependency.mDispatcherBgExecutor = lazy;
    }

    public static void injectMDumpManager(Dependency dependency, DumpManager dumpManager) {
        dependency.mDumpManager = dumpManager;
    }

    public static void injectMFeatureFlagsLazy(Dependency dependency, Lazy lazy) {
        dependency.mFeatureFlagsLazy = lazy;
    }

    public static void injectMFragmentService(Dependency dependency, Lazy lazy) {
        dependency.mFragmentService = lazy;
    }

    public static void injectMGroupExpansionManagerLazy(Dependency dependency, Lazy lazy) {
        dependency.mGroupExpansionManagerLazy = lazy;
    }

    public static void injectMGroupMembershipManagerLazy(Dependency dependency, Lazy lazy) {
        dependency.mGroupMembershipManagerLazy = lazy;
    }

    public static void injectMKeyguardSecurityModel(Dependency dependency, Lazy lazy) {
        dependency.mKeyguardSecurityModel = lazy;
    }

    public static void injectMKeyguardStateController(Dependency dependency, Lazy lazy) {
        dependency.mKeyguardStateController = lazy;
    }

    public static void injectMKeyguardUpdateMonitor(Dependency dependency, Lazy lazy) {
        dependency.mKeyguardUpdateMonitor = lazy;
    }

    public static void injectMLauncherProxyService(Dependency dependency, Lazy lazy) {
        dependency.mLauncherProxyService = lazy;
    }

    public static void injectMLightBarController(Dependency dependency, Lazy lazy) {
        dependency.mLightBarController = lazy;
    }

    public static void injectMLockscreenSmartspaceControllerLazy(Dependency dependency, Lazy lazy) {
        dependency.mLockscreenSmartspaceControllerLazy = lazy;
    }

    public static void injectMMainExecutor(Dependency dependency, Lazy lazy) {
        dependency.mMainExecutor = lazy;
    }

    public static void injectMMainHandler(Dependency dependency, Lazy lazy) {
        dependency.mMainHandler = lazy;
    }

    public static void injectMMediaDataManager(Dependency dependency, Lazy lazy) {
        dependency.mMediaDataManager = lazy;
    }

    public static void injectMMetricsLogger(Dependency dependency, Lazy lazy) {
        dependency.mMetricsLogger = lazy;
    }

    public static void injectMNavBarModeController(Dependency dependency, Lazy lazy) {
        dependency.mNavBarModeController = lazy;
    }

    public static void injectMNavigationBarController(Dependency dependency, Lazy lazy) {
        dependency.mNavigationBarController = lazy;
    }

    public static void injectMNotificationMediaManager(Dependency dependency, Lazy lazy) {
        dependency.mNotificationMediaManager = lazy;
    }

    public static void injectMNotificationSectionsManagerLazy(Dependency dependency, Lazy lazy) {
        dependency.mNotificationSectionsManagerLazy = lazy;
    }

    public static void injectMNotificationShadeWindowController(Dependency dependency, Lazy lazy) {
        dependency.mNotificationShadeWindowController = lazy;
    }

    public static void injectMNotificationStackScrollLayoutController(Dependency dependency, Lazy lazy) {
        dependency.mNotificationStackScrollLayoutController = lazy;
    }

    public static void injectMPluginManager(Dependency dependency, Lazy lazy) {
        dependency.mPluginManager = lazy;
    }

    public static void injectMPluginPackageConfig(Dependency dependency, Lazy lazy) {
        dependency.mPluginPackageConfig = lazy;
    }

    public static void injectMScreenLifecycle(Dependency dependency, Lazy lazy) {
        dependency.mScreenLifecycle = lazy;
    }

    public static void injectMScreenOffAnimationController(Dependency dependency, Lazy lazy) {
        dependency.mScreenOffAnimationController = lazy;
    }

    public static void injectMSecurityController(Dependency dependency, Lazy lazy) {
        dependency.mSecurityController = lazy;
    }

    public static void injectMStatusBarStateController(Dependency dependency, Lazy lazy) {
        dependency.mStatusBarStateController = lazy;
    }

    public static void injectMStatusBarWindowControllerStoreLazy(Dependency dependency, Lazy lazy) {
        dependency.mStatusBarWindowControllerStoreLazy = lazy;
    }

    public static void injectMSysUIStateDisplaysInteractor(Dependency dependency, Lazy lazy) {
        dependency.mSysUIStateDisplaysInteractor = lazy;
    }

    public static void injectMSysUiStateFlagsContainer(Dependency dependency, Lazy lazy) {
        dependency.mSysUiStateFlagsContainer = lazy;
    }

    public static void injectMSystemUIDialogManagerLazy(Dependency dependency, Lazy lazy) {
        dependency.mSystemUIDialogManagerLazy = lazy;
    }

    public static void injectMTimeTickHandler(Dependency dependency, Lazy lazy) {
        dependency.mTimeTickHandler = lazy;
    }

    public static void injectMTunerService(Dependency dependency, Lazy lazy) {
        dependency.mTunerService = lazy;
    }

    public static void injectMUiEventLogger(Dependency dependency, Lazy lazy) {
        dependency.mUiEventLogger = lazy;
    }

    public static void injectMUiOffloadThread(Dependency dependency, Lazy lazy) {
        dependency.mUiOffloadThread = lazy;
    }

    public static void injectMUserTrackerLazy(Dependency dependency, Lazy lazy) {
        dependency.mUserTrackerLazy = lazy;
    }

    public static void injectMVolumeDialogController(Dependency dependency, Lazy lazy) {
        dependency.mVolumeDialogController = lazy;
    }

    public static void injectMWakefulnessLifecycle(Dependency dependency, Lazy lazy) {
        dependency.mWakefulnessLifecycle = lazy;
    }
}
