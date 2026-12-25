package com.android.wm.shell.compatui.api.events;

import com.android.wm.shell.common.ShellExecutor;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CompatUIEventService_Factory implements Factory {
    private final Provider backgroundExecutorProvider;
    private final Provider mainExecutorProvider;

    private CompatUIEventService_Factory(Provider provider, Provider provider2) {
        this.mainExecutorProvider = provider;
        this.backgroundExecutorProvider = provider2;
    }

    public static CompatUIEventService_Factory create(Provider provider, Provider provider2) {
        return new CompatUIEventService_Factory(provider, provider2);
    }

    public static CompatUIEventService newInstance(ShellExecutor shellExecutor, ShellExecutor shellExecutor2) {
        return new CompatUIEventService(shellExecutor, shellExecutor2);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CompatUIEventService get() {
        return newInstance((ShellExecutor) this.mainExecutorProvider.get(), (ShellExecutor) this.backgroundExecutorProvider.get());
    }
}
