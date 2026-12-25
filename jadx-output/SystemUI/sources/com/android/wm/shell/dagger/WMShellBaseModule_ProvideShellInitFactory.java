package com.android.wm.shell.dagger;

import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideShellInitFactory implements Factory {
    private final Provider mainExecutorProvider;

    private WMShellBaseModule_ProvideShellInitFactory(Provider provider) {
        this.mainExecutorProvider = provider;
    }

    public static WMShellBaseModule_ProvideShellInitFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideShellInitFactory(provider);
    }

    public static ShellInit provideShellInit(ShellExecutor shellExecutor) {
        ShellInit shellInitProvideShellInit = WMShellBaseModule.provideShellInit(shellExecutor);
        shellInitProvideShellInit.getClass();
        return shellInitProvideShellInit;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ShellInit get() {
        return provideShellInit((ShellExecutor) this.mainExecutorProvider.get());
    }
}
