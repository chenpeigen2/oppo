package com.android.wm.shell.dagger;

import android.os.Handler;
import com.android.wm.shell.common.ShellExecutor;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellConcurrencyModule_ProvideSharedBackgroundExecutorFactory implements Factory {
    private final Provider handlerProvider;

    private WMShellConcurrencyModule_ProvideSharedBackgroundExecutorFactory(Provider provider) {
        this.handlerProvider = provider;
    }

    public static WMShellConcurrencyModule_ProvideSharedBackgroundExecutorFactory create(Provider provider) {
        return new WMShellConcurrencyModule_ProvideSharedBackgroundExecutorFactory(provider);
    }

    public static ShellExecutor provideSharedBackgroundExecutor(Handler handler) {
        ShellExecutor shellExecutorProvideSharedBackgroundExecutor = WMShellConcurrencyModule.provideSharedBackgroundExecutor(handler);
        shellExecutorProvideSharedBackgroundExecutor.getClass();
        return shellExecutorProvideSharedBackgroundExecutor;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ShellExecutor get() {
        return provideSharedBackgroundExecutor((Handler) this.handlerProvider.get());
    }
}
