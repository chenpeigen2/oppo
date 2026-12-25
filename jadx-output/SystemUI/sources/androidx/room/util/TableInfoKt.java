package androidx.room.util;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.room.util.TableInfo;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TableInfoKt {
    public static final boolean defaultValueEqualsCommon(String str, String str2) {
        if (Intrinsics.areEqual(str, str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    int i4 = i3 + 1;
                    if (i3 == 0 && cCharAt != '(') {
                        break;
                    }
                    if (cCharAt == '(') {
                        i2++;
                    } else if (cCharAt == ')' && i2 - 1 == 0 && i3 != str.length() - 1) {
                        break;
                    }
                    i++;
                    i3 = i4;
                } else if (i2 == 0) {
                    return Intrinsics.areEqual(StringsKt__StringsKt.trim(str.substring(1, str.length() - 1)).toString(), str2);
                }
            }
        }
        return false;
    }

    public static final boolean equalsCommon(TableInfo.Column column, Object obj) {
        if (column != obj) {
            if (obj instanceof TableInfo.Column) {
                boolean z = column.primaryKeyPosition > 0;
                int i = column.createdFrom;
                TableInfo.Column column2 = (TableInfo.Column) obj;
                int i2 = column2.createdFrom;
                if (z == (column2.primaryKeyPosition > 0) && Intrinsics.areEqual(column.name, column2.name) && column.notNull == column2.notNull) {
                    String str = column.defaultValue;
                    String str2 = column2.defaultValue;
                    if ((i != 1 || i2 != 2 || str == null || defaultValueEqualsCommon(str, str2)) && ((i != 2 || i2 != 1 || str2 == null || defaultValueEqualsCommon(str2, str)) && ((i == 0 || i != i2 || (str == null ? str2 == null : defaultValueEqualsCommon(str, str2))) && column.affinity == column2.affinity))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static final String formatString(Collection<?> collection) {
        if (collection.isEmpty()) {
            return " }";
        }
        return StringsKt__IndentKt.prependIndent(CollectionsKt___CollectionsKt.joinToString$default(collection, ",\n", OplusKeyguardSimInputViewController.LINE_BREAKS, OplusKeyguardSimInputViewController.LINE_BREAKS, null, 56), "    ") + "},";
    }

    public static final int hashCodeCommon(TableInfo.Index index) {
        return index.orders.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((((StringsKt__StringsJVMKt.startsWith(index.name, TableInfo.Index.DEFAULT_PREFIX, false) ? TableInfo.Index.DEFAULT_PREFIX.hashCode() : index.name.hashCode()) * 31) + (index.unique ? 1 : 0)) * 31, 31, index.columns);
    }

    public static final String joinToStringEndWithIndent(Collection collection) {
        return StringsKt__IndentKt.prependIndent(CollectionsKt___CollectionsKt.joinToString$default(collection, ",", null, null, null, 62), "    ") + StringsKt__IndentKt.prependIndent(" }", "    ");
    }

    public static final String joinToStringMiddleWithIndent(Collection collection) {
        return StringsKt__IndentKt.prependIndent(CollectionsKt___CollectionsKt.joinToString$default(collection, ",", null, null, null, 62), "    ") + StringsKt__IndentKt.prependIndent("},", "    ");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String toStringCommon(androidx.room.util.TableInfo r4) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "\n            |TableInfo {\n            |    name = '"
            r0.<init>(r1)
            java.lang.String r1 = r4.name
            r0.append(r1)
            java.lang.String r1 = "',\n            |    columns = {"
            r0.append(r1)
            java.util.Map<java.lang.String, androidx.room.util.TableInfo$Column> r1 = r4.columns
            java.util.Collection r1 = r1.values()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            androidx.room.util.TableInfoKt$toStringCommon$$inlined$sortedBy$1 r2 = new androidx.room.util.TableInfoKt$toStringCommon$$inlined$sortedBy$1
            r3 = 0
            r2.<init>()
            java.util.List r1 = kotlin.collections.CollectionsKt___CollectionsKt.sortedWith(r1, r2)
            java.util.Collection r1 = (java.util.Collection) r1
            java.lang.String r1 = formatString(r1)
            r0.append(r1)
            java.lang.String r1 = "\n            |    foreignKeys = {"
            r0.append(r1)
            java.util.Set<androidx.room.util.TableInfo$ForeignKey> r1 = r4.foreignKeys
            java.util.Collection r1 = (java.util.Collection) r1
            java.lang.String r1 = formatString(r1)
            r0.append(r1)
            java.lang.String r1 = "\n            |    indices = {"
            r0.append(r1)
            java.util.Set<androidx.room.util.TableInfo$Index> r4 = r4.indices
            if (r4 == 0) goto L53
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            androidx.room.util.TableInfoKt$toStringCommon$$inlined$sortedBy$1 r1 = new androidx.room.util.TableInfoKt$toStringCommon$$inlined$sortedBy$1
            r2 = 1
            r1.<init>()
            java.util.List r4 = kotlin.collections.CollectionsKt___CollectionsKt.sortedWith(r4, r1)
            if (r4 != 0) goto L57
        L53:
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
        L57:
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.String r4 = formatString(r4)
            r0.append(r4)
            java.lang.String r4 = "\n            |}\n        "
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "|"
            java.lang.String r4 = kotlin.text.StringsKt__IndentKt.trimMargin(r4, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.TableInfoKt.toStringCommon(androidx.room.util.TableInfo):java.lang.String");
    }

    public static final int hashCodeCommon(TableInfo.Column column) {
        return (((((column.name.hashCode() * 31) + column.affinity) * 31) + (column.notNull ? 1231 : 1237)) * 31) + column.primaryKeyPosition;
    }

    public static final int hashCodeCommon(TableInfo.ForeignKey foreignKey) {
        return foreignKey.referenceColumnNames.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(foreignKey.referenceTable.hashCode() * 31, 31, foreignKey.onDelete), 31, foreignKey.onUpdate), 31, foreignKey.columnNames);
    }

    public static final int hashCodeCommon(TableInfo tableInfo) {
        return tableInfo.foreignKeys.hashCode() + ((tableInfo.columns.hashCode() + (tableInfo.name.hashCode() * 31)) * 31);
    }

    public static final boolean equalsCommon(TableInfo tableInfo, Object obj) {
        Set<TableInfo.Index> set;
        if (tableInfo == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo)) {
            return false;
        }
        TableInfo tableInfo2 = (TableInfo) obj;
        if (!Intrinsics.areEqual(tableInfo.name, tableInfo2.name) || !Intrinsics.areEqual(tableInfo.columns, tableInfo2.columns) || !Intrinsics.areEqual(tableInfo.foreignKeys, tableInfo2.foreignKeys)) {
            return false;
        }
        Set<TableInfo.Index> set2 = tableInfo.indices;
        if (set2 == null || (set = tableInfo2.indices) == null) {
            return true;
        }
        return Intrinsics.areEqual(set2, set);
    }

    public static final String toStringCommon(TableInfo.Column column) {
        StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
        sb.append(column.name);
        sb.append("',\n            |   type = '");
        sb.append(column.type);
        sb.append("',\n            |   affinity = '");
        sb.append(column.affinity);
        sb.append("',\n            |   notNull = '");
        sb.append(column.notNull);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(column.primaryKeyPosition);
        sb.append("',\n            |   defaultValue = '");
        String str = column.defaultValue;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return StringsKt__IndentKt.prependIndent(StringsKt__IndentKt.trimMargin(sb.toString(), "|"), "    ");
    }

    public static final boolean equalsCommon(TableInfo.ForeignKey foreignKey, Object obj) {
        if (foreignKey == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo.ForeignKey)) {
            return false;
        }
        TableInfo.ForeignKey foreignKey2 = (TableInfo.ForeignKey) obj;
        if (Intrinsics.areEqual(foreignKey.referenceTable, foreignKey2.referenceTable) && Intrinsics.areEqual(foreignKey.onDelete, foreignKey2.onDelete) && Intrinsics.areEqual(foreignKey.onUpdate, foreignKey2.onUpdate) && Intrinsics.areEqual(foreignKey.columnNames, foreignKey2.columnNames)) {
            return Intrinsics.areEqual(foreignKey.referenceColumnNames, foreignKey2.referenceColumnNames);
        }
        return false;
    }

    public static final boolean equalsCommon(TableInfo.Index index, Object obj) {
        if (index == obj) {
            return true;
        }
        if (obj instanceof TableInfo.Index) {
            TableInfo.Index index2 = (TableInfo.Index) obj;
            if (index.unique == index2.unique && Intrinsics.areEqual(index.columns, index2.columns) && Intrinsics.areEqual(index.orders, index2.orders)) {
                if (StringsKt__StringsJVMKt.startsWith(index.name, TableInfo.Index.DEFAULT_PREFIX, false)) {
                    return StringsKt__StringsJVMKt.startsWith(index2.name, TableInfo.Index.DEFAULT_PREFIX, false);
                }
                return Intrinsics.areEqual(index.name, index2.name);
            }
        }
        return false;
    }

    public static final String toStringCommon(TableInfo.ForeignKey foreignKey) {
        return StringsKt__IndentKt.prependIndent(StringsKt__IndentKt.trimMargin("\n            |ForeignKey {\n            |   referenceTable = '" + foreignKey.referenceTable + "',\n            |   onDelete = '" + foreignKey.onDelete + "',\n            |   onUpdate = '" + foreignKey.onUpdate + "',\n            |   columnNames = {" + joinToStringMiddleWithIndent(CollectionsKt___CollectionsKt.sorted(foreignKey.columnNames)) + "\n            |   referenceColumnNames = {" + joinToStringEndWithIndent(CollectionsKt___CollectionsKt.sorted(foreignKey.referenceColumnNames)) + "\n            |}\n        ", "|"), "    ");
    }

    public static final String toStringCommon(TableInfo.Index index) {
        return StringsKt__IndentKt.prependIndent(StringsKt__IndentKt.trimMargin("\n            |Index {\n            |   name = '" + index.name + "',\n            |   unique = '" + index.unique + "',\n            |   columns = {" + joinToStringMiddleWithIndent(index.columns) + "\n            |   orders = {" + joinToStringEndWithIndent(index.orders) + "\n            |}\n        ", "|"), "    ");
    }
}
