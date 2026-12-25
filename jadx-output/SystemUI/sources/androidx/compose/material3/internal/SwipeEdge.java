package androidx.compose.material3.internal;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SwipeEdge {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwipeEdge[] $VALUES;
    public static final SwipeEdge Left;
    public static final SwipeEdge None;
    public static final SwipeEdge Right;

    static {
        SwipeEdge swipeEdge = new SwipeEdge("Left", 0);
        Left = swipeEdge;
        SwipeEdge swipeEdge2 = new SwipeEdge("Right", 1);
        Right = swipeEdge2;
        SwipeEdge swipeEdge3 = new SwipeEdge("None", 2);
        None = swipeEdge3;
        SwipeEdge[] swipeEdgeArr = {swipeEdge, swipeEdge2, swipeEdge3};
        $VALUES = swipeEdgeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(swipeEdgeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SwipeEdge valueOf(String str) {
        return (SwipeEdge) Enum.valueOf(SwipeEdge.class, str);
    }

    public static SwipeEdge[] values() {
        return (SwipeEdge[]) $VALUES.clone();
    }
}
