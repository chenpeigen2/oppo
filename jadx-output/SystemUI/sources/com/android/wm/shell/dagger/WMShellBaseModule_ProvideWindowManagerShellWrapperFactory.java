package com.android.wm.shell.dagger;

import com.android.wm.shell.WindowManagerShellWrapper;
import com.android.wm.shell.common.ShellExecutor;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideWindowManagerShellWrapperFactory implements Factory {
    private final Provider mainExecutorProvider;

    private WMShellBaseModule_ProvideWindowManagerShellWrapperFactory(Provider provider) {
        this.mainExecutorProvider = provider;
    }

    public static WMShellBaseModule_ProvideWindowManagerShellWrapperFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideWindowManagerShellWrapperFactory(provider);
    }

    public static WindowManagerShellWrapper provideWindowManagerShellWrapper(ShellExecutor shellExecutor) {
        WindowManagerShellWrapper windowManagerShellWrapperProvideWindowManagerShellWrapper = WMShellBaseModule.provideWindowManagerShellWrapper(shellExecutor);
        windowManagerShellWrapperProvideWindowManagerShellWrapper.getClass();
        return windowManagerShellWrapperProvideWindowManagerShellWrapper;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public WindowManagerShellWrapper get() {
        return provideWindowManagerShellWrapper((ShellExecutor) this.mainExecutorProvider.get());
    }
}
