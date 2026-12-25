package androidx.compose.material3;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class RangeSliderComponents {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RangeSliderComponents[] $VALUES;
    public static final RangeSliderComponents ENDTHUMB;
    public static final RangeSliderComponents STARTTHUMB;
    public static final RangeSliderComponents TRACK;

    static {
        RangeSliderComponents rangeSliderComponents = new RangeSliderComponents("ENDTHUMB", 0);
        ENDTHUMB = rangeSliderComponents;
        RangeSliderComponents rangeSliderComponents2 = new RangeSliderComponents("STARTTHUMB", 1);
        STARTTHUMB = rangeSliderComponents2;
        RangeSliderComponents rangeSliderComponents3 = new RangeSliderComponents("TRACK", 2);
        TRACK = rangeSliderComponents3;
        RangeSliderComponents[] rangeSliderComponentsArr = {rangeSliderComponents, rangeSliderComponents2, rangeSliderComponents3};
        $VALUES = rangeSliderComponentsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rangeSliderComponentsArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RangeSliderComponents valueOf(String str) {
        return (RangeSliderComponents) Enum.valueOf(RangeSliderComponents.class, str);
    }

    public static RangeSliderComponents[] values() {
        return (RangeSliderComponents[]) $VALUES.clone();
    }
}
