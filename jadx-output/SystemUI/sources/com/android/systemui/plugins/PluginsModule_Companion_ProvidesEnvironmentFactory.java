package com.android.systemui.plugins;

import com.android.systemui.shared.plugins.PluginEnvironment;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PluginsModule_Companion_ProvidesEnvironmentFactory implements Factory {
    private final Provider isTestHarnessProvider;

    private PluginsModule_Companion_ProvidesEnvironmentFactory(Provider provider) {
        this.isTestHarnessProvider = provider;
    }

    public static PluginsModule_Companion_ProvidesEnvironmentFactory create(Provider provider) {
        return new PluginsModule_Companion_ProvidesEnvironmentFactory(provider);
    }

    public static PluginEnvironment providesEnvironment(boolean z) {
        PluginEnvironment pluginEnvironmentProvidesEnvironment = PluginsModule.Companion.providesEnvironment(z);
        pluginEnvironmentProvidesEnvironment.getClass();
        return pluginEnvironmentProvidesEnvironment;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PluginEnvironment get() {
        return providesEnvironment(((Boolean) this.isTestHarnessProvider.get()).booleanValue());
    }
}
