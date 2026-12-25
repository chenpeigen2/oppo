package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.suppliers.TransactionSupplier;
import com.android.wm.shell.packageupdate.PackageUpdateTransitionHandler;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvidePackageUpdateTransitionHandlerFactory implements Factory {
    private final Provider animExecutorProvider;
    private final Provider contextProvider;
    private final Provider interactionJankMonitorProvider;
    private final Provider mainExecutorProvider;
    private final Provider shellMainHandlerProvider;
    private final Provider transactionSupplierProvider;

    private WMShellModule_ProvidePackageUpdateTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        this.transactionSupplierProvider = provider;
        this.contextProvider = provider2;
        this.animExecutorProvider = provider3;
        this.mainExecutorProvider = provider4;
        this.shellMainHandlerProvider = provider5;
        this.interactionJankMonitorProvider = provider6;
    }

    public static WMShellModule_ProvidePackageUpdateTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new WMShellModule_ProvidePackageUpdateTransitionHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static PackageUpdateTransitionHandler providePackageUpdateTransitionHandler(TransactionSupplier transactionSupplier, Context context, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, Handler handler, InteractionJankMonitor interactionJankMonitor) {
        PackageUpdateTransitionHandler packageUpdateTransitionHandlerProvidePackageUpdateTransitionHandler = WMShellModule.providePackageUpdateTransitionHandler(transactionSupplier, context, shellExecutor, shellExecutor2, handler, interactionJankMonitor);
        packageUpdateTransitionHandlerProvidePackageUpdateTransitionHandler.getClass();
        return packageUpdateTransitionHandlerProvidePackageUpdateTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PackageUpdateTransitionHandler get() {
        return providePackageUpdateTransitionHandler((TransactionSupplier) this.transactionSupplierProvider.get(), (Context) this.contextProvider.get(), (ShellExecutor) this.animExecutorProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (Handler) this.shellMainHandlerProvider.get(), (InteractionJankMonitor) this.interactionJankMonitorProvider.get());
    }
}
