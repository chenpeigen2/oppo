package com.android.systemui.plugins.cuebar;

import android.content.Context;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.annotations.Dependencies;
import com.android.systemui.plugins.annotations.DependsOn;
import com.android.systemui.plugins.annotations.ProtectedReturn;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Dependencies({@DependsOn(target = ActionModel.class), @DependsOn(target = IconModel.class)})
@ProvidesInterface(action = "com.android.systemui.action.PLUGIN_CUEBAR", version = 1)
/* loaded from: classes6.dex */
public interface CuebarPlugin extends Plugin {
    public static final String ACTION = "com.android.systemui.action.PLUGIN_CUEBAR";
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ACTION = "com.android.systemui.action.PLUGIN_CUEBAR";
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultImpls {
        @Deprecated
        public static List<ActionModel> filterActions(CuebarPlugin cuebarPlugin, List<ActionModel> list) {
            return CuebarPlugin.super.filterActions(list);
        }

        @ProtectedReturn(statement = "return -1;")
        @Deprecated
        public static int getVersion(CuebarPlugin cuebarPlugin) {
            return CuebarPlugin.super.getVersion();
        }

        @Deprecated
        public static void onCreate(CuebarPlugin cuebarPlugin, Context context, Context context2) {
            CuebarPlugin.super.onCreate(context, context2);
        }

        @Deprecated
        public static void onDestroy(CuebarPlugin cuebarPlugin) {
            CuebarPlugin.super.onDestroy();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnNewActionsListener {
        void onNewActions(List<ActionModel> list);
    }

    void addOnNewActionsListener(OnNewActionsListener onNewActionsListener);

    default List<ActionModel> filterActions(List<ActionModel> list) {
        return list;
    }
}
