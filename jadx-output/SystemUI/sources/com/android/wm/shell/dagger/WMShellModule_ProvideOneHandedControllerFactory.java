package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import android.view.WindowManager;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.UiEventLogger;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.onehanded.OneHandedController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideOneHandedControllerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider displayControllerProvider;
    private final Provider displayLayoutProvider;
    private final Provider jankMonitorProvider;
    private final Provider mainExecutorProvider;
    private final Provider mainHandlerProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider taskStackListenerProvider;
    private final Provider uiEventLoggerProvider;
    private final Provider windowManagerProvider;

    private WMShellModule_ProvideOneHandedControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellCommandHandlerProvider = provider3;
        this.shellControllerProvider = provider4;
        this.windowManagerProvider = provider5;
        this.displayControllerProvider = provider6;
        this.displayLayoutProvider = provider7;
        this.taskStackListenerProvider = provider8;
        this.uiEventLoggerProvider = provider9;
        this.jankMonitorProvider = provider10;
        this.mainExecutorProvider = provider11;
        this.mainHandlerProvider = provider12;
    }

    public static WMShellModule_ProvideOneHandedControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12) {
        return new WMShellModule_ProvideOneHandedControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static OneHandedController provideOneHandedController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, WindowManager windowManager, DisplayController displayController, DisplayLayout displayLayout, TaskStackListenerImpl taskStackListenerImpl, UiEventLogger uiEventLogger, InteractionJankMonitor interactionJankMonitor, ShellExecutor shellExecutor, Handler handler) {
        OneHandedController oneHandedControllerProvideOneHandedController = WMShellModule.provideOneHandedController(context, shellInit, shellCommandHandler, shellController, windowManager, displayController, displayLayout, taskStackListenerImpl, uiEventLogger, interactionJankMonitor, shellExecutor, handler);
        oneHandedControllerProvideOneHandedController.getClass();
        return oneHandedControllerProvideOneHandedController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OneHandedController get() {
        return provideOneHandedController((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (ShellController) this.shellControllerProvider.get(), (WindowManager) this.windowManagerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (DisplayLayout) this.displayLayoutProvider.get(), (TaskStackListenerImpl) this.taskStackListenerProvider.get(), (UiEventLogger) this.uiEventLoggerProvider.get(), (InteractionJankMonitor) this.jankMonitorProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (Handler) this.mainHandlerProvider.get());
    }
}
