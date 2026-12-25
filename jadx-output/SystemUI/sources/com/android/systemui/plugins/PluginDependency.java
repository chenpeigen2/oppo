package com.android.systemui.plugins;

import com.android.systemui.plugins.annotations.ProvidesInterface;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes2.dex */
public final class PluginDependency {
    public static final int VERSION = 1;
    private static DependencyProvider sProvider;
    public static final PluginDependency INSTANCE = new PluginDependency();
    public static final int $stable = 8;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class DependencyProvider {
        public static final int $stable = 0;

        public abstract <T> T get(Plugin plugin, Class<T> cls);
    }

    private PluginDependency() {
    }

    public final <T> T get(Plugin plugin, Class<T> cls) {
        T t;
        DependencyProvider dependencyProvider = sProvider;
        if (dependencyProvider != null && (t = (T) dependencyProvider.get(plugin, cls)) != null) {
            return t;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("No Static Dependency Provider is available");
        return null;
    }

    public final DependencyProvider getSProvider() {
        return sProvider;
    }

    public final void setSProvider(DependencyProvider dependencyProvider) {
        sProvider = dependencyProvider;
    }
}
