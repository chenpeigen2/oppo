package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.common.ShellExecutor;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellConcurrencyModule_ProvideShellMainExecutorFactory implements Factory {
    private final Provider contextProvider;
    private final Provider mainHandlerProvider;
    private final Provider sysuiMainExecutorProvider;

    private WMShellConcurrencyModule_ProvideShellMainExecutorFactory(Provider provider, Provider provider2, Provider provider3) {
        this.contextProvider = provider;
        this.mainHandlerProvider = provider2;
        this.sysuiMainExecutorProvider = provider3;
    }

    public static WMShellConcurrencyModule_ProvideShellMainExecutorFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellConcurrencyModule_ProvideShellMainExecutorFactory(provider, provider2, provider3);
    }

    public static ShellExecutor provideShellMainExecutor(Context context, Handler handler, ShellExecutor shellExecutor) {
        ShellExecutor shellExecutorProvideShellMainExecutor = WMShellConcurrencyModule.provideShellMainExecutor(context, handler, shellExecutor);
        shellExecutorProvideShellMainExecutor.getClass();
        return shellExecutorProvideShellMainExecutor;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ShellExecutor get() {
        return provideShellMainExecutor((Context) this.contextProvider.get(), (Handler) this.mainHandlerProvider.get(), (ShellExecutor) this.sysuiMainExecutorProvider.get());
    }
}
