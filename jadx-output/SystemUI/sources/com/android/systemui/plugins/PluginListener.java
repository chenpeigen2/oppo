package com.android.systemui.plugins;

import android.content.Context;
import android.content.Intent;
import com.android.systemui.log.core.MessageBuffer;
import com.android.systemui.plugins.Plugin;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface PluginListener<T extends Plugin> {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static <T extends Plugin> void beforeQueryPlugin(PluginListener<T> pluginListener, Intent intent) {
            PluginListener.super.beforeQueryPlugin(intent);
        }

        @Deprecated
        public static <T extends Plugin> MessageBuffer getLogBuffer(PluginListener<T> pluginListener) {
            return PluginListener.super.getLogBuffer();
        }

        @Deprecated
        public static <T extends Plugin> boolean onPluginAttached(PluginListener<T> pluginListener, PluginLifecycleManager<T> pluginLifecycleManager) {
            return PluginListener.super.onPluginAttached(pluginLifecycleManager);
        }

        @Deprecated
        @Deprecated
        public static <T extends Plugin> void onPluginConnected(PluginListener<T> pluginListener, T t, Context context) {
            PluginListener.super.onPluginConnected(t, context);
        }

        @Deprecated
        public static <T extends Plugin> void onPluginDetached(PluginListener<T> pluginListener, PluginLifecycleManager<T> pluginLifecycleManager) {
            PluginListener.super.onPluginDetached(pluginLifecycleManager);
        }

        @Deprecated
        @Deprecated
        public static <T extends Plugin> void onPluginDisconnected(PluginListener<T> pluginListener, T t) {
            PluginListener.super.onPluginDisconnected(t);
        }

        @Deprecated
        public static <T extends Plugin> void onPluginLoaded(PluginListener<T> pluginListener, T t, Context context, PluginLifecycleManager<T> pluginLifecycleManager) {
            PluginListener.super.onPluginLoaded(t, context, pluginLifecycleManager);
        }

        @Deprecated
        public static <T extends Plugin> void onPluginUnloaded(PluginListener<T> pluginListener, T t, PluginLifecycleManager<T> pluginLifecycleManager) {
            PluginListener.super.onPluginUnloaded(t, pluginLifecycleManager);
        }
    }

    default void beforeQueryPlugin(Intent intent) {
    }

    default MessageBuffer getLogBuffer() {
        return null;
    }

    default boolean onPluginAttached(PluginLifecycleManager<T> pluginLifecycleManager) {
        return true;
    }

    @Deprecated
    default void onPluginConnected(T t, Context context) {
    }

    default void onPluginDetached(PluginLifecycleManager<T> pluginLifecycleManager) {
    }

    @Deprecated
    default void onPluginDisconnected(T t) {
    }

    default void onPluginLoaded(T t, Context context, PluginLifecycleManager<T> pluginLifecycleManager) {
        onPluginConnected(t, context);
    }

    default void onPluginUnloaded(T t, PluginLifecycleManager<T> pluginLifecycleManager) {
        onPluginDisconnected(t);
    }
}
