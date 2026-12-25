package com.android.wm.shell.dagger;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityTaskManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.SystemProperties;
import android.os.UserManager;
import android.os.Vibrator;
import android.provider.Settings;
import android.view.IWindowManager;
import android.view.accessibility.AccessibilityManager;
import android.window.SystemPerformanceHinter;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.launcher3.icons.IconProvider;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.wm.shell.OplusShellInit;
import com.android.wm.shell.OplusShellInitImpl;
import com.android.wm.shell.ProtoLogController;
import com.android.wm.shell.R;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.WindowManagerShellWrapper;
import com.android.wm.shell.activityembedding.ActivityEmbeddingController;
import com.android.wm.shell.appzoomout.AppZoomOut;
import com.android.wm.shell.appzoomout.AppZoomOutController;
import com.android.wm.shell.back.BackAnimation;
import com.android.wm.shell.back.BackAnimationBackground;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.back.ShellBackAnimationRegistry;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.common.DevicePostureController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.DockStateReader;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.SystemWindows;
import com.android.wm.shell.common.TabletopModeController;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.common.pip.PhonePipKeepClearAlgorithm;
import com.android.wm.shell.common.pip.PhoneSizeSpecSource;
import com.android.wm.shell.common.pip.PipAppOpsListener;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipMediaController;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.common.pip.SizeSpecSource;
import com.android.wm.shell.common.split.SplitState;
import com.android.wm.shell.compatui.CompatUIConfiguration;
import com.android.wm.shell.compatui.CompatUIController;
import com.android.wm.shell.compatui.CompatUIShellCommandHandler;
import com.android.wm.shell.compatui.CompatUIStatusManager;
import com.android.wm.shell.compatui.api.CompatUIComponentFactory;
import com.android.wm.shell.compatui.api.CompatUIComponentIdGenerator;
import com.android.wm.shell.compatui.api.CompatUIComponentRepository;
import com.android.wm.shell.compatui.api.CompatUIHandler;
import com.android.wm.shell.compatui.api.CompatUIRepository;
import com.android.wm.shell.compatui.api.CompatUISharedRepositoryCleanUp;
import com.android.wm.shell.compatui.api.CompatUISharedStateRepository;
import com.android.wm.shell.compatui.api.events.CompatUIEventService;
import com.android.wm.shell.compatui.components.RestartButtonSpecKt;
import com.android.wm.shell.compatui.impl.DefaultCompatUIComponentFactory;
import com.android.wm.shell.compatui.impl.DefaultComponentIdGenerator;
import com.android.wm.shell.dagger.hierarchy.ContainerHierarchyCreateTriggerOverride;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.api.DesktopMode;
import com.android.wm.shell.desktopmode.common.DefaultHomePackageSupplier;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.displayareahelper.DisplayAreaHelper;
import com.android.wm.shell.displayareahelper.DisplayAreaHelperController;
import com.android.wm.shell.freeform.FreeformComponents;
import com.android.wm.shell.fullscreen.FullscreenTaskListener;
import com.android.wm.shell.fullscreen.FullscreenTaskTransitionObserver;
import com.android.wm.shell.hidedisplaycutout.HideDisplayCutoutController;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.keyguard.KeyguardTransitions;
import com.android.wm.shell.onehanded.OneHanded;
import com.android.wm.shell.onehanded.OneHandedController;
import com.android.wm.shell.packageupdate.PackageUpdateController;
import com.android.wm.shell.performance.PerfHintController;
import com.android.wm.shell.recents.RecentTasks;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.recents.TaskStackTransitionObserver;
import com.android.wm.shell.scrolltotop.ScrollToTop;
import com.android.wm.shell.scrolltotop.ScrollToTopController;
import com.android.wm.shell.shared.ShellTransitions;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.annotations.ShellAnimationThread;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.annotations.ShellSplashscreenThread;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopConfigImpl;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.shared.desktopmode.DesktopStateImpl;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.startingsurface.StartingSurface;
import com.android.wm.shell.startingsurface.StartingWindowController;
import com.android.wm.shell.startingsurface.StartingWindowTypeAlgorithm;
import com.android.wm.shell.startingsurface.phone.PhoneStartingWindowTypeAlgorithm;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.ShellInterface;
import com.android.wm.shell.taskview.TaskViewFactory;
import com.android.wm.shell.taskview.TaskViewFactoryController;
import com.android.wm.shell.taskview.TaskViewRepository;
import com.android.wm.shell.taskview.TaskViewTransitions;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.HomeTransitionObserver;
import com.android.wm.shell.transition.InteractiveTasksTransitionObserver;
import com.android.wm.shell.transition.MixedTransitionHandler;
import com.android.wm.shell.transition.TransitionLeashManager;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import com.android.wm.shell.unfold.UnfoldAnimationController;
import com.android.wm.shell.unfold.UnfoldTransitionHandler;
import com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier;
import com.android.wm.shell.windowdecor.viewholder.AppHandles;
import com.google.android.msdl.domain.MSDLPlayer;
import com.oplus.zoom.IZoom;
import com.oplus.zoom.ZoomController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.Executors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class WMShellBaseModule {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ BackAnimationController lambda$provideBackAnimationController$2(ShellInit shellInit, ShellController shellController, ShellExecutor shellExecutor, Context context, BackAnimationBackground backAnimationBackground, ShellCommandHandler shellCommandHandler, Transitions transitions, Handler handler, ShellBackAnimationRegistry shellBackAnimationRegistry) {
        return new BackAnimationController(shellInit, shellController, shellExecutor, context, backAnimationBackground, shellBackAnimationRegistry, shellCommandHandler, transitions, handler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$provideCompatUIStatusManager$0(Context context, int i) {
        Settings.Secure.putInt(context.getContentResolver(), "compat_ui_education_showing", i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$provideCompatUIStatusManager$1(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "compat_ui_education_showing", 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Optional lambda$provideDesksOrganizer$11(DesktopState desktopState, Lazy lazy) {
        return desktopState.canEnterDesktopMode() ? Optional.of((DesksOrganizer) lazy.get()) : Optional.empty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Optional lambda$provideDesktopUserRepositories$10(DesktopState desktopState, Lazy lazy) {
        return desktopState.canEnterDesktopMode() ? Optional.of((DesktopUserRepositories) lazy.get()) : Optional.empty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Optional lambda$provideInteractiveTasksTransitionObserver$6(Lazy lazy) {
        return Optional.of((InteractiveTasksTransitionObserver) lazy.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Optional lambda$providePackageUpdateController$12(Lazy lazy) {
        return Optional.of((PackageUpdateController) lazy.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Optional lambda$providesDesktopMode$8(DesktopState desktopState, Lazy lazy) {
        return desktopState.canEnterDesktopModeOrShowAppHandle() ? Optional.of((DesktopMode) lazy.get()) : Optional.empty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Optional lambda$providesDesktopTasksController$9(DesktopState desktopState, Lazy lazy) {
        return desktopState.canEnterDesktopModeOrShowAppHandle() ? Optional.of((DesktopTasksController) lazy.get()) : Optional.empty();
    }

    @WMSingleton
    public static Optional<ActivityEmbeddingController> provideActivityEmbeddingController(Context context, ShellInit shellInit, Transitions transitions) {
        return Optional.ofNullable(ActivityEmbeddingController.create(context, shellInit, transitions));
    }

    @WMSingleton
    public static ActivityTransitionAnimator provideActivityTransitionAnimator(@ShellMainThread ShellExecutor shellExecutor, ShellTransitions shellTransitions) {
        return new ActivityTransitionAnimator(shellExecutor, shellTransitions);
    }

    @WMSingleton
    public static Optional<AppHandles> provideAppHandles(Optional<AppHandleNotifier> optional) {
        return optional.map(new WMShellBaseModule$$ExternalSyntheticLambda0(7));
    }

    @WMSingleton
    public static Optional<AppZoomOut> provideAppZoomOut(Optional<AppZoomOutController> optional) {
        return optional.map(new WMShellBaseModule$$ExternalSyntheticLambda0(4));
    }

    @WMSingleton
    public static Optional<BackAnimation> provideBackAnimation(Optional<BackAnimationController> optional) {
        return optional.map(new WMShellBaseModule$$ExternalSyntheticLambda0(6));
    }

    @WMSingleton
    public static BackAnimationBackground provideBackAnimationBackground(RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer) {
        return new BackAnimationBackground(rootTaskDisplayAreaOrganizer);
    }

    @WMSingleton
    public static Optional<BackAnimationController> provideBackAnimationController(Context context, ShellInit shellInit, ShellController shellController, @ShellMainThread ShellExecutor shellExecutor, BackAnimationBackground backAnimationBackground, Optional<ShellBackAnimationRegistry> optional, ShellCommandHandler shellCommandHandler, Transitions transitions, @ShellMainThread Handler handler) {
        WMShellBaseModule$$ExternalSyntheticLambda10 wMShellBaseModule$$ExternalSyntheticLambda10 = new WMShellBaseModule$$ExternalSyntheticLambda10();
        wMShellBaseModule$$ExternalSyntheticLambda10.f$0 = shellInit;
        wMShellBaseModule$$ExternalSyntheticLambda10.f$1 = shellController;
        wMShellBaseModule$$ExternalSyntheticLambda10.f$2 = shellExecutor;
        wMShellBaseModule$$ExternalSyntheticLambda10.f$3 = context;
        wMShellBaseModule$$ExternalSyntheticLambda10.f$4 = backAnimationBackground;
        wMShellBaseModule$$ExternalSyntheticLambda10.f$5 = shellCommandHandler;
        wMShellBaseModule$$ExternalSyntheticLambda10.f$6 = transitions;
        wMShellBaseModule$$ExternalSyntheticLambda10.f$7 = handler;
        VarHandle.storeStoreFence();
        return optional.map(wMShellBaseModule$$ExternalSyntheticLambda10);
    }

    @WMSingleton
    public static Optional<com.android.wm.shell.bubbles.Bubbles> provideBubbles(Optional<BubbleController> optional) {
        return optional.map(new WMShellBaseModule$$ExternalSyntheticLambda0(2));
    }

    @WMSingleton
    public static CompatUIComponentFactory provideCompatUIComponentFactory(@NonNull Context context, @NonNull SyncTransactionQueue syncTransactionQueue, @NonNull CompatUIComponentRepository compatUIComponentRepository, @NonNull CompatUISharedStateRepository compatUISharedStateRepository, @NonNull DisplayController displayController) {
        return new DefaultCompatUIComponentFactory(context, syncTransactionQueue, displayController, compatUIComponentRepository, compatUISharedStateRepository);
    }

    @WMSingleton
    public static CompatUIComponentIdGenerator provideCompatUIComponentIdGenerator() {
        return new DefaultComponentIdGenerator();
    }

    @WMSingleton
    public static Optional<CompatUIHandler> provideCompatUIController(Context context, ShellInit shellInit, ShellController shellController, DisplayController displayController, DisplayInsetsController displayInsetsController, DisplayImeController displayImeController, SyncTransactionQueue syncTransactionQueue, @ShellMainThread ShellExecutor shellExecutor, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, CompatUIRepository compatUIRepository, CompatUIComponentRepository compatUIComponentRepository, Optional<DesktopUserRepositories> optional, @NonNull CompatUISharedStateRepository compatUISharedStateRepository, @NonNull CompatUIComponentIdGenerator compatUIComponentIdGenerator, @NonNull CompatUIComponentFactory compatUIComponentFactory, @NonNull CompatUISharedStateRepository compatUISharedStateRepository2, CompatUIStatusManager compatUIStatusManager, DesktopState desktopState, Lazy lazy6, Lazy lazy7) {
        return !context.getResources().getBoolean(R.bool.config_enableCompatUIController) ? Optional.empty() : Optional.of(new CompatUIController(context, shellInit, shellController, displayController, displayInsetsController, displayImeController, syncTransactionQueue, shellExecutor, lazy, (DockStateReader) lazy2.get(), (CompatUIConfiguration) lazy3.get(), (CompatUIShellCommandHandler) lazy4.get(), (AccessibilityManager) lazy5.get(), compatUIStatusManager, optional, desktopState, lazy6, lazy7));
    }

    @WMSingleton
    public static Optional<CompatUIEventService> provideCompatUIEventService(@NonNull @ShellMainThread ShellExecutor shellExecutor, @NonNull @ShellBackgroundThread ShellExecutor shellExecutor2) {
        return Optional.empty();
    }

    @WMSingleton
    public static CompatUIRepository provideCompatUIRepository() {
        CompatUIRepository compatUIRepository = new CompatUIRepository();
        compatUIRepository.registerSpec(RestartButtonSpecKt.getRestartButtonSpec());
        return compatUIRepository;
    }

    @WMSingleton
    public static Optional<CompatUISharedRepositoryCleanUp> provideCompatUISharedStateManager(@NonNull ShellInit shellInit, @NonNull ShellTaskOrganizer shellTaskOrganizer, @NonNull CompatUISharedStateRepository compatUISharedStateRepository) {
        return Optional.empty();
    }

    @WMSingleton
    public static CompatUIStatusManager provideCompatUIStatusManager(@NonNull Context context) {
        WMShellBaseModule$$ExternalSyntheticLambda12 wMShellBaseModule$$ExternalSyntheticLambda12 = new WMShellBaseModule$$ExternalSyntheticLambda12();
        wMShellBaseModule$$ExternalSyntheticLambda12.f$0 = context;
        VarHandle.storeStoreFence();
        WMShellBaseModule$$ExternalSyntheticLambda13 wMShellBaseModule$$ExternalSyntheticLambda13 = new WMShellBaseModule$$ExternalSyntheticLambda13();
        wMShellBaseModule$$ExternalSyntheticLambda13.f$0 = context;
        VarHandle.storeStoreFence();
        return new CompatUIStatusManager(wMShellBaseModule$$ExternalSyntheticLambda12, wMShellBaseModule$$ExternalSyntheticLambda13);
    }

    @WMSingleton
    public static Optional<DesksOrganizer> provideDesksOrganizer(DesktopState desktopState, @DynamicOverride Optional<Lazy> optional) {
        WMShellBaseModule$$ExternalSyntheticLambda8 wMShellBaseModule$$ExternalSyntheticLambda8 = new WMShellBaseModule$$ExternalSyntheticLambda8(2);
        wMShellBaseModule$$ExternalSyntheticLambda8.f$0 = desktopState;
        VarHandle.storeStoreFence();
        return optional.flatMap(wMShellBaseModule$$ExternalSyntheticLambda8);
    }

    @WMSingleton
    public static DesktopConfig provideDesktopConfig(Context context, DesktopState desktopState) {
        return new DesktopConfigImpl(context, desktopState);
    }

    @WMSingleton
    public static DesktopModeCompatPolicy provideDesktopModeCompatPolicy(Context context, ShellInit shellInit, ShellController shellController, @ShellMainThread Handler handler) {
        DesktopModeCompatPolicy desktopModeCompatPolicy = new DesktopModeCompatPolicy(context);
        desktopModeCompatPolicy.setDefaultHomePackageSupplier(new DefaultHomePackageSupplier(context, shellInit, shellController, handler));
        return desktopModeCompatPolicy;
    }

    @WMSingleton
    public static DesktopState provideDesktopState(Context context) {
        return new DesktopStateImpl(context);
    }

    @WMSingleton
    public static Optional<DesktopUserRepositories> provideDesktopUserRepositories(DesktopState desktopState, @DynamicOverride Optional<Lazy> optional) {
        WMShellBaseModule$$ExternalSyntheticLambda8 wMShellBaseModule$$ExternalSyntheticLambda8 = new WMShellBaseModule$$ExternalSyntheticLambda8(1);
        wMShellBaseModule$$ExternalSyntheticLambda8.f$0 = desktopState;
        VarHandle.storeStoreFence();
        return optional.flatMap(wMShellBaseModule$$ExternalSyntheticLambda8);
    }

    @WMSingleton
    public static DevicePostureController provideDevicePostureController(Context context, ShellInit shellInit, @ShellMainThread ShellExecutor shellExecutor) {
        return new DevicePostureController(context, shellInit, shellExecutor);
    }

    @WMSingleton
    public static Optional<DisplayAreaHelper> provideDisplayAreaHelper(@ShellMainThread ShellExecutor shellExecutor, RootDisplayAreaOrganizer rootDisplayAreaOrganizer) {
        return Optional.of(new DisplayAreaHelperController(shellExecutor, rootDisplayAreaOrganizer));
    }

    @WMSingleton
    public static DisplayController provideDisplayController(Context context, IWindowManager iWindowManager, ShellInit shellInit, @ShellMainThread ShellExecutor shellExecutor, DisplayManager displayManager, DesktopState desktopState) {
        return new DisplayController(context, iWindowManager, shellInit, shellExecutor, displayManager, desktopState);
    }

    @WMSingleton
    public static DisplayImeController provideDisplayImeController(IWindowManager iWindowManager, ShellInit shellInit, DisplayController displayController, DisplayInsetsController displayInsetsController, TransactionPool transactionPool, @ShellMainThread ShellExecutor shellExecutor) {
        return new DisplayImeController(iWindowManager, shellInit, displayController, displayInsetsController, transactionPool, shellExecutor);
    }

    @WMSingleton
    public static DisplayInsetsController provideDisplayInsetsController(IWindowManager iWindowManager, ShellInit shellInit, DisplayController displayController, @ShellMainThread ShellExecutor shellExecutor) {
        return new DisplayInsetsController(iWindowManager, shellInit, displayController, shellExecutor);
    }

    @WMSingleton
    public static DisplayLayout provideDisplayLayout() {
        return new DisplayLayout();
    }

    @WMSingleton
    public static FloatingContentCoordinator provideFloatingContentCoordinator() {
        return new FloatingContentCoordinator();
    }

    @WMSingleton
    public static FocusTransitionObserver provideFocusTransitionObserver(ShellInit shellInit, ShellCommandHandler shellCommandHandler) {
        return new FocusTransitionObserver(shellInit, shellCommandHandler);
    }

    @WMSingleton
    public static Optional<FreeformComponents> provideFreeformComponents(@DynamicOverride Optional<FreeformComponents> optional, DesktopState desktopState) {
        return FreeformComponents.requiresFreeformComponents(desktopState) ? optional : Optional.empty();
    }

    @WMSingleton
    public static FullscreenTaskListener provideFullscreenTaskListener(@DynamicOverride Optional<FullscreenTaskListener> optional, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, SyncTransactionQueue syncTransactionQueue, Optional<RecentTasksController> optional2, Optional<WindowDecorViewModel> optional3, Optional<DesktopWallpaperActivityTokenProvider> optional4, Optional<PackageUpdateController> optional5, FullscreenTaskTransitionObserver fullscreenTaskTransitionObserver, FullscreenTaskWindowDecorController fullscreenTaskWindowDecorController) {
        return optional.isPresent() ? optional.get() : new FullscreenTaskListener(shellInit, shellTaskOrganizer, syncTransactionQueue, optional2, optional3, optional4, optional5, fullscreenTaskTransitionObserver, fullscreenTaskWindowDecorController);
    }

    @WMSingleton
    public static Optional<HideDisplayCutoutController> provideHideDisplayCutoutController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, DisplayController displayController, @ShellMainThread ShellExecutor shellExecutor) {
        return Optional.ofNullable(HideDisplayCutoutController.create(context, shellInit, shellCommandHandler, shellController, displayController, shellExecutor));
    }

    @WMSingleton
    public static HomeTransitionObserver provideHomeTransitionObserver(Context context, @ShellMainThread ShellExecutor shellExecutor, DisplayInsetsController displayInsetsController, ShellController shellController, ShellInit shellInit, DesktopState desktopState, Optional<DesksOrganizer> optional) {
        return new HomeTransitionObserver(context, shellExecutor, displayInsetsController, shellController, shellInit, desktopState, optional);
    }

    @WMSingleton
    public static IconProvider provideIconProvider(Context context) {
        return new IconProvider(context);
    }

    @ShellCreateTrigger
    @WMSingleton
    public static Object provideIndependentShellComponentsToCreate(DisplayController displayController, DisplayImeController displayImeController, DisplayInsetsController displayInsetsController, ShellTaskOrganizer shellTaskOrganizer, Optional<InteractiveTasksTransitionObserver> optional, Optional<BubbleController> optional2, Optional<SplitScreenController> optional3, FullscreenTaskListener fullscreenTaskListener, Optional<UnfoldAnimationController> optional4, Optional<UnfoldTransitionHandler> optional5, Optional<FreeformComponents> optional6, Optional<RecentTasksController> optional7, Optional<RecentsTransitionHandler> optional8, Optional<OneHandedController> optional9, Optional<AppZoomOutController> optional10, Optional<AppHandles> optional11, Optional<HideDisplayCutoutController> optional12, Optional<ActivityEmbeddingController> optional13, Optional<MixedTransitionHandler> optional14, Transitions transitions, StartingWindowController startingWindowController, ProtoLogController protoLogController, @ShellCreateTriggerOverride Optional<Object> optional15, @ContainerHierarchyCreateTriggerOverride Optional<Object> optional16) {
        return new Object();
    }

    @WMSingleton
    public static Optional<InteractiveTasksTransitionObserver> provideInteractiveTasksTransitionObserver(@DynamicOverride Optional<Lazy> optional) {
        return optional.flatMap(new WMShellBaseModule$$ExternalSyntheticLambda0(3));
    }

    @WMSingleton
    public static KeyguardTransitionHandler provideKeyguardTransitionHandler(ShellInit shellInit, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, Transitions transitions, TaskStackListenerImpl taskStackListenerImpl, @ShellMainThread Handler handler, @ShellMainThread ShellExecutor shellExecutor, FocusTransitionObserver focusTransitionObserver) {
        return new KeyguardTransitionHandler(shellInit, shellController, shellTaskOrganizer, displayController, transitions, taskStackListenerImpl, handler, shellExecutor, focusTransitionObserver);
    }

    @WMSingleton
    public static KeyguardTransitions provideKeyguardTransitions(KeyguardTransitionHandler keyguardTransitionHandler) {
        return keyguardTransitionHandler.asKeyguardTransitions();
    }

    @WMSingleton
    public static LaunchAdjacentController provideLaunchAdjacentController(SyncTransactionQueue syncTransactionQueue) {
        return new LaunchAdjacentController(syncTransactionQueue);
    }

    @WMSingleton
    public static MSDLPlayer provideMSDLPlayer(@Nullable Vibrator vibrator) {
        return MSDLPlayer.Companion.createPlayer(vibrator, Executors.newSingleThreadExecutor(), null);
    }

    @WMSingleton
    public static Optional<MixedTransitionHandler> provideMixedTransitionHandler(@DynamicOverride Optional<MixedTransitionHandler> optional) {
        return optional.isPresent() ? optional : Optional.empty();
    }

    @WMSingleton
    public static MultiInstanceHelper provideMultiInstanceHelper(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler) {
        return new MultiInstanceHelper(context, context.getPackageManager(), shellInit, shellCommandHandler);
    }

    @WMSingleton
    public static Optional<OneHanded> provideOneHanded(Optional<OneHandedController> optional) {
        return optional.map(new WMShellBaseModule$$ExternalSyntheticLambda0(8));
    }

    @WMSingleton
    public static OplusShellInit provideOplusShellInit(OplusShellInitImpl oplusShellInitImpl) {
        return oplusShellInitImpl.asShellInit();
    }

    @WMSingleton
    public static OplusShellInitImpl provideOplusShellInitImpl(ShellTaskOrganizer shellTaskOrganizer, @DynamicOverride Optional<ZoomController> optional, @ShellMainThread ShellExecutor shellExecutor) {
        return new OplusShellInitImpl(shellTaskOrganizer, optional, shellExecutor);
    }

    @WMSingleton
    public static Optional<IZoom> provideOplusZoom(Optional<ZoomController> optional) {
        return optional.map(new WMShellBaseModule$$ExternalSyntheticLambda0(9));
    }

    @WMSingleton
    public static Optional<ZoomController> provideOplusZoomController(@DynamicOverride Optional<ZoomController> optional) {
        return optional.isPresent() ? optional : Optional.empty();
    }

    public static Optional<DesktopState> provideOptionalDesktopState(DesktopState desktopState) {
        return Optional.of(desktopState);
    }

    @WMSingleton
    public static Optional<PackageUpdateController> providePackageUpdateController(@DynamicOverride Optional<Lazy> optional) {
        return optional.flatMap(new WMShellBaseModule$$ExternalSyntheticLambda0(1));
    }

    @WMSingleton
    public static PhonePipKeepClearAlgorithm providePhonePipKeepClearAlgorithm(Context context, PipDisplayLayoutState pipDisplayLayoutState) {
        return new PhonePipKeepClearAlgorithm(context, pipDisplayLayoutState);
    }

    @WMSingleton
    public static PipAppOpsListener providePipAppOpsListener(Context context, @ShellMainThread ShellExecutor shellExecutor) {
        return new PipAppOpsListener(context, shellExecutor);
    }

    @WMSingleton
    public static PipBoundsState providePipBoundsState(Context context, SizeSpecSource sizeSpecSource, PipDisplayLayoutState pipDisplayLayoutState) {
        return new PipBoundsState(context, sizeSpecSource, pipDisplayLayoutState);
    }

    @WMSingleton
    public static PipMediaController providePipMediaController(Context context, @ShellMainThread Handler handler) {
        return new PipMediaController(context, handler);
    }

    @WMSingleton
    public static Optional<PipPerfHintController> providePipPerfHintController(PipDisplayLayoutState pipDisplayLayoutState, @ShellMainThread ShellExecutor shellExecutor, Optional<SystemPerformanceHinter> optional) {
        return optional.isPresent() ? Optional.of(new PipPerfHintController(pipDisplayLayoutState, shellExecutor, optional.get())) : Optional.empty();
    }

    @WMSingleton
    public static PipSnapAlgorithm providePipSnapAlgorithm() {
        return new PipSnapAlgorithm();
    }

    @WMSingleton
    public static PipUiEventLogger providePipUiEventLogger(UiEventLogger uiEventLogger, PackageManager packageManager) {
        return new PipUiEventLogger(uiEventLogger, packageManager);
    }

    @WMSingleton
    public static ProtoLogController provideProtoLogController(ShellInit shellInit, ShellCommandHandler shellCommandHandler) {
        return new ProtoLogController(shellInit, shellCommandHandler);
    }

    @WMSingleton
    public static Optional<RecentTasks> provideRecentTasks(Optional<RecentTasksController> optional) {
        return optional.map(new WMShellBaseModule$$ExternalSyntheticLambda0(0));
    }

    @WMSingleton
    public static Optional<RecentTasksController> provideRecentTasksController(Context context, ShellInit shellInit, ShellController shellController, ShellCommandHandler shellCommandHandler, TaskStackListenerImpl taskStackListenerImpl, ActivityTaskManager activityTaskManager, Optional<DesktopUserRepositories> optional, TaskStackTransitionObserver taskStackTransitionObserver, @ShellMainThread ShellExecutor shellExecutor, DesktopState desktopState, DesktopModeCompatPolicy desktopModeCompatPolicy) {
        return Optional.ofNullable(RecentTasksController.create(context, shellInit, shellController, shellCommandHandler, taskStackListenerImpl, activityTaskManager, optional, taskStackTransitionObserver, shellExecutor, desktopState, desktopModeCompatPolicy));
    }

    @WMSingleton
    public static ShellTransitions provideRemoteTransitions(Transitions transitions) {
        return transitions.asRemoteTransitions();
    }

    @WMSingleton
    public static RootDisplayAreaOrganizer provideRootDisplayAreaOrganizer(@ShellMainThread ShellExecutor shellExecutor, ShellInit shellInit) {
        return new RootDisplayAreaOrganizer(shellExecutor, shellInit);
    }

    @WMSingleton
    public static RootTaskDisplayAreaOrganizer provideRootTaskDisplayAreaOrganizer(@ShellMainThread ShellExecutor shellExecutor, Context context, ShellInit shellInit) {
        return new RootTaskDisplayAreaOrganizer(shellExecutor, context, shellInit);
    }

    @WMSingleton
    public static Optional<ScrollToTop> provideScrollToTop(Optional<ScrollToTopController> optional) {
        return optional.map(new WMShellBaseModule$$ExternalSyntheticLambda0(10));
    }

    @WMSingleton
    public static ShellCommandHandler provideShellCommandHandler() {
        return new ShellCommandHandler();
    }

    @WMSingleton
    public static ShellController provideShellController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, DisplayInsetsController displayInsetsController, UserManager userManager, @ShellMainThread ShellExecutor shellExecutor) {
        return new ShellController(context, shellInit, shellCommandHandler, displayInsetsController, userManager, shellExecutor);
    }

    @WMSingleton
    public static ShellInit provideShellInit(@ShellMainThread ShellExecutor shellExecutor) {
        return new ShellInit(shellExecutor);
    }

    @WMSingleton
    public static ShellInterface provideShellSysuiCallbacks(@ShellCreateTrigger Object obj, ShellController shellController) {
        return shellController.asShell();
    }

    @WMSingleton
    public static ShellTaskOrganizer provideShellTaskOrganizer(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, Optional<CompatUIHandler> optional, Optional<UnfoldAnimationController> optional2, Optional<RecentTasksController> optional3, @ShellMainThread ShellExecutor shellExecutor) {
        if (!context.getResources().getBoolean(R.bool.config_registerShellTaskOrganizerOnInit)) {
            shellInit = new ShellInit(shellExecutor);
        }
        return new ShellTaskOrganizer(shellInit, shellCommandHandler, rootTaskDisplayAreaOrganizer, optional.orElse(null), optional2, optional3, shellExecutor);
    }

    @WMSingleton
    public static SizeSpecSource provideSizeSpecSource(Context context, PipDisplayLayoutState pipDisplayLayoutState) {
        return new PhoneSizeSpecSource(context, pipDisplayLayoutState);
    }

    @WMSingleton
    public static Optional<SplitScreen> provideSplitScreen(Optional<SplitScreenController> optional) {
        return optional.map(new WMShellBaseModule$$ExternalSyntheticLambda0(5));
    }

    @WMSingleton
    public static SplitState provideSplitState() {
        return new SplitState();
    }

    @WMSingleton
    public static Optional<StartingSurface> provideStartingSurface(StartingWindowController startingWindowController) {
        return Optional.of(startingWindowController.asStartingSurface());
    }

    @WMSingleton
    public static StartingWindowController provideStartingWindowController(Context context, ShellInit shellInit, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, @ShellSplashscreenThread ShellExecutor shellExecutor, StartingWindowTypeAlgorithm startingWindowTypeAlgorithm, IconProvider iconProvider, TransactionPool transactionPool, @ShellMainThread ShellExecutor shellExecutor2, Transitions transitions, @ShellBackgroundThread ShellExecutor shellExecutor3) {
        return new StartingWindowController(context, shellInit, shellController, shellTaskOrganizer, shellExecutor, startingWindowTypeAlgorithm, iconProvider, transactionPool, shellExecutor2, transitions, shellExecutor3);
    }

    @WMSingleton
    public static StartingWindowTypeAlgorithm provideStartingWindowTypeAlgorithm(@DynamicOverride Optional<StartingWindowTypeAlgorithm> optional) {
        return optional.isPresent() ? optional.get() : new PhoneStartingWindowTypeAlgorithm();
    }

    @WMSingleton
    public static SyncTransactionQueue provideSyncTransactionQueue(TransactionPool transactionPool, @ShellMainThread ShellExecutor shellExecutor) {
        return new SyncTransactionQueue(transactionPool, shellExecutor);
    }

    @WMSingleton
    public static Optional<SystemPerformanceHinter> provideSystemPerformanceHinter(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, @ShellMainThread ShellExecutor shellExecutor, @ShellBackgroundThread ShellExecutor shellExecutor2) {
        return Optional.of(new PerfHintController(context, shellInit, shellCommandHandler, rootTaskDisplayAreaOrganizer, shellExecutor, shellExecutor2).getHinter());
    }

    @WMSingleton
    public static SystemWindows provideSystemWindows(DisplayController displayController, IWindowManager iWindowManager) {
        return new SystemWindows(displayController, iWindowManager);
    }

    @WMSingleton
    public static TabletopModeController provideTabletopModeController(Context context, ShellInit shellInit, DevicePostureController devicePostureController, DisplayController displayController, @ShellMainThread ShellExecutor shellExecutor) {
        return new TabletopModeController(context, shellInit, devicePostureController, displayController, shellExecutor);
    }

    @WMSingleton
    public static TaskStackTransitionObserver provideTaskStackTransitionObserver(ShellInit shellInit, Lazy lazy, ShellCommandHandler shellCommandHandler, Lazy lazy2) {
        return new TaskStackTransitionObserver(shellInit, lazy, shellCommandHandler, lazy2);
    }

    @WMSingleton
    public static Optional<TaskViewFactory> provideTaskViewFactory(TaskViewFactoryController taskViewFactoryController) {
        return Optional.of(taskViewFactoryController.asTaskViewFactory());
    }

    @WMSingleton
    public static TaskViewFactoryController provideTaskViewFactoryController(ShellTaskOrganizer shellTaskOrganizer, @ShellMainThread ShellExecutor shellExecutor, SyncTransactionQueue syncTransactionQueue, TaskViewTransitions taskViewTransitions) {
        return new TaskViewFactoryController(shellTaskOrganizer, shellExecutor, syncTransactionQueue, taskViewTransitions);
    }

    @WMSingleton
    public static TaskViewRepository provideTaskViewRepository() {
        return new TaskViewRepository();
    }

    @WMSingleton
    public static TaskViewTransitions provideTaskViewTransitions(Transitions transitions, TaskViewRepository taskViewRepository, ShellTaskOrganizer shellTaskOrganizer, Optional<BubbleHelper> optional) {
        return new TaskViewTransitions(transitions, taskViewRepository, shellTaskOrganizer, optional, Optional.empty());
    }

    @WMSingleton
    public static TransactionPool provideTransactionPool() {
        return new TransactionPool();
    }

    @WMSingleton
    public static Transitions provideTransitions(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, TransactionPool transactionPool, DisplayController displayController, DisplayInsetsController displayInsetsController, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread Handler handler, @ShellAnimationThread ShellExecutor shellExecutor2, TransitionLeashManager transitionLeashManager, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, HomeTransitionObserver homeTransitionObserver, FocusTransitionObserver focusTransitionObserver) {
        return new Transitions(context, shellInit, shellCommandHandler, shellController, shellTaskOrganizer, transactionPool, displayController, displayInsetsController, shellExecutor, handler, shellExecutor2, transitionLeashManager, rootTaskDisplayAreaOrganizer, homeTransitionObserver, focusTransitionObserver);
    }

    @WMSingleton
    public static TransitionLeashManager provideTransitionsLeashManager() {
        return new TransitionLeashManager();
    }

    @WMSingleton
    public static Optional<UnfoldAnimationController> provideUnfoldController(@DynamicOverride Lazy lazy, Optional<ShellUnfoldProgressProvider> optional) {
        return (!optional.isPresent() || optional.get() == ShellUnfoldProgressProvider.NO_PROVIDER) ? Optional.empty() : (Optional) lazy.get();
    }

    @WMSingleton
    public static Optional<UnfoldTransitionHandler> provideUnfoldTransitionHandler(Optional<ShellUnfoldProgressProvider> optional, @DynamicOverride Lazy lazy) {
        return (!optional.isPresent() || optional.get() == ShellUnfoldProgressProvider.NO_PROVIDER) ? Optional.empty() : (Optional) lazy.get();
    }

    @WMSingleton
    public static WindowManagerShellWrapper provideWindowManagerShellWrapper(@ShellMainThread ShellExecutor shellExecutor) {
        return new WindowManagerShellWrapper(shellExecutor);
    }

    @WMSingleton
    public static TaskStackListenerImpl providerTaskStackListenerImpl(@ShellMainThread Handler handler) {
        return new TaskStackListenerImpl(handler);
    }

    @WMSingleton
    public static Optional<DesktopMode> providesDesktopMode(DesktopState desktopState, @DynamicOverride Optional<Lazy> optional) {
        WMShellBaseModule$$ExternalSyntheticLambda8 wMShellBaseModule$$ExternalSyntheticLambda8 = new WMShellBaseModule$$ExternalSyntheticLambda8(3);
        wMShellBaseModule$$ExternalSyntheticLambda8.f$0 = desktopState;
        VarHandle.storeStoreFence();
        return optional.flatMap(wMShellBaseModule$$ExternalSyntheticLambda8);
    }

    @WMSingleton
    public static Optional<DesktopTasksController> providesDesktopTasksController(DesktopState desktopState, @DynamicOverride Optional<Lazy> optional) {
        WMShellBaseModule$$ExternalSyntheticLambda8 wMShellBaseModule$$ExternalSyntheticLambda8 = new WMShellBaseModule$$ExternalSyntheticLambda8(0);
        wMShellBaseModule$$ExternalSyntheticLambda8.f$0 = desktopState;
        VarHandle.storeStoreFence();
        return optional.flatMap(wMShellBaseModule$$ExternalSyntheticLambda8);
    }

    @WMSingleton
    public static Optional<OneHandedController> providesOneHandedController(@DynamicOverride Optional<OneHandedController> optional) {
        return SystemProperties.getBoolean(OneHandedController.SUPPORT_ONE_HANDED_MODE, false) ? optional : Optional.empty();
    }

    @WMSingleton
    public static PipBoundsAlgorithm providesPipBoundsAlgorithm(Context context, PipBoundsState pipBoundsState, PipSnapAlgorithm pipSnapAlgorithm, PhonePipKeepClearAlgorithm phonePipKeepClearAlgorithm, PipDisplayLayoutState pipDisplayLayoutState, PipDesktopState pipDesktopState, SizeSpecSource sizeSpecSource) {
        return new PipBoundsAlgorithm(context, pipBoundsState, pipSnapAlgorithm, phonePipKeepClearAlgorithm, pipDisplayLayoutState, pipDesktopState, sizeSpecSource);
    }

    @WMSingleton
    public static Optional<SplitScreenController> providesSplitScreenController(@DynamicOverride Optional<SplitScreenController> optional, Context context) {
        return ActivityTaskManager.supportsSplitScreenMultiWindow(context) ? optional : Optional.empty();
    }

    public abstract AppHandleNotifier getAppHandleNotifier();

    public abstract AppZoomOutController optionalAppZoomOutController();

    public abstract ShellBackAnimationRegistry optionalBackAnimationRegistry();

    public abstract BubbleHelper optionalBubbleHepler();

    public abstract BubbleController optionalBubblesController();

    @DynamicOverride
    public abstract DesksOrganizer optionalDesksOrganizer();

    @DynamicOverride
    public abstract DesktopMode optionalDesktopMode();

    @DynamicOverride
    public abstract DesktopTasksController optionalDesktopTasksController();

    @DynamicOverride
    public abstract DesktopUserRepositories optionalDesktopUserRepositories();

    public abstract DesktopWallpaperActivityTokenProvider optionalDesktopWallpaperActivityTokenProvider();

    @DynamicOverride
    public abstract FreeformComponents optionalFreeformComponents();

    @DynamicOverride
    public abstract FullscreenTaskListener optionalFullscreenTaskListener();

    @DynamicOverride
    public abstract InteractiveTasksTransitionObserver optionalInteractiveTasksTransitionObserver();

    @DynamicOverride
    public abstract MixedTransitionHandler optionalMixedTransitionHandler();

    @DynamicOverride
    public abstract OneHandedController optionalOneHandedController();

    @DynamicOverride
    public abstract ZoomController optionalOplusZoomController();

    @DynamicOverride
    public abstract PackageUpdateController optionalPackageUpdateController();

    public abstract RecentsTransitionHandler optionalRecentsTransitionHandler();

    public abstract ScrollToTopController optionalScrollToTopController();

    public abstract ShellUnfoldProgressProvider optionalShellUnfoldProgressProvider();

    @DynamicOverride
    public abstract SplitScreenController optionalSplitScreenController();

    @DynamicOverride
    public abstract StartingWindowTypeAlgorithm optionalStartingWindowTypeAlgorithm();

    @DynamicOverride
    public abstract UnfoldAnimationController optionalUnfoldController();

    @DynamicOverride
    public abstract UnfoldTransitionHandler optionalUnfoldTransitionHandler();

    public abstract WindowDecorViewModel optionalWindowDecorViewModel();

    @ContainerHierarchyCreateTriggerOverride
    public abstract Object provideIndependentContainerHierarchyComponentsToCreateOverride();

    @ShellCreateTriggerOverride
    public abstract Object provideIndependentShellComponentsToCreateOverride();
}
