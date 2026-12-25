package androidx.compose.material3;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class SliderComponents {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SliderComponents[] $VALUES;
    public static final SliderComponents THUMB;
    public static final SliderComponents TRACK;

    static {
        SliderComponents sliderComponents = new SliderComponents("THUMB", 0);
        THUMB = sliderComponents;
        SliderComponents sliderComponents2 = new SliderComponents("TRACK", 1);
        TRACK = sliderComponents2;
        SliderComponents[] sliderComponentsArr = {sliderComponents, sliderComponents2};
        $VALUES = sliderComponentsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sliderComponentsArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SliderComponents valueOf(String str) {
        return (SliderComponents) Enum.valueOf(SliderComponents.class, str);
    }

    public static SliderComponents[] values() {
        return (SliderComponents[]) $VALUES.clone();
    }
}
