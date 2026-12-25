package com.android.systemui.log.table;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.communal.data.db.CommunalWidgetItem$$ExternalSyntheticOutline0;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TableChange {
    public static final Companion Companion = new Companion();
    public static final String IS_INITIAL_PREFIX = "**";
    public boolean bool;
    private String columnName;
    private String columnPrefix;

    /* renamed from: float, reason: not valid java name */
    public float f80float;

    /* renamed from: int, reason: not valid java name */
    private Integer f81int;
    public boolean isInitial;
    private String str;
    public long timestamp;
    private DataType type;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public static /* synthetic */ void getIS_INITIAL_PREFIX$annotations() {
        }

        public static /* synthetic */ void getMAX_STRING_LENGTH$annotations() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class DataType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DataType[] $VALUES;
        public static final DataType BOOLEAN;
        public static final DataType EMPTY;
        public static final DataType FLOAT;
        public static final DataType INT;
        public static final DataType STRING;

        static {
            DataType dataType = new DataType("STRING", 0);
            STRING = dataType;
            DataType dataType2 = new DataType("BOOLEAN", 1);
            BOOLEAN = dataType2;
            DataType dataType3 = new DataType("INT", 2);
            INT = dataType3;
            DataType dataType4 = new DataType("FLOAT", 3);
            FLOAT = dataType4;
            DataType dataType5 = new DataType("EMPTY", 4);
            EMPTY = dataType5;
            DataType[] dataTypeArr = {dataType, dataType2, dataType3, dataType4, dataType5};
            $VALUES = dataTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dataTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static DataType valueOf(String str) {
            return (DataType) Enum.valueOf(DataType.class, str);
        }

        public static DataType[] values() {
            return (DataType[]) $VALUES.clone();
        }
    }

    public TableChange(long j, String str, String str2, boolean z, DataType dataType, boolean z2, Integer num, String str3, float f) {
        this.timestamp = j;
        this.columnPrefix = str;
        this.columnName = str2;
        this.isInitial = z;
        this.type = dataType;
        this.bool = z2;
        this.f81int = num;
        this.str = str3;
        this.f80float = f;
        this.columnPrefix = StringsKt___StringsKt.take(str, 500);
        this.columnName = StringsKt___StringsKt.take(this.columnName, 500);
        String str4 = this.str;
        this.str = str4 != null ? StringsKt___StringsKt.take(str4, 500) : null;
    }

    public final TableChange copy(long j, String str, String str2, boolean z, DataType dataType, boolean z2, Integer num, String str3, float f) {
        return new TableChange(j, str, str2, z, dataType, z2, num, str3, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TableChange)) {
            return false;
        }
        TableChange tableChange = (TableChange) obj;
        return this.timestamp == tableChange.timestamp && Intrinsics.areEqual(this.columnPrefix, tableChange.columnPrefix) && Intrinsics.areEqual(this.columnName, tableChange.columnName) && this.isInitial == tableChange.isInitial && this.type == tableChange.type && this.bool == tableChange.bool && Intrinsics.areEqual(this.f81int, tableChange.f81int) && Intrinsics.areEqual(this.str, tableChange.str) && Float.compare(this.f80float, tableChange.f80float) == 0;
    }

    public final String getColumnName() {
        return this.columnName;
    }

    public final String getName() {
        return !StringsKt__StringsKt.isBlank(this.columnPrefix) ? CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(this.columnPrefix, ".", this.columnName) : this.columnName;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getVal() {
        Object objValueOf;
        int iOrdinal = this.type.ordinal();
        if (iOrdinal == 0) {
            objValueOf = this.str;
        } else if (iOrdinal == 1) {
            objValueOf = Boolean.valueOf(this.bool);
        } else if (iOrdinal == 2) {
            objValueOf = this.f81int;
        } else if (iOrdinal != 3) {
            objValueOf = null;
            if (iOrdinal != 4) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
        } else {
            objValueOf = Float.valueOf(this.f80float);
        }
        return (this.isInitial ? IS_INITIAL_PREFIX : "").concat(String.valueOf(objValueOf));
    }

    public final boolean hasData() {
        return (StringsKt__StringsKt.isBlank(this.columnName) || this.type == DataType.EMPTY) ? false : true;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m((this.type.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Long.hashCode(this.timestamp) * 31, 31, this.columnPrefix), 31, this.columnName), 31, this.isInitial)) * 31, 31, this.bool);
        Integer num = this.f81int;
        int iHashCode = (iM + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.str;
        return Float.hashCode(this.f80float) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final void reset(long j, String str, String str2, boolean z) {
        this.timestamp = j;
        this.columnPrefix = StringsKt___StringsKt.take(str, 500);
        this.columnName = StringsKt___StringsKt.take(str2, 500);
        this.isInitial = z;
        this.type = DataType.EMPTY;
        this.bool = false;
        this.f81int = 0;
        this.str = null;
        this.f80float = 0.0f;
    }

    public final void set(String str) {
        this.type = DataType.STRING;
        this.str = str != null ? StringsKt___StringsKt.take(str, 500) : null;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public String toString() {
        long j = this.timestamp;
        String str = this.columnPrefix;
        String str2 = this.columnName;
        boolean z = this.isInitial;
        DataType dataType = this.type;
        boolean z2 = this.bool;
        Integer num = this.f81int;
        String str3 = this.str;
        float f = this.f80float;
        StringBuilder sbM = CommunalWidgetItem$$ExternalSyntheticOutline0.m(j, "TableChange(timestamp=", ", columnPrefix=", str);
        sbM.append(", columnName=");
        sbM.append(str2);
        sbM.append(", isInitial=");
        sbM.append(z);
        sbM.append(", type=");
        sbM.append(dataType);
        sbM.append(", bool=");
        sbM.append(z2);
        sbM.append(", int=");
        sbM.append(num);
        sbM.append(", str=");
        sbM.append(str3);
        sbM.append(", float=");
        sbM.append(f);
        sbM.append(")");
        return sbM.toString();
    }

    public final void updateTo(TableChange tableChange) {
        reset(tableChange.timestamp, tableChange.columnPrefix, tableChange.columnName, tableChange.isInitial);
        int iOrdinal = tableChange.type.ordinal();
        if (iOrdinal == 0) {
            set(tableChange.str);
            return;
        }
        if (iOrdinal == 1) {
            set(tableChange.bool);
            return;
        }
        if (iOrdinal == 2) {
            set(tableChange.f81int);
        } else if (iOrdinal == 3) {
            set(tableChange.f80float);
        } else {
            if (iOrdinal == 4) {
                return;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    public final void set(boolean z) {
        this.type = DataType.BOOLEAN;
        this.bool = z;
    }

    public final void set(Integer num) {
        this.type = DataType.INT;
        this.f81int = num;
    }

    public final void set(float f) {
        this.type = DataType.FLOAT;
        this.f80float = f;
    }

    public /* synthetic */ TableChange() {
        this(0L, "", "", false, DataType.EMPTY, false, null, null, 0.0f);
    }
}
