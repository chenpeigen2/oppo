package androidx.compose.material3.tokens;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MotionSchemeKeyTokens {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MotionSchemeKeyTokens[] $VALUES;
    public static final MotionSchemeKeyTokens DefaultEffects;
    public static final MotionSchemeKeyTokens DefaultSpatial;
    public static final MotionSchemeKeyTokens FastEffects;
    public static final MotionSchemeKeyTokens FastSpatial;
    public static final MotionSchemeKeyTokens SlowEffects;
    public static final MotionSchemeKeyTokens SlowSpatial;

    static {
        MotionSchemeKeyTokens motionSchemeKeyTokens = new MotionSchemeKeyTokens("DefaultSpatial", 0);
        DefaultSpatial = motionSchemeKeyTokens;
        MotionSchemeKeyTokens motionSchemeKeyTokens2 = new MotionSchemeKeyTokens("FastSpatial", 1);
        FastSpatial = motionSchemeKeyTokens2;
        MotionSchemeKeyTokens motionSchemeKeyTokens3 = new MotionSchemeKeyTokens("SlowSpatial", 2);
        SlowSpatial = motionSchemeKeyTokens3;
        MotionSchemeKeyTokens motionSchemeKeyTokens4 = new MotionSchemeKeyTokens("DefaultEffects", 3);
        DefaultEffects = motionSchemeKeyTokens4;
        MotionSchemeKeyTokens motionSchemeKeyTokens5 = new MotionSchemeKeyTokens("FastEffects", 4);
        FastEffects = motionSchemeKeyTokens5;
        MotionSchemeKeyTokens motionSchemeKeyTokens6 = new MotionSchemeKeyTokens("SlowEffects", 5);
        SlowEffects = motionSchemeKeyTokens6;
        MotionSchemeKeyTokens[] motionSchemeKeyTokensArr = {motionSchemeKeyTokens, motionSchemeKeyTokens2, motionSchemeKeyTokens3, motionSchemeKeyTokens4, motionSchemeKeyTokens5, motionSchemeKeyTokens6};
        $VALUES = motionSchemeKeyTokensArr;
        $ENTRIES = EnumEntriesKt.enumEntries(motionSchemeKeyTokensArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MotionSchemeKeyTokens valueOf(String str) {
        return (MotionSchemeKeyTokens) Enum.valueOf(MotionSchemeKeyTokens.class, str);
    }

    public static MotionSchemeKeyTokens[] values() {
        return (MotionSchemeKeyTokens[]) $VALUES.clone();
    }
}
