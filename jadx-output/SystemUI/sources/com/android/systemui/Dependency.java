package com.android.systemui;

import android.annotation.Nullable;
import android.util.ArrayMap;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.util.Preconditions;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.fragments.FragmentService;
import com.android.systemui.tuner.TunerActivity$$ExternalSyntheticLambda2;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class Dependency {
    public static Dependency sDependency;
    Lazy mActivityStarter;
    Lazy mAmbientStateLazy;
    Lazy mAssistManager;
    Lazy mBackgroundExecutor;
    Lazy mBgLooper;
    Lazy mBluetoothController;
    Lazy mBroadcastDispatcher;
    Lazy mCommandQueue;
    Lazy mConfigurationController;
    Lazy mDarkIconDispatcher;
    Lazy mDeviceProvisionedController;
    Lazy mDialogTransitionAnimatorLazy;
    Lazy mDispatcherBgExecutor;
    DumpManager mDumpManager;
    Lazy mFeatureFlagsLazy;
    Lazy mFragmentService;
    Lazy mGroupExpansionManagerLazy;
    Lazy mGroupMembershipManagerLazy;
    Lazy mKeyguardSecurityModel;
    Lazy mKeyguardStateController;
    Lazy mKeyguardUpdateMonitor;
    Lazy mLauncherProxyService;
    Lazy mLightBarController;
    Lazy mLockscreenSmartspaceControllerLazy;
    Lazy mMainExecutor;
    Lazy mMainHandler;
    Lazy mMediaDataManager;
    Lazy mMetricsLogger;
    Lazy mNavBarModeController;
    Lazy mNavigationBarController;
    Lazy mNotificationMediaManager;
    Lazy mNotificationSectionsManagerLazy;
    Lazy mNotificationShadeWindowController;
    Lazy mNotificationStackScrollLayoutController;
    Lazy mPluginManager;
    Lazy mPluginPackageConfig;
    Lazy mScreenLifecycle;
    Lazy mScreenOffAnimationController;
    Lazy mSecurityController;
    Lazy mStatusBarStateController;
    Lazy mStatusBarWindowControllerStoreLazy;
    Lazy mSysUIStateDisplaysInteractor;
    Lazy mSysUiStateFlagsContainer;
    Lazy mSystemUIDialogManagerLazy;
    Lazy mTimeTickHandler;
    Lazy mTunerService;
    Lazy mUiEventLogger;
    Lazy mUiOffloadThread;
    Lazy mUserTrackerLazy;

    @Nullable
    Lazy mVolumeDialogController;
    Lazy mWakefulnessLifecycle;
    public static final DependencyKey BG_LOOPER = new DependencyKey("background_looper");
    public static final DependencyKey TIME_TICK_HANDLER = new DependencyKey("time_tick_handler");
    public static final DependencyKey MAIN_HANDLER = new DependencyKey("main_handler");
    public static final DependencyKey MAIN_EXECUTOR = new DependencyKey("main_executor");
    public static final DependencyKey BACKGROUND_EXECUTOR = new DependencyKey("background_executor");
    public static final DependencyKey DISPATCHER_BACKGROUND_EXECUTOR = new DependencyKey("dispatcher_bg_executor");
    public final ArrayMap mDependencies = new ArrayMap();
    public final ArrayMap mProviders = new ArrayMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class DependencyKey {
        public final String mDisplayName;

        public DependencyKey(String str) {
            this.mDisplayName = str;
        }

        public final String toString() {
            return this.mDisplayName;
        }
    }

    public static void destroy(TunerActivity$$ExternalSyntheticLambda2 tunerActivity$$ExternalSyntheticLambda2) {
        Dependency dependency = sDependency;
        synchronized (dependency) {
            try {
                Object objRemove = dependency.mDependencies.remove(FragmentService.class);
                if (objRemove instanceof Dumpable) {
                    dependency.mDumpManager.unregisterDumpable(objRemove.getClass().getName());
                }
                if (objRemove != null) {
                    tunerActivity$$ExternalSyntheticLambda2.accept(objRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @VisibleForTesting
    public static void setInstance(Dependency dependency) {
        sDependency = dependency;
    }

    @VisibleForTesting
    public <T> T createDependency(Object obj) {
        Preconditions.checkArgument((obj instanceof DependencyKey) || (obj instanceof Class));
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda0 = (Dependency$$ExternalSyntheticLambda0) this.mProviders.get(obj);
        if (dependency$$ExternalSyntheticLambda0 != null) {
            return (T) dependency$$ExternalSyntheticLambda0.f$0.get();
        }
        StringBuilder sb = new StringBuilder("Unsupported dependency ");
        sb.append(obj);
        int size = this.mProviders.size();
        sb.append(". ");
        sb.append(size);
        sb.append(" providers known.");
        throw new IllegalArgumentException(sb.toString());
    }

    public final synchronized Object getDependencyInner(Object obj) {
        Object objCreateDependency;
        objCreateDependency = this.mDependencies.get(obj);
        if (objCreateDependency == null) {
            objCreateDependency = createDependency(obj);
            this.mDependencies.put(obj, objCreateDependency);
        }
        return objCreateDependency;
    }
}
