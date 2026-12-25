package com.android.systemui.plugins;

import com.android.systemui.Dependency;
import com.android.systemui.plugins.PluginDependency;
import dagger.Lazy;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PluginDependencyProvider extends PluginDependency.DependencyProvider {
    public static final int $stable = 8;
    private final Map<Class<?>, Object> dependencyMap = new LinkedHashMap();
    private final Lazy managerLazy;

    public PluginDependencyProvider(Lazy lazy) {
        this.managerLazy = lazy;
        PluginDependency.INSTANCE.setSProvider(this);
    }

    public final <T> void allowPluginDependency(Class<T> cls, T t) {
        synchronized (this.dependencyMap) {
            this.dependencyMap.put(cls, t);
        }
    }

    @Override // com.android.systemui.plugins.PluginDependency.DependencyProvider
    public <T> T get(Plugin plugin, Class<T> cls) {
        T t;
        if (!((PluginManager) this.managerLazy.get()).dependsOn(plugin, cls)) {
            throw new IllegalArgumentException((plugin.getClass() + " does not depend on " + cls).toString());
        }
        synchronized (this.dependencyMap) {
            if (!this.dependencyMap.containsKey(cls)) {
                throw new IllegalArgumentException(("Unknown dependency " + cls).toString());
            }
            t = (T) this.dependencyMap.get(cls);
        }
        return t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void allowPluginDependency(Class<T> cls) {
        allowPluginDependency(cls, Dependency.sDependency.getDependencyInner(cls));
    }
}
