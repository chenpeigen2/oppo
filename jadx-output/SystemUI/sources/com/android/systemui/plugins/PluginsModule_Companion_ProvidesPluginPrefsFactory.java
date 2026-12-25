package com.android.systemui.plugins;

import android.content.Context;
import com.android.systemui.shared.plugins.PluginPrefs;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PluginsModule_Companion_ProvidesPluginPrefsFactory implements Factory {
    private final Provider contextProvider;

    private PluginsModule_Companion_ProvidesPluginPrefsFactory(Provider provider) {
        this.contextProvider = provider;
    }

    public static PluginsModule_Companion_ProvidesPluginPrefsFactory create(Provider provider) {
        return new PluginsModule_Companion_ProvidesPluginPrefsFactory(provider);
    }

    public static PluginPrefs providesPluginPrefs(Context context) {
        PluginPrefs pluginPrefsProvidesPluginPrefs = PluginsModule.Companion.providesPluginPrefs(context);
        pluginPrefsProvidesPluginPrefs.getClass();
        return pluginPrefsProvidesPluginPrefs;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PluginPrefs get() {
        return providesPluginPrefs((Context) this.contextProvider.get());
    }
}
