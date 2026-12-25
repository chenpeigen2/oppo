package com.android.wm.shell.dagger;

import android.os.Handler;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellCoroutinesModule_ProvideBackgroundDispatcherFactory implements Factory {
    private final Provider backgroundHandlerProvider;
    private final WMShellCoroutinesModule module;

    private WMShellCoroutinesModule_ProvideBackgroundDispatcherFactory(WMShellCoroutinesModule wMShellCoroutinesModule, Provider provider) {
        this.module = wMShellCoroutinesModule;
        this.backgroundHandlerProvider = provider;
    }

    public static WMShellCoroutinesModule_ProvideBackgroundDispatcherFactory create(WMShellCoroutinesModule wMShellCoroutinesModule, Provider provider) {
        return new WMShellCoroutinesModule_ProvideBackgroundDispatcherFactory(wMShellCoroutinesModule, provider);
    }

    public static MainCoroutineDispatcher provideBackgroundDispatcher(WMShellCoroutinesModule wMShellCoroutinesModule, Handler handler) {
        MainCoroutineDispatcher mainCoroutineDispatcherProvideBackgroundDispatcher = wMShellCoroutinesModule.provideBackgroundDispatcher(handler);
        mainCoroutineDispatcherProvideBackgroundDispatcher.getClass();
        return mainCoroutineDispatcherProvideBackgroundDispatcher;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public MainCoroutineDispatcher get() {
        return provideBackgroundDispatcher(this.module, (Handler) this.backgroundHandlerProvider.get());
    }
}
