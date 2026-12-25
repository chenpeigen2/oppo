package androidx.compose.foundation.text.input.internal.undo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldEditUndoBehavior {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextFieldEditUndoBehavior[] $VALUES;
    public static final TextFieldEditUndoBehavior MergeIfPossible;
    public static final TextFieldEditUndoBehavior NeverMerge;

    static {
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = new TextFieldEditUndoBehavior("MergeIfPossible", 0);
        MergeIfPossible = textFieldEditUndoBehavior;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior2 = new TextFieldEditUndoBehavior("ClearHistory", 1);
        TextFieldEditUndoBehavior textFieldEditUndoBehavior3 = new TextFieldEditUndoBehavior("NeverMerge", 2);
        NeverMerge = textFieldEditUndoBehavior3;
        TextFieldEditUndoBehavior[] textFieldEditUndoBehaviorArr = {textFieldEditUndoBehavior, textFieldEditUndoBehavior2, textFieldEditUndoBehavior3};
        $VALUES = textFieldEditUndoBehaviorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(textFieldEditUndoBehaviorArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TextFieldEditUndoBehavior valueOf(String str) {
        return (TextFieldEditUndoBehavior) Enum.valueOf(TextFieldEditUndoBehavior.class, str);
    }

    public static TextFieldEditUndoBehavior[] values() {
        return (TextFieldEditUndoBehavior[]) $VALUES.clone();
    }
}
