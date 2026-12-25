package com.coui.component.responsiveui.window;

import android.content.Context;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Build;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.coui.component.responsiveui.ResponsiveUILog;
import com.coui.component.responsiveui.breakpoints.Breakpoints;
import com.coui.component.responsiveui.unit.Dp;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WindowTotalSizeClass {
    public static final WindowTotalSizeClass Compact;
    public static final Companion Companion = new Companion(null);
    public static final boolean DEBUG;
    public static final WindowTotalSizeClass Expanded;
    public static final WindowTotalSizeClass ExpandedLandPortrait;
    public static final WindowTotalSizeClass ExpandedPortrait;
    public static final WindowTotalSizeClass MediumLandScape;
    public static final WindowTotalSizeClass MediumPortrait;
    public static final WindowTotalSizeClass MediumSquare;
    private static final String TAG = "WindowHeightSizeClass";
    private final String value;

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        DEBUG = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("WindowSizeClass", 3);
        Compact = new WindowTotalSizeClass("Compact");
        MediumLandScape = new WindowTotalSizeClass("MediumLandScape");
        MediumSquare = new WindowTotalSizeClass("MediumSquare");
        MediumPortrait = new WindowTotalSizeClass("MediumPortrait");
        Expanded = new WindowTotalSizeClass("Expanded");
        ExpandedLandPortrait = new WindowTotalSizeClass("ExpandedLandPortrait");
        ExpandedPortrait = new WindowTotalSizeClass("ExpandedPortrait");
    }

    public WindowTotalSizeClass(String str) {
        this.value = str;
    }

    public String toString() {
        return DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), this.value, " window base-total");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static WindowTotalSizeClass fromWidthAndHeight(float f, float f2) {
            WindowWidthSizeClass windowWidthSizeClass_hide_fromWidth = WindowWidthSizeClass.Companion._hide_fromWidth(f);
            if (Intrinsics.areEqual(windowWidthSizeClass_hide_fromWidth, WindowWidthSizeClass.Compact)) {
                return WindowTotalSizeClass.Compact;
            }
            if (Intrinsics.areEqual(windowWidthSizeClass_hide_fromWidth, WindowWidthSizeClass.Medium)) {
                WindowHeightSizeClass windowHeightSizeClass_hide_fromHeight = WindowHeightSizeClass.Companion._hide_fromHeight(f2);
                return Intrinsics.areEqual(windowHeightSizeClass_hide_fromHeight, WindowHeightSizeClass.Compact) ? WindowTotalSizeClass.MediumLandScape : Intrinsics.areEqual(windowHeightSizeClass_hide_fromHeight, WindowHeightSizeClass.Medium) ? WindowTotalSizeClass.MediumSquare : WindowTotalSizeClass.MediumPortrait;
            }
            WindowHeightSizeClass windowHeightSizeClass_hide_fromHeight2 = WindowHeightSizeClass.Companion._hide_fromHeight(f2);
            return Intrinsics.areEqual(windowHeightSizeClass_hide_fromHeight2, WindowHeightSizeClass.Compact) ? WindowTotalSizeClass.ExpandedLandPortrait : Intrinsics.areEqual(windowHeightSizeClass_hide_fromHeight2, WindowHeightSizeClass.Medium) ? WindowTotalSizeClass.Expanded : (f2 <= f || f >= Breakpoints.BP_EXPANDED_WINDOW_MAXIMUM_WIDTH.getValue()) ? WindowTotalSizeClass.Expanded : WindowTotalSizeClass.ExpandedPortrait;
        }

        public final WindowTotalSizeClass fromWidthAndHeight(Context context, int i, int i2) {
            if (WindowTotalSizeClass.DEBUG) {
                Log.d(WindowTotalSizeClass.TAG, MutableVectorKt$$ExternalSyntheticOutline0.m("[fromWidthAndHeight] width : ", i, i2, " pixel, height : ", " pixel"));
            }
            if (i >= 0 && i2 >= 0) {
                float f = context.getResources().getDisplayMetrics().density;
                return fromWidthAndHeight(i / f, i2 / f);
            }
            ListPopupWindow$$ExternalSyntheticOutline0.m(Build.VERSION.SDK_INT, WindowTotalSizeClass.TAG, FloatList$$ExternalSyntheticOutline0.m("width :", i, i2, " height :", " and Build.VERSION.SDK_INT:"));
            return WindowTotalSizeClass.Compact;
        }

        public final WindowTotalSizeClass fromWidthAndHeight(Dp dp, Dp dp2) {
            if (WindowTotalSizeClass.DEBUG) {
                Log.d(WindowTotalSizeClass.TAG, "[fromWidthAndHeight] width : " + dp + ", height : " + dp2);
            }
            if (dp.getValue() >= 0.0f && dp2.getValue() >= 0.0f) {
                return fromWidthAndHeight(dp.getValue(), dp2.getValue());
            }
            StringBuilder sb = new StringBuilder("width :");
            sb.append(dp.getValue());
            sb.append(" height :");
            sb.append(dp2.getValue());
            sb.append(" and Build.VERSION.SDK_INT:");
            ListPopupWindow$$ExternalSyntheticOutline0.m(Build.VERSION.SDK_INT, WindowTotalSizeClass.TAG, sb);
            return WindowTotalSizeClass.Compact;
        }
    }
}
