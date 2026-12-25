package androidx.compose.foundation.text.selection;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SelectedTextType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelectedTextType[] $VALUES;
    public static final SelectedTextType EditableText;

    static {
        SelectedTextType selectedTextType = new SelectedTextType("EditableText", 0);
        EditableText = selectedTextType;
        SelectedTextType[] selectedTextTypeArr = {selectedTextType, new SelectedTextType("StaticText", 1)};
        $VALUES = selectedTextTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(selectedTextTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SelectedTextType valueOf(String str) {
        return (SelectedTextType) Enum.valueOf(SelectedTextType.class, str);
    }

    public static SelectedTextType[] values() {
        return (SelectedTextType[]) $VALUES.clone();
    }
}
