package androidx.compose.foundation.text.input.internal.selection;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextToolbarState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextToolbarState[] $VALUES;
    public static final TextToolbarState Cursor;
    public static final TextToolbarState None;
    public static final TextToolbarState Selection;

    static {
        TextToolbarState textToolbarState = new TextToolbarState("None", 0);
        None = textToolbarState;
        TextToolbarState textToolbarState2 = new TextToolbarState("Cursor", 1);
        Cursor = textToolbarState2;
        TextToolbarState textToolbarState3 = new TextToolbarState("Selection", 2);
        Selection = textToolbarState3;
        TextToolbarState[] textToolbarStateArr = {textToolbarState, textToolbarState2, textToolbarState3};
        $VALUES = textToolbarStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(textToolbarStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TextToolbarState valueOf(String str) {
        return (TextToolbarState) Enum.valueOf(TextToolbarState.class, str);
    }

    public static TextToolbarState[] values() {
        return (TextToolbarState[]) $VALUES.clone();
    }
}
