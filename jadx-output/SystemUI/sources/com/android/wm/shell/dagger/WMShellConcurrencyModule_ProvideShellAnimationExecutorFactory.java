package com.android.wm.shell.dagger;

import android.os.Handler;
import com.android.wm.shell.common.ShellExecutor;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellConcurrencyModule_ProvideShellAnimationExecutorFactory implements Factory {
    private final Provider animHandlerProvider;

    private WMShellConcurrencyModule_ProvideShellAnimationExecutorFactory(Provider provider) {
        this.animHandlerProvider = provider;
    }

    public static WMShellConcurrencyModule_ProvideShellAnimationExecutorFactory create(Provider provider) {
        return new WMShellConcurrencyModule_ProvideShellAnimationExecutorFactory(provider);
    }

    public static ShellExecutor provideShellAnimationExecutor(Handler handler) {
        ShellExecutor shellExecutorProvideShellAnimationExecutor = WMShellConcurrencyModule.provideShellAnimationExecutor(handler);
        shellExecutorProvideShellAnimationExecutor.getClass();
        return shellExecutorProvideShellAnimationExecutor;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ShellExecutor get() {
        return provideShellAnimationExecutor((Handler) this.animHandlerProvider.get());
    }
}
