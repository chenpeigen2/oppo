package androidx.compose.foundation.text.selection;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Direction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Direction[] $VALUES;
    public static final Direction AFTER;
    public static final Direction BEFORE;
    public static final Direction ON;

    static {
        Direction direction = new Direction("BEFORE", 0);
        BEFORE = direction;
        Direction direction2 = new Direction("ON", 1);
        ON = direction2;
        Direction direction3 = new Direction("AFTER", 2);
        AFTER = direction3;
        Direction[] directionArr = {direction, direction2, direction3};
        $VALUES = directionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(directionArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static Direction valueOf(String str) {
        return (Direction) Enum.valueOf(Direction.class, str);
    }

    public static Direction[] values() {
        return (Direction[]) $VALUES.clone();
    }
}
