package androidx.compose.animation.graphics.vector.compat;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class ValueType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ValueType[] $VALUES;
    public static final ValueType Color;
    public static final ValueType Float;
    public static final ValueType Int;
    public static final ValueType Path;

    static {
        ValueType valueType = new ValueType("Float", 0);
        Float = valueType;
        ValueType valueType2 = new ValueType("Int", 1);
        Int = valueType2;
        ValueType valueType3 = new ValueType("Color", 2);
        Color = valueType3;
        ValueType valueType4 = new ValueType("Path", 3);
        Path = valueType4;
        ValueType[] valueTypeArr = {valueType, valueType2, valueType3, valueType4};
        $VALUES = valueTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(valueTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ValueType valueOf(String str) {
        return (ValueType) Enum.valueOf(ValueType.class, str);
    }

    public static ValueType[] values() {
        return (ValueType[]) $VALUES.clone();
    }
}
