package com.android.wm.shell.dagger;

import com.android.wm.shell.OplusShellInit;
import com.android.wm.shell.OplusShellInitImpl;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellBaseModule_ProvideOplusShellInitFactory implements Factory {
    private final Provider implProvider;

    private WMShellBaseModule_ProvideOplusShellInitFactory(Provider provider) {
        this.implProvider = provider;
    }

    public static WMShellBaseModule_ProvideOplusShellInitFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideOplusShellInitFactory(provider);
    }

    public static OplusShellInit provideOplusShellInit(OplusShellInitImpl oplusShellInitImpl) {
        OplusShellInit oplusShellInitProvideOplusShellInit = WMShellBaseModule.provideOplusShellInit(oplusShellInitImpl);
        oplusShellInitProvideOplusShellInit.getClass();
        return oplusShellInitProvideOplusShellInit;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OplusShellInit get() {
        return provideOplusShellInit((OplusShellInitImpl) this.implProvider.get());
    }
}
