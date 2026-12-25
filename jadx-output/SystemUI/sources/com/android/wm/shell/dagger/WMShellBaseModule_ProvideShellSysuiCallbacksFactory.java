package com.android.wm.shell.dagger;

import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInterface;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideShellSysuiCallbacksFactory implements Factory {
    private final Provider createTriggerProvider;
    private final Provider shellControllerProvider;

    private WMShellBaseModule_ProvideShellSysuiCallbacksFactory(Provider provider, Provider provider2) {
        this.createTriggerProvider = provider;
        this.shellControllerProvider = provider2;
    }

    public static WMShellBaseModule_ProvideShellSysuiCallbacksFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvideShellSysuiCallbacksFactory(provider, provider2);
    }

    public static ShellInterface provideShellSysuiCallbacks(Object obj, ShellController shellController) {
        ShellInterface shellInterfaceProvideShellSysuiCallbacks = WMShellBaseModule.provideShellSysuiCallbacks(obj, shellController);
        shellInterfaceProvideShellSysuiCallbacks.getClass();
        return shellInterfaceProvideShellSysuiCallbacks;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ShellInterface get() {
        return provideShellSysuiCallbacks(this.createTriggerProvider.get(), (ShellController) this.shellControllerProvider.get());
    }
}
