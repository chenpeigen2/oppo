package androidx.compose.animation.graphics.vector;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Ordering {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Ordering[] $VALUES;
    public static final Ordering Sequentially;
    public static final Ordering Together;

    static {
        Ordering ordering = new Ordering("Together", 0);
        Together = ordering;
        Ordering ordering2 = new Ordering("Sequentially", 1);
        Sequentially = ordering2;
        Ordering[] orderingArr = {ordering, ordering2};
        $VALUES = orderingArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderingArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static Ordering valueOf(String str) {
        return (Ordering) Enum.valueOf(Ordering.class, str);
    }

    public static Ordering[] values() {
        return (Ordering[]) $VALUES.clone();
    }
}
