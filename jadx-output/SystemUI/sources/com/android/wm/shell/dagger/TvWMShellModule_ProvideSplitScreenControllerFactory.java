package com.android.wm.shell.dagger;

import android.app.IActivityTaskManager;
import android.content.Context;
import android.os.Handler;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.SystemWindows;
import com.android.wm.shell.common.split.SplitState;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.google.android.msdl.domain.MSDLPlayer;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvWMShellModule_ProvideSplitScreenControllerFactory implements Factory {
    private final Provider activityTaskManagerProvider;
    private final Provider contextProvider;
    private final Provider desktopStateProvider;
    private final Provider displayControllerProvider;
    private final Provider displayImeControllerProvider;
    private final Provider displayInsetsControllerProvider;
    private final Provider iconProvider;
    private final Provider launchAdjacentControllerProvider;
    private final Provider mainExecutorProvider;
    private final Provider mainHandlerProvider;
    private final Provider msdlPlayerProvider;
    private final Provider multiInstanceHelperProvider;
    private final Provider recentTasksProvider;
    private final Provider rootDisplayAreaOrganizerProvider;
    private final Provider rootTDAOrganizerProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider splitStateProvider;
    private final Provider syncQueueProvider;
    private final Provider systemWindowsProvider;
    private final Provider transactionPoolProvider;
    private final Provider transitionsProvider;

    private TvWMShellModule_ProvideSplitScreenControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21, Provider provider22, Provider provider23, Provider provider24) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellCommandHandlerProvider = provider3;
        this.shellControllerProvider = provider4;
        this.shellTaskOrganizerProvider = provider5;
        this.syncQueueProvider = provider6;
        this.rootTDAOrganizerProvider = provider7;
        this.displayControllerProvider = provider8;
        this.displayImeControllerProvider = provider9;
        this.displayInsetsControllerProvider = provider10;
        this.transitionsProvider = provider11;
        this.transactionPoolProvider = provider12;
        this.iconProvider = provider13;
        this.recentTasksProvider = provider14;
        this.launchAdjacentControllerProvider = provider15;
        this.multiInstanceHelperProvider = provider16;
        this.splitStateProvider = provider17;
        this.mainExecutorProvider = provider18;
        this.mainHandlerProvider = provider19;
        this.systemWindowsProvider = provider20;
        this.rootDisplayAreaOrganizerProvider = provider21;
        this.desktopStateProvider = provider22;
        this.activityTaskManagerProvider = provider23;
        this.msdlPlayerProvider = provider24;
    }

    public static TvWMShellModule_ProvideSplitScreenControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21, Provider provider22, Provider provider23, Provider provider24) {
        return new TvWMShellModule_ProvideSplitScreenControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20, provider21, provider22, provider23, provider24);
    }

    public static SplitScreenController provideSplitScreenController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController, DisplayImeController displayImeController, DisplayInsetsController displayInsetsController, Transitions transitions, TransactionPool transactionPool, IconProvider iconProvider, Optional<RecentTasksController> optional, LaunchAdjacentController launchAdjacentController, MultiInstanceHelper multiInstanceHelper, SplitState splitState, ShellExecutor shellExecutor, Handler handler, SystemWindows systemWindows, RootDisplayAreaOrganizer rootDisplayAreaOrganizer, DesktopState desktopState, IActivityTaskManager iActivityTaskManager, MSDLPlayer mSDLPlayer) {
        SplitScreenController splitScreenControllerProvideSplitScreenController = TvWMShellModule.provideSplitScreenController(context, shellInit, shellCommandHandler, shellController, shellTaskOrganizer, syncTransactionQueue, rootTaskDisplayAreaOrganizer, displayController, displayImeController, displayInsetsController, transitions, transactionPool, iconProvider, optional, launchAdjacentController, multiInstanceHelper, splitState, shellExecutor, handler, systemWindows, rootDisplayAreaOrganizer, desktopState, iActivityTaskManager, mSDLPlayer);
        splitScreenControllerProvideSplitScreenController.getClass();
        return splitScreenControllerProvideSplitScreenController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SplitScreenController get() {
        return provideSplitScreenController((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (ShellController) this.shellControllerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (SyncTransactionQueue) this.syncQueueProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTDAOrganizerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (DisplayImeController) this.displayImeControllerProvider.get(), (DisplayInsetsController) this.displayInsetsControllerProvider.get(), (Transitions) this.transitionsProvider.get(), (TransactionPool) this.transactionPoolProvider.get(), (IconProvider) this.iconProvider.get(), (Optional) this.recentTasksProvider.get(), (LaunchAdjacentController) this.launchAdjacentControllerProvider.get(), (MultiInstanceHelper) this.multiInstanceHelperProvider.get(), (SplitState) this.splitStateProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (Handler) this.mainHandlerProvider.get(), (SystemWindows) this.systemWindowsProvider.get(), (RootDisplayAreaOrganizer) this.rootDisplayAreaOrganizerProvider.get(), (DesktopState) this.desktopStateProvider.get(), (IActivityTaskManager) this.activityTaskManagerProvider.get(), (MSDLPlayer) this.msdlPlayerProvider.get());
    }
}
