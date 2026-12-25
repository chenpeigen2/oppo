package com.android.wm.shell.common.split;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SplitScreenConstants {
    public static final int[] CONTROLLED_ACTIVITY_TYPES = {1};
    public static final int[] CONTROLLED_WINDOWING_MODES = {1, 0};
    public static final int[] CONTROLLED_WINDOWING_MODES_WHEN_ACTIVE = {1, 0, 6, 5};
    public static final int FADE_DURATION = 133;
    public static final int FLAG_IS_DIVIDER_BAR = 67108864;
    public static final String KEY_EXTRA_WIDGET_INTENT = "key_extra_widget_intent";
    public static final int SNAP_TO_30_70 = 0;
    public static final int SNAP_TO_50_50 = 1;
    public static final int SNAP_TO_70_30 = 2;
    public static final int SNAP_TO_END_AND_DISMISS = 12;
    public static final int SNAP_TO_MINIMIZE = 13;
    public static final int SNAP_TO_NONE = 10;
    public static final int SNAP_TO_START_AND_DISMISS = 11;
    public static final int SPLIT_POSITION_BOTTOM_OR_RIGHT = 1;
    public static final int SPLIT_POSITION_TOP_OR_LEFT = 0;
    public static final int SPLIT_POSITION_UNDEFINED = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public @interface PersistentSnapPosition {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public @interface SnapPosition {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public @interface SplitPosition {
    }

    public static boolean isPersistentSnapPosition(@SnapPosition int i) {
        return i == 0 || i == 1 || i == 2;
    }

    public static final String splitPositionToString(@SplitPosition int i) {
        return i != -1 ? i != 0 ? i != 1 ? "UNKNOWN" : "SPLIT_POSITION_BOTTOM_OR_RIGHT" : "SPLIT_POSITION_TOP_OR_LEFT" : "SPLIT_POSITION_UNDEFINED";
    }
}
