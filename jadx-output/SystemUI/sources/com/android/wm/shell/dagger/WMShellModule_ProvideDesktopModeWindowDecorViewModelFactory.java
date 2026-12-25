package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import android.view.Choreographer;
import android.view.IWindowManager;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebGenericLinksParser;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl;
import com.android.wm.shell.apptoweb.AssistContentRequester;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.LockTaskChangeListener;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.UserProfileContexts;
import com.android.wm.shell.compatui.api.CompatUIHandler;
import com.android.wm.shell.desktopmode.DesktopActivityOrientationChangeHandler;
import com.android.wm.shell.desktopmode.DesktopImmersiveController;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import com.android.wm.shell.desktopmode.SnapController;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.desktopmode.education.AppHandleEducationController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerUiState;
import com.android.wm.shell.recents.PerDisplayRecentsTransitionStateListener;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.FluidTaskResizer;
import com.android.wm.shell.windowdecor.MultiDisplayTaskMover;
import com.android.wm.shell.windowdecor.VeiledTaskResizer;
import com.android.wm.shell.windowdecor.common.CaptionVisibilityHelper;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingDecorViewModel;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopModeWindowDecorViewModelFactory implements Factory {
    private final Provider activityOrientationChangeHandlerProvider;
    private final Provider appHandleEducationControllerProvider;
    private final Provider appToWebRepositoryProvider;
    private final Provider assistContentRequesterProvider;
    private final Provider bgExecutorProvider;
    private final Provider bgScopeProvider;
    private final Provider captionVisibilityHelperProvider;
    private final Provider compatUIProvider;
    private final Provider contextProvider;
    private final Provider decorThemeUtilFactoryProvider;
    private final Provider desksOrganizerProvider;
    private final Provider desktopConfigProvider;
    private final Provider desktopImmersiveControllerProvider;
    private final Provider desktopModeCompatPolicyProvider;
    private final Provider desktopModeEventLoggerProvider;
    private final Provider desktopModeUiEventLoggerProvider;
    private final Provider desktopTasksControllerProvider;
    private final Provider desktopTilingDecorViewModelProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider displayControllerProvider;
    private final Provider displayInsetsControllerProvider;
    private final Provider fluidTaskResizerProvider;
    private final Provider focusTransitionObserverProvider;
    private final Provider genericLinksParserProvider;
    private final Provider interactionJankMonitorProvider;
    private final Provider lockTaskChangeListenerProvider;
    private final Provider mainChoreographerProvider;
    private final Provider mainDispatcherProvider;
    private final Provider mainHandlerProvider;
    private final Provider mainImmediateScopeProvider;
    private final Provider mainScopeProvider;
    private final Provider multiDisplayDragMoveIndicatorControllerProvider;
    private final Provider multiDisplayTaskMoverProvider;
    private final Provider multiInstanceHelperProvider;
    private final Provider perDisplayRecentsTransitionStateListenerProvider;
    private final Provider pinnedLayerControllerProvider;
    private final Provider pinnedLayerUiStateProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellExecutorProvider;
    private final Provider shellInitProvider;
    private final Provider shelldesktopStateProvider;
    private final Provider snapControllerProvider;
    private final Provider syncQueueProvider;
    private final Provider taskOrganizerProvider;
    private final Provider taskResourceLoaderProvider;
    private final Provider transitionsProvider;
    private final Provider userProfileContextsProvider;
    private final Provider veiledTaskResizerProvider;
    private final Provider windowDecorCaptionRepositoryProvider;
    private final Provider windowDecorViewHostSupplierProvider;
    private final Provider windowManagerProvider;

    private WMShellModule_ProvideDesktopModeWindowDecorViewModelFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21, Provider provider22, Provider provider23, Provider provider24, Provider provider25, Provider provider26, Provider provider27, Provider provider28, Provider provider29, Provider provider30, Provider provider31, Provider provider32, Provider provider33, Provider provider34, Provider provider35, Provider provider36, Provider provider37, Provider provider38, Provider provider39, Provider provider40, Provider provider41, Provider provider42, Provider provider43, Provider provider44, Provider provider45, Provider provider46, Provider provider47, Provider provider48, Provider provider49, Provider provider50, Provider provider51, Provider provider52, Provider provider53) {
        this.contextProvider = provider;
        this.shellExecutorProvider = provider2;
        this.mainHandlerProvider = provider3;
        this.mainChoreographerProvider = provider4;
        this.mainDispatcherProvider = provider5;
        this.mainScopeProvider = provider6;
        this.mainImmediateScopeProvider = provider7;
        this.bgScopeProvider = provider8;
        this.bgExecutorProvider = provider9;
        this.shellInitProvider = provider10;
        this.shellCommandHandlerProvider = provider11;
        this.windowManagerProvider = provider12;
        this.taskOrganizerProvider = provider13;
        this.desktopUserRepositoriesProvider = provider14;
        this.displayControllerProvider = provider15;
        this.shellControllerProvider = provider16;
        this.displayInsetsControllerProvider = provider17;
        this.syncQueueProvider = provider18;
        this.transitionsProvider = provider19;
        this.desktopTasksControllerProvider = provider20;
        this.desktopImmersiveControllerProvider = provider21;
        this.rootTaskDisplayAreaOrganizerProvider = provider22;
        this.interactionJankMonitorProvider = provider23;
        this.genericLinksParserProvider = provider24;
        this.appToWebRepositoryProvider = provider25;
        this.assistContentRequesterProvider = provider26;
        this.windowDecorViewHostSupplierProvider = provider27;
        this.multiInstanceHelperProvider = provider28;
        this.appHandleEducationControllerProvider = provider29;
        this.captionVisibilityHelperProvider = provider30;
        this.windowDecorCaptionRepositoryProvider = provider31;
        this.activityOrientationChangeHandlerProvider = provider32;
        this.focusTransitionObserverProvider = provider33;
        this.desktopModeEventLoggerProvider = provider34;
        this.desktopModeUiEventLoggerProvider = provider35;
        this.taskResourceLoaderProvider = provider36;
        this.perDisplayRecentsTransitionStateListenerProvider = provider37;
        this.desktopModeCompatPolicyProvider = provider38;
        this.desktopTilingDecorViewModelProvider = provider39;
        this.multiDisplayDragMoveIndicatorControllerProvider = provider40;
        this.compatUIProvider = provider41;
        this.desksOrganizerProvider = provider42;
        this.shelldesktopStateProvider = provider43;
        this.desktopConfigProvider = provider44;
        this.userProfileContextsProvider = provider45;
        this.lockTaskChangeListenerProvider = provider46;
        this.pinnedLayerControllerProvider = provider47;
        this.pinnedLayerUiStateProvider = provider48;
        this.fluidTaskResizerProvider = provider49;
        this.veiledTaskResizerProvider = provider50;
        this.multiDisplayTaskMoverProvider = provider51;
        this.snapControllerProvider = provider52;
        this.decorThemeUtilFactoryProvider = provider53;
    }

    public static WMShellModule_ProvideDesktopModeWindowDecorViewModelFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21, Provider provider22, Provider provider23, Provider provider24, Provider provider25, Provider provider26, Provider provider27, Provider provider28, Provider provider29, Provider provider30, Provider provider31, Provider provider32, Provider provider33, Provider provider34, Provider provider35, Provider provider36, Provider provider37, Provider provider38, Provider provider39, Provider provider40, Provider provider41, Provider provider42, Provider provider43, Provider provider44, Provider provider45, Provider provider46, Provider provider47, Provider provider48, Provider provider49, Provider provider50, Provider provider51, Provider provider52, Provider provider53) {
        return new WMShellModule_ProvideDesktopModeWindowDecorViewModelFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20, provider21, provider22, provider23, provider24, provider25, provider26, provider27, provider28, provider29, provider30, provider31, provider32, provider33, provider34, provider35, provider36, provider37, provider38, provider39, provider40, provider41, provider42, provider43, provider44, provider45, provider46, provider47, provider48, provider49, provider50, provider51, provider52, provider53);
    }

    public static Optional<DesktopModeWindowDecorViewModel> provideDesktopModeWindowDecorViewModel(Context context, ShellExecutor shellExecutor, Handler handler, Choreographer choreographer, MainCoroutineDispatcher mainCoroutineDispatcher, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, CoroutineScope coroutineScope3, ShellExecutor shellExecutor2, ShellInit shellInit, ShellCommandHandler shellCommandHandler, IWindowManager iWindowManager, ShellTaskOrganizer shellTaskOrganizer, DesktopUserRepositories desktopUserRepositories, DisplayController displayController, ShellController shellController, DisplayInsetsController displayInsetsController, SyncTransactionQueue syncTransactionQueue, Transitions transitions, Optional<DesktopTasksController> optional, Optional<DesktopImmersiveController> optional2, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, InteractionJankMonitor interactionJankMonitor, AppToWebGenericLinksParser appToWebGenericLinksParser, AppToWebRepositoryImpl appToWebRepositoryImpl, AssistContentRequester assistContentRequester, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, MultiInstanceHelper multiInstanceHelper, AppHandleEducationController appHandleEducationController, CaptionVisibilityHelper captionVisibilityHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, Optional<DesktopActivityOrientationChangeHandler> optional3, FocusTransitionObserver focusTransitionObserver, DesktopModeEventLogger desktopModeEventLogger, DesktopModeUiEventLogger desktopModeUiEventLogger, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, PerDisplayRecentsTransitionStateListener perDisplayRecentsTransitionStateListener, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopTilingDecorViewModel desktopTilingDecorViewModel, MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController, Optional<CompatUIHandler> optional4, DesksOrganizer desksOrganizer, ShellDesktopState shellDesktopState, DesktopConfig desktopConfig, UserProfileContexts userProfileContexts, LockTaskChangeListener lockTaskChangeListener, Optional<PinnedLayerController> optional5, Optional<PinnedLayerUiState> optional6, FluidTaskResizer fluidTaskResizer, VeiledTaskResizer veiledTaskResizer, MultiDisplayTaskMover multiDisplayTaskMover, SnapController snapController, DecorThemeUtil.Factory factory) {
        Optional<DesktopModeWindowDecorViewModel> optionalProvideDesktopModeWindowDecorViewModel = WMShellModule.provideDesktopModeWindowDecorViewModel(context, shellExecutor, handler, choreographer, mainCoroutineDispatcher, coroutineScope, coroutineScope2, coroutineScope3, shellExecutor2, shellInit, shellCommandHandler, iWindowManager, shellTaskOrganizer, desktopUserRepositories, displayController, shellController, displayInsetsController, syncTransactionQueue, transitions, optional, optional2, rootTaskDisplayAreaOrganizer, interactionJankMonitor, appToWebGenericLinksParser, appToWebRepositoryImpl, assistContentRequester, windowDecorViewHostSupplier, multiInstanceHelper, appHandleEducationController, captionVisibilityHelper, windowDecorCaptionRepository, optional3, focusTransitionObserver, desktopModeEventLogger, desktopModeUiEventLogger, windowDecorTaskResourceLoader, perDisplayRecentsTransitionStateListener, desktopModeCompatPolicy, desktopTilingDecorViewModel, multiDisplayDragMoveIndicatorController, optional4, desksOrganizer, shellDesktopState, desktopConfig, userProfileContexts, lockTaskChangeListener, optional5, optional6, fluidTaskResizer, veiledTaskResizer, multiDisplayTaskMover, snapController, factory);
        optionalProvideDesktopModeWindowDecorViewModel.getClass();
        return optionalProvideDesktopModeWindowDecorViewModel;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopModeWindowDecorViewModel> get() {
        return provideDesktopModeWindowDecorViewModel((Context) this.contextProvider.get(), (ShellExecutor) this.shellExecutorProvider.get(), (Handler) this.mainHandlerProvider.get(), (Choreographer) this.mainChoreographerProvider.get(), (MainCoroutineDispatcher) this.mainDispatcherProvider.get(), (CoroutineScope) this.mainScopeProvider.get(), (CoroutineScope) this.mainImmediateScopeProvider.get(), (CoroutineScope) this.bgScopeProvider.get(), (ShellExecutor) this.bgExecutorProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (IWindowManager) this.windowManagerProvider.get(), (ShellTaskOrganizer) this.taskOrganizerProvider.get(), (DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (DisplayController) this.displayControllerProvider.get(), (ShellController) this.shellControllerProvider.get(), (DisplayInsetsController) this.displayInsetsControllerProvider.get(), (SyncTransactionQueue) this.syncQueueProvider.get(), (Transitions) this.transitionsProvider.get(), (Optional) this.desktopTasksControllerProvider.get(), (Optional) this.desktopImmersiveControllerProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (InteractionJankMonitor) this.interactionJankMonitorProvider.get(), (AppToWebGenericLinksParser) this.genericLinksParserProvider.get(), (AppToWebRepositoryImpl) this.appToWebRepositoryProvider.get(), (AssistContentRequester) this.assistContentRequesterProvider.get(), (WindowDecorViewHostSupplier) this.windowDecorViewHostSupplierProvider.get(), (MultiInstanceHelper) this.multiInstanceHelperProvider.get(), (AppHandleEducationController) this.appHandleEducationControllerProvider.get(), (CaptionVisibilityHelper) this.captionVisibilityHelperProvider.get(), (WindowDecorCaptionRepository) this.windowDecorCaptionRepositoryProvider.get(), (Optional) this.activityOrientationChangeHandlerProvider.get(), (FocusTransitionObserver) this.focusTransitionObserverProvider.get(), (DesktopModeEventLogger) this.desktopModeEventLoggerProvider.get(), (DesktopModeUiEventLogger) this.desktopModeUiEventLoggerProvider.get(), (WindowDecorTaskResourceLoader) this.taskResourceLoaderProvider.get(), (PerDisplayRecentsTransitionStateListener) this.perDisplayRecentsTransitionStateListenerProvider.get(), (DesktopModeCompatPolicy) this.desktopModeCompatPolicyProvider.get(), (DesktopTilingDecorViewModel) this.desktopTilingDecorViewModelProvider.get(), (MultiDisplayDragMoveIndicatorController) this.multiDisplayDragMoveIndicatorControllerProvider.get(), (Optional) this.compatUIProvider.get(), (DesksOrganizer) this.desksOrganizerProvider.get(), (ShellDesktopState) this.shelldesktopStateProvider.get(), (DesktopConfig) this.desktopConfigProvider.get(), (UserProfileContexts) this.userProfileContextsProvider.get(), (LockTaskChangeListener) this.lockTaskChangeListenerProvider.get(), (Optional) this.pinnedLayerControllerProvider.get(), (Optional) this.pinnedLayerUiStateProvider.get(), (FluidTaskResizer) this.fluidTaskResizerProvider.get(), (VeiledTaskResizer) this.veiledTaskResizerProvider.get(), (MultiDisplayTaskMover) this.multiDisplayTaskMoverProvider.get(), (SnapController) this.snapControllerProvider.get(), (DecorThemeUtil.Factory) this.decorThemeUtilFactoryProvider.get());
    }
}
