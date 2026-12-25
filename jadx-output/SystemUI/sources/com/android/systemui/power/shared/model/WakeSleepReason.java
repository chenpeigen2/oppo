package com.android.systemui.power.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WakeSleepReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WakeSleepReason[] $VALUES;
    public static final WakeSleepReason BIOMETRIC;
    public static final Companion Companion;
    public static final WakeSleepReason FOLD;
    public static final WakeSleepReason GESTURE;
    public static final WakeSleepReason KEY;
    public static final WakeSleepReason LID;
    public static final WakeSleepReason LID_CLOSE;
    public static final WakeSleepReason LIFT;
    public static final WakeSleepReason MOTION;
    public static final WakeSleepReason OTHER;
    public static final WakeSleepReason POWER_BUTTON;
    public static final WakeSleepReason SLEEP_BUTTON;
    public static final WakeSleepReason TAP;
    public static final WakeSleepReason TIMEOUT;
    public static final WakeSleepReason UNFOLD;
    private final boolean isTouch;
    private int powerManagerWakeReason;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final WakeSleepReason fromPowerManagerSleepReason(int i) {
            if (i == 2) {
                return WakeSleepReason.TIMEOUT;
            }
            if (i == 3) {
                return WakeSleepReason.LID_CLOSE;
            }
            if (i == 4) {
                return WakeSleepReason.POWER_BUTTON;
            }
            if (i == 6) {
                return WakeSleepReason.SLEEP_BUTTON;
            }
            if (i == 13) {
                return WakeSleepReason.FOLD;
            }
            WakeSleepReason wakeSleepReason = WakeSleepReason.OTHER;
            wakeSleepReason.setPowerManagerWakeReason(i);
            return wakeSleepReason;
        }

        public final WakeSleepReason fromPowerManagerWakeReason(int i) {
            if (i == 1) {
                return WakeSleepReason.POWER_BUTTON;
            }
            if (i == 4) {
                return WakeSleepReason.GESTURE;
            }
            if (i == 9) {
                return WakeSleepReason.LID;
            }
            if (i == 12) {
                return WakeSleepReason.UNFOLD;
            }
            if (i == 6) {
                return WakeSleepReason.KEY;
            }
            if (i == 7) {
                return WakeSleepReason.MOTION;
            }
            switch (i) {
                case 15:
                    return WakeSleepReason.TAP;
                case 16:
                    return WakeSleepReason.LIFT;
                case 17:
                    return WakeSleepReason.BIOMETRIC;
                default:
                    WakeSleepReason wakeSleepReason = WakeSleepReason.OTHER;
                    wakeSleepReason.setPowerManagerWakeReason(i);
                    return wakeSleepReason;
            }
        }
    }

    static {
        WakeSleepReason wakeSleepReason = new WakeSleepReason(0, 1, "POWER_BUTTON", false);
        POWER_BUTTON = wakeSleepReason;
        WakeSleepReason wakeSleepReason2 = new WakeSleepReason(1, 6, "SLEEP_BUTTON", false);
        SLEEP_BUTTON = wakeSleepReason2;
        WakeSleepReason wakeSleepReason3 = new WakeSleepReason(2, 15, "TAP", true);
        TAP = wakeSleepReason3;
        WakeSleepReason wakeSleepReason4 = new WakeSleepReason(3, 4, "GESTURE", true);
        GESTURE = wakeSleepReason4;
        WakeSleepReason wakeSleepReason5 = new WakeSleepReason(4, 6, "KEY", false);
        KEY = wakeSleepReason5;
        WakeSleepReason wakeSleepReason6 = new WakeSleepReason(5, 7, "MOTION", false);
        MOTION = wakeSleepReason6;
        WakeSleepReason wakeSleepReason7 = new WakeSleepReason(6, 9, "LID", false);
        LID = wakeSleepReason7;
        WakeSleepReason wakeSleepReason8 = new WakeSleepReason(7, 3, "LID_CLOSE", false);
        LID_CLOSE = wakeSleepReason8;
        WakeSleepReason wakeSleepReason9 = new WakeSleepReason(8, 12, "UNFOLD", false);
        UNFOLD = wakeSleepReason9;
        WakeSleepReason wakeSleepReason10 = new WakeSleepReason(9, 16, "LIFT", false);
        LIFT = wakeSleepReason10;
        WakeSleepReason wakeSleepReason11 = new WakeSleepReason(10, 17, "BIOMETRIC", false);
        BIOMETRIC = wakeSleepReason11;
        WakeSleepReason wakeSleepReason12 = new WakeSleepReason(11, 0, "OTHER", false);
        OTHER = wakeSleepReason12;
        WakeSleepReason wakeSleepReason13 = new WakeSleepReason(12, 13, "FOLD", false);
        FOLD = wakeSleepReason13;
        WakeSleepReason wakeSleepReason14 = new WakeSleepReason(13, 2, "TIMEOUT", false);
        TIMEOUT = wakeSleepReason14;
        WakeSleepReason[] wakeSleepReasonArr = {wakeSleepReason, wakeSleepReason2, wakeSleepReason3, wakeSleepReason4, wakeSleepReason5, wakeSleepReason6, wakeSleepReason7, wakeSleepReason8, wakeSleepReason9, wakeSleepReason10, wakeSleepReason11, wakeSleepReason12, wakeSleepReason13, wakeSleepReason14};
        $VALUES = wakeSleepReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(wakeSleepReasonArr);
        Companion = new Companion();
    }

    public WakeSleepReason(int i, int i2, String str, boolean z) {
        this.isTouch = z;
        this.powerManagerWakeReason = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static WakeSleepReason valueOf(String str) {
        return (WakeSleepReason) Enum.valueOf(WakeSleepReason.class, str);
    }

    public static WakeSleepReason[] values() {
        return (WakeSleepReason[]) $VALUES.clone();
    }

    public final int getPowerManagerWakeReason() {
        return this.powerManagerWakeReason;
    }

    public final void setPowerManagerWakeReason(int i) {
        this.powerManagerWakeReason = i;
    }
}
