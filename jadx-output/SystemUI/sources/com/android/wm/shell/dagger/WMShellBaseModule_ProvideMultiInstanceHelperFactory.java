package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideMultiInstanceHelperFactory implements Factory {
    private final Provider contextProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellInitProvider;

    private WMShellBaseModule_ProvideMultiInstanceHelperFactory(Provider provider, Provider provider2, Provider provider3) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellCommandHandlerProvider = provider3;
    }

    public static WMShellBaseModule_ProvideMultiInstanceHelperFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellBaseModule_ProvideMultiInstanceHelperFactory(provider, provider2, provider3);
    }

    public static MultiInstanceHelper provideMultiInstanceHelper(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler) {
        MultiInstanceHelper multiInstanceHelperProvideMultiInstanceHelper = WMShellBaseModule.provideMultiInstanceHelper(context, shellInit, shellCommandHandler);
        multiInstanceHelperProvideMultiInstanceHelper.getClass();
        return multiInstanceHelperProvideMultiInstanceHelper;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public MultiInstanceHelper get() {
        return provideMultiInstanceHelper((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get());
    }
}
