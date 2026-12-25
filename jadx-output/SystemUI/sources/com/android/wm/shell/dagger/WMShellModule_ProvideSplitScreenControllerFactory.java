package com.android.wm.shell.dagger;

import android.app.IActivityTaskManager;
import android.content.Context;
import android.os.Handler;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.common.ClientFullscreenRequestController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitState;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.packageupdate.PackageUpdateController;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import com.google.android.msdl.domain.MSDLPlayer;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideSplitScreenControllerFactory implements Factory {
    private final Provider activityTaskManagerProvider;
    private final Provider bubbleControllerProvider;
    private final Provider clientFullscreenRequestControllerProvider;
    private final Provider contextProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopTasksControllerProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider displayControllerProvider;
    private final Provider displayImeControllerProvider;
    private final Provider displayInsetsControllerProvider;
    private final Provider dragAndDropControllerProvider;
    private final Provider iconProvider;
    private final Provider launchAdjacentControllerProvider;
    private final Provider mainExecutorProvider;
    private final Provider mainHandlerProvider;
    private final Provider msdlPlayerProvider;
    private final Provider multiInstanceHelperProvider;
    private final Provider packageUpdateControllerProvider;
    private final Provider recentTasksProvider;
    private final Provider rootDisplayAreaOrganizerProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider splitStateProvider;
    private final Provider syncQueueProvider;
    private final Provider transactionPoolProvider;
    private final Provider transitionsProvider;
    private final Provider windowDecorViewModelProvider;

    private WMShellModule_ProvideSplitScreenControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21, Provider provider22, Provider provider23, Provider provider24, Provider provider25, Provider provider26, Provider provider27, Provider provider28, Provider provider29, Provider provider30) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellCommandHandlerProvider = provider3;
        this.shellControllerProvider = provider4;
        this.shellTaskOrganizerProvider = provider5;
        this.syncQueueProvider = provider6;
        this.rootTaskDisplayAreaOrganizerProvider = provider7;
        this.displayControllerProvider = provider8;
        this.displayImeControllerProvider = provider9;
        this.displayInsetsControllerProvider = provider10;
        this.dragAndDropControllerProvider = provider11;
        this.transitionsProvider = provider12;
        this.transactionPoolProvider = provider13;
        this.iconProvider = provider14;
        this.recentTasksProvider = provider15;
        this.launchAdjacentControllerProvider = provider16;
        this.windowDecorViewModelProvider = provider17;
        this.desktopTasksControllerProvider = provider18;
        this.desktopUserRepositoriesProvider = provider19;
        this.multiInstanceHelperProvider = provider20;
        this.splitStateProvider = provider21;
        this.mainExecutorProvider = provider22;
        this.mainHandlerProvider = provider23;
        this.rootDisplayAreaOrganizerProvider = provider24;
        this.desktopStateProvider = provider25;
        this.activityTaskManagerProvider = provider26;
        this.msdlPlayerProvider = provider27;
        this.bubbleControllerProvider = provider28;
        this.clientFullscreenRequestControllerProvider = provider29;
        this.packageUpdateControllerProvider = provider30;
    }

    public static WMShellModule_ProvideSplitScreenControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21, Provider provider22, Provider provider23, Provider provider24, Provider provider25, Provider provider26, Provider provider27, Provider provider28, Provider provider29, Provider provider30) {
        return new WMShellModule_ProvideSplitScreenControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20, provider21, provider22, provider23, provider24, provider25, provider26, provider27, provider28, provider29, provider30);
    }

    public static SplitScreenController provideSplitScreenController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController, DisplayImeController displayImeController, DisplayInsetsController displayInsetsController, DragAndDropController dragAndDropController, Transitions transitions, TransactionPool transactionPool, IconProvider iconProvider, Optional<RecentTasksController> optional, LaunchAdjacentController launchAdjacentController, Optional<WindowDecorViewModel> optional2, Optional<DesktopTasksController> optional3, Optional<DesktopUserRepositories> optional4, MultiInstanceHelper multiInstanceHelper, SplitState splitState, ShellExecutor shellExecutor, Handler handler, RootDisplayAreaOrganizer rootDisplayAreaOrganizer, DesktopState desktopState, IActivityTaskManager iActivityTaskManager, MSDLPlayer mSDLPlayer, Optional<BubbleController> optional5, Optional<ClientFullscreenRequestController> optional6, Optional<PackageUpdateController> optional7) {
        SplitScreenController splitScreenControllerProvideSplitScreenController = WMShellModule.provideSplitScreenController(context, shellInit, shellCommandHandler, shellController, shellTaskOrganizer, syncTransactionQueue, rootTaskDisplayAreaOrganizer, displayController, displayImeController, displayInsetsController, dragAndDropController, transitions, transactionPool, iconProvider, optional, launchAdjacentController, optional2, optional3, optional4, multiInstanceHelper, splitState, shellExecutor, handler, rootDisplayAreaOrganizer, desktopState, iActivityTaskManager, mSDLPlayer, optional5, optional6, optional7);
        splitScreenControllerProvideSplitScreenController.getClass();
        return splitScreenControllerProvideSplitScreenController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SplitScreenController get() {
        return provideSplitScreenController((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (ShellController) this.shellControllerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (SyncTransactionQueue) this.syncQueueProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (DisplayImeController) this.displayImeControllerProvider.get(), (DisplayInsetsController) this.displayInsetsControllerProvider.get(), (DragAndDropController) this.dragAndDropControllerProvider.get(), (Transitions) this.transitionsProvider.get(), (TransactionPool) this.transactionPoolProvider.get(), (IconProvider) this.iconProvider.get(), (Optional) this.recentTasksProvider.get(), (LaunchAdjacentController) this.launchAdjacentControllerProvider.get(), (Optional) this.windowDecorViewModelProvider.get(), (Optional) this.desktopTasksControllerProvider.get(), (Optional) this.desktopUserRepositoriesProvider.get(), (MultiInstanceHelper) this.multiInstanceHelperProvider.get(), (SplitState) this.splitStateProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (Handler) this.mainHandlerProvider.get(), (RootDisplayAreaOrganizer) this.rootDisplayAreaOrganizerProvider.get(), (DesktopState) this.desktopStateProvider.get(), (IActivityTaskManager) this.activityTaskManagerProvider.get(), (MSDLPlayer) this.msdlPlayerProvider.get(), (Optional) this.bubbleControllerProvider.get(), (Optional) this.clientFullscreenRequestControllerProvider.get(), (Optional) this.packageUpdateControllerProvider.get());
    }
}
