package com.google.common.collect;

import com.google.common.collect.StandardTable;
import com.google.common.collect.Table;
import java.lang.invoke.VarHandle;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class AbstractTable implements Table {
    public transient CellSet cellSet;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class CellSet extends AbstractSet {
        public final /* synthetic */ HashBasedTable this$0;

        public CellSet(HashBasedTable hashBasedTable) {
            this.this$0 = hashBasedTable;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            this.this$0.backingMap.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Object obj2;
            boolean zContains;
            if (!(obj instanceof Table.Cell)) {
                return false;
            }
            Table.Cell cell = (Table.Cell) obj;
            try {
                obj2 = this.this$0.rowMap().get(cell.getRowKey());
            } catch (ClassCastException | NullPointerException unused) {
                obj2 = null;
            }
            Map map = (Map) obj2;
            if (map == null) {
                return false;
            }
            Set setEntrySet = map.entrySet();
            ImmutableEntry immutableEntry = new ImmutableEntry(cell.getColumnKey(), cell.getValue());
            setEntrySet.getClass();
            try {
                zContains = setEntrySet.contains(immutableEntry);
            } catch (ClassCastException | NullPointerException unused2) {
                zContains = false;
            }
            return zContains;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            HashBasedTable hashBasedTable = this.this$0;
            StandardTable.CellIterator cellIterator = new StandardTable.CellIterator();
            cellIterator.this$0 = hashBasedTable;
            cellIterator.rowIterator = hashBasedTable.backingMap.entrySet().iterator();
            cellIterator.columnIterator = Iterators$EmptyModifiableIterator.INSTANCE;
            VarHandle.storeStoreFence();
            return cellIterator;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Object obj2;
            boolean zRemove;
            if (!(obj instanceof Table.Cell)) {
                return false;
            }
            Table.Cell cell = (Table.Cell) obj;
            try {
                obj2 = this.this$0.rowMap().get(cell.getRowKey());
            } catch (ClassCastException | NullPointerException unused) {
                obj2 = null;
            }
            Map map = (Map) obj2;
            if (map == null) {
                return false;
            }
            Set setEntrySet = map.entrySet();
            ImmutableEntry immutableEntry = new ImmutableEntry(cell.getColumnKey(), cell.getValue());
            setEntrySet.getClass();
            try {
                zRemove = setEntrySet.remove(immutableEntry);
            } catch (ClassCastException | NullPointerException unused2) {
                zRemove = false;
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            Iterator it = this.this$0.backingMap.values().iterator();
            int size = 0;
            while (it.hasNext()) {
                size += ((Map) it.next()).size();
            }
            return size;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Table)) {
            return false;
        }
        Table table = (Table) obj;
        HashBasedTable hashBasedTable = (HashBasedTable) this;
        CellSet cellSet = hashBasedTable.cellSet;
        if (cellSet == null) {
            cellSet = new CellSet(hashBasedTable);
            hashBasedTable.cellSet = cellSet;
        }
        HashBasedTable hashBasedTable2 = (HashBasedTable) table;
        CellSet cellSet2 = hashBasedTable2.cellSet;
        if (cellSet2 == null) {
            cellSet2 = new CellSet(hashBasedTable2);
            hashBasedTable2.cellSet = cellSet2;
        }
        return cellSet.equals(cellSet2);
    }

    public final int hashCode() {
        HashBasedTable hashBasedTable = (HashBasedTable) this;
        CellSet cellSet = hashBasedTable.cellSet;
        if (cellSet == null) {
            cellSet = new CellSet(hashBasedTable);
            hashBasedTable.cellSet = cellSet;
        }
        return cellSet.hashCode();
    }

    public final String toString() {
        return ((HashBasedTable) this).rowMap().toString();
    }
}
