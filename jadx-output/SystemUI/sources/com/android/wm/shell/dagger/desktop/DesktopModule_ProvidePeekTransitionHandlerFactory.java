package com.android.wm.shell.dagger.desktop;

import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.suppliers.TransactionSupplier;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.homescreenpeeking.DesktopHomeScreenPeekTransitionHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopModule_ProvidePeekTransitionHandlerFactory implements Factory {
    private final Provider desktopUserRepositoriesProvider;
    private final Provider desktopWallpaperActivityTokenProvider;
    private final Provider mainExecutorProvider;
    private final Provider shellControllerProvider;
    private final Provider transactionSupplierProvider;
    private final Provider transitionsProvider;

    private DesktopModule_ProvidePeekTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        this.mainExecutorProvider = provider;
        this.transitionsProvider = provider2;
        this.transactionSupplierProvider = provider3;
        this.shellControllerProvider = provider4;
        this.desktopUserRepositoriesProvider = provider5;
        this.desktopWallpaperActivityTokenProvider = provider6;
    }

    public static DesktopModule_ProvidePeekTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new DesktopModule_ProvidePeekTransitionHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static DesktopHomeScreenPeekTransitionHandler providePeekTransitionHandler(ShellExecutor shellExecutor, Transitions transitions, TransactionSupplier transactionSupplier, ShellController shellController, DesktopUserRepositories desktopUserRepositories, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider) {
        DesktopHomeScreenPeekTransitionHandler desktopHomeScreenPeekTransitionHandlerProvidePeekTransitionHandler = DesktopModule.providePeekTransitionHandler(shellExecutor, transitions, transactionSupplier, shellController, desktopUserRepositories, desktopWallpaperActivityTokenProvider);
        desktopHomeScreenPeekTransitionHandlerProvidePeekTransitionHandler.getClass();
        return desktopHomeScreenPeekTransitionHandlerProvidePeekTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopHomeScreenPeekTransitionHandler get() {
        return providePeekTransitionHandler((ShellExecutor) this.mainExecutorProvider.get(), (Transitions) this.transitionsProvider.get(), (TransactionSupplier) this.transactionSupplierProvider.get(), (ShellController) this.shellControllerProvider.get(), (DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (DesktopWallpaperActivityTokenProvider) this.desktopWallpaperActivityTokenProvider.get());
    }
}
