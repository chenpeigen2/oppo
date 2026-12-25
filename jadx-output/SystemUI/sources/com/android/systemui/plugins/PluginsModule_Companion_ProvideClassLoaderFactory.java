package com.android.systemui.plugins;

import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PluginsModule_Companion_ProvideClassLoaderFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    final class InstanceHolder {
        static final PluginsModule_Companion_ProvideClassLoaderFactory INSTANCE = new PluginsModule_Companion_ProvideClassLoaderFactory();

        private InstanceHolder() {
        }
    }

    public static PluginsModule_Companion_ProvideClassLoaderFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ClassLoader provideClassLoader() {
        ClassLoader classLoaderProvideClassLoader = PluginsModule.Companion.provideClassLoader();
        classLoaderProvideClassLoader.getClass();
        return classLoaderProvideClassLoader;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ClassLoader get() {
        return provideClassLoader();
    }
}
