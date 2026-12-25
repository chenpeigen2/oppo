package com.android.systemui.plugins;

import com.android.systemui.util.concurrency.ThreadFactory;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PluginsModule_Companion_ProvidesPluginExecutorFactory implements Factory {
    private final Provider threadFactoryProvider;

    private PluginsModule_Companion_ProvidesPluginExecutorFactory(Provider provider) {
        this.threadFactoryProvider = provider;
    }

    public static PluginsModule_Companion_ProvidesPluginExecutorFactory create(Provider provider) {
        return new PluginsModule_Companion_ProvidesPluginExecutorFactory(provider);
    }

    public static Executor providesPluginExecutor(ThreadFactory threadFactory) {
        Executor executorProvidesPluginExecutor = PluginsModule.Companion.providesPluginExecutor(threadFactory);
        executorProvidesPluginExecutor.getClass();
        return executorProvidesPluginExecutor;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Executor get() {
        return providesPluginExecutor((ThreadFactory) this.threadFactoryProvider.get());
    }
}
