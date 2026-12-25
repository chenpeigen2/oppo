package com.oplus.systemui.oplusplugin;

import android.util.ArrayMap;
import com.android.systemui.plugins.OplusPluginDependency;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginManager;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusPluginDependencyProvider extends OplusPluginDependency.DependencyProvider {
    public final ArrayMap mDependencies = new ArrayMap();
    public final Lazy mManagerLazy;

    public OplusPluginDependencyProvider(Lazy lazy) {
        this.mManagerLazy = lazy;
        OplusPluginDependency.setProvider(this);
    }

    public final void allowPluginDependency(Class cls, Object obj) {
        synchronized (this.mDependencies) {
            this.mDependencies.put(cls, obj);
        }
    }

    @Override // com.android.systemui.plugins.OplusPluginDependency.DependencyProvider
    public final Object get(Plugin plugin, Class cls) {
        Object obj;
        if (!((PluginManager) this.mManagerLazy.get()).dependsOn(plugin, cls)) {
            throw new IllegalArgumentException(plugin.getClass() + " does not depend on " + cls);
        }
        synchronized (this.mDependencies) {
            try {
                if (!this.mDependencies.containsKey(cls)) {
                    throw new IllegalArgumentException("Unknown dependency " + cls);
                }
                obj = this.mDependencies.get(cls);
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // com.android.systemui.plugins.OplusPluginDependency.DependencyProvider
    public final Object get(Class cls) {
        Object obj;
        synchronized (this.mDependencies) {
            try {
                if (!this.mDependencies.containsKey(cls)) {
                    throw new IllegalArgumentException("Unknown dependency " + cls);
                }
                obj = this.mDependencies.get(cls);
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
