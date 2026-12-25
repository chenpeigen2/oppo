package com.android.systemui.plugins;

import android.text.TextUtils;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PluginManager {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String NOTIFICATION_CHANNEL_ID = "ALR";
    public static final String PLUGIN_CHANGED = "com.android.systemui.action.PLUGIN_CHANGED";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String NOTIFICATION_CHANNEL_ID = "ALR";
        public static final String PLUGIN_CHANGED = "com.android.systemui.action.PLUGIN_CHANGED";

        private Companion() {
        }

        public static void addPluginListener$default(Companion companion, PluginManager pluginManager, PluginListener pluginListener, boolean z, int i, Object obj) {
            Intrinsics.throwUndefinedForReified();
            throw null;
        }

        public final <T extends Plugin> void addPluginListener(PluginManager pluginManager, PluginListener<T> pluginListener, boolean z) {
            Intrinsics.throwUndefinedForReified();
            throw null;
        }

        public final <P> String getAction(Class<P> cls) {
            ProvidesInterface providesInterface = (ProvidesInterface) cls.getDeclaredAnnotation(ProvidesInterface.class);
            if (providesInterface == null) {
                throw new RuntimeException(cls + " doesn't provide an interface");
            }
            if (!TextUtils.isEmpty(providesInterface.action())) {
                return providesInterface.action();
            }
            throw new RuntimeException(cls + " doesn't provide an action");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
    }

    static /* synthetic */ void addPluginListener$default(PluginManager pluginManager, PluginListener pluginListener, Class cls, boolean z, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: addPluginListener");
            return;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        pluginManager.addPluginListener(pluginListener, cls, z);
    }

    <T extends Plugin> void addPluginListener(PluginListener<T> pluginListener, Class<T> cls, boolean z);

    <T> boolean dependsOn(Plugin plugin, Class<T> cls);

    void removePluginListener(PluginListener<?> pluginListener);
}
