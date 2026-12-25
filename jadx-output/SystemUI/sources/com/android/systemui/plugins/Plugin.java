package com.android.systemui.plugins;

import android.content.Context;
import com.android.systemui.plugins.annotations.ProtectedBaseInterface;
import com.android.systemui.plugins.annotations.ProtectedReturn;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProtectedBaseInterface
/* loaded from: classes.dex */
public interface Plugin {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @ProtectedReturn(statement = "return -1;")
        @Deprecated
        public static int getVersion(Plugin plugin) {
            return Plugin.super.getVersion();
        }

        @Deprecated
        public static /* synthetic */ void getVersion$annotations() {
        }

        @Deprecated
        public static void onCreate(Plugin plugin, Context context, Context context2) {
            Plugin.super.onCreate(context, context2);
        }

        @Deprecated
        public static void onDestroy(Plugin plugin) {
            Plugin.super.onDestroy();
        }
    }

    @ProtectedReturn(statement = "return -1;")
    default int getVersion() {
        return -1;
    }

    default void onCreate(Context context, Context context2) {
    }

    default void onDestroy() {
    }
}
