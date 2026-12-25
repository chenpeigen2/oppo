package com.android.wm.shell.desktopai.core;

import com.android.wm.shell.desktopai.extensions.ace.ContextEngineCujHandler;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CujHandlerRegistry_Factory implements Factory {
    private final Provider personalContextEngineCujHandlerProvider;
    private final Provider shellCujHandlerProvider;

    private CujHandlerRegistry_Factory(Provider provider, Provider provider2) {
        this.shellCujHandlerProvider = provider;
        this.personalContextEngineCujHandlerProvider = provider2;
    }

    public static CujHandlerRegistry_Factory create(Provider provider, Provider provider2) {
        return new CujHandlerRegistry_Factory(provider, provider2);
    }

    public static CujHandlerRegistry newInstance(ShellCujHandler shellCujHandler, ContextEngineCujHandler contextEngineCujHandler) {
        return new CujHandlerRegistry(shellCujHandler, contextEngineCujHandler);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CujHandlerRegistry get() {
        return newInstance((ShellCujHandler) this.shellCujHandlerProvider.get(), (ContextEngineCujHandler) this.personalContextEngineCujHandlerProvider.get());
    }
}
