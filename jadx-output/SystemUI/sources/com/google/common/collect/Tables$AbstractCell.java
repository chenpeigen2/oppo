package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.collect.Table;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class Tables$AbstractCell implements Table.Cell {
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Table.Cell) {
            Table.Cell cell = (Table.Cell) obj;
            if (Objects.equal(getRowKey(), cell.getRowKey()) && Objects.equal(getColumnKey(), cell.getColumnKey()) && Objects.equal(getValue(), cell.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.Table.Cell
    public abstract /* synthetic */ Object getColumnKey();

    @Override // com.google.common.collect.Table.Cell
    public abstract /* synthetic */ Object getRowKey();

    @Override // com.google.common.collect.Table.Cell
    public abstract /* synthetic */ Object getValue();

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{getRowKey(), getColumnKey(), getValue()});
    }

    public final String toString() {
        return "(" + getRowKey() + "," + getColumnKey() + ")=" + getValue();
    }
}
