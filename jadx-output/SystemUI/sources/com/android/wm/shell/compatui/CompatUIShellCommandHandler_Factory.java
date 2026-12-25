package com.android.wm.shell.compatui;

import com.android.wm.shell.sysui.ShellCommandHandler;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CompatUIShellCommandHandler_Factory implements Factory {
    private final Provider compatUIConfigurationProvider;
    private final Provider shellCommandHandlerProvider;

    private CompatUIShellCommandHandler_Factory(Provider provider, Provider provider2) {
        this.shellCommandHandlerProvider = provider;
        this.compatUIConfigurationProvider = provider2;
    }

    public static CompatUIShellCommandHandler_Factory create(Provider provider, Provider provider2) {
        return new CompatUIShellCommandHandler_Factory(provider, provider2);
    }

    public static CompatUIShellCommandHandler newInstance(ShellCommandHandler shellCommandHandler, CompatUIConfiguration compatUIConfiguration) {
        return new CompatUIShellCommandHandler(shellCommandHandler, compatUIConfiguration);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CompatUIShellCommandHandler get() {
        return newInstance((ShellCommandHandler) this.shellCommandHandlerProvider.get(), (CompatUIConfiguration) this.compatUIConfigurationProvider.get());
    }
}
