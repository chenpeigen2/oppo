package com.android.systemui.plugins;

import android.content.ComponentName;
import com.android.systemui.plugins.Plugin;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PluginLifecycleManager<T extends Plugin> {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static <T extends Plugin> boolean isLoaded(PluginLifecycleManager<T> pluginLifecycleManager) {
            return PluginLifecycleManager.super.isLoaded();
        }
    }

    ComponentName getComponentName();

    String getPackageName();

    T getPlugin();

    default boolean isLoaded() {
        return getPlugin() != null;
    }

    void loadPlugin();

    void unloadPlugin();
}
