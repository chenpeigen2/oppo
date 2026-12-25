package com.android.systemui;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.ArrayMap;
import android.util.Log;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.common.domain.interactor.SysUIStateDisplaysInteractor;
import com.android.systemui.dagger.GlobalRootComponent;
import com.android.systemui.dagger.SysUIComponent;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.fragments.FragmentService;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.model.SysUiState;
import com.android.systemui.navigationbar.NavigationBarController;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.plugins.PackageConfig;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManager;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManager;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.NotificationSectionsManager;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.LightBarController;
import com.android.systemui.statusbar.phone.ScreenOffAnimationController;
import com.android.systemui.statusbar.phone.SystemUIDialogManager;
import com.android.systemui.statusbar.policy.BluetoothController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.SecurityController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.InitializationChecker;
import com.android.wm.shell.dagger.WMComponent;
import com.android.wm.shell.dagger.WMShellConcurrencyModule;
import com.android.wm.shell.keyguard.KeyguardTransitions;
import com.android.wm.shell.shared.ShellTransitions;
import com.android.wm.shell.sysui.ShellInterface;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SystemUIInitializer {
    private static final String TAG = "SystemUIFactory";
    private final Context mContext;
    private InitializationChecker mInitializationChecker;
    private GlobalRootComponent mRootComponent;
    private SysUIComponent mSysUIComponent;
    private WMComponent mWMComponent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.SystemUIInitializer$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements KeyguardTransitions {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.SystemUIInitializer$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements ShellTransitions {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.SystemUIInitializer$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 implements ShellInterface {
    }

    public static /* synthetic */ void $r8$lambda$QYvDnW0XyzgDh_C_u5znA3aE5Nk(SystemUIInitializer systemUIInitializer, WMComponent.Builder builder, HandlerThread handlerThread) {
        builder.setShellMainThread(handlerThread);
        systemUIInitializer.mWMComponent = builder.build();
    }

    public SystemUIInitializer(Context context) {
        this.mContext = context;
    }

    private void setupWmComponent(Context context) {
        WMComponent.Builder wMComponentBuilder = this.mRootComponent.getWMComponentBuilder();
        if (!this.mInitializationChecker.initializeComponents() || !WMShellConcurrencyModule.enableShellMainThread(context)) {
            this.mWMComponent = wMComponentBuilder.build();
            return;
        }
        HandlerThread handlerThreadCreateShellMainThread = WMShellConcurrencyModule.createShellMainThread();
        handlerThreadCreateShellMainThread.start();
        Handler handlerCreateAsync = Handler.createAsync(handlerThreadCreateShellMainThread.getLooper());
        SystemUIInitializer$$ExternalSyntheticLambda0 systemUIInitializer$$ExternalSyntheticLambda0 = new SystemUIInitializer$$ExternalSyntheticLambda0();
        systemUIInitializer$$ExternalSyntheticLambda0.f$0 = this;
        systemUIInitializer$$ExternalSyntheticLambda0.f$1 = wMComponentBuilder;
        systemUIInitializer$$ExternalSyntheticLambda0.f$2 = handlerThreadCreateShellMainThread;
        VarHandle.storeStoreFence();
        if (handlerCreateAsync.runWithScissors(systemUIInitializer$$ExternalSyntheticLambda0, 5000L)) {
            return;
        }
        Log.w(TAG, "Failed to initialize WMComponent");
        throw new RuntimeException();
    }

    public abstract GlobalRootComponent.Builder getGlobalRootComponentBuilder();

    public GlobalRootComponent getRootComponent() {
        return this.mRootComponent;
    }

    public SysUIComponent getSysUIComponent() {
        return this.mSysUIComponent;
    }

    public String getVendorComponent(Resources resources) {
        return resources.getString(R.string.config_systemUIVendorServiceComponent);
    }

    public WMComponent getWMComponent() {
        return this.mWMComponent;
    }

    public void init(boolean z) {
        SysUIComponent.Builder scrollToTop;
        GlobalRootComponent globalRootComponentBuild = getGlobalRootComponentBuilder().context(this.mContext).instrumentationTest(z).build();
        this.mRootComponent = globalRootComponentBuild;
        InitializationChecker initializationChecker = globalRootComponentBuild.getInitializationChecker();
        this.mInitializationChecker = initializationChecker;
        boolean zInitializeComponents = initializationChecker.initializeComponents();
        setupWmComponent(this.mContext);
        SysUIComponent.Builder sysUIComponent = this.mRootComponent.getSysUIComponent();
        WMComponent wMComponent = this.mWMComponent;
        if (zInitializeComponents) {
            scrollToTop = prepareSysUIComponentBuilder(sysUIComponent, wMComponent).setShell(this.mWMComponent.getShell()).setPip(this.mWMComponent.getPip()).setSplitScreen(this.mWMComponent.getSplitScreen()).setOneHanded(this.mWMComponent.getOneHanded()).setBubbles(this.mWMComponent.getBubbles()).setTaskViewFactory(this.mWMComponent.getTaskViewFactory()).setShellTransitions(this.mWMComponent.getShellTransitions()).setKeyguardTransitions(this.mWMComponent.getKeyguardTransitions()).setStartingSurface(this.mWMComponent.getStartingSurface()).setDisplayAreaHelper(this.mWMComponent.getDisplayAreaHelper()).setRecentTasks(this.mWMComponent.getRecentTasks()).setBackAnimation(this.mWMComponent.getBackAnimation()).setDesktopMode(this.mWMComponent.getDesktopMode()).setAppZoomOut(this.mWMComponent.getAppZoomOut()).setAppHandles(this.mWMComponent.getAppHandles()).setScrollToTop(this.mWMComponent.getScrollToTop());
            this.mWMComponent.init();
        } else {
            scrollToTop = prepareSysUIComponentBuilder(sysUIComponent, wMComponent).setShell(new AnonymousClass3()).setPip(Optional.ofNullable(null)).setSplitScreen(Optional.ofNullable(null)).setOneHanded(Optional.ofNullable(null)).setBubbles(Optional.ofNullable(null)).setTaskViewFactory(Optional.ofNullable(null)).setShellTransitions(new AnonymousClass2()).setKeyguardTransitions(new AnonymousClass1()).setDisplayAreaHelper(Optional.ofNullable(null)).setRecentTasks(Optional.ofNullable(null)).setStartingSurface(Optional.ofNullable(null)).setBackAnimation(Optional.ofNullable(null)).setDesktopMode(Optional.ofNullable(null)).setAppZoomOut(Optional.ofNullable(null)).setAppHandles(Optional.ofNullable(null)).setScrollToTop(Optional.ofNullable(null));
        }
        SysUIComponent sysUIComponentBuild = scrollToTop.build();
        this.mSysUIComponent = sysUIComponentBuild;
        Dependency dependencyCreateDependency = sysUIComponentBuild.createDependency();
        ArrayMap arrayMap = dependencyCreateDependency.mProviders;
        Lazy lazy = dependencyCreateDependency.mTimeTickHandler;
        Objects.requireNonNull(lazy);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda0 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda0.f$0 = lazy;
        VarHandle.storeStoreFence();
        arrayMap.put(Dependency.TIME_TICK_HANDLER, dependency$$ExternalSyntheticLambda0);
        ArrayMap arrayMap2 = dependencyCreateDependency.mProviders;
        Lazy lazy2 = dependencyCreateDependency.mBgLooper;
        Objects.requireNonNull(lazy2);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda02 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda02.f$0 = lazy2;
        VarHandle.storeStoreFence();
        arrayMap2.put(Dependency.BG_LOOPER, dependency$$ExternalSyntheticLambda02);
        ArrayMap arrayMap3 = dependencyCreateDependency.mProviders;
        Lazy lazy3 = dependencyCreateDependency.mMainHandler;
        Objects.requireNonNull(lazy3);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda03 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda03.f$0 = lazy3;
        VarHandle.storeStoreFence();
        arrayMap3.put(Dependency.MAIN_HANDLER, dependency$$ExternalSyntheticLambda03);
        ArrayMap arrayMap4 = dependencyCreateDependency.mProviders;
        Lazy lazy4 = dependencyCreateDependency.mMainExecutor;
        Objects.requireNonNull(lazy4);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda04 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda04.f$0 = lazy4;
        VarHandle.storeStoreFence();
        arrayMap4.put(Dependency.MAIN_EXECUTOR, dependency$$ExternalSyntheticLambda04);
        ArrayMap arrayMap5 = dependencyCreateDependency.mProviders;
        Lazy lazy5 = dependencyCreateDependency.mBackgroundExecutor;
        Objects.requireNonNull(lazy5);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda05 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda05.f$0 = lazy5;
        VarHandle.storeStoreFence();
        arrayMap5.put(Dependency.BACKGROUND_EXECUTOR, dependency$$ExternalSyntheticLambda05);
        ArrayMap arrayMap6 = dependencyCreateDependency.mProviders;
        Lazy lazy6 = dependencyCreateDependency.mDispatcherBgExecutor;
        Objects.requireNonNull(lazy6);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda06 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda06.f$0 = lazy6;
        VarHandle.storeStoreFence();
        arrayMap6.put(Dependency.DISPATCHER_BACKGROUND_EXECUTOR, dependency$$ExternalSyntheticLambda06);
        ArrayMap arrayMap7 = dependencyCreateDependency.mProviders;
        Lazy lazy7 = dependencyCreateDependency.mActivityStarter;
        Objects.requireNonNull(lazy7);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda07 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda07.f$0 = lazy7;
        VarHandle.storeStoreFence();
        arrayMap7.put(ActivityStarter.class, dependency$$ExternalSyntheticLambda07);
        ArrayMap arrayMap8 = dependencyCreateDependency.mProviders;
        Lazy lazy8 = dependencyCreateDependency.mBroadcastDispatcher;
        Objects.requireNonNull(lazy8);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda08 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda08.f$0 = lazy8;
        VarHandle.storeStoreFence();
        arrayMap8.put(BroadcastDispatcher.class, dependency$$ExternalSyntheticLambda08);
        ArrayMap arrayMap9 = dependencyCreateDependency.mProviders;
        Lazy lazy9 = dependencyCreateDependency.mBluetoothController;
        Objects.requireNonNull(lazy9);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda09 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda09.f$0 = lazy9;
        VarHandle.storeStoreFence();
        arrayMap9.put(BluetoothController.class, dependency$$ExternalSyntheticLambda09);
        ArrayMap arrayMap10 = dependencyCreateDependency.mProviders;
        Lazy lazy10 = dependencyCreateDependency.mKeyguardUpdateMonitor;
        Objects.requireNonNull(lazy10);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda010 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda010.f$0 = lazy10;
        VarHandle.storeStoreFence();
        arrayMap10.put(KeyguardUpdateMonitor.class, dependency$$ExternalSyntheticLambda010);
        ArrayMap arrayMap11 = dependencyCreateDependency.mProviders;
        Lazy lazy11 = dependencyCreateDependency.mDeviceProvisionedController;
        Objects.requireNonNull(lazy11);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda011 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda011.f$0 = lazy11;
        VarHandle.storeStoreFence();
        arrayMap11.put(DeviceProvisionedController.class, dependency$$ExternalSyntheticLambda011);
        ArrayMap arrayMap12 = dependencyCreateDependency.mProviders;
        Lazy lazy12 = dependencyCreateDependency.mPluginManager;
        Objects.requireNonNull(lazy12);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda012 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda012.f$0 = lazy12;
        VarHandle.storeStoreFence();
        arrayMap12.put(PluginManager.class, dependency$$ExternalSyntheticLambda012);
        ArrayMap arrayMap13 = dependencyCreateDependency.mProviders;
        Lazy lazy13 = dependencyCreateDependency.mPluginPackageConfig;
        Objects.requireNonNull(lazy13);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda013 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda013.f$0 = lazy13;
        VarHandle.storeStoreFence();
        arrayMap13.put(PackageConfig.class, dependency$$ExternalSyntheticLambda013);
        ArrayMap arrayMap14 = dependencyCreateDependency.mProviders;
        Lazy lazy14 = dependencyCreateDependency.mAssistManager;
        Objects.requireNonNull(lazy14);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda014 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda014.f$0 = lazy14;
        VarHandle.storeStoreFence();
        arrayMap14.put(AssistManager.class, dependency$$ExternalSyntheticLambda014);
        ArrayMap arrayMap15 = dependencyCreateDependency.mProviders;
        Lazy lazy15 = dependencyCreateDependency.mTunerService;
        Objects.requireNonNull(lazy15);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda015 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda015.f$0 = lazy15;
        VarHandle.storeStoreFence();
        arrayMap15.put(TunerService.class, dependency$$ExternalSyntheticLambda015);
        ArrayMap arrayMap16 = dependencyCreateDependency.mProviders;
        Lazy lazy16 = dependencyCreateDependency.mDarkIconDispatcher;
        Objects.requireNonNull(lazy16);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda016 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda016.f$0 = lazy16;
        VarHandle.storeStoreFence();
        arrayMap16.put(DarkIconDispatcher.class, dependency$$ExternalSyntheticLambda016);
        ArrayMap arrayMap17 = dependencyCreateDependency.mProviders;
        Lazy lazy17 = dependencyCreateDependency.mFragmentService;
        Objects.requireNonNull(lazy17);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda017 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda017.f$0 = lazy17;
        VarHandle.storeStoreFence();
        arrayMap17.put(FragmentService.class, dependency$$ExternalSyntheticLambda017);
        ArrayMap arrayMap18 = dependencyCreateDependency.mProviders;
        Lazy lazy18 = dependencyCreateDependency.mVolumeDialogController;
        Objects.requireNonNull(lazy18);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda018 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda018.f$0 = lazy18;
        VarHandle.storeStoreFence();
        arrayMap18.put(VolumeDialogController.class, dependency$$ExternalSyntheticLambda018);
        ArrayMap arrayMap19 = dependencyCreateDependency.mProviders;
        Lazy lazy19 = dependencyCreateDependency.mMetricsLogger;
        Objects.requireNonNull(lazy19);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda019 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda019.f$0 = lazy19;
        VarHandle.storeStoreFence();
        arrayMap19.put(MetricsLogger.class, dependency$$ExternalSyntheticLambda019);
        ArrayMap arrayMap20 = dependencyCreateDependency.mProviders;
        Lazy lazy20 = dependencyCreateDependency.mUiOffloadThread;
        Objects.requireNonNull(lazy20);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda020 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda020.f$0 = lazy20;
        VarHandle.storeStoreFence();
        arrayMap20.put(UiOffloadThread.class, dependency$$ExternalSyntheticLambda020);
        ArrayMap arrayMap21 = dependencyCreateDependency.mProviders;
        Lazy lazy21 = dependencyCreateDependency.mLightBarController;
        Objects.requireNonNull(lazy21);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda021 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda021.f$0 = lazy21;
        VarHandle.storeStoreFence();
        arrayMap21.put(LightBarController.class, dependency$$ExternalSyntheticLambda021);
        ArrayMap arrayMap22 = dependencyCreateDependency.mProviders;
        Lazy lazy22 = dependencyCreateDependency.mLauncherProxyService;
        Objects.requireNonNull(lazy22);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda022 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda022.f$0 = lazy22;
        VarHandle.storeStoreFence();
        arrayMap22.put(LauncherProxyService.class, dependency$$ExternalSyntheticLambda022);
        ArrayMap arrayMap23 = dependencyCreateDependency.mProviders;
        Lazy lazy23 = dependencyCreateDependency.mNavBarModeController;
        Objects.requireNonNull(lazy23);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda023 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda023.f$0 = lazy23;
        VarHandle.storeStoreFence();
        arrayMap23.put(NavigationModeController.class, dependency$$ExternalSyntheticLambda023);
        ArrayMap arrayMap24 = dependencyCreateDependency.mProviders;
        Lazy lazy24 = dependencyCreateDependency.mNavigationBarController;
        Objects.requireNonNull(lazy24);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda024 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda024.f$0 = lazy24;
        VarHandle.storeStoreFence();
        arrayMap24.put(NavigationBarController.class, dependency$$ExternalSyntheticLambda024);
        ArrayMap arrayMap25 = dependencyCreateDependency.mProviders;
        Lazy lazy25 = dependencyCreateDependency.mStatusBarStateController;
        Objects.requireNonNull(lazy25);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda025 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda025.f$0 = lazy25;
        VarHandle.storeStoreFence();
        arrayMap25.put(StatusBarStateController.class, dependency$$ExternalSyntheticLambda025);
        ArrayMap arrayMap26 = dependencyCreateDependency.mProviders;
        Lazy lazy26 = dependencyCreateDependency.mNotificationMediaManager;
        Objects.requireNonNull(lazy26);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda026 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda026.f$0 = lazy26;
        VarHandle.storeStoreFence();
        arrayMap26.put(NotificationMediaManager.class, dependency$$ExternalSyntheticLambda026);
        ArrayMap arrayMap27 = dependencyCreateDependency.mProviders;
        Lazy lazy27 = dependencyCreateDependency.mSysUiStateFlagsContainer;
        Objects.requireNonNull(lazy27);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda027 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda027.f$0 = lazy27;
        VarHandle.storeStoreFence();
        arrayMap27.put(SysUiState.class, dependency$$ExternalSyntheticLambda027);
        ArrayMap arrayMap28 = dependencyCreateDependency.mProviders;
        Lazy lazy28 = dependencyCreateDependency.mCommandQueue;
        Objects.requireNonNull(lazy28);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda028 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda028.f$0 = lazy28;
        VarHandle.storeStoreFence();
        arrayMap28.put(CommandQueue.class, dependency$$ExternalSyntheticLambda028);
        ArrayMap arrayMap29 = dependencyCreateDependency.mProviders;
        Lazy lazy29 = dependencyCreateDependency.mUiEventLogger;
        Objects.requireNonNull(lazy29);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda029 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda029.f$0 = lazy29;
        VarHandle.storeStoreFence();
        arrayMap29.put(UiEventLogger.class, dependency$$ExternalSyntheticLambda029);
        ArrayMap arrayMap30 = dependencyCreateDependency.mProviders;
        Lazy lazy30 = dependencyCreateDependency.mFeatureFlagsLazy;
        Objects.requireNonNull(lazy30);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda030 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda030.f$0 = lazy30;
        VarHandle.storeStoreFence();
        arrayMap30.put(FeatureFlags.class, dependency$$ExternalSyntheticLambda030);
        ArrayMap arrayMap31 = dependencyCreateDependency.mProviders;
        Lazy lazy31 = dependencyCreateDependency.mNotificationSectionsManagerLazy;
        Objects.requireNonNull(lazy31);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda031 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda031.f$0 = lazy31;
        VarHandle.storeStoreFence();
        arrayMap31.put(NotificationSectionsManager.class, dependency$$ExternalSyntheticLambda031);
        ArrayMap arrayMap32 = dependencyCreateDependency.mProviders;
        Lazy lazy32 = dependencyCreateDependency.mScreenOffAnimationController;
        Objects.requireNonNull(lazy32);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda032 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda032.f$0 = lazy32;
        VarHandle.storeStoreFence();
        arrayMap32.put(ScreenOffAnimationController.class, dependency$$ExternalSyntheticLambda032);
        ArrayMap arrayMap33 = dependencyCreateDependency.mProviders;
        Lazy lazy33 = dependencyCreateDependency.mAmbientStateLazy;
        Objects.requireNonNull(lazy33);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda033 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda033.f$0 = lazy33;
        VarHandle.storeStoreFence();
        arrayMap33.put(AmbientState.class, dependency$$ExternalSyntheticLambda033);
        ArrayMap arrayMap34 = dependencyCreateDependency.mProviders;
        Lazy lazy34 = dependencyCreateDependency.mGroupMembershipManagerLazy;
        Objects.requireNonNull(lazy34);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda034 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda034.f$0 = lazy34;
        VarHandle.storeStoreFence();
        arrayMap34.put(GroupMembershipManager.class, dependency$$ExternalSyntheticLambda034);
        ArrayMap arrayMap35 = dependencyCreateDependency.mProviders;
        Lazy lazy35 = dependencyCreateDependency.mGroupExpansionManagerLazy;
        Objects.requireNonNull(lazy35);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda035 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda035.f$0 = lazy35;
        VarHandle.storeStoreFence();
        arrayMap35.put(GroupExpansionManager.class, dependency$$ExternalSyntheticLambda035);
        ArrayMap arrayMap36 = dependencyCreateDependency.mProviders;
        Lazy lazy36 = dependencyCreateDependency.mSystemUIDialogManagerLazy;
        Objects.requireNonNull(lazy36);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda036 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda036.f$0 = lazy36;
        VarHandle.storeStoreFence();
        arrayMap36.put(SystemUIDialogManager.class, dependency$$ExternalSyntheticLambda036);
        ArrayMap arrayMap37 = dependencyCreateDependency.mProviders;
        Lazy lazy37 = dependencyCreateDependency.mDialogTransitionAnimatorLazy;
        Objects.requireNonNull(lazy37);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda037 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda037.f$0 = lazy37;
        VarHandle.storeStoreFence();
        arrayMap37.put(DialogTransitionAnimator.class, dependency$$ExternalSyntheticLambda037);
        ArrayMap arrayMap38 = dependencyCreateDependency.mProviders;
        Lazy lazy38 = dependencyCreateDependency.mUserTrackerLazy;
        Objects.requireNonNull(lazy38);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda038 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda038.f$0 = lazy38;
        VarHandle.storeStoreFence();
        arrayMap38.put(UserTracker.class, dependency$$ExternalSyntheticLambda038);
        ArrayMap arrayMap39 = dependencyCreateDependency.mProviders;
        Lazy lazy39 = dependencyCreateDependency.mSysUIStateDisplaysInteractor;
        Objects.requireNonNull(lazy39);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda039 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda039.f$0 = lazy39;
        VarHandle.storeStoreFence();
        arrayMap39.put(SysUIStateDisplaysInteractor.class, dependency$$ExternalSyntheticLambda039);
        ArrayMap arrayMap40 = dependencyCreateDependency.mProviders;
        Lazy lazy40 = dependencyCreateDependency.mConfigurationController;
        Objects.requireNonNull(lazy40);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda040 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda040.f$0 = lazy40;
        VarHandle.storeStoreFence();
        arrayMap40.put(ConfigurationController.class, dependency$$ExternalSyntheticLambda040);
        ArrayMap arrayMap41 = dependencyCreateDependency.mProviders;
        Lazy lazy41 = dependencyCreateDependency.mKeyguardStateController;
        Objects.requireNonNull(lazy41);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda041 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda041.f$0 = lazy41;
        VarHandle.storeStoreFence();
        arrayMap41.put(KeyguardStateController.class, dependency$$ExternalSyntheticLambda041);
        ArrayMap arrayMap42 = dependencyCreateDependency.mProviders;
        Lazy lazy42 = dependencyCreateDependency.mScreenLifecycle;
        Objects.requireNonNull(lazy42);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda042 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda042.f$0 = lazy42;
        VarHandle.storeStoreFence();
        arrayMap42.put(ScreenLifecycle.class, dependency$$ExternalSyntheticLambda042);
        ArrayMap arrayMap43 = dependencyCreateDependency.mProviders;
        Lazy lazy43 = dependencyCreateDependency.mWakefulnessLifecycle;
        Objects.requireNonNull(lazy43);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda043 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda043.f$0 = lazy43;
        VarHandle.storeStoreFence();
        arrayMap43.put(WakefulnessLifecycle.class, dependency$$ExternalSyntheticLambda043);
        ArrayMap arrayMap44 = dependencyCreateDependency.mProviders;
        Lazy lazy44 = dependencyCreateDependency.mNotificationShadeWindowController;
        Objects.requireNonNull(lazy44);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda044 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda044.f$0 = lazy44;
        VarHandle.storeStoreFence();
        arrayMap44.put(NotificationShadeWindowController.class, dependency$$ExternalSyntheticLambda044);
        ArrayMap arrayMap45 = dependencyCreateDependency.mProviders;
        Lazy lazy45 = dependencyCreateDependency.mMediaDataManager;
        Objects.requireNonNull(lazy45);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda045 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda045.f$0 = lazy45;
        VarHandle.storeStoreFence();
        arrayMap45.put(MediaDataManager.class, dependency$$ExternalSyntheticLambda045);
        ArrayMap arrayMap46 = dependencyCreateDependency.mProviders;
        Lazy lazy46 = dependencyCreateDependency.mSecurityController;
        Objects.requireNonNull(lazy46);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda046 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda046.f$0 = lazy46;
        VarHandle.storeStoreFence();
        arrayMap46.put(SecurityController.class, dependency$$ExternalSyntheticLambda046);
        ArrayMap arrayMap47 = dependencyCreateDependency.mProviders;
        Lazy lazy47 = dependencyCreateDependency.mKeyguardSecurityModel;
        Objects.requireNonNull(lazy47);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda047 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda047.f$0 = lazy47;
        VarHandle.storeStoreFence();
        arrayMap47.put(KeyguardSecurityModel.class, dependency$$ExternalSyntheticLambda047);
        ArrayMap arrayMap48 = dependencyCreateDependency.mProviders;
        Lazy lazy48 = dependencyCreateDependency.mStatusBarWindowControllerStoreLazy;
        Objects.requireNonNull(lazy48);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda048 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda048.f$0 = lazy48;
        VarHandle.storeStoreFence();
        arrayMap48.put(StatusBarWindowControllerStore.class, dependency$$ExternalSyntheticLambda048);
        ArrayMap arrayMap49 = dependencyCreateDependency.mProviders;
        Lazy lazy49 = dependencyCreateDependency.mNotificationStackScrollLayoutController;
        Objects.requireNonNull(lazy49);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda049 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda049.f$0 = lazy49;
        VarHandle.storeStoreFence();
        arrayMap49.put(NotificationStackScrollLayoutController.class, dependency$$ExternalSyntheticLambda049);
        ArrayMap arrayMap50 = dependencyCreateDependency.mProviders;
        Lazy lazy50 = dependencyCreateDependency.mLockscreenSmartspaceControllerLazy;
        Objects.requireNonNull(lazy50);
        Dependency$$ExternalSyntheticLambda0 dependency$$ExternalSyntheticLambda050 = new Dependency$$ExternalSyntheticLambda0();
        dependency$$ExternalSyntheticLambda050.f$0 = lazy50;
        VarHandle.storeStoreFence();
        arrayMap50.put(LockscreenSmartspaceController.class, dependency$$ExternalSyntheticLambda050);
        Dependency.setInstance(dependencyCreateDependency);
        this.mSysUIComponent.createDependencyEx().start();
    }

    public SysUIComponent.Builder prepareSysUIComponentBuilder(SysUIComponent.Builder builder, WMComponent wMComponent) {
        return builder;
    }
}
