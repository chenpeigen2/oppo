package com.android.wm.shell.shared.split;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SplitScreenConstants {
    public static final int ANIMATING_OFFSCREEN_TAP = 100;
    public static final int[] CONTROLLED_ACTIVITY_TYPES = {1};
    public static final int[] CONTROLLED_WINDOWING_MODES = {1, 0};
    public static final int[] CONTROLLED_WINDOWING_MODES_WHEN_ACTIVE = {1, 0, 6, 5};
    public static float DEFAULT_OFFSCREEN_DIM = 0.32f;
    public static final int FADE_DURATION = 133;
    public static final int FLAG_IS_DIM_LAYER = 134217728;
    public static final int FLAG_IS_DIVIDER_BAR = 67108864;
    public static final String KEY_EXTRA_WIDGET_INTENT = "key_extra_widget_intent";
    public static final int NOT_IN_SPLIT = -1;
    public static final int SNAP_TO_2_10_90 = 4;
    public static final int SNAP_TO_2_33_66 = 0;
    public static final int SNAP_TO_2_50_50 = 1;
    public static final int SNAP_TO_2_66_33 = 2;
    public static final int SNAP_TO_2_90_10 = 3;
    public static final int SNAP_TO_3_10_45_45 = 7;
    public static final int SNAP_TO_3_33_33_33 = 5;
    public static final int SNAP_TO_3_45_45_10 = 6;
    public static final int SNAP_TO_END_AND_DISMISS = 12;
    public static final int SNAP_TO_MINIMIZE = 13;
    public static final int SNAP_TO_NONE = 10;
    public static final int SNAP_TO_START_AND_DISMISS = 11;
    public static final int SPLIT_INDEX_0 = 0;
    public static final int SPLIT_INDEX_1 = 1;
    public static final int SPLIT_INDEX_2 = 2;
    public static final int SPLIT_INDEX_3 = 3;
    public static final int SPLIT_INDEX_UNDEFINED = -1;
    public static final int SPLIT_POSITION_BOTTOM_OR_RIGHT = 1;
    public static final int SPLIT_POSITION_TOP_OR_LEFT = 0;
    public static final int SPLIT_POSITION_UNDEFINED = -1;
    public static final int VEIL_DELAY_DURATION = 300;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public @interface PersistentSnapPosition {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public @interface SnapPosition {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public @interface SplitIndex {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public @interface SplitPosition {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public @interface SplitScreenState {
    }

    public static int getIndex(int i) {
        if (i == 0) {
            return 0;
        }
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    return -1;
                }
            }
        }
        return i2;
    }

    public static boolean isPersistentSnapPosition(@SnapPosition int i) {
        return i == 0 || i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static String snapPositionToUIString(@SnapPosition int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? (i == 11 || i == 12) ? "✕" : "Split" : "10:90" : "90:10" : "70:30" : "50:50" : "30:70";
    }

    public static final String splitPositionToString(@SplitPosition int i) {
        return i != -1 ? i != 0 ? i != 1 ? "UNKNOWN" : "SPLIT_POSITION_BOTTOM_OR_RIGHT" : "SPLIT_POSITION_TOP_OR_LEFT" : "SPLIT_POSITION_UNDEFINED";
    }

    @PersistentSnapPosition
    public static int splitStateToSnapPosition(@SplitScreenState int i) {
        if (i == -1 || i == 10 || i == 100) {
            return -1;
        }
        return i;
    }

    public static String stateToString(@SplitScreenState int i) {
        if (i == 10) {
            return "SNAP_TO_NONE";
        }
        if (i == 100) {
            return "ANIMATING_OFFSCREEN_TAP";
        }
        switch (i) {
            case -1:
                return "NOT_IN_SPLIT";
            case 0:
                return "SNAP_TO_2_33_66";
            case 1:
                return "SNAP_TO_2_50_50";
            case 2:
                return "SNAP_TO_2_66_33";
            case 3:
                return "SNAP_TO_2_90_10";
            case 4:
                return "SNAP_TO_2_10_90";
            case 5:
                return "SNAP_TO_3_33_33_33";
            case 6:
                return "SNAP_TO_3_45_45_10";
            case 7:
                return "SNAP_TO_3_10_45_45";
            default:
                return "UNKNOWN";
        }
    }
}
