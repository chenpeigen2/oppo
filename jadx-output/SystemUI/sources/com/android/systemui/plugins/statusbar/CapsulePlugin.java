package com.android.systemui.plugins.statusbar;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.annotations.ProtectedReturn;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(action = "com.android.systemui.action.PLUGIN_CAPSULE", version = 1)
/* loaded from: classes6.dex */
public interface CapsulePlugin extends Plugin {
    public static final String ACTION = "com.android.systemui.action.PLUGIN_CAPSULE";
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String KEY_ACTION_FULL_SCREEN = "fullScreen";
    public static final String KEY_ACTION_KEYGUARD = "Keyguard";
    public static final String KEY_ACTION_KEYGUARD_VISIBILITY_CHANGED = "keyguardVisibilityChanged";
    public static final String KEY_ACTION_SPECIAL_MODE = "specialMode";
    public static final int TYPE_EXPANDED_STATUS_BAR = 1;
    public static final int TYPE_LAUNCH_STATUS_BAR = 0;
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ACTION = "com.android.systemui.action.PLUGIN_CAPSULE";
        public static final String KEY_ACTION_FULL_SCREEN = "fullScreen";
        public static final String KEY_ACTION_KEYGUARD = "Keyguard";
        public static final String KEY_ACTION_KEYGUARD_VISIBILITY_CHANGED = "keyguardVisibilityChanged";
        public static final String KEY_ACTION_SPECIAL_MODE = "specialMode";
        public static final int TYPE_EXPANDED_STATUS_BAR = 1;
        public static final int TYPE_LAUNCH_STATUS_BAR = 0;
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultImpls {
        @ProtectedReturn(statement = "return -1;")
        @Deprecated
        public static int getVersion(CapsulePlugin capsulePlugin) {
            return CapsulePlugin.super.getVersion();
        }

        @Deprecated
        public static void onCreate(CapsulePlugin capsulePlugin, Context context, Context context2) {
            CapsulePlugin.super.onCreate(context, context2);
        }

        @Deprecated
        public static void onDestroy(CapsulePlugin capsulePlugin) {
            CapsulePlugin.super.onDestroy();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface IStub {
        void addProcessObserver();

        void dispatchEvent(MotionEvent motionEvent);

        boolean isServiceRemoved(String str);

        void notifyCapsuleChange(Bundle bundle);

        void notifyCapsuleViewCreate(View view);

        Bundle queryData(Bundle bundle);

        void removeProcessObserver();

        void requestKeyguard(Context context);

        void setForceStatusBarVisible(boolean z);
    }

    void bindStub(IStub iStub);

    void disable(boolean z, boolean z2);

    void dump(PrintWriter printWriter, String[] strArr);

    boolean isSeedingSpecialMode();

    void notifyNotificationRemove(String str);

    void notifyPromptState(int i);

    void onConfigurationChanged(Configuration configuration);

    void onCreateView(View view, View view2);

    void onProcessDied(int i, int i2, String str);

    void sendAction(Bundle bundle);

    boolean shouldShowSystemPromptView();
}
