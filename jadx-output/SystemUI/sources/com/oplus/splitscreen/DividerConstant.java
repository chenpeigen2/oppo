package com.oplus.splitscreen;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class DividerConstant {
    public static String enterMinimizedTypeToString(int i) {
        switch (i) {
            case 0:
                return "START_FROM_NONE";
            case 1:
                return "START_FROM_SERVICE";
            case 2:
                return "START_FROM_MENU";
            case 3:
                return "START_FROM_RECENT";
            case 4:
                return "START_FROM_NOTIFICATION";
            case 5:
                return "START_FROM_EDGE";
            case 6:
                return "START_FROM_THREE_FINGER_GESTURE";
            case 7:
                return "START_FROM_CONTROL_SPLIT_BAR_MENU";
            case 8:
                return "START_FROM_CONTROL_SPLIT_BAR_MENU_BOTTMO_OR_RIGHT";
            default:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(i, "unknown reason, type int = ");
        }
    }
}
