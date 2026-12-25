package com.android.systemui.plugins.keyguard.ui.clocks;

import android.content.Context;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.annotations.ProtectedInterface;
import com.android.systemui.plugins.annotations.ProtectedReturn;
import com.android.systemui.plugins.annotations.ProvidesInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(action = "com.android.systemui.action.PLUGIN_CLOCK_PROVIDER", version = 1)
@ProtectedInterface(exTypes = {})
/* loaded from: classes3.dex */
public interface ClockProviderPlugin extends Plugin, ClockProvider {
    public static final String ACTION = "com.android.systemui.action.PLUGIN_CLOCK_PROVIDER";
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ACTION = "com.android.systemui.action.PLUGIN_CLOCK_PROVIDER";
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @ProtectedReturn(statement = "return -1;")
        @Deprecated
        public static int getVersion(ClockProviderPlugin clockProviderPlugin) {
            return ClockProviderPlugin.super.getVersion();
        }

        @Deprecated
        public static void onCreate(ClockProviderPlugin clockProviderPlugin, Context context, Context context2) {
            ClockProviderPlugin.super.onCreate(context, context2);
        }

        @Deprecated
        public static void onDestroy(ClockProviderPlugin clockProviderPlugin) {
            ClockProviderPlugin.super.onDestroy();
        }
    }
}
