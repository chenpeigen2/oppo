package com.android.systemui.plugins;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.shared.plugins.PackageConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PluginsModule_Companion_ProvidesPackageConfigFactory implements Factory {
    private final Provider contextProvider;

    private PluginsModule_Companion_ProvidesPackageConfigFactory(Provider provider) {
        this.contextProvider = provider;
    }

    public static PluginsModule_Companion_ProvidesPackageConfigFactory create(Provider provider) {
        return new PluginsModule_Companion_ProvidesPackageConfigFactory(provider);
    }

    public static PackageConfig providesPackageConfig(Context context) throws Resources.NotFoundException {
        PackageConfig packageConfigProvidesPackageConfig = PluginsModule.Companion.providesPackageConfig(context);
        packageConfigProvidesPackageConfig.getClass();
        return packageConfigProvidesPackageConfig;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PackageConfig get() {
        return providesPackageConfig((Context) this.contextProvider.get());
    }
}
