package com.android.wm.shell.dagger;

import android.content.Context;
import android.content.pm.LauncherApps;
import android.os.Handler;
import android.os.UserManager;
import android.view.IWindowManager;
import android.view.WindowManager;
import com.android.internal.statusbar.IStatusBarService;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleData;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.bubbles.BubbleViewInfoTask;
import com.android.wm.shell.bubbles.fold.BubblesFoldLockSettingsObserver;
import com.android.wm.shell.bubbles.logging.BubbleLogger;
import com.android.wm.shell.bubbles.logging.BubbleSessionTracker;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.HomeIntentProvider;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.onehanded.OneHandedController;
import com.android.wm.shell.shared.bubbles.BubbleFeatureConfig;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.taskview.TaskViewTransitions;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleModule_ProvideBubbleControllerFactory implements Factory {
    private final Provider bgExecutorProvider;
    private final Provider bubbleHelperProvider;
    private final Provider bubbleTransitionsProvider;
    private final Provider bubbleViewInfoTaskFactoryProvider;
    private final Provider contextProvider;
    private final Provider dataProvider;
    private final Provider displayControllerProvider;
    private final Provider displayImeControllerProvider;
    private final Provider displayInsetsControllerProvider;
    private final Provider dragAndDropControllerProvider;
    private final Provider featureConfigProvider;
    private final Provider floatingContentCoordinatorProvider;
    private final Provider foldLockSettingsObserverProvider;
    private final Provider homeIntentProvider;
    private final Provider launcherAppsProvider;
    private final Provider loggerProvider;
    private final Provider mainExecutorProvider;
    private final Provider mainHandlerProvider;
    private final Provider oneHandedOptionalProvider;
    private final Provider organizerProvider;
    private final Provider positionerProvider;
    private final Provider sessionTrackerProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider splitScreenControllerProvider;
    private final Provider statusBarServiceProvider;
    private final Provider syncQueueProvider;
    private final Provider taskStackListenerProvider;
    private final Provider taskViewTransitionsProvider;
    private final Provider transitionsProvider;
    private final Provider unfoldProgressProvider;
    private final Provider userManagerProvider;
    private final Provider windowManagerProvider;
    private final Provider wmServiceProvider;

    private BubbleModule_ProvideBubbleControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21, Provider provider22, Provider provider23, Provider provider24, Provider provider25, Provider provider26, Provider provider27, Provider provider28, Provider provider29, Provider provider30, Provider provider31, Provider provider32, Provider provider33, Provider provider34, Provider provider35) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellCommandHandlerProvider = provider3;
        this.shellControllerProvider = provider4;
        this.dataProvider = provider5;
        this.bubbleTransitionsProvider = provider6;
        this.floatingContentCoordinatorProvider = provider7;
        this.statusBarServiceProvider = provider8;
        this.windowManagerProvider = provider9;
        this.displayInsetsControllerProvider = provider10;
        this.displayImeControllerProvider = provider11;
        this.userManagerProvider = provider12;
        this.launcherAppsProvider = provider13;
        this.taskStackListenerProvider = provider14;
        this.loggerProvider = provider15;
        this.organizerProvider = provider16;
        this.positionerProvider = provider17;
        this.displayControllerProvider = provider18;
        this.oneHandedOptionalProvider = provider19;
        this.dragAndDropControllerProvider = provider20;
        this.mainExecutorProvider = provider21;
        this.mainHandlerProvider = provider22;
        this.bgExecutorProvider = provider23;
        this.taskViewTransitionsProvider = provider24;
        this.transitionsProvider = provider25;
        this.syncQueueProvider = provider26;
        this.wmServiceProvider = provider27;
        this.homeIntentProvider = provider28;
        this.splitScreenControllerProvider = provider29;
        this.unfoldProgressProvider = provider30;
        this.foldLockSettingsObserverProvider = provider31;
        this.sessionTrackerProvider = provider32;
        this.bubbleViewInfoTaskFactoryProvider = provider33;
        this.bubbleHelperProvider = provider34;
        this.featureConfigProvider = provider35;
    }

    public static BubbleModule_ProvideBubbleControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21, Provider provider22, Provider provider23, Provider provider24, Provider provider25, Provider provider26, Provider provider27, Provider provider28, Provider provider29, Provider provider30, Provider provider31, Provider provider32, Provider provider33, Provider provider34, Provider provider35) {
        return new BubbleModule_ProvideBubbleControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20, provider21, provider22, provider23, provider24, provider25, provider26, provider27, provider28, provider29, provider30, provider31, provider32, provider33, provider34, provider35);
    }

    public static BubbleController provideBubbleController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, BubbleData bubbleData, BubbleTransitions bubbleTransitions, FloatingContentCoordinator floatingContentCoordinator, IStatusBarService iStatusBarService, WindowManager windowManager, DisplayInsetsController displayInsetsController, DisplayImeController displayImeController, UserManager userManager, LauncherApps launcherApps, TaskStackListenerImpl taskStackListenerImpl, BubbleLogger bubbleLogger, ShellTaskOrganizer shellTaskOrganizer, BubblePositioner bubblePositioner, DisplayController displayController, Optional<OneHandedController> optional, DragAndDropController dragAndDropController, ShellExecutor shellExecutor, Handler handler, ShellExecutor shellExecutor2, TaskViewTransitions taskViewTransitions, Transitions transitions, SyncTransactionQueue syncTransactionQueue, IWindowManager iWindowManager, HomeIntentProvider homeIntentProvider, Lazy lazy, Optional<ShellUnfoldProgressProvider> optional2, BubblesFoldLockSettingsObserver bubblesFoldLockSettingsObserver, BubbleSessionTracker bubbleSessionTracker, BubbleViewInfoTask.Factory factory, BubbleHelper bubbleHelper, BubbleFeatureConfig bubbleFeatureConfig) {
        BubbleController bubbleControllerProvideBubbleController = BubbleModule.provideBubbleController(context, shellInit, shellCommandHandler, shellController, bubbleData, bubbleTransitions, floatingContentCoordinator, iStatusBarService, windowManager, displayInsetsController, displayImeController, userManager, launcherApps, taskStackListenerImpl, bubbleLogger, shellTaskOrganizer, bubblePositioner, displayController, optional, dragAndDropController, shellExecutor, handler, shellExecutor2, taskViewTransitions, transitions, syncTransactionQueue, iWindowManager, homeIntentProvider, lazy, optional2, bubblesFoldLockSettingsObserver, bubbleSessionTracker, factory, bubbleHelper, bubbleFeatureConfig);
        bubbleControllerProvideBubbleController.getClass();
        return bubbleControllerProvideBubbleController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public BubbleController get() {
        return provideBubbleController((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (ShellController) this.shellControllerProvider.get(), (BubbleData) this.dataProvider.get(), (BubbleTransitions) this.bubbleTransitionsProvider.get(), (FloatingContentCoordinator) this.floatingContentCoordinatorProvider.get(), (IStatusBarService) this.statusBarServiceProvider.get(), (WindowManager) this.windowManagerProvider.get(), (DisplayInsetsController) this.displayInsetsControllerProvider.get(), (DisplayImeController) this.displayImeControllerProvider.get(), (UserManager) this.userManagerProvider.get(), (LauncherApps) this.launcherAppsProvider.get(), (TaskStackListenerImpl) this.taskStackListenerProvider.get(), (BubbleLogger) this.loggerProvider.get(), (ShellTaskOrganizer) this.organizerProvider.get(), (BubblePositioner) this.positionerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (Optional) this.oneHandedOptionalProvider.get(), (DragAndDropController) this.dragAndDropControllerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (Handler) this.mainHandlerProvider.get(), (ShellExecutor) this.bgExecutorProvider.get(), (TaskViewTransitions) this.taskViewTransitionsProvider.get(), (Transitions) this.transitionsProvider.get(), (SyncTransactionQueue) this.syncQueueProvider.get(), (IWindowManager) this.wmServiceProvider.get(), (HomeIntentProvider) this.homeIntentProvider.get(), DoubleCheck.lazy(this.splitScreenControllerProvider), (Optional) this.unfoldProgressProvider.get(), (BubblesFoldLockSettingsObserver) this.foldLockSettingsObserverProvider.get(), (BubbleSessionTracker) this.sessionTrackerProvider.get(), (BubbleViewInfoTask.Factory) this.bubbleViewInfoTaskFactoryProvider.get(), (BubbleHelper) this.bubbleHelperProvider.get(), (BubbleFeatureConfig) this.featureConfigProvider.get());
    }
}
