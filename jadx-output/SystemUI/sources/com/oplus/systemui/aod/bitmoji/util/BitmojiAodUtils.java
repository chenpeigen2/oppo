package com.oplus.systemui.aod.bitmoji.util;

import java.util.Calendar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BitmojiAodUtils {
    public static final BitmojiAodUtils INSTANCE = new BitmojiAodUtils();

    private final int getWeekDay() {
        return Calendar.getInstance().get(7);
    }

    public static final boolean isInTime(int i, int i2) {
        int i3 = Calendar.getInstance().get(11);
        return i <= i3 && i3 < i2;
    }

    public final boolean isWorkDay() {
        int weekDay = getWeekDay();
        return weekDay >= 2 && weekDay <= 6;
    }
}
