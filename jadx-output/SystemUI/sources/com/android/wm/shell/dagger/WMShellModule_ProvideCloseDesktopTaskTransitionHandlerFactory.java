package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.CloseDesktopTaskTransitionHandler;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideCloseDesktopTaskTransitionHandlerFactory implements Factory {
    private final Provider animExecutorProvider;
    private final Provider animHandlerProvider;
    private final Provider contextProvider;
    private final Provider mainExecutorProvider;

    private WMShellModule_ProvideCloseDesktopTaskTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.contextProvider = provider;
        this.mainExecutorProvider = provider2;
        this.animExecutorProvider = provider3;
        this.animHandlerProvider = provider4;
    }

    public static WMShellModule_ProvideCloseDesktopTaskTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new WMShellModule_ProvideCloseDesktopTaskTransitionHandlerFactory(provider, provider2, provider3, provider4);
    }

    public static CloseDesktopTaskTransitionHandler provideCloseDesktopTaskTransitionHandler(Context context, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, Handler handler) {
        CloseDesktopTaskTransitionHandler closeDesktopTaskTransitionHandlerProvideCloseDesktopTaskTransitionHandler = WMShellModule.provideCloseDesktopTaskTransitionHandler(context, shellExecutor, shellExecutor2, handler);
        closeDesktopTaskTransitionHandlerProvideCloseDesktopTaskTransitionHandler.getClass();
        return closeDesktopTaskTransitionHandlerProvideCloseDesktopTaskTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CloseDesktopTaskTransitionHandler get() {
        return provideCloseDesktopTaskTransitionHandler((Context) this.contextProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (ShellExecutor) this.animExecutorProvider.get(), (Handler) this.animHandlerProvider.get());
    }
}
