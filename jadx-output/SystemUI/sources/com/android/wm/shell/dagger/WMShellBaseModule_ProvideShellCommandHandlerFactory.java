package com.android.wm.shell.dagger;

import com.android.wm.shell.sysui.ShellCommandHandler;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideShellCommandHandlerFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final WMShellBaseModule_ProvideShellCommandHandlerFactory INSTANCE = new WMShellBaseModule_ProvideShellCommandHandlerFactory();

        private InstanceHolder() {
        }
    }

    public static WMShellBaseModule_ProvideShellCommandHandlerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ShellCommandHandler provideShellCommandHandler() {
        ShellCommandHandler shellCommandHandlerProvideShellCommandHandler = WMShellBaseModule.provideShellCommandHandler();
        shellCommandHandlerProvideShellCommandHandler.getClass();
        return shellCommandHandlerProvideShellCommandHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ShellCommandHandler get() {
        return provideShellCommandHandler();
    }
}
