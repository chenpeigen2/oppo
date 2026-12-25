package com.android.wm.shell.dagger;

import android.view.IWindowManager;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.draganddrop.GlobalDragListener;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideGlobalDragListenerFactory implements Factory {
    private final Provider mainExecutorProvider;
    private final Provider wmServiceProvider;

    private WMShellModule_ProvideGlobalDragListenerFactory(Provider provider, Provider provider2) {
        this.wmServiceProvider = provider;
        this.mainExecutorProvider = provider2;
    }

    public static WMShellModule_ProvideGlobalDragListenerFactory create(Provider provider, Provider provider2) {
        return new WMShellModule_ProvideGlobalDragListenerFactory(provider, provider2);
    }

    public static GlobalDragListener provideGlobalDragListener(IWindowManager iWindowManager, ShellExecutor shellExecutor) {
        GlobalDragListener globalDragListenerProvideGlobalDragListener = WMShellModule.provideGlobalDragListener(iWindowManager, shellExecutor);
        globalDragListenerProvideGlobalDragListener.getClass();
        return globalDragListenerProvideGlobalDragListener;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public GlobalDragListener get() {
        return provideGlobalDragListener((IWindowManager) this.wmServiceProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
