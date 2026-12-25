package com.android.wm.shell.dagger;

import android.view.Choreographer;
import com.android.wm.shell.common.ShellExecutor;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellConcurrencyModule_ProvideShellMainChoreographerFactory implements Factory {
    private final Provider executorProvider;

    private WMShellConcurrencyModule_ProvideShellMainChoreographerFactory(Provider provider) {
        this.executorProvider = provider;
    }

    public static WMShellConcurrencyModule_ProvideShellMainChoreographerFactory create(Provider provider) {
        return new WMShellConcurrencyModule_ProvideShellMainChoreographerFactory(provider);
    }

    public static Choreographer provideShellMainChoreographer(ShellExecutor shellExecutor) {
        Choreographer choreographerProvideShellMainChoreographer = WMShellConcurrencyModule.provideShellMainChoreographer(shellExecutor);
        choreographerProvideShellMainChoreographer.getClass();
        return choreographerProvideShellMainChoreographer;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Choreographer get() {
        return provideShellMainChoreographer((ShellExecutor) this.executorProvider.get());
    }
}
