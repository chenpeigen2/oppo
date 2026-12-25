package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideFullscreenTaskWindowDecorControllerFactory implements Factory {
    private final Provider animExecutorProvider;
    private final Provider bgExecutorProvider;
    private final Provider contextProvider;
    private final Provider displayControllerProvider;
    private final Provider displayInsetsControllerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellMainHandlerProvider;
    private final Provider taskOrganizerProvider;
    private final Provider taskStackListenerProvider;
    private final Provider transitionsProvider;
    private final Provider windowDecorViewHostSupplierProvider;

    private WMShellModule_ProvideFullscreenTaskWindowDecorControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12) {
        this.contextProvider = provider;
        this.shellMainHandlerProvider = provider2;
        this.bgExecutorProvider = provider3;
        this.animExecutorProvider = provider4;
        this.shellInitProvider = provider5;
        this.taskOrganizerProvider = provider6;
        this.transitionsProvider = provider7;
        this.displayControllerProvider = provider8;
        this.shellControllerProvider = provider9;
        this.displayInsetsControllerProvider = provider10;
        this.taskStackListenerProvider = provider11;
        this.windowDecorViewHostSupplierProvider = provider12;
    }

    public static WMShellModule_ProvideFullscreenTaskWindowDecorControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12) {
        return new WMShellModule_ProvideFullscreenTaskWindowDecorControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static FullscreenTaskWindowDecorController provideFullscreenTaskWindowDecorController(Context context, Handler handler, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, DisplayController displayController, ShellController shellController, DisplayInsetsController displayInsetsController, TaskStackListenerImpl taskStackListenerImpl, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier) {
        FullscreenTaskWindowDecorController fullscreenTaskWindowDecorControllerProvideFullscreenTaskWindowDecorController = WMShellModule.provideFullscreenTaskWindowDecorController(context, handler, shellExecutor, shellExecutor2, shellInit, shellTaskOrganizer, transitions, displayController, shellController, displayInsetsController, taskStackListenerImpl, windowDecorViewHostSupplier);
        fullscreenTaskWindowDecorControllerProvideFullscreenTaskWindowDecorController.getClass();
        return fullscreenTaskWindowDecorControllerProvideFullscreenTaskWindowDecorController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public FullscreenTaskWindowDecorController get() {
        return provideFullscreenTaskWindowDecorController((Context) this.contextProvider.get(), (Handler) this.shellMainHandlerProvider.get(), (ShellExecutor) this.bgExecutorProvider.get(), (ShellExecutor) this.animExecutorProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellTaskOrganizer) this.taskOrganizerProvider.get(), (Transitions) this.transitionsProvider.get(), (DisplayController) this.displayControllerProvider.get(), (ShellController) this.shellControllerProvider.get(), (DisplayInsetsController) this.displayInsetsControllerProvider.get(), (TaskStackListenerImpl) this.taskStackListenerProvider.get(), (WindowDecorViewHostSupplier) this.windowDecorViewHostSupplierProvider.get());
    }
}
