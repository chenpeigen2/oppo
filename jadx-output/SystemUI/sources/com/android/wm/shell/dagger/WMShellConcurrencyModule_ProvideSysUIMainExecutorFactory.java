package com.android.wm.shell.dagger;

import android.os.Handler;
import com.android.wm.shell.common.ShellExecutor;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellConcurrencyModule_ProvideSysUIMainExecutorFactory implements Factory {
    private final Provider sysuiMainHandlerProvider;

    private WMShellConcurrencyModule_ProvideSysUIMainExecutorFactory(Provider provider) {
        this.sysuiMainHandlerProvider = provider;
    }

    public static WMShellConcurrencyModule_ProvideSysUIMainExecutorFactory create(Provider provider) {
        return new WMShellConcurrencyModule_ProvideSysUIMainExecutorFactory(provider);
    }

    public static ShellExecutor provideSysUIMainExecutor(Handler handler) {
        ShellExecutor shellExecutorProvideSysUIMainExecutor = WMShellConcurrencyModule.provideSysUIMainExecutor(handler);
        shellExecutorProvideSysUIMainExecutor.getClass();
        return shellExecutorProvideSysUIMainExecutor;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ShellExecutor get() {
        return provideSysUIMainExecutor((Handler) this.sysuiMainHandlerProvider.get());
    }
}
