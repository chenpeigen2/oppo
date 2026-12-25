package com.oplus.systemui.notification.mediapanel.util;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AonStateUtils {
    public static final AonStateUtils INSTANCE = new AonStateUtils();

    public static final String getModeString(int i) {
        int i2 = i & 12;
        return i2 != 8 ? i2 != 12 ? ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "NO_MODE_") : "AOD_REGULAR_MODE" : "AOD_LIGHTS_ON_MODE";
    }

    public static final String getStateString(int i) {
        int i2 = i & 3;
        return i2 != 1 ? i2 != 3 ? ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "NO_STATE_") : "MUSIC_PANEL_EXPANDED_STATE" : "MUSIC_PANEL_COLLAPSE_STATE";
    }
}
