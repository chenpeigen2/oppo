package com.android.wm.shell.dagger;

import com.android.wm.shell.ProtoLogController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideProtoLogControllerFactory implements Factory {
    private final Provider shellCommandHandlerProvider;
    private final Provider shellInitProvider;

    private WMShellBaseModule_ProvideProtoLogControllerFactory(Provider provider, Provider provider2) {
        this.shellInitProvider = provider;
        this.shellCommandHandlerProvider = provider2;
    }

    public static WMShellBaseModule_ProvideProtoLogControllerFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvideProtoLogControllerFactory(provider, provider2);
    }

    public static ProtoLogController provideProtoLogController(ShellInit shellInit, ShellCommandHandler shellCommandHandler) {
        ProtoLogController protoLogControllerProvideProtoLogController = WMShellBaseModule.provideProtoLogController(shellInit, shellCommandHandler);
        protoLogControllerProvideProtoLogController.getClass();
        return protoLogControllerProvideProtoLogController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ProtoLogController get() {
        return provideProtoLogController((ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get());
    }
}
