package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.UserManager;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideShellControllerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider displayInsetsControllerProvider;
    private final Provider mainExecutorProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellInitProvider;
    private final Provider userManagerProvider;

    private WMShellBaseModule_ProvideShellControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellCommandHandlerProvider = provider3;
        this.displayInsetsControllerProvider = provider4;
        this.userManagerProvider = provider5;
        this.mainExecutorProvider = provider6;
    }

    public static WMShellBaseModule_ProvideShellControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new WMShellBaseModule_ProvideShellControllerFactory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static ShellController provideShellController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, DisplayInsetsController displayInsetsController, UserManager userManager, ShellExecutor shellExecutor) {
        ShellController shellControllerProvideShellController = WMShellBaseModule.provideShellController(context, shellInit, shellCommandHandler, displayInsetsController, userManager, shellExecutor);
        shellControllerProvideShellController.getClass();
        return shellControllerProvideShellController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ShellController get() {
        return provideShellController((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (DisplayInsetsController) this.displayInsetsControllerProvider.get(), (UserManager) this.userManagerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
