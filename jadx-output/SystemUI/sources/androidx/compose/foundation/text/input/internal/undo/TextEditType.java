package androidx.compose.foundation.text.input.internal.undo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextEditType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextEditType[] $VALUES;
    public static final TextEditType Delete;
    public static final TextEditType Insert;
    public static final TextEditType Replace;

    static {
        TextEditType textEditType = new TextEditType("Insert", 0);
        Insert = textEditType;
        TextEditType textEditType2 = new TextEditType("Delete", 1);
        Delete = textEditType2;
        TextEditType textEditType3 = new TextEditType("Replace", 2);
        Replace = textEditType3;
        TextEditType[] textEditTypeArr = {textEditType, textEditType2, textEditType3};
        $VALUES = textEditTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(textEditTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TextEditType valueOf(String str) {
        return (TextEditType) Enum.valueOf(TextEditType.class, str);
    }

    public static TextEditType[] values() {
        return (TextEditType[]) $VALUES.clone();
    }
}
