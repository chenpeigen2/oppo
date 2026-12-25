package com.android.wm.shell.dagger;

import android.os.Handler;
import com.android.wm.shell.common.ShellExecutor;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellConcurrencyModule_ProvideDesktopModeMiscExecutorFactory implements Factory {
    private final Provider handlerProvider;

    private WMShellConcurrencyModule_ProvideDesktopModeMiscExecutorFactory(Provider provider) {
        this.handlerProvider = provider;
    }

    public static WMShellConcurrencyModule_ProvideDesktopModeMiscExecutorFactory create(Provider provider) {
        return new WMShellConcurrencyModule_ProvideDesktopModeMiscExecutorFactory(provider);
    }

    public static ShellExecutor provideDesktopModeMiscExecutor(Handler handler) {
        ShellExecutor shellExecutorProvideDesktopModeMiscExecutor = WMShellConcurrencyModule.provideDesktopModeMiscExecutor(handler);
        shellExecutorProvideDesktopModeMiscExecutor.getClass();
        return shellExecutorProvideDesktopModeMiscExecutor;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ShellExecutor get() {
        return provideDesktopModeMiscExecutor((Handler) this.handlerProvider.get());
    }
}
