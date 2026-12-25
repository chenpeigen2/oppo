package com.android.wm.shell.dagger;

import android.os.Handler;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellCoroutinesModule_ProvideMainDispatcherFactory implements Factory {
    private final Provider mainHandlerProvider;
    private final WMShellCoroutinesModule module;

    private WMShellCoroutinesModule_ProvideMainDispatcherFactory(WMShellCoroutinesModule wMShellCoroutinesModule, Provider provider) {
        this.module = wMShellCoroutinesModule;
        this.mainHandlerProvider = provider;
    }

    public static WMShellCoroutinesModule_ProvideMainDispatcherFactory create(WMShellCoroutinesModule wMShellCoroutinesModule, Provider provider) {
        return new WMShellCoroutinesModule_ProvideMainDispatcherFactory(wMShellCoroutinesModule, provider);
    }

    public static MainCoroutineDispatcher provideMainDispatcher(WMShellCoroutinesModule wMShellCoroutinesModule, Handler handler) {
        MainCoroutineDispatcher mainCoroutineDispatcherProvideMainDispatcher = wMShellCoroutinesModule.provideMainDispatcher(handler);
        mainCoroutineDispatcherProvideMainDispatcher.getClass();
        return mainCoroutineDispatcherProvideMainDispatcher;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public MainCoroutineDispatcher get() {
        return provideMainDispatcher(this.module, (Handler) this.mainHandlerProvider.get());
    }
}
