package com.android.systemui.plugins;

import android.content.Context;
import android.content.pm.PackageManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PluginEnablerImpl_Factory implements Factory {
    private final Provider hostContextProvider;
    private final Provider packageManagerProvider;

    private PluginEnablerImpl_Factory(Provider provider, Provider provider2) {
        this.hostContextProvider = provider;
        this.packageManagerProvider = provider2;
    }

    public static PluginEnablerImpl_Factory create(Provider provider, Provider provider2) {
        return new PluginEnablerImpl_Factory(provider, provider2);
    }

    public static PluginEnablerImpl newInstance(Context context, PackageManager packageManager) {
        return new PluginEnablerImpl(context, packageManager);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PluginEnablerImpl get() {
        return newInstance((Context) this.hostContextProvider.get(), (PackageManager) this.packageManagerProvider.get());
    }
}
