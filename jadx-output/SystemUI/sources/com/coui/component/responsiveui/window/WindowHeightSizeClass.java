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
public final class WindowHeightSizeClass {
    public static final WindowHeightSizeClass Compact;
    public static final Companion Companion = new Companion(null);
    public static final boolean DEBUG;
    public static final WindowHeightSizeClass Expanded;
    public static final WindowHeightSizeClass Medium;
    private static final String TAG = "WindowHeightSizeClass";
    private final String value;

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        DEBUG = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("WindowSizeClass", 3);
        Compact = new WindowHeightSizeClass("Compact");
        Medium = new WindowHeightSizeClass("Medium");
        Expanded = new WindowHeightSizeClass("Expanded");
    }

    public WindowHeightSizeClass(String str) {
        this.value = str;
    }

    public String toString() {
        return DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), this.value, " window base-height");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final WindowHeightSizeClass _hide_fromHeight(float f) {
            return f < Breakpoints.BP_MEDIUM_WINDOW_BASE_HEIGHT.getValue() ? WindowHeightSizeClass.Compact : f < Breakpoints.BP_EXPANDED_WINDOW_BASE_HEIGHT.getValue() ? WindowHeightSizeClass.Medium : WindowHeightSizeClass.Expanded;
        }

        public final WindowHeightSizeClass fromHeight(Dp dp) {
            if (WindowHeightSizeClass.DEBUG) {
                Log.d(WindowHeightSizeClass.TAG, "[fromHeight] height : " + dp);
            }
            if (dp.getValue() >= 0.0f) {
                return _hide_fromHeight(dp.getValue());
            }
            StringBuilder sb = new StringBuilder("height :");
            sb.append(dp.getValue());
            sb.append(" and Build.VERSION.SDK_INT:");
            ListPopupWindow$$ExternalSyntheticOutline0.m(Build.VERSION.SDK_INT, WindowHeightSizeClass.TAG, sb);
            return WindowHeightSizeClass.Compact;
        }

        public final WindowHeightSizeClass fromHeight(Context context, int i) {
            if (WindowHeightSizeClass.DEBUG) {
                Log.d(WindowHeightSizeClass.TAG, "[fromHeight] height : " + i + " pixel");
            }
            if (i < 0) {
                ListPopupWindow$$ExternalSyntheticOutline0.m(Build.VERSION.SDK_INT, WindowHeightSizeClass.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "height :", " and Build.VERSION.SDK_INT:"));
                return WindowHeightSizeClass.Compact;
            }
            return _hide_fromHeight(i / context.getResources().getDisplayMetrics().density);
        }
    }
}
