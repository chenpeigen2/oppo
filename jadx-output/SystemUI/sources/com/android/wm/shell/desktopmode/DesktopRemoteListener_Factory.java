package com.android.wm.shell.desktopmode;

import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.transition.TransitionStateHolder;
import com.android.wm.shell.sysui.ShellController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopRemoteListener_Factory implements Factory {
    private final Provider mainExecutorProvider;
    private final Provider shellControllerProvider;
    private final Provider transitionStateHolderProvider;
    private final Provider userRepositoriesProvider;

    private DesktopRemoteListener_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.mainExecutorProvider = provider;
        this.userRepositoriesProvider = provider2;
        this.shellControllerProvider = provider3;
        this.transitionStateHolderProvider = provider4;
    }

    public static DesktopRemoteListener_Factory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new DesktopRemoteListener_Factory(provider, provider2, provider3, provider4);
    }

    public static DesktopRemoteListener newInstance(ShellExecutor shellExecutor, DesktopUserRepositories desktopUserRepositories, ShellController shellController, TransitionStateHolder transitionStateHolder) {
        return new DesktopRemoteListener(shellExecutor, desktopUserRepositories, shellController, transitionStateHolder);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopRemoteListener get() {
        return newInstance((ShellExecutor) this.mainExecutorProvider.get(), (DesktopUserRepositories) this.userRepositoriesProvider.get(), (ShellController) this.shellControllerProvider.get(), (TransitionStateHolder) this.transitionStateHolderProvider.get());
    }
}
