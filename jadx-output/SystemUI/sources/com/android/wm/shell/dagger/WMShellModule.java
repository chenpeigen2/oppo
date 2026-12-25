package com.android.wm.shell.dagger;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityTaskManager;
import android.app.IActivityTaskManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.hardware.devicestate.DeviceStateManager;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.os.UserManager;
import android.view.Choreographer;
import android.view.IWindowManager;
import android.view.SurfaceControl;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.window.DesktopExperienceFlags;
import android.window.TaskSnapshotManager;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.internal.util.LatencyTracker;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.activityembedding.ActivityEmbeddingController;
import com.android.wm.shell.apptoweb.AppToWebGenericLinksParser;
import com.android.wm.shell.apptoweb.AppToWebRepository;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl;
import com.android.wm.shell.apptoweb.AssistContentRequester;
import com.android.wm.shell.apptoweb.data.AppToWebDatastoreRepository;
import com.android.wm.shell.appzoomout.AppZoomOutController;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.bubbles.BubbleRootTask;
import com.android.wm.shell.bubbles.BubbleTaskUnfoldTransitionMerger;
import com.android.wm.shell.bubbles.bar.DragToBubbleController;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.common.ClientFullscreenRequestController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.HomeIntentProvider;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.common.LockTaskChangeListener;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorSurface;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.QuitFocusedAppKeyGestureHandler;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.SystemWindows;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.common.UserProfileContexts;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.split.SplitState;
import com.android.wm.shell.common.suppliers.TransactionSupplier;
import com.android.wm.shell.common.transition.TransitionStateHolder;
import com.android.wm.shell.compatui.api.CompatUIHandler;
import com.android.wm.shell.compatui.api.CompatUISharedRepositoryCleanUp;
import com.android.wm.shell.compatui.letterbox.DelegateLetterboxTransitionObserver;
import com.android.wm.shell.compatui.letterbox.LetterboxCommandHandler;
import com.android.wm.shell.compatui.letterbox.config.DefaultLetterboxDependenciesHelper;
import com.android.wm.shell.compatui.letterbox.config.IgnoreLetterboxDependenciesHelper;
import com.android.wm.shell.compatui.letterbox.config.LetterboxDependenciesHelper;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxCleanupAdapter;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskListenerAdapter;
import com.android.wm.shell.crashhandling.ShellCrashHandler;
import com.android.wm.shell.dagger.hierarchy.ContainerHierarchyDependency;
import com.android.wm.shell.desktopmode.CloseDesktopTaskTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopActivityOrientationChangeHandler;
import com.android.wm.shell.desktopmode.DesktopAnimationConfiguration;
import com.android.wm.shell.desktopmode.DesktopBackNavTransitionObserver;
import com.android.wm.shell.desktopmode.DesktopDisplayEventHandler;
import com.android.wm.shell.desktopmode.DesktopImeHandler;
import com.android.wm.shell.desktopmode.DesktopImmersiveController;
import com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver;
import com.android.wm.shell.desktopmode.DesktopMinimizationTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopModeDragAndDropAnimatorHelper;
import com.android.wm.shell.desktopmode.DesktopModeDragAndDropTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler;
import com.android.wm.shell.desktopmode.DesktopModeLoggerTransitionObserver;
import com.android.wm.shell.desktopmode.DesktopModeMoveToDisplayTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopModeShellCommandHandler;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopRemoteListener;
import com.android.wm.shell.desktopmode.DesktopTaskChangeListener;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopTasksLimiter;
import com.android.wm.shell.desktopmode.DesktopTasksTransitionObserver;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.DisplayDisconnectTransitionHandler;
import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler;
import com.android.wm.shell.desktopmode.ExitDesktopTaskTransitionHandler;
import com.android.wm.shell.desktopmode.FreeformFallbackTransitionHandler;
import com.android.wm.shell.desktopmode.FreeformFallbackTransitionObserver;
import com.android.wm.shell.desktopmode.NormalAppLayerController;
import com.android.wm.shell.desktopmode.NormalAppLayerHandler;
import com.android.wm.shell.desktopmode.OverviewToDesktopTransitionObserver;
import com.android.wm.shell.desktopmode.PipDisplayDisconnectHandler;
import com.android.wm.shell.desktopmode.PipDisplayReconnectHandler;
import com.android.wm.shell.desktopmode.ReturnToDragStartAnimator;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import com.android.wm.shell.desktopmode.ShellDesktopStateImpl;
import com.android.wm.shell.desktopmode.SnapController;
import com.android.wm.shell.desktopmode.SpringDragToDesktopTransitionHandler;
import com.android.wm.shell.desktopmode.ToggleResizeDesktopTaskTransitionHandler;
import com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.desktopmode.WindowDragTransitionHandler;
import com.android.wm.shell.desktopmode.api.DesktopMode;
import com.android.wm.shell.desktopmode.api.impl.DesktopModeAidlProvider;
import com.android.wm.shell.desktopmode.api.impl.DesktopModeImpl;
import com.android.wm.shell.desktopmode.clientfullscreenrequest.DesktopFullscreenRequestHandler;
import com.android.wm.shell.desktopmode.compatui.SystemModalsTransitionHandler;
import com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer;
import com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstListenerManager;
import com.android.wm.shell.desktopmode.desktoptaskshandlers.DesktopTasksTransitionHandler;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityUtils;
import com.android.wm.shell.desktopmode.education.AppHandleEducationController;
import com.android.wm.shell.desktopmode.education.AppHandleEducationFilter;
import com.android.wm.shell.desktopmode.education.AppToWebEducationController;
import com.android.wm.shell.desktopmode.education.AppToWebEducationFilter;
import com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository;
import com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository;
import com.android.wm.shell.desktopmode.homescreenpeeking.DesktopHomeScreenPeekController;
import com.android.wm.shell.desktopmode.multidesks.DeskSwitchTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DesksController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.draganddrop.GlobalDragListener;
import com.android.wm.shell.freeform.FreeformComponents;
import com.android.wm.shell.freeform.FreeformTaskListener;
import com.android.wm.shell.freeform.FreeformTaskTransitionHandler;
import com.android.wm.shell.freeform.FreeformTaskTransitionObserver;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarter;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarterInitializer;
import com.android.wm.shell.freeform.TaskChangeListener;
import com.android.wm.shell.fullscreen.FullscreenDisconnectHandler;
import com.android.wm.shell.fullscreen.FullscreenReconnectHandler;
import com.android.wm.shell.fullscreen.FullscreenTaskTransitionObserver;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.onehanded.OneHandedController;
import com.android.wm.shell.packageupdate.PackageUpdateController;
import com.android.wm.shell.packageupdate.PackageUpdateTransitionHandler;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerFlags;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerHandler;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerUiState;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip2.phone.PipDisplayTransferHandler;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.recents.PerDisplayRecentsTransitionStateListener;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.scrolltotop.ScrollToTopController;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.annotations.ShellAnimationThread;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellDesktopThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.annotations.ShellMainThreadImmediate;
import com.android.wm.shell.shared.bubbles.BubbleFeatureConfig;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.HomeTransitionObserver;
import com.android.wm.shell.transition.InteractiveTasksTransitionObserver;
import com.android.wm.shell.transition.MixedTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import com.android.wm.shell.unfold.UnfoldAnimationController;
import com.android.wm.shell.unfold.UnfoldBackgroundController;
import com.android.wm.shell.unfold.UnfoldTransitionHandler;
import com.android.wm.shell.unfold.animation.FullscreenUnfoldTaskAnimator;
import com.android.wm.shell.unfold.animation.SplitTaskUnfoldAnimator;
import com.android.wm.shell.unfold.qualifier.UnfoldShellTransition;
import com.android.wm.shell.unfold.qualifier.UnfoldTransition;
import com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.FluidTaskResizer;
import com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController;
import com.android.wm.shell.windowdecor.MultiDisplayTaskMover;
import com.android.wm.shell.windowdecor.VeiledTaskResizer;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalSystemViewContainer;
import com.android.wm.shell.windowdecor.common.CaptionVisibilityHelper;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl;
import com.android.wm.shell.windowdecor.common.viewhost.DefaultWindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.common.viewhost.PooledWindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController;
import com.android.wm.shell.windowdecor.education.DesktopWindowingEducationTooltipController;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingDecorViewModel;
import com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier;
import com.google.android.msdl.domain.MSDLPlayer;
import com.oplus.zoom.ZoomController;
import com.oplus.zoom.common.LogD;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class WMShellModule {
    @WMSingleton
    public static DragToBubbleController getDragToBubbleController(Context context, BubbleController bubbleController) {
        return new DragToBubbleController(context, bubbleController);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Optional lambda$provideDesktopBackNavTransitionObserver$1(Optional optional, Optional optional2, DesksOrganizer desksOrganizer, Transitions transitions, DesktopState desktopState, ShellInit shellInit, DesktopUserRepositories desktopUserRepositories) {
        return Optional.of(new DesktopBackNavTransitionObserver(desktopUserRepositories, (DesktopMixedTransitionHandler) optional.get(), (BackAnimationController) optional2.get(), desksOrganizer, transitions, desktopState, shellInit));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Optional lambda$provideDesktopTasksTransitionObserver$0(Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, Optional optional, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, DisplayController displayController, Optional optional2, DesktopState desktopState, ShellInit shellInit, DesktopUserRepositories desktopUserRepositories) {
        return Optional.of(new DesktopTasksTransitionObserver(desktopUserRepositories, transitions, shellTaskOrganizer, (DesktopMixedTransitionHandler) optional.get(), desktopWallpaperActivityTokenProvider, displayController, (PinnedLayerController) optional2.orElse(null), desktopState, shellInit));
    }

    @WMSingleton
    public static Optional<DesktopActivityOrientationChangeHandler> provideActivityOrientationHandler(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, TaskStackListenerImpl taskStackListenerImpl, ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler, @DynamicOverride DesktopUserRepositories desktopUserRepositories, DisplayController displayController, DesktopState desktopState) {
        return desktopState.canEnterDesktopMode() ? Optional.of(new DesktopActivityOrientationChangeHandler(context, shellInit, shellTaskOrganizer, taskStackListenerImpl, toggleResizeDesktopTaskTransitionHandler, desktopUserRepositories, displayController, desktopState)) : Optional.empty();
    }

    public static AdditionalSystemViewContainer.Factory provideAdditionalSystemViewContainerFactory() {
        return new AdditionalSystemViewContainer.Factory();
    }

    @WMSingleton
    public static AppHandleEducationController provideAppHandleEducationController(Context context, AppHandleEducationFilter appHandleEducationFilter, AppHandleEducationDatastoreRepository appHandleEducationDatastoreRepository, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopWindowingEducationTooltipController desktopWindowingEducationTooltipController, @ShellMainThread CoroutineScope coroutineScope, @ShellBackgroundThread MainCoroutineDispatcher mainCoroutineDispatcher, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopState desktopState) {
        return new AppHandleEducationController(context, appHandleEducationFilter, appHandleEducationDatastoreRepository, windowDecorCaptionRepository, desktopWindowingEducationTooltipController, coroutineScope, mainCoroutineDispatcher, desktopModeUiEventLogger, desktopState);
    }

    @WMSingleton
    public static AppHandleEducationDatastoreRepository provideAppHandleEducationDatastoreRepository(Context context) {
        return new AppHandleEducationDatastoreRepository(context);
    }

    @WMSingleton
    public static AppHandleEducationFilter provideAppHandleEducationFilter(Context context, AppHandleEducationDatastoreRepository appHandleEducationDatastoreRepository) {
        return new AppHandleEducationFilter(context, appHandleEducationDatastoreRepository);
    }

    @WMSingleton
    public static AppHandleNotifier provideAppHandleNotifier(@ShellMainThread ShellExecutor shellExecutor, WindowDecorCaptionRepository windowDecorCaptionRepository, @ShellMainThread CoroutineScope coroutineScope) {
        return new AppHandleNotifier(shellExecutor, windowDecorCaptionRepository, coroutineScope);
    }

    @WMSingleton
    public static WindowDecorCaptionRepository provideAppHandleRepository() {
        return new WindowDecorCaptionRepository();
    }

    @WMSingleton
    public static AppToWebDatastoreRepository provideAppToWebDatastoreRepository(Context context, @ShellBackgroundThread CoroutineScope coroutineScope) {
        return new AppToWebDatastoreRepository(context, coroutineScope);
    }

    @WMSingleton
    public static AppToWebEducationController provideAppToWebEducationController(Context context, AppToWebEducationFilter appToWebEducationFilter, AppToWebEducationDatastoreRepository appToWebEducationDatastoreRepository, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopWindowingEducationPromoController desktopWindowingEducationPromoController, @ShellMainThread CoroutineScope coroutineScope, @ShellBackgroundThread MainCoroutineDispatcher mainCoroutineDispatcher, DesktopState desktopState) {
        return new AppToWebEducationController(context, appToWebEducationFilter, appToWebEducationDatastoreRepository, windowDecorCaptionRepository, desktopWindowingEducationPromoController, coroutineScope, mainCoroutineDispatcher, desktopState);
    }

    @WMSingleton
    public static AppToWebEducationDatastoreRepository provideAppToWebEducationDatastoreRepository(Context context) {
        return new AppToWebEducationDatastoreRepository(context);
    }

    @WMSingleton
    public static AppToWebEducationFilter provideAppToWebEducationFilter(Context context, AppToWebEducationDatastoreRepository appToWebEducationDatastoreRepository, AppToWebRepository appToWebRepository, FocusTransitionObserver focusTransitionObserver) {
        return new AppToWebEducationFilter(context, appToWebEducationDatastoreRepository, appToWebRepository, focusTransitionObserver);
    }

    @WMSingleton
    public static AppToWebRepository provideAppToWebRepository(AppToWebRepositoryImpl appToWebRepositoryImpl, Optional<DesktopModeWindowDecorViewModel> optional) {
        return (DesktopExperienceFlags.ENABLE_WINDOW_DECORATION_REFACTOR.isTrue() || optional.isEmpty()) ? appToWebRepositoryImpl : optional.get();
    }

    @WMSingleton
    public static AppToWebRepositoryImpl provideAppToWebRepositoryImpl(Context context, AssistContentRequester assistContentRequester, AppToWebGenericLinksParser appToWebGenericLinksParser, AppToWebDatastoreRepository appToWebDatastoreRepository, @ShellMainThread CoroutineScope coroutineScope, @ShellBackgroundThread CoroutineScope coroutineScope2, ShellTaskOrganizer shellTaskOrganizer, LauncherApps launcherApps, ShellInit shellInit, ShellController shellController, ShellCommandHandler shellCommandHandler) {
        return new AppToWebRepositoryImpl(context, assistContentRequester, appToWebGenericLinksParser, appToWebDatastoreRepository, coroutineScope, coroutineScope2, shellTaskOrganizer, launcherApps, shellInit, shellController, shellCommandHandler);
    }

    @WMSingleton
    public static AppZoomOutController provideAppZoomOutController(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, DisplayLayout displayLayout, @ShellMainThread ShellExecutor shellExecutor, InteractionJankMonitor interactionJankMonitor) {
        return AppZoomOutController.create(context, shellInit, shellTaskOrganizer, displayController, displayLayout, shellExecutor, interactionJankMonitor);
    }

    public static AssistContentRequester provideAssistContentRequester(Context context, @ShellMainThread ShellExecutor shellExecutor, @ShellBackgroundThread ShellExecutor shellExecutor2) {
        return new AssistContentRequester(context, shellExecutor, shellExecutor2);
    }

    @WMSingleton
    public static CaptionVisibilityHelper provideCaptionVisibilityHelper(@NonNull DisplayController displayController, @NonNull DesktopModeCompatPolicy desktopModeCompatPolicy, @NonNull DesktopState desktopState, Optional<BubbleController> optional, LockTaskChangeListener lockTaskChangeListener) {
        return new CaptionVisibilityHelper(displayController, desktopModeCompatPolicy, desktopState, optional, lockTaskChangeListener);
    }

    @WMSingleton
    public static Optional<ClientFullscreenRequestController> provideClientFullscreenRequestController(ShellInit shellInit, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer) {
        return Optional.of(new ClientFullscreenRequestController(shellInit, transitions, shellTaskOrganizer));
    }

    @WMSingleton
    public static CloseDesktopTaskTransitionHandler provideCloseDesktopTaskTransitionHandler(Context context, @ShellMainThread ShellExecutor shellExecutor, @ShellAnimationThread ShellExecutor shellExecutor2, @ShellAnimationThread Handler handler) {
        return new CloseDesktopTaskTransitionHandler(context, shellExecutor, shellExecutor2, handler);
    }

    @WMSingleton
    public static DeskSwitchTransitionHandler provideDeskSwitchTransitionHandler(Context context, @DynamicOverride DesktopUserRepositories desktopUserRepositories, DesktopState desktopState, Transitions transitions, DisplayController displayController, @ShellMainThread Handler handler, InteractionJankMonitor interactionJankMonitor, SnapController snapController) {
        return new DeskSwitchTransitionHandler(context, desktopUserRepositories, desktopState, transitions, displayController, handler, interactionJankMonitor, snapController);
    }

    @DynamicOverride
    @WMSingleton
    public static DesksOrganizer provideDesksOrganizer(@NonNull ShellInit shellInit, @NonNull ShellCommandHandler shellCommandHandler, @NonNull ShellTaskOrganizer shellTaskOrganizer, @NonNull LaunchAdjacentController launchAdjacentController, @NonNull RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer) {
        return new RootTaskDesksOrganizer(shellInit, shellCommandHandler, shellTaskOrganizer, launchAdjacentController, rootTaskDisplayAreaOrganizer);
    }

    @WMSingleton
    public static Optional<DesksTransitionObserver> provideDesksTransitionObserver(@DynamicOverride DesktopUserRepositories desktopUserRepositories, @DynamicOverride DesksOrganizer desksOrganizer, @NonNull Transitions transitions, @NonNull DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, @NonNull @ShellMainThread CoroutineScope coroutineScope, DesktopState desktopState, @NonNull DesktopModeEventLogger desktopModeEventLogger, @NonNull ShellController shellController, @NonNull DisplayController displayController, DesktopHomeScreenPeekController desktopHomeScreenPeekController) {
        return desktopState.canEnterDesktopModeOrShowAppHandle() ? Optional.of(new DesksTransitionObserver(desktopUserRepositories, desksOrganizer, transitions, desktopWallpaperActivityTokenProvider, coroutineScope, desktopModeEventLogger, shellController, displayController, desktopHomeScreenPeekController)) : Optional.empty();
    }

    @WMSingleton
    public static Optional<DesktopBackNavTransitionObserver> provideDesktopBackNavTransitionObserver(Optional<DesktopUserRepositories> optional, Optional<DesktopMixedTransitionHandler> optional2, Optional<BackAnimationController> optional3, @DynamicOverride DesksOrganizer desksOrganizer, Transitions transitions, DesktopState desktopState, ShellInit shellInit) {
        WMShellModule$$ExternalSyntheticLambda4 wMShellModule$$ExternalSyntheticLambda4 = new WMShellModule$$ExternalSyntheticLambda4();
        wMShellModule$$ExternalSyntheticLambda4.f$0 = optional2;
        wMShellModule$$ExternalSyntheticLambda4.f$1 = optional3;
        wMShellModule$$ExternalSyntheticLambda4.f$2 = desksOrganizer;
        wMShellModule$$ExternalSyntheticLambda4.f$3 = transitions;
        wMShellModule$$ExternalSyntheticLambda4.f$4 = desktopState;
        wMShellModule$$ExternalSyntheticLambda4.f$5 = shellInit;
        VarHandle.storeStoreFence();
        return optional.flatMap(wMShellModule$$ExternalSyntheticLambda4);
    }

    @WMSingleton
    public static Optional<DesktopDisplayEventHandler> provideDesktopDisplayEventHandler(ShellInit shellInit, @ShellMainThread CoroutineScope coroutineScope, ShellController shellController, DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, @DynamicOverride DesksOrganizer desksOrganizer, Optional<DesktopUserRepositories> optional, Optional<DesktopTasksController> optional2, Optional<DesktopDisplayModeController> optional3, DesktopRepositoryInitializer desktopRepositoryInitializer, Optional<DesksTransitionObserver> optional4, DesktopState desktopState, Transitions transitions, KeyguardManager keyguardManager) {
        return !desktopState.canEnterDesktopMode() ? Optional.empty() : Optional.of(new DesktopDisplayEventHandler(shellInit, coroutineScope, shellController, displayController, rootTaskDisplayAreaOrganizer, desksOrganizer, desktopRepositoryInitializer, optional.get(), optional2.get(), optional3.get(), optional4.get(), desktopState, transitions, keyguardManager));
    }

    @WMSingleton
    public static Optional<DesktopDisplayModeController> provideDesktopDisplayModeController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, Transitions transitions, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, IWindowManager iWindowManager, ShellTaskOrganizer shellTaskOrganizer, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, InputManager inputManager, DisplayController displayController, @ShellMainThread Handler handler, @ShellMainThread ShellExecutor shellExecutor, DesktopState desktopState, DeviceStateManager deviceStateManager) {
        return !desktopState.canEnterDesktopMode() ? Optional.empty() : Optional.of(new DesktopDisplayModeController(context, shellInit, shellCommandHandler, shellController, transitions, rootTaskDisplayAreaOrganizer, iWindowManager, shellTaskOrganizer, desktopWallpaperActivityTokenProvider, inputManager, displayController, handler, shellExecutor, desktopState, deviceStateManager));
    }

    @WMSingleton
    public static Optional<DesktopFirstListenerManager> provideDesktopFirstListenerManager(@NonNull DesktopState desktopState, @NonNull ShellInit shellInit, @NonNull RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, @NonNull DisplayController displayController) {
        return desktopState.canEnterDesktopMode() ? Optional.of(new DesktopFirstListenerManager(shellInit, rootTaskDisplayAreaOrganizer, displayController)) : Optional.empty();
    }

    @WMSingleton
    public static DesktopFullscreenRequestHandler provideDesktopFullscreenRequestHandler(ShellInit shellInit, Context context, @DynamicOverride DesktopUserRepositories desktopUserRepositories, @DynamicOverride DesksOrganizer desksOrganizer, DesksController desksController, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, DisplayController displayController, Optional<ClientFullscreenRequestController> optional) {
        return new DesktopFullscreenRequestHandler(shellInit, context, desktopUserRepositories, desksOrganizer, desksController, desktopWallpaperActivityTokenProvider, displayController, optional);
    }

    @WMSingleton
    public static Optional<DesktopImeHandler> provideDesktopImeHandler(Optional<DesktopUserRepositories> optional, FocusTransitionObserver focusTransitionObserver, DisplayImeController displayImeController, Optional<DesktopModeWindowDecorViewModel> optional2, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, @ShellMainThread ShellExecutor shellExecutor, @ShellAnimationThread ShellExecutor shellExecutor2, Context context, ShellInit shellInit, DesktopState desktopState) {
        return !desktopState.canEnterDesktopMode() ? Optional.empty() : Optional.of(new DesktopImeHandler(optional.get(), focusTransitionObserver, shellTaskOrganizer, displayImeController, optional2, displayController, transitions, shellExecutor, shellExecutor2, context, shellInit));
    }

    @WMSingleton
    public static Optional<DesktopImmersiveController> provideDesktopImmersiveController(ShellInit shellInit, Transitions transitions, @DynamicOverride DesktopUserRepositories desktopUserRepositories, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, ShellCommandHandler shellCommandHandler, DesktopState desktopState) {
        return desktopState.canEnterDesktopModeOrShowAppHandle() ? Optional.of(new DesktopImmersiveController(shellInit, transitions, desktopUserRepositories, displayController, shellTaskOrganizer, shellCommandHandler)) : Optional.empty();
    }

    @WMSingleton
    public static Optional<DesktopInOrderTransitionObserver> provideDesktopInOrderTransitionObserver(ShellInit shellInit, Optional<DesktopImmersiveController> optional, FocusTransitionObserver focusTransitionObserver, Optional<DesksTransitionObserver> optional2, DesktopState desktopState, Optional<DesktopImeHandler> optional3, Optional<DesktopBackNavTransitionObserver> optional4, DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver) {
        return desktopState.canEnterDesktopMode() ? Optional.of(new DesktopInOrderTransitionObserver(optional, focusTransitionObserver, optional2, optional3, optional4, desktopModeLoggerTransitionObserver)) : Optional.empty();
    }

    @WMSingleton
    public static DesktopMinimizationTransitionHandler provideDesktopMinimizationTransitionHandler(@ShellMainThread ShellExecutor shellExecutor, @ShellAnimationThread ShellExecutor shellExecutor2, DisplayController displayController, @ShellAnimationThread Handler handler) {
        return new DesktopMinimizationTransitionHandler(shellExecutor, shellExecutor2, displayController, handler);
    }

    @WMSingleton
    public static Optional<DesktopMixedTransitionHandler> provideDesktopMixedTransitionHandler(Context context, Transitions transitions, @DynamicOverride DesktopUserRepositories desktopUserRepositories, FreeformTaskTransitionHandler freeformTaskTransitionHandler, CloseDesktopTaskTransitionHandler closeDesktopTaskTransitionHandler, DesktopFullscreenRequestHandler desktopFullscreenRequestHandler, Optional<DesktopImmersiveController> optional, DesktopMinimizationTransitionHandler desktopMinimizationTransitionHandler, DesktopModeDragAndDropTransitionHandler desktopModeDragAndDropTransitionHandler, Optional<SystemModalsTransitionHandler> optional2, InteractionJankMonitor interactionJankMonitor, @ShellMainThread Handler handler, ShellInit shellInit, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesktopState desktopState, Optional<DesksTransitionObserver> optional3, DeskSwitchTransitionHandler deskSwitchTransitionHandler) {
        return (desktopState.canEnterDesktopMode() || desktopState.overridesShowAppHandle()) ? Optional.of(new DesktopMixedTransitionHandler(context, transitions, desktopUserRepositories, freeformTaskTransitionHandler, closeDesktopTaskTransitionHandler, optional.get(), desktopFullscreenRequestHandler, desktopMinimizationTransitionHandler, desktopModeDragAndDropTransitionHandler, optional2, interactionJankMonitor, handler, shellInit, rootTaskDisplayAreaOrganizer, optional3.get(), deskSwitchTransitionHandler)) : Optional.empty();
    }

    @DynamicOverride
    @WMSingleton
    public static DesktopMode provideDesktopMode(Optional<DesktopTasksController> optional, Optional<DesktopFirstListenerManager> optional2, DesktopHomeScreenPeekController desktopHomeScreenPeekController, @ShellMainThread ShellExecutor shellExecutor) {
        return new DesktopModeImpl(optional, optional2, desktopHomeScreenPeekController, shellExecutor);
    }

    @WMSingleton
    public static DesktopModeDragAndDropAnimatorHelper provideDesktopModeDragAndDropAnimatorHelper(Context context) {
        return new DesktopModeDragAndDropAnimatorHelper(context, new WMShellModule$$ExternalSyntheticLambda3());
    }

    @WMSingleton
    public static DesktopModeDragAndDropTransitionHandler provideDesktopModeDragAndDropTransitionHandler(Transitions transitions, DesktopModeDragAndDropAnimatorHelper desktopModeDragAndDropAnimatorHelper) {
        return new DesktopModeDragAndDropTransitionHandler(transitions, desktopModeDragAndDropAnimatorHelper);
    }

    @WMSingleton
    public static DesktopModeEventLogger provideDesktopModeEventLogger() {
        return new DesktopModeEventLogger();
    }

    @WMSingleton
    public static Optional<DesktopModeKeyGestureHandler> provideDesktopModeKeyGestureHandler(Context context, Optional<DesktopModeWindowDecorViewModel> optional, Optional<DesktopTasksController> optional2, @DynamicOverride DesktopUserRepositories desktopUserRepositories, InputManager inputManager, ShellTaskOrganizer shellTaskOrganizer, FocusTransitionObserver focusTransitionObserver, @ShellMainThread ShellExecutor shellExecutor, DisplayController displayController, DesktopState desktopState, AccessibilityManager accessibilityManager, ShellController shellController, KeyguardManager keyguardManager) {
        return desktopState.canEnterDesktopMode() ? Optional.of(new DesktopModeKeyGestureHandler(context, optional, optional2, desktopUserRepositories, inputManager, shellTaskOrganizer, focusTransitionObserver, shellExecutor, displayController, desktopState, accessibilityManager, shellController, keyguardManager)) : Optional.empty();
    }

    @WMSingleton
    public static DesktopModeLoggerTransitionObserver provideDesktopModeLoggerTransitionObserver(ShellInit shellInit, DesktopModeEventLogger desktopModeEventLogger, Optional<DesktopTasksLimiter> optional, DesktopState desktopState, @DynamicOverride DesksOrganizer desksOrganizer) {
        return new DesktopModeLoggerTransitionObserver(shellInit, desktopModeEventLogger, optional, desktopState, desksOrganizer);
    }

    @WMSingleton
    public static Optional<DesktopModeWindowDecorViewModel> provideDesktopModeWindowDecorViewModel(Context context, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread Handler handler, @ShellMainThread Choreographer choreographer, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, @ShellMainThreadImmediate CoroutineScope coroutineScope2, @ShellBackgroundThread CoroutineScope coroutineScope3, @ShellBackgroundThread ShellExecutor shellExecutor2, ShellInit shellInit, ShellCommandHandler shellCommandHandler, IWindowManager iWindowManager, ShellTaskOrganizer shellTaskOrganizer, @DynamicOverride DesktopUserRepositories desktopUserRepositories, DisplayController displayController, ShellController shellController, DisplayInsetsController displayInsetsController, SyncTransactionQueue syncTransactionQueue, Transitions transitions, Optional<DesktopTasksController> optional, Optional<DesktopImmersiveController> optional2, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, InteractionJankMonitor interactionJankMonitor, AppToWebGenericLinksParser appToWebGenericLinksParser, AppToWebRepositoryImpl appToWebRepositoryImpl, AssistContentRequester assistContentRequester, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, MultiInstanceHelper multiInstanceHelper, AppHandleEducationController appHandleEducationController, CaptionVisibilityHelper captionVisibilityHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, Optional<DesktopActivityOrientationChangeHandler> optional3, FocusTransitionObserver focusTransitionObserver, DesktopModeEventLogger desktopModeEventLogger, DesktopModeUiEventLogger desktopModeUiEventLogger, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, PerDisplayRecentsTransitionStateListener perDisplayRecentsTransitionStateListener, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopTilingDecorViewModel desktopTilingDecorViewModel, MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController, Optional<CompatUIHandler> optional4, @DynamicOverride DesksOrganizer desksOrganizer, ShellDesktopState shellDesktopState, DesktopConfig desktopConfig, UserProfileContexts userProfileContexts, LockTaskChangeListener lockTaskChangeListener, Optional<PinnedLayerController> optional5, Optional<PinnedLayerUiState> optional6, FluidTaskResizer fluidTaskResizer, VeiledTaskResizer veiledTaskResizer, MultiDisplayTaskMover multiDisplayTaskMover, SnapController snapController, DecorThemeUtil.Factory factory) {
        return !shellDesktopState.canEnterDesktopModeOrShowAppHandle() ? Optional.empty() : Optional.of(new DesktopModeWindowDecorViewModel(context, shellExecutor, handler, choreographer, mainCoroutineDispatcher, coroutineScope, coroutineScope2, coroutineScope3, shellExecutor2, shellInit, shellCommandHandler, iWindowManager, shellTaskOrganizer, desktopUserRepositories, displayController, shellController, displayInsetsController, syncTransactionQueue, transitions, optional, optional2.get(), rootTaskDisplayAreaOrganizer, interactionJankMonitor, appToWebGenericLinksParser, appToWebRepositoryImpl, assistContentRequester, windowDecorViewHostSupplier, multiInstanceHelper, appHandleEducationController, captionVisibilityHelper, windowDecorCaptionRepository, optional3, focusTransitionObserver, desktopModeEventLogger, desktopModeUiEventLogger, windowDecorTaskResourceLoader, perDisplayRecentsTransitionStateListener, desktopModeCompatPolicy, desktopTilingDecorViewModel, multiDisplayDragMoveIndicatorController, optional4.orElse(null), desksOrganizer, shellDesktopState, desktopConfig, userProfileContexts, lockTaskChangeListener, optional5.orElse(null), optional6.orElse(null), fluidTaskResizer, veiledTaskResizer, multiDisplayTaskMover, snapController, factory));
    }

    @WMSingleton
    public static DesktopPersistentRepository provideDesktopPersistentRepository(Context context, @ShellBackgroundThread CoroutineScope coroutineScope) {
        return new DesktopPersistentRepository(context, coroutineScope);
    }

    @WMSingleton
    public static DesktopRepositoryInitializer provideDesktopRepositoryInitializer(Context context, DesktopPersistentRepository desktopPersistentRepository, @ShellMainThread CoroutineScope coroutineScope, DesktopConfig desktopConfig, DesktopState desktopState, DisplayController displayController) {
        return new DesktopRepositoryInitializerImpl(context, desktopPersistentRepository, coroutineScope, desktopConfig, desktopState, displayController);
    }

    @WMSingleton
    public static Optional<TaskChangeListener> provideDesktopTaskChangeListener(@DynamicOverride DesktopUserRepositories desktopUserRepositories, DesktopState desktopState, ShellController shellController, Optional<PinnedLayerController> optional, @DynamicOverride DesksOrganizer desksOrganizer) {
        return desktopState.canEnterDesktopMode() ? Optional.of(new DesktopTaskChangeListener(desktopUserRepositories, desktopState, shellController, optional.orElse(null), desksOrganizer)) : Optional.empty();
    }

    @DynamicOverride
    @WMSingleton
    public static DesktopTasksController provideDesktopTasksController(Context context, DesktopAnimationConfiguration desktopAnimationConfiguration, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DragAndDropController dragAndDropController, Transitions transitions, KeyguardManager keyguardManager, ReturnToDragStartAnimator returnToDragStartAnimator, Optional<DesktopMixedTransitionHandler> optional, EnterDesktopTaskTransitionHandler enterDesktopTaskTransitionHandler, ExitDesktopTaskTransitionHandler exitDesktopTaskTransitionHandler, DesktopModeDragAndDropTransitionHandler desktopModeDragAndDropTransitionHandler, ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler, DragToDesktopTransitionHandler dragToDesktopTransitionHandler, @DynamicOverride DesktopUserRepositories desktopUserRepositories, DesktopRepositoryInitializer desktopRepositoryInitializer, Optional<DesktopImmersiveController> optional2, DesktopFullscreenRequestHandler desktopFullscreenRequestHandler, DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver, LaunchAdjacentController launchAdjacentController, RecentsTransitionHandler recentsTransitionHandler, MultiInstanceHelper multiInstanceHelper, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread CoroutineScope coroutineScope, @ShellMainThreadImmediate CoroutineScope coroutineScope2, @ShellMainThread Handler handler, @ShellDesktopThread ShellExecutor shellExecutor2, Optional<DesktopTasksLimiter> optional3, Optional<RecentTasksController> optional4, InteractionJankMonitor interactionJankMonitor, InputManager inputManager, FocusTransitionObserver focusTransitionObserver, DesktopModeEventLogger desktopModeEventLogger, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, Optional<BubbleController> optional5, OverviewToDesktopTransitionObserver overviewToDesktopTransitionObserver, @DynamicOverride DesksOrganizer desksOrganizer, Optional<DesksTransitionObserver> optional6, UserProfileContexts userProfileContexts, DesktopModeCompatPolicy desktopModeCompatPolicy, WindowDragTransitionHandler windowDragTransitionHandler, DeskSwitchTransitionHandler deskSwitchTransitionHandler, DesktopModeMoveToDisplayTransitionHandler desktopModeMoveToDisplayTransitionHandler, HomeIntentProvider homeIntentProvider, ShellDesktopState shellDesktopState, DesktopConfig desktopConfig, VisualIndicatorUpdateScheduler visualIndicatorUpdateScheduler, TaskSnapshotManager taskSnapshotManager, TransactionPool transactionPool, PipTransitionState pipTransitionState, LockTaskChangeListener lockTaskChangeListener, LauncherApps launcherApps, TransitionStateHolder transitionStateHolder, DesksController desksController, Optional<DesktopTasksTransitionObserver> optional7, SnapController snapController, DesktopRemoteListener desktopRemoteListener, DesktopWallpaperActivityUtils desktopWallpaperActivityUtils) {
        return new DesktopTasksController(context, desktopAnimationConfiguration, shellInit, shellCommandHandler, shellController, displayController, shellTaskOrganizer, syncTransactionQueue, rootTaskDisplayAreaOrganizer, dragAndDropController, transitions, keyguardManager, returnToDragStartAnimator, optional.get(), enterDesktopTaskTransitionHandler, exitDesktopTaskTransitionHandler, desktopModeDragAndDropTransitionHandler, toggleResizeDesktopTaskTransitionHandler, dragToDesktopTransitionHandler, optional2.get(), desktopFullscreenRequestHandler, desktopUserRepositories, desktopRepositoryInitializer, recentsTransitionHandler, multiInstanceHelper, shellExecutor, coroutineScope, coroutineScope2, shellExecutor2, optional3, optional4.orElse(null), interactionJankMonitor, handler, focusTransitionObserver, desktopModeEventLogger, desktopModeUiEventLogger, desktopWallpaperActivityTokenProvider, optional5, overviewToDesktopTransitionObserver, desksOrganizer, optional6.get(), userProfileContexts, desktopModeCompatPolicy, windowDragTransitionHandler, deskSwitchTransitionHandler, desktopModeMoveToDisplayTransitionHandler, homeIntentProvider, shellDesktopState, desktopConfig, visualIndicatorUpdateScheduler, taskSnapshotManager, transactionPool, PipFlags.isPip2ExperimentEnabled() ? Optional.of(pipTransitionState) : Optional.empty(), lockTaskChangeListener, launcherApps, transitionStateHolder, desksController, optional7.get(), snapController, desktopRemoteListener, desktopWallpaperActivityUtils);
    }

    @WMSingleton
    public static Optional<DesktopTasksLimiter> provideDesktopTasksLimiter(Transitions transitions, @DynamicOverride DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, @DynamicOverride DesksOrganizer desksOrganizer, DesktopConfig desktopConfig, DesktopState desktopState, SnapController snapController, Optional<DesktopMixedTransitionHandler> optional) {
        if (!desktopState.canEnterDesktopMode()) {
            return Optional.empty();
        }
        int maxTaskLimit = desktopConfig.getMaxTaskLimit();
        return Optional.of(new DesktopTasksLimiter(transitions, desktopUserRepositories, shellTaskOrganizer, desksOrganizer, optional.get(), snapController, maxTaskLimit <= 0 ? null : Integer.valueOf(maxTaskLimit)));
    }

    @WMSingleton
    public static Optional<DesktopTasksTransitionObserver> provideDesktopTasksTransitionObserver(Optional<DesktopUserRepositories> optional, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, Optional<DesktopMixedTransitionHandler> optional2, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, DisplayController displayController, Optional<PinnedLayerController> optional3, DesktopState desktopState, ShellInit shellInit) {
        WMShellModule$$ExternalSyntheticLambda1 wMShellModule$$ExternalSyntheticLambda1 = new WMShellModule$$ExternalSyntheticLambda1();
        wMShellModule$$ExternalSyntheticLambda1.f$0 = transitions;
        wMShellModule$$ExternalSyntheticLambda1.f$1 = shellTaskOrganizer;
        wMShellModule$$ExternalSyntheticLambda1.f$2 = optional2;
        wMShellModule$$ExternalSyntheticLambda1.f$3 = desktopWallpaperActivityTokenProvider;
        wMShellModule$$ExternalSyntheticLambda1.f$4 = displayController;
        wMShellModule$$ExternalSyntheticLambda1.f$5 = optional3;
        wMShellModule$$ExternalSyntheticLambda1.f$6 = desktopState;
        wMShellModule$$ExternalSyntheticLambda1.f$7 = shellInit;
        VarHandle.storeStoreFence();
        return optional.flatMap(wMShellModule$$ExternalSyntheticLambda1);
    }

    @WMSingleton
    public static DesktopTilingDecorViewModel provideDesktopTilingViewModel(Context context, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThreadImmediate CoroutineScope coroutineScope, @ShellBackgroundThread CoroutineScope coroutineScope2, DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, SyncTransactionQueue syncTransactionQueue, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler, ReturnToDragStartAnimator returnToDragStartAnimator, @DynamicOverride DesktopUserRepositories desktopUserRepositories, DesktopModeEventLogger desktopModeEventLogger, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, FocusTransitionObserver focusTransitionObserver, @ShellMainThread ShellExecutor shellExecutor, DesktopState desktopState, ShellInit shellInit, ShellController shellController, InteractionJankMonitor interactionJankMonitor) {
        return new DesktopTilingDecorViewModel(context, mainCoroutineDispatcher, coroutineScope, coroutineScope2, displayController, rootTaskDisplayAreaOrganizer, syncTransactionQueue, transitions, shellTaskOrganizer, toggleResizeDesktopTaskTransitionHandler, returnToDragStartAnimator, desktopUserRepositories, desktopModeEventLogger, windowDecorTaskResourceLoader, focusTransitionObserver, shellExecutor, desktopState, shellInit, shellController, interactionJankMonitor);
    }

    @WMSingleton
    public static DesktopModeUiEventLogger provideDesktopUiEventLogger(UiEventLogger uiEventLogger, PackageManager packageManager) {
        return new DesktopModeUiEventLogger(uiEventLogger, packageManager);
    }

    @DynamicOverride
    @WMSingleton
    public static DesktopUserRepositories provideDesktopUserRepositories(ShellInit shellInit, ShellController shellController, DesktopPersistentRepository desktopPersistentRepository, DesktopRepositoryInitializer desktopRepositoryInitializer, @ShellMainThread CoroutineScope coroutineScope, @ShellBackgroundThread CoroutineScope coroutineScope2, UserManager userManager, DesktopState desktopState, DesktopConfig desktopConfig) {
        return new DesktopUserRepositories(shellInit, shellController, desktopPersistentRepository, desktopRepositoryInitializer, coroutineScope, coroutineScope2, userManager, desktopState, desktopConfig);
    }

    @WMSingleton
    public static DesktopWallpaperActivityTokenProvider provideDesktopWallpaperActivityTokenProvider() {
        return new DesktopWallpaperActivityTokenProvider();
    }

    @WMSingleton
    public static DesktopWindowingEducationPromoController provideDesktopWindowingEducationPromoController(Context context, AdditionalSystemViewContainer.Factory factory, DisplayController displayController, ShellController shellController, @ShellBackgroundThread MainCoroutineDispatcher mainCoroutineDispatcher) {
        return new DesktopWindowingEducationPromoController(context, factory, displayController, shellController, mainCoroutineDispatcher);
    }

    @WMSingleton
    public static DesktopWindowingEducationTooltipController provideDesktopWindowingEducationTooltipController(Context context, AdditionalSystemViewContainer.Factory factory, DisplayController displayController) {
        return new DesktopWindowingEducationTooltipController(context, factory, displayController);
    }

    @WMSingleton
    public static Optional<DisplayDisconnectTransitionHandler> provideDisplayDisconnectTransitionHandler(ShellInit shellInit, Transitions transitions, Optional<SplitScreenController> optional, Optional<DesktopTasksController> optional2, Optional<FullscreenDisconnectHandler> optional3, Optional<PinnedLayerController> optional4, Optional<PipDisplayDisconnectHandler> optional5) {
        return !DesktopExperienceFlags.ENABLE_DISPLAY_DISCONNECT_INTERACTION.isTrue() ? Optional.empty() : Optional.of(new DisplayDisconnectTransitionHandler(transitions, shellInit, optional, optional2, optional3, optional4, optional5));
    }

    @WMSingleton
    public static DragAndDropController provideDragAndDropController(Context context, ShellInit shellInit, ShellController shellController, ShellCommandHandler shellCommandHandler, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, UiEventLogger uiEventLogger, IconProvider iconProvider, GlobalDragListener globalDragListener, Transitions transitions, Lazy lazy, @ShellMainThread ShellExecutor shellExecutor, DesktopState desktopState, BubbleFeatureConfig bubbleFeatureConfig, Optional<ContainerHierarchyDependency> optional) {
        return new DragAndDropController(context, shellInit, shellController, shellCommandHandler, shellTaskOrganizer, displayController, uiEventLogger, iconProvider, globalDragListener, transitions, lazy, shellExecutor, desktopState, bubbleFeatureConfig);
    }

    @WMSingleton
    public static DragToDesktopTransitionHandler provideDragToDesktopTransitionHandler(Context context, Transitions transitions, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, @DynamicOverride DesksOrganizer desksOrganizer, @DynamicOverride DesktopUserRepositories desktopUserRepositories, InteractionJankMonitor interactionJankMonitor, Optional<BubbleController> optional, DesktopState desktopState, DesktopConfig desktopConfig, DisplayController displayController) {
        return new SpringDragToDesktopTransitionHandler(context, transitions, rootTaskDisplayAreaOrganizer, desksOrganizer, desktopUserRepositories, interactionJankMonitor, optional, desktopState, desktopConfig, displayController);
    }

    @WMSingleton
    public static EnterDesktopTaskTransitionHandler provideEnterDesktopModeTaskTransitionHandler(Transitions transitions, Context context, Optional<DesktopTasksLimiter> optional, InteractionJankMonitor interactionJankMonitor, LatencyTracker latencyTracker) {
        return new EnterDesktopTaskTransitionHandler(transitions, context, interactionJankMonitor, latencyTracker);
    }

    @WMSingleton
    public static ExitDesktopTaskTransitionHandler provideExitDesktopTaskTransitionHandler(Transitions transitions, Context context, InteractionJankMonitor interactionJankMonitor, @ShellMainThread Handler handler, DisplayController displayController) {
        return new ExitDesktopTaskTransitionHandler(transitions, context, interactionJankMonitor, handler, displayController);
    }

    public static FluidTaskResizer provideFluidTaskResizer(ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, DesktopState desktopState) {
        return new FluidTaskResizer(shellTaskOrganizer, displayController, desktopState);
    }

    @DynamicOverride
    @WMSingleton
    public static FreeformComponents provideFreeformComponents(FreeformTaskListener freeformTaskListener, FreeformTaskTransitionHandler freeformTaskTransitionHandler, FreeformTaskTransitionObserver freeformTaskTransitionObserver, FreeformTaskTransitionStarterInitializer freeformTaskTransitionStarterInitializer) {
        return new FreeformComponents(freeformTaskListener, Optional.of(freeformTaskTransitionHandler), Optional.of(freeformTaskTransitionObserver), Optional.of(freeformTaskTransitionStarterInitializer));
    }

    @WMSingleton
    public static Optional<FreeformFallbackTransitionHandler> provideFreeformFallbackTransitionHandler(@DynamicOverride DesktopUserRepositories desktopUserRepositories, DesktopState desktopState) {
        return !desktopState.canEnterDesktopMode() ? Optional.empty() : Optional.of(new FreeformFallbackTransitionHandler(desktopUserRepositories));
    }

    @WMSingleton
    public static Optional<FreeformFallbackTransitionObserver> provideFreeformFallbackTransitionObserver(@NonNull Transitions transitions, @ShellMainThreadImmediate CoroutineScope coroutineScope, Optional<PinnedLayerController> optional, Lazy lazy, @DynamicOverride DesktopUserRepositories desktopUserRepositories, @DynamicOverride DesksOrganizer desksOrganizer, DesksController desksController, DesktopConfig desktopConfig, Optional<FreeformFallbackTransitionHandler> optional2, DesktopState desktopState) {
        return desktopState.canEnterDesktopModeOrShowAppHandle() ? Optional.of(new FreeformFallbackTransitionObserver(transitions, coroutineScope, optional, lazy, desktopUserRepositories, desksOrganizer, desksController, desktopConfig, optional2)) : Optional.empty();
    }

    @WMSingleton
    public static FreeformTaskListener provideFreeformTaskListener(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Optional<DesktopUserRepositories> optional, Optional<DesktopTasksController> optional2, DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver, LaunchAdjacentController launchAdjacentController, WindowDecorViewModel windowDecorViewModel, Optional<TaskChangeListener> optional3, DesktopState desktopState) {
        return new FreeformTaskListener(context, shellInit, shellTaskOrganizer, optional, optional2, desktopModeLoggerTransitionObserver, launchAdjacentController, windowDecorViewModel, optional3, desktopState);
    }

    @WMSingleton
    public static FreeformTaskTransitionHandler provideFreeformTaskTransitionHandler(Transitions transitions, DisplayController displayController, @ShellMainThread ShellExecutor shellExecutor, @ShellAnimationThread ShellExecutor shellExecutor2, @ShellAnimationThread Handler handler) {
        return new FreeformTaskTransitionHandler(transitions, displayController, shellExecutor, shellExecutor2, handler);
    }

    @WMSingleton
    public static FreeformTaskTransitionObserver provideFreeformTaskTransitionObserver(ShellInit shellInit, Transitions transitions, WindowDecorViewModel windowDecorViewModel, Optional<TaskChangeListener> optional, @DynamicOverride DesksOrganizer desksOrganizer, DesktopState desktopState, Optional<DesktopInOrderTransitionObserver> optional2, Optional<FreeformFallbackTransitionObserver> optional3) {
        return new FreeformTaskTransitionObserver(shellInit, transitions, windowDecorViewModel, optional, desksOrganizer, desktopState, optional2, optional3);
    }

    @WMSingleton
    public static FreeformTaskTransitionStarterInitializer provideFreeformTaskTransitionStarterInitializer(ShellInit shellInit, WindowDecorViewModel windowDecorViewModel, FreeformTaskTransitionHandler freeformTaskTransitionHandler, Optional<DesktopMixedTransitionHandler> optional) {
        FreeformTaskTransitionStarter freeformTaskTransitionStarter = freeformTaskTransitionHandler;
        if (optional.isPresent()) {
            freeformTaskTransitionStarter = optional.get();
        }
        return new FreeformTaskTransitionStarterInitializer(shellInit, windowDecorViewModel, freeformTaskTransitionStarter);
    }

    @WMSingleton
    public static Optional<FullscreenDisconnectHandler> provideFullscreenDisconnectHandler(ShellTaskOrganizer shellTaskOrganizer, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, FullscreenReconnectHandler fullscreenReconnectHandler) {
        return Optional.of(new FullscreenDisconnectHandler(shellTaskOrganizer, rootTaskDisplayAreaOrganizer, fullscreenReconnectHandler));
    }

    @WMSingleton
    public static FullscreenReconnectHandler provideFullscreenReconnectHandler(KeyguardManager keyguardManager, DisplayController displayController, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, Optional<RecentTasksController> optional, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesktopState desktopState, Optional<SplitScreenController> optional2, ShellController shellController, ShellInit shellInit) {
        return new FullscreenReconnectHandler(keyguardManager, displayController, transitions, shellTaskOrganizer, optional.orElse(null), rootTaskDisplayAreaOrganizer, desktopState, optional2, shellController, shellInit);
    }

    @WMSingleton
    public static FullscreenTaskTransitionObserver provideFullscreenTaskTransitionObserver(ShellInit shellInit, Transitions transitions, FullscreenTaskWindowDecorController fullscreenTaskWindowDecorController) {
        return new FullscreenTaskTransitionObserver(shellInit, transitions, fullscreenTaskWindowDecorController);
    }

    @WMSingleton
    public static FullscreenTaskWindowDecorController provideFullscreenTaskWindowDecorController(Context context, @ShellMainThread Handler handler, @ShellBackgroundThread ShellExecutor shellExecutor, @ShellAnimationThread ShellExecutor shellExecutor2, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, DisplayController displayController, ShellController shellController, DisplayInsetsController displayInsetsController, TaskStackListenerImpl taskStackListenerImpl, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier) {
        return new FullscreenTaskWindowDecorController(context, handler, shellExecutor, shellExecutor2, shellInit, shellTaskOrganizer, transitions, displayController, shellController, displayInsetsController, taskStackListenerImpl, windowDecorViewHostSupplier);
    }

    public static FullscreenUnfoldTaskAnimator provideFullscreenUnfoldTaskAnimator(Context context, UnfoldBackgroundController unfoldBackgroundController, ShellController shellController, DisplayInsetsController displayInsetsController) {
        return new FullscreenUnfoldTaskAnimator(context, unfoldBackgroundController, shellController, displayInsetsController);
    }

    @WMSingleton
    public static AppToWebGenericLinksParser provideGenericLinksParser(Context context, @ShellMainThread ShellExecutor shellExecutor, DesktopConfig desktopConfig) {
        return new AppToWebGenericLinksParser(context, shellExecutor, desktopConfig);
    }

    @WMSingleton
    public static GlobalDragListener provideGlobalDragListener(IWindowManager iWindowManager, @ShellMainThread ShellExecutor shellExecutor) {
        return new GlobalDragListener(iWindowManager, shellExecutor);
    }

    @WMSingleton
    public static HomeIntentProvider provideHomeIntentProvider(Context context) {
        return new HomeIntentProvider(context);
    }

    @WMSingleton
    @ShellCreateTriggerOverride
    public static Object provideIndependentShellComponentsToCreate(DragAndDropController dragAndDropController, @NonNull DelegateLetterboxTransitionObserver delegateLetterboxTransitionObserver, @NonNull LetterboxCommandHandler letterboxCommandHandler, @NonNull LetterboxTaskListenerAdapter letterboxTaskListenerAdapter, @NonNull LetterboxCleanupAdapter letterboxCleanupAdapter, @NonNull Optional<CompatUISharedRepositoryCleanUp> optional, Optional<ClientFullscreenRequestController> optional2, Optional<DesktopDisplayEventHandler> optional3, Optional<DesktopModeKeyGestureHandler> optional4, Optional<SystemModalsTransitionHandler> optional5, Optional<DisplayDisconnectTransitionHandler> optional6, Optional<DesktopImeHandler> optional7, ShellCrashHandler shellCrashHandler, AppToWebEducationController appToWebEducationController, QuitFocusedAppKeyGestureHandler quitFocusedAppKeyGestureHandler, BubbleRootTask bubbleRootTask, DesktopModeAidlProvider desktopModeAidlProvider, DesktopTasksTransitionHandler desktopTasksTransitionHandler, DesktopModeShellCommandHandler desktopModeShellCommandHandler) {
        return new Object();
    }

    @DynamicOverride
    @WMSingleton
    public static InteractiveTasksTransitionObserver provideInteractiveTasksTransitionObserver(ShellInit shellInit, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer) {
        return new InteractiveTasksTransitionObserver(shellInit, transitions, shellTaskOrganizer);
    }

    @WMSingleton
    public static LetterboxDependenciesHelper provideLetterboxDependenciesHelper(@NonNull DesktopState desktopState, @NonNull Optional<DesktopUserRepositories> optional) {
        return desktopState.canEnterDesktopMode() ? new DefaultLetterboxDependenciesHelper(optional.get().getCurrent()) : new IgnoreLetterboxDependenciesHelper();
    }

    @WMSingleton
    public static LockTaskChangeListener provideLockTaskChangeListener(ShellInit shellInit, TaskStackListenerImpl taskStackListenerImpl) {
        return new LockTaskChangeListener(shellInit, taskStackListenerImpl);
    }

    @DynamicOverride
    @WMSingleton
    public static MixedTransitionHandler provideMixedTransitionHandler(ShellInit shellInit, Optional<SplitScreenController> optional, @Nullable PipTransitionController pipTransitionController, PipScheduler pipScheduler, Optional<NormalAppLayerHandler> optional2, Optional<PinnedLayerHandler> optional3, Optional<RecentsTransitionHandler> optional4, KeyguardTransitionHandler keyguardTransitionHandler, Optional<DesktopTasksController> optional5, DesktopTasksTransitionHandler desktopTasksTransitionHandler, Optional<UnfoldTransitionHandler> optional6, Optional<ActivityEmbeddingController> optional7, BubbleTransitions bubbleTransitions, BubbleHelper bubbleHelper, Transitions transitions) {
        return new DefaultMixedHandler(shellInit, transitions, optional, pipTransitionController, PipFlags.isPip2ExperimentEnabled() ? Optional.of(pipScheduler) : Optional.empty(), optional2.orElse(null), optional3.orElse(null), optional4, keyguardTransitionHandler, optional5, desktopTasksTransitionHandler, optional6, optional7, bubbleTransitions, bubbleHelper);
    }

    @WMSingleton
    public static DesktopModeMoveToDisplayTransitionHandler provideMoveToDisplayTransitionHandler(InteractionJankMonitor interactionJankMonitor, @ShellMainThread Handler handler, DisplayController displayController) {
        return new DesktopModeMoveToDisplayTransitionHandler(new SurfaceControl.Transaction(), interactionJankMonitor, handler, displayController);
    }

    public static MultiDisplayTaskMover provideMultiDisplayTaskMover(DisplayController displayController, MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController) {
        return new MultiDisplayTaskMover(displayController, new WMShellModule$$ExternalSyntheticLambda2(), multiDisplayDragMoveIndicatorController);
    }

    @WMSingleton
    public static Optional<NormalAppLayerController> provideNormalAppLayerController(ShellInit shellInit, Transitions transitions, Optional<DesktopTasksController> optional, Optional<DesktopUserRepositories> optional2, Optional<PinnedLayerController> optional3, DesktopState desktopState) {
        return PinnedLayerFlags.isPinnedLayerEnabled() ? Optional.of(new NormalAppLayerController(shellInit, transitions, optional2.orElse(null), optional.orElse(null), optional3.get(), desktopState)) : Optional.empty();
    }

    @WMSingleton
    public static Optional<NormalAppLayerHandler> provideNormalAppLayerHandler(ShellInit shellInit, Transitions transitions, Optional<NormalAppLayerController> optional) {
        return PinnedLayerFlags.isPinnedLayerEnabled() ? Optional.of(new NormalAppLayerHandler(shellInit, transitions, optional.get())) : Optional.empty();
    }

    @DynamicOverride
    @WMSingleton
    public static OneHandedController provideOneHandedController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, WindowManager windowManager, DisplayController displayController, DisplayLayout displayLayout, TaskStackListenerImpl taskStackListenerImpl, UiEventLogger uiEventLogger, InteractionJankMonitor interactionJankMonitor, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread Handler handler) {
        return OneHandedController.create(context, shellInit, shellCommandHandler, shellController, windowManager, displayController, displayLayout, taskStackListenerImpl, interactionJankMonitor, uiEventLogger, shellExecutor, handler);
    }

    @DynamicOverride
    @WMSingleton
    public static ZoomController provideOplusZoomController(Context context, DisplayController displayController, DisplayImeController displayImeController, DisplayInsetsController displayInsetsController, TaskStackListenerImpl taskStackListenerImpl, ShellTaskOrganizer shellTaskOrganizer, SystemWindows systemWindows, SyncTransactionQueue syncTransactionQueue, Transitions transitions, @ShellMainThread Handler handler, @ShellMainThread ShellExecutor shellExecutor, @ShellAnimationThread ShellExecutor shellExecutor2, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, ShellInit shellInit) {
        LogD.d("WMShellModule", "provideOplusZoomController zoomController init");
        return new ZoomController(context, displayController, displayImeController, displayInsetsController, taskStackListenerImpl, shellTaskOrganizer, systemWindows, syncTransactionQueue, transitions, handler, shellExecutor, shellExecutor2, rootTaskDisplayAreaOrganizer, shellInit);
    }

    @WMSingleton
    public static OverviewToDesktopTransitionObserver provideOverviewToDesktopTransitionObserver(Transitions transitions, ShellInit shellInit) {
        return new OverviewToDesktopTransitionObserver(transitions, shellInit);
    }

    @DynamicOverride
    @WMSingleton
    public static PackageUpdateController providePackageUpdateController(Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, ShellInit shellInit, UserProfileContexts userProfileContexts, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, Optional<DesktopModeWindowDecorViewModel> optional, PackageUpdateTransitionHandler packageUpdateTransitionHandler, PackageManager packageManager, @ShellMainThreadImmediate CoroutineScope coroutineScope) {
        return new PackageUpdateController(transitions, shellTaskOrganizer, shellInit, userProfileContexts, windowDecorTaskResourceLoader, optional, packageUpdateTransitionHandler, packageManager, coroutineScope);
    }

    @WMSingleton
    public static PackageUpdateTransitionHandler providePackageUpdateTransitionHandler(TransactionSupplier transactionSupplier, Context context, @ShellAnimationThread ShellExecutor shellExecutor, @ShellMainThread ShellExecutor shellExecutor2, @ShellMainThread Handler handler, InteractionJankMonitor interactionJankMonitor) {
        return new PackageUpdateTransitionHandler(transactionSupplier, context, shellExecutor, shellExecutor2, handler, interactionJankMonitor);
    }

    @WMSingleton
    public static Optional<PipDisplayDisconnectHandler> providePipDisplayDisconnectHandler(PipScheduler pipScheduler, PipTransitionState pipTransitionState, PipBoundsState pipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, ShellDesktopState shellDesktopState, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, PipDisplayTransferHandler pipDisplayTransferHandler, PipDisplayReconnectHandler pipDisplayReconnectHandler) {
        return !PipFlags.isPip2ExperimentEnabled() ? Optional.empty() : Optional.of(new PipDisplayDisconnectHandler(pipScheduler, pipTransitionState, pipBoundsState, pipDisplayLayoutState, shellDesktopState, rootTaskDisplayAreaOrganizer, pipDisplayTransferHandler, pipDisplayReconnectHandler));
    }

    @WMSingleton
    public static PipDisplayReconnectHandler providePipDisplayReconnectHandler(KeyguardManager keyguardManager, DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, ShellController shellController, PipTransitionState pipTransitionState, PipDisplayTransferHandler pipDisplayTransferHandler, ShellInit shellInit) {
        return new PipDisplayReconnectHandler(keyguardManager, displayController, rootTaskDisplayAreaOrganizer, shellController, pipTransitionState, pipDisplayTransferHandler, shellInit);
    }

    @WMSingleton
    public static QuitFocusedAppKeyGestureHandler provideQuitFocusedAppKeyGestureHandler(Context context, InputManager inputManager, DisplayController displayController, LockTaskChangeListener lockTaskChangeListener, Optional<DesktopModeKeyGestureHandler> optional, IActivityTaskManager iActivityTaskManager, FocusTransitionObserver focusTransitionObserver, @ShellMainThread ShellExecutor shellExecutor) {
        return new QuitFocusedAppKeyGestureHandler(context, inputManager, displayController, lockTaskChangeListener, optional, iActivityTaskManager, focusTransitionObserver, shellExecutor);
    }

    @WMSingleton
    public static RecentsTransitionHandler provideRecentsTransitionHandler(ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, Optional<RecentTasksController> optional, HomeTransitionObserver homeTransitionObserver, ZoomController zoomController, DisplayController displayController, @DynamicOverride DesksOrganizer desksOrganizer, BubbleHelper bubbleHelper, Lazy lazy) {
        return new RecentsTransitionHandler(shellInit, shellTaskOrganizer, transitions, optional.orElse(null), homeTransitionObserver, displayController, desksOrganizer, bubbleHelper, lazy);
    }

    @WMSingleton
    public static ReturnToDragStartAnimator provideReturnToDragStartAnimator(InteractionJankMonitor interactionJankMonitor) {
        return new ReturnToDragStartAnimator(interactionJankMonitor);
    }

    @WMSingleton
    public static ScrollToTopController provideScrollToTopController(@ShellMainThread ShellExecutor shellExecutor, IWindowManager iWindowManager, Optional<SplitScreenController> optional) {
        return new ScrollToTopController(shellExecutor, iWindowManager, optional);
    }

    @WMSingleton
    public static ShellCrashHandler provideShellCrashHandler(ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, HomeIntentProvider homeIntentProvider, DesktopState desktopState, Optional<BubbleHelper> optional, ShellInit shellInit) {
        return new ShellCrashHandler(shellTaskOrganizer, transitions, homeIntentProvider, desktopState, optional, shellInit);
    }

    @WMSingleton
    public static ShellDesktopState provideShellDesktopState(DesktopState desktopState, @DynamicOverride DesktopUserRepositories desktopUserRepositories, FocusTransitionObserver focusTransitionObserver, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer) {
        return new ShellDesktopStateImpl(desktopState, desktopUserRepositories, focusTransitionObserver, shellController, shellTaskOrganizer);
    }

    @DynamicOverride
    @WMSingleton
    public static SplitScreenController provideSplitScreenController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController, DisplayImeController displayImeController, DisplayInsetsController displayInsetsController, DragAndDropController dragAndDropController, Transitions transitions, TransactionPool transactionPool, IconProvider iconProvider, Optional<RecentTasksController> optional, LaunchAdjacentController launchAdjacentController, Optional<WindowDecorViewModel> optional2, Optional<DesktopTasksController> optional3, Optional<DesktopUserRepositories> optional4, MultiInstanceHelper multiInstanceHelper, SplitState splitState, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread Handler handler, RootDisplayAreaOrganizer rootDisplayAreaOrganizer, DesktopState desktopState, IActivityTaskManager iActivityTaskManager, MSDLPlayer mSDLPlayer, Optional<BubbleController> optional5, Optional<ClientFullscreenRequestController> optional6, Optional<PackageUpdateController> optional7) {
        return new SplitScreenController(context, shellInit, shellCommandHandler, shellController, shellTaskOrganizer, syncTransactionQueue, rootTaskDisplayAreaOrganizer, displayController, displayImeController, displayInsetsController, dragAndDropController, transitions, transactionPool, iconProvider, optional, launchAdjacentController, optional2, optional3, optional4, null, multiInstanceHelper, splitState, shellExecutor, handler, rootDisplayAreaOrganizer, desktopState, iActivityTaskManager, mSDLPlayer, optional5, optional6, optional7);
    }

    public static Optional<SplitTaskUnfoldAnimator> provideSplitTaskUnfoldAnimatorBase(Context context, UnfoldBackgroundController unfoldBackgroundController, ShellController shellController, @ShellMainThread ShellExecutor shellExecutor, Lazy lazy, DisplayInsetsController displayInsetsController) {
        return !ActivityTaskManager.supportsSplitScreenMultiWindow(context) ? Optional.empty() : Optional.of(new SplitTaskUnfoldAnimator(context, shellExecutor, lazy, shellController, unfoldBackgroundController, displayInsetsController));
    }

    @WMSingleton
    public static Optional<SystemModalsTransitionHandler> provideSystemModalsTransitionHandler(Context context, @ShellMainThread ShellExecutor shellExecutor, @ShellAnimationThread ShellExecutor shellExecutor2, ShellInit shellInit, Transitions transitions, @DynamicOverride DesktopUserRepositories desktopUserRepositories, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState) {
        return !desktopState.canEnterDesktopMode() ? Optional.empty() : Optional.of(new SystemModalsTransitionHandler(context, shellExecutor, shellExecutor2, shellInit, transitions, desktopUserRepositories, desktopModeCompatPolicy));
    }

    @WMSingleton
    public static ToggleResizeDesktopTaskTransitionHandler provideToggleResizeDesktopTaskTransitionHandler(Transitions transitions, InteractionJankMonitor interactionJankMonitor, Optional<DesktopTasksTransitionObserver> optional) {
        return new ToggleResizeDesktopTaskTransitionHandler(transitions, interactionJankMonitor, optional);
    }

    @DynamicOverride
    @WMSingleton
    public static UnfoldAnimationController provideUnfoldAnimationController(Optional<ShellUnfoldProgressProvider> optional, TransactionPool transactionPool, Optional<SplitTaskUnfoldAnimator> optional2, FullscreenUnfoldTaskAnimator fullscreenUnfoldTaskAnimator, Lazy lazy, ShellInit shellInit, @ShellMainThread ShellExecutor shellExecutor) {
        ArrayList arrayList = new ArrayList();
        WMShellModule$$ExternalSyntheticLambda0 wMShellModule$$ExternalSyntheticLambda0 = new WMShellModule$$ExternalSyntheticLambda0();
        wMShellModule$$ExternalSyntheticLambda0.f$0 = arrayList;
        VarHandle.storeStoreFence();
        optional2.ifPresent(wMShellModule$$ExternalSyntheticLambda0);
        arrayList.add(fullscreenUnfoldTaskAnimator);
        return new UnfoldAnimationController(shellInit, transactionPool, optional.get(), arrayList, lazy, shellExecutor);
    }

    @WMSingleton
    public static UnfoldBackgroundController provideUnfoldBackgroundController(Context context) {
        return new UnfoldBackgroundController(context);
    }

    @DynamicOverride
    @WMSingleton
    public static UnfoldTransitionHandler provideUnfoldTransitionHandler(Optional<ShellUnfoldProgressProvider> optional, FullscreenUnfoldTaskAnimator fullscreenUnfoldTaskAnimator, Optional<SplitTaskUnfoldAnimator> optional2, TransactionPool transactionPool, Transitions transitions, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread Handler handler, ShellInit shellInit, Optional<BubbleTaskUnfoldTransitionMerger> optional3) {
        return new UnfoldTransitionHandler(shellInit, optional.get(), fullscreenUnfoldTaskAnimator, optional2, transactionPool, shellExecutor, handler, transitions, optional3);
    }

    @WMSingleton
    public static UserProfileContexts provideUserProfilesContexts(Context context, ShellController shellController, ShellInit shellInit) {
        return new UserProfileContexts(context, shellController, shellInit);
    }

    public static VeiledTaskResizer provideVeiledTaskResizer(DisplayController displayController, DesktopState desktopState) {
        return new VeiledTaskResizer(displayController, desktopState);
    }

    @WMSingleton
    public static VisualIndicatorUpdateScheduler provideVisualIndicatorUpdateScheduler(ShellInit shellInit, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellBackgroundThread CoroutineScope coroutineScope, DisplayController displayController) {
        return new VisualIndicatorUpdateScheduler(shellInit, mainCoroutineDispatcher, coroutineScope, displayController);
    }

    @WMSingleton
    public static WindowDecorTaskResourceLoader provideWindowDecorTaskResourceLoader(@NonNull Context context, @NonNull ShellInit shellInit, @NonNull ShellController shellController, @ShellMainThread Handler handler, @ShellMainThread CoroutineScope coroutineScope, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellBackgroundThread MainCoroutineDispatcher mainCoroutineDispatcher2, @NonNull ShellCommandHandler shellCommandHandler, @NonNull UserProfileContexts userProfileContexts) {
        return new WindowDecorTaskResourceLoaderImpl(context, shellInit, shellController, handler, coroutineScope, mainCoroutineDispatcher.getImmediate(), mainCoroutineDispatcher2, shellCommandHandler, userProfileContexts);
    }

    @WMSingleton
    public static WindowDecorViewHostSupplier<WindowDecorViewHost> provideWindowDecorViewHostSupplier(@NonNull Context context, @NonNull @ShellMainThread CoroutineScope coroutineScope, @NonNull ShellInit shellInit, DisplayController displayController, DesktopState desktopState, DesktopConfig desktopConfig) {
        int windowDecorScvhPoolSize = desktopConfig.getWindowDecorScvhPoolSize();
        return (!desktopState.canEnterDesktopModeOrShowAppHandle() || windowDecorScvhPoolSize <= 0) ? new DefaultWindowDecorViewHostSupplier(coroutineScope) : new PooledWindowDecorViewHostSupplier(context, coroutineScope, shellInit, desktopState, displayController, windowDecorScvhPoolSize, desktopConfig.getWindowDecorPreWarmSize());
    }

    @WMSingleton
    public static WindowDecorViewModel provideWindowDecorViewModel(Context context, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread Handler handler, @ShellMainThread Choreographer choreographer, @ShellBackgroundThread ShellExecutor shellExecutor2, ShellInit shellInit, IWindowManager iWindowManager, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, SyncTransactionQueue syncTransactionQueue, Transitions transitions, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, FocusTransitionObserver focusTransitionObserver, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, Optional<DesktopModeWindowDecorViewModel> optional, DesktopState desktopState, DesktopConfig desktopConfig, InteractionJankMonitor interactionJankMonitor) {
        return optional.isPresent() ? optional.get() : new CaptionWindowDecorViewModel(context, handler, shellExecutor, shellExecutor2, choreographer, iWindowManager, shellInit, shellTaskOrganizer, displayController, rootTaskDisplayAreaOrganizer, syncTransactionQueue, transitions, focusTransitionObserver, windowDecorViewHostSupplier, desktopState, desktopConfig, interactionJankMonitor);
    }

    @WMSingleton
    public static WindowDragTransitionHandler provideWindowDragTransitionHandler(MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController, InteractionJankMonitor interactionJankMonitor) {
        return new WindowDragTransitionHandler(multiDisplayDragMoveIndicatorController, interactionJankMonitor);
    }

    @WMSingleton
    public static MultiDisplayDragMoveIndicatorController providesMultiDisplayDragMoveIndicatorController(DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, MultiDisplayDragMoveIndicatorSurface.Factory factory, ShellDesktopState shellDesktopState) {
        return new MultiDisplayDragMoveIndicatorController(displayController, rootTaskDisplayAreaOrganizer, factory, shellDesktopState);
    }

    @WMSingleton
    public static MultiDisplayDragMoveIndicatorSurface.Factory providesMultiDisplayDragMoveIndicatorSurfaceFactory() {
        return new MultiDisplayDragMoveIndicatorSurface.Factory();
    }

    @UnfoldShellTransition
    @WMSingleton
    public abstract SplitTaskUnfoldAnimator provideShellSplitTaskUnfoldAnimator(SplitTaskUnfoldAnimator splitTaskUnfoldAnimator);

    @WMSingleton
    @UnfoldTransition
    public abstract SplitTaskUnfoldAnimator provideSplitTaskUnfoldAnimator(SplitTaskUnfoldAnimator splitTaskUnfoldAnimator);
}
