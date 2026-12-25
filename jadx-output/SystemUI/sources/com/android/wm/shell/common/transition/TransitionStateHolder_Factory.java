package com.android.wm.shell.common.transition;

import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TransitionStateHolder_Factory implements Factory {
    private final Provider recentsTransitionHandlerProvider;
    private final Provider shellInitProvider;

    private TransitionStateHolder_Factory(Provider provider, Provider provider2) {
        this.shellInitProvider = provider;
        this.recentsTransitionHandlerProvider = provider2;
    }

    public static TransitionStateHolder_Factory create(Provider provider, Provider provider2) {
        return new TransitionStateHolder_Factory(provider, provider2);
    }

    public static TransitionStateHolder newInstance(ShellInit shellInit, RecentsTransitionHandler recentsTransitionHandler) {
        return new TransitionStateHolder(shellInit, recentsTransitionHandler);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TransitionStateHolder get() {
        return newInstance((ShellInit) this.shellInitProvider.get(), (RecentsTransitionHandler) this.recentsTransitionHandlerProvider.get());
    }
}
