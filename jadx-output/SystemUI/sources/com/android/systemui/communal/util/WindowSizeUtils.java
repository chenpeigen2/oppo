package com.android.systemui.communal.util;

import android.content.Context;
import androidx.compose.ui.unit.Dp;
import androidx.window.layout.WindowMetrics;
import androidx.window.layout.WindowMetricsCalculator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WindowSizeUtils {
    public static final WindowSizeUtils INSTANCE = new WindowSizeUtils();
    public static final float COMPACT_WIDTH = Dp.m4514constructorimpl(600.0f);
    public static final float MEDIUM_WIDTH = Dp.m4514constructorimpl(840.0f);
    public static final float COMPACT_HEIGHT = Dp.m4514constructorimpl(480.0f);
    public static final float EXPANDED_HEIGHT = Dp.m4514constructorimpl(900.0f);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WindowSizeCategory {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WindowSizeCategory[] $VALUES;
        public static final WindowSizeCategory MOBILE_LANDSCAPE;
        public static final WindowSizeCategory MOBILE_PORTRAIT;
        public static final WindowSizeCategory TABLET;
        public static final WindowSizeCategory UNFOLDED;

        static {
            WindowSizeCategory windowSizeCategory = new WindowSizeCategory("MOBILE_PORTRAIT", 0);
            MOBILE_PORTRAIT = windowSizeCategory;
            WindowSizeCategory windowSizeCategory2 = new WindowSizeCategory("MOBILE_LANDSCAPE", 1);
            MOBILE_LANDSCAPE = windowSizeCategory2;
            WindowSizeCategory windowSizeCategory3 = new WindowSizeCategory("UNFOLDED", 2);
            UNFOLDED = windowSizeCategory3;
            WindowSizeCategory windowSizeCategory4 = new WindowSizeCategory("TABLET", 3);
            TABLET = windowSizeCategory4;
            WindowSizeCategory[] windowSizeCategoryArr = {windowSizeCategory, windowSizeCategory2, windowSizeCategory3, windowSizeCategory4};
            $VALUES = windowSizeCategoryArr;
            $ENTRIES = EnumEntriesKt.enumEntries(windowSizeCategoryArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static WindowSizeCategory valueOf(String str) {
            return (WindowSizeCategory) Enum.valueOf(WindowSizeCategory.class, str);
        }

        public static WindowSizeCategory[] values() {
            return (WindowSizeCategory[]) $VALUES.clone();
        }
    }

    public static final WindowSizeCategory getWindowSizeCategory(Context context) {
        WindowMetrics windowMetricsComputeCurrentWindowMetrics = WindowMetricsCalculator.Companion.getOrCreate().computeCurrentWindowMetrics(context);
        float fWidth = windowMetricsComputeCurrentWindowMetrics.getBounds().width() / windowMetricsComputeCurrentWindowMetrics.getDensity();
        float fHeight = windowMetricsComputeCurrentWindowMetrics.getBounds().height() / windowMetricsComputeCurrentWindowMetrics.getDensity();
        if (fWidth < COMPACT_WIDTH) {
            return WindowSizeCategory.MOBILE_PORTRAIT;
        }
        float f = COMPACT_HEIGHT;
        if (fHeight < f) {
            return WindowSizeCategory.MOBILE_LANDSCAPE;
        }
        float f2 = EXPANDED_HEIGHT;
        return (fHeight >= f2 || (fWidth >= MEDIUM_WIDTH && fHeight <= f2 && f <= fHeight && fWidth / fHeight >= 1.5f)) ? WindowSizeCategory.TABLET : WindowSizeCategory.UNFOLDED;
    }

    /* renamed from: getCOMPACT_HEIGHT-D9Ej5fM, reason: not valid java name */
    public final float m5672getCOMPACT_HEIGHTD9Ej5fM() {
        return COMPACT_HEIGHT;
    }

    /* renamed from: getCOMPACT_WIDTH-D9Ej5fM, reason: not valid java name */
    public final float m5673getCOMPACT_WIDTHD9Ej5fM() {
        return COMPACT_WIDTH;
    }

    /* renamed from: getEXPANDED_HEIGHT-D9Ej5fM, reason: not valid java name */
    public final float m5674getEXPANDED_HEIGHTD9Ej5fM() {
        return EXPANDED_HEIGHT;
    }

    /* renamed from: getMEDIUM_WIDTH-D9Ej5fM, reason: not valid java name */
    public final float m5675getMEDIUM_WIDTHD9Ej5fM() {
        return MEDIUM_WIDTH;
    }
}
