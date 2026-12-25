package com.android.systemui.plugins;

import com.android.systemui.plugins.annotations.ProvidesInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes.dex */
public class OplusPluginDependency {
    public static final int VERSION = 1;
    static DependencyProvider sProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class DependencyProvider {
        public abstract <T> T get(Plugin plugin, Class<T> cls);

        public abstract <T> T get(Class<T> cls);
    }

    public static <T> T get(Plugin plugin, Class<T> cls) {
        return plugin == null ? (T) sProvider.get(cls) : (T) sProvider.get(plugin, cls);
    }

    public static void setProvider(DependencyProvider dependencyProvider) {
        sProvider = dependencyProvider;
    }
}
