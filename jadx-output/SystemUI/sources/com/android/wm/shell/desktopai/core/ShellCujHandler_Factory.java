package com.android.wm.shell.desktopai.core;

import com.android.wm.shell.desktopai.api.IUserContextService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ShellCujHandler_Factory implements Factory {
    private final Provider contextServiceProvider;

    private ShellCujHandler_Factory(Provider provider) {
        this.contextServiceProvider = provider;
    }

    public static ShellCujHandler_Factory create(Provider provider) {
        return new ShellCujHandler_Factory(provider);
    }

    public static ShellCujHandler newInstance(IUserContextService iUserContextService) {
        return new ShellCujHandler(iUserContextService);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ShellCujHandler get() {
        return newInstance((IUserContextService) this.contextServiceProvider.get());
    }
}
