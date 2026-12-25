package com.android.systemui.volume;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class Util extends com.android.settingslib.volume.Util {
    public static String logTag(Class cls) {
        String strConcat = "vol.".concat(cls.getSimpleName());
        return strConcat.length() < 23 ? strConcat : strConcat.substring(0, 23);
    }

    public static String ringerModeToString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? ListPopupWindow$$ExternalSyntheticOutline0.m(i, "RINGER_MODE_UNKNOWN_") : "RINGER_MODE_NORMAL" : "RINGER_MODE_VIBRATE" : "RINGER_MODE_SILENT";
    }
}
