package com.coui.component.responsiveui.window;

import android.content.Context;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Build;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.coui.component.responsiveui.ResponsiveUILog;
import com.coui.component.responsiveui.breakpoints.Breakpoints;
import com.coui.component.responsiveui.unit.Dp;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WindowWidthSizeClass {
    public static final WindowWidthSizeClass Compact;
    public static final Companion Companion = new Companion(null);
    public static final boolean DEBUG;
    public static final WindowWidthSizeClass Expanded;
    public static final WindowWidthSizeClass Medium;
    private static final String TAG = "WindowWidthSizeClass";
    private final String value;

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        DEBUG = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("WindowSizeClass", 3);
        Compact = new WindowWidthSizeClass("Compact");
        Medium = new WindowWidthSizeClass("Medium");
        Expanded = new WindowWidthSizeClass("Expanded");
    }

    public WindowWidthSizeClass(String str) {
        this.value = str;
    }

    public String toString() {
        return DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), this.value, " window base-width");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final WindowWidthSizeClass _hide_fromWidth(float f) {
            return f < Breakpoints.BP_MEDIUM_WINDOW_BASE_WIDTH.getValue() ? WindowWidthSizeClass.Compact : f < Breakpoints.BP_EXPANDED_WINDOW_BASE_WIDTH.getValue() ? WindowWidthSizeClass.Medium : WindowWidthSizeClass.Expanded;
        }

        public final WindowWidthSizeClass fromWidth(Dp dp) {
            if (WindowWidthSizeClass.DEBUG) {
                Log.d(WindowWidthSizeClass.TAG, "[fromWidth] width : " + dp);
            }
            if (dp.getValue() >= 0.0f) {
                return _hide_fromWidth(dp.getValue());
            }
            StringBuilder sb = new StringBuilder("width :");
            sb.append(dp.getValue());
            sb.append(" and Build.VERSION.SDK_INT:");
            ListPopupWindow$$ExternalSyntheticOutline0.m(Build.VERSION.SDK_INT, WindowWidthSizeClass.TAG, sb);
            return WindowWidthSizeClass.Compact;
        }

        public final WindowWidthSizeClass fromWidth(Context context, int i) {
            if (WindowWidthSizeClass.DEBUG) {
                Log.d(WindowWidthSizeClass.TAG, "[fromWidth] width : " + i + " pixel");
            }
            if (i < 0) {
                ListPopupWindow$$ExternalSyntheticOutline0.m(Build.VERSION.SDK_INT, WindowWidthSizeClass.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "width :", " and Build.VERSION.SDK_INT:"));
                return WindowWidthSizeClass.Compact;
            }
            return _hide_fromWidth(i / context.getResources().getDisplayMetrics().density);
        }
    }
}
