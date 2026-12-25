package com.google.common.collect;

import java.io.Serializable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class Tables$ImmutableCell<R, C, V> extends Tables$AbstractCell implements Serializable {
    private static final long serialVersionUID = 0;
    private final C columnKey;
    private final R rowKey;
    private final V value;

    /* JADX WARN: Multi-variable type inference failed */
    public Tables$ImmutableCell(Object obj, Object obj2, Object obj3) {
        this.rowKey = obj;
        this.columnKey = obj2;
        this.value = obj3;
    }

    @Override // com.google.common.collect.Tables$AbstractCell, com.google.common.collect.Table.Cell
    public C getColumnKey() {
        return this.columnKey;
    }

    @Override // com.google.common.collect.Tables$AbstractCell, com.google.common.collect.Table.Cell
    public R getRowKey() {
        return this.rowKey;
    }

    @Override // com.google.common.collect.Tables$AbstractCell, com.google.common.collect.Table.Cell
    public V getValue() {
        return this.value;
    }
}
