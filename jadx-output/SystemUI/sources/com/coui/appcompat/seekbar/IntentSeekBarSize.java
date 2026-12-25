package com.coui.appcompat.seekbar;

import com.oplus.systemui.seedlingservice.flashlight.FlashlightLiveAlertCard;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class IntentSeekBarSize {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IntentSeekBarSize[] $VALUES;
    public static final Companion Companion;
    public static final IntentSeekBarSize DEFAULT;
    public static final IntentSeekBarSize LARGE;
    public static final IntentSeekBarSize SMALL;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final IntentSeekBarSize fromInt(int i) {
            return i != 1 ? i != 2 ? IntentSeekBarSize.DEFAULT : IntentSeekBarSize.LARGE : IntentSeekBarSize.SMALL;
        }
    }

    static {
        IntentSeekBarSize intentSeekBarSize = new IntentSeekBarSize("DEFAULT", 0);
        DEFAULT = intentSeekBarSize;
        IntentSeekBarSize intentSeekBarSize2 = new IntentSeekBarSize(FlashlightLiveAlertCard.SIZE_SMALL, 1);
        SMALL = intentSeekBarSize2;
        IntentSeekBarSize intentSeekBarSize3 = new IntentSeekBarSize("LARGE", 2);
        LARGE = intentSeekBarSize3;
        IntentSeekBarSize[] intentSeekBarSizeArr = {intentSeekBarSize, intentSeekBarSize2, intentSeekBarSize3};
        $VALUES = intentSeekBarSizeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(intentSeekBarSizeArr);
        Companion = new Companion();
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static IntentSeekBarSize valueOf(String str) {
        return (IntentSeekBarSize) Enum.valueOf(IntentSeekBarSize.class, str);
    }

    public static IntentSeekBarSize[] values() {
        return (IntentSeekBarSize[]) $VALUES.clone();
    }
}
