package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Supplier;
import com.google.common.collect.Maps;
import java.io.Serializable;
import java.lang.invoke.VarHandle;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class StandardTable<R, C, V> extends AbstractTable implements Serializable {
    private static final long serialVersionUID = 0;
    final Map<R, Map<C, V>> backingMap;
    final Supplier factory;
    public transient RowMap rowMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class CellIterator implements Iterator {
        public Iterator columnIterator;
        public Map.Entry rowEntry;
        public Iterator rowIterator;
        public /* synthetic */ HashBasedTable this$0;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.rowIterator.hasNext() || this.columnIterator.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (!this.columnIterator.hasNext()) {
                Map.Entry entry = (Map.Entry) this.rowIterator.next();
                this.rowEntry = entry;
                this.columnIterator = ((Map) entry.getValue()).entrySet().iterator();
            }
            Objects.requireNonNull(this.rowEntry);
            Map.Entry entry2 = (Map.Entry) this.columnIterator.next();
            return new Tables$ImmutableCell(this.rowEntry.getKey(), entry2.getKey(), entry2.getValue());
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.columnIterator.remove();
            Map.Entry entry = this.rowEntry;
            Objects.requireNonNull(entry);
            if (((Map) entry.getValue()).isEmpty()) {
                this.rowIterator.remove();
                this.rowEntry = null;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Row extends AbstractMap {
        public Map backingRowMap;
        public final Object rowKey;
        public final /* synthetic */ HashBasedTable this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.google.common.collect.StandardTable$Row$1, reason: invalid class name */
        public final class AnonymousClass1 implements Iterator {
            public /* synthetic */ Row this$1;
            public /* synthetic */ Iterator val$iterator;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.val$iterator.hasNext();
            }

            @Override // java.util.Iterator
            public final Object next() {
                Map.Entry entry = (Map.Entry) this.val$iterator.next();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.val$entry = entry;
                VarHandle.storeStoreFence();
                return anonymousClass2;
            }

            @Override // java.util.Iterator
            public final void remove() {
                this.val$iterator.remove();
                this.this$1.maintainEmptyInvariant();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.google.common.collect.StandardTable$Row$2, reason: invalid class name */
        /* loaded from: classes7.dex */
        public final class AnonymousClass2 extends ForwardingMapEntry {
            public final /* synthetic */ Row this$1;
            public /* synthetic */ Map.Entry val$entry;

            @Override // com.google.common.collect.ForwardingObject
            public final Object delegate() {
                return this.val$entry;
            }

            @Override // java.util.Map.Entry
            public final boolean equals(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return com.google.common.base.Objects.equal(getKey(), entry.getKey()) && com.google.common.base.Objects.equal(getValue(), entry.getValue());
            }

            @Override // com.google.common.collect.ForwardingMapEntry, java.util.Map.Entry
            public Object setValue(Object obj) {
                obj.getClass();
                return super.setValue(obj);
            }
        }

        public Row(HashBasedTable hashBasedTable, Object obj) {
            this.this$0 = hashBasedTable;
            obj.getClass();
            this.rowKey = obj;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final void clear() {
            updateBackingRowMapField();
            Map map = this.backingRowMap;
            if (map != null) {
                map.clear();
            }
            maintainEmptyInvariant();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean containsKey(Object obj) {
            Map map;
            boolean zContainsKey;
            updateBackingRowMapField();
            if (obj != null && (map = this.backingRowMap) != null) {
                try {
                    zContainsKey = map.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    zContainsKey = false;
                }
                if (zContainsKey) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Set entrySet() {
            return new Maps.KeySet(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object get(Object obj) {
            Map map;
            updateBackingRowMapField();
            if (obj != null && (map = this.backingRowMap) != null) {
                try {
                    return map.get(obj);
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return null;
        }

        public final void maintainEmptyInvariant() {
            updateBackingRowMapField();
            Map map = this.backingRowMap;
            if (map == null || !map.isEmpty()) {
                return;
            }
            this.this$0.backingMap.remove(this.rowKey);
            this.backingRowMap = null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object put(Object obj, Object obj2) {
            obj.getClass();
            obj2.getClass();
            Map map = this.backingRowMap;
            return (map == null || map.isEmpty()) ? this.this$0.put(this.rowKey, obj, obj2) : this.backingRowMap.put(obj, obj2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object remove(Object obj) {
            updateBackingRowMapField();
            Map map = this.backingRowMap;
            Object objRemove = null;
            if (map == null) {
                return null;
            }
            map.getClass();
            try {
                objRemove = map.remove(obj);
            } catch (ClassCastException | NullPointerException unused) {
            }
            maintainEmptyInvariant();
            return objRemove;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int size() {
            updateBackingRowMapField();
            Map map = this.backingRowMap;
            if (map == null) {
                return 0;
            }
            return map.size();
        }

        public final void updateBackingRowMapField() {
            Map map = this.backingRowMap;
            if (map == null || (map.isEmpty() && this.this$0.backingMap.containsKey(this.rowKey))) {
                this.backingRowMap = this.this$0.backingMap.get(this.rowKey);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class RowMap extends AbstractMap {
        public transient EntrySet entrySet;
        public transient Maps.KeySet keySet;
        public final /* synthetic */ HashBasedTable this$0;
        public transient Maps.Values values;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class EntrySet extends Sets$ImprovedAbstractSet {
            public final /* synthetic */ HashBasedTable this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.google.common.collect.StandardTable$RowMap$EntrySet$1, reason: invalid class name */
            /* loaded from: classes.dex */
            public final class AnonymousClass1 implements Function {
                public /* synthetic */ EntrySet this$2;

                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return new Row(RowMap.this.this$0, obj);
                }
            }

            public EntrySet() {
                this.this$0 = RowMap.this.this$0;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final void clear() {
                this.this$0.backingMap.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean contains(Object obj) {
                boolean zContains;
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry.getKey() != null && (entry.getValue() instanceof Map)) {
                        Set<Map.Entry<R, Map<C, V>>> setEntrySet = RowMap.this.this$0.backingMap.entrySet();
                        setEntrySet.getClass();
                        try {
                            zContains = setEntrySet.contains(entry);
                        } catch (ClassCastException | NullPointerException unused) {
                            zContains = false;
                        }
                        if (zContains) {
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean isEmpty() {
                return this.this$0.backingMap.isEmpty();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public final Iterator iterator() {
                Set<R> setKeySet = RowMap.this.this$0.backingMap.keySet();
                final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$2 = this;
                VarHandle.storeStoreFence();
                return new TransformedIterator(setKeySet.iterator()) { // from class: com.google.common.collect.Maps.3
                    @Override // com.google.common.collect.TransformedIterator
                    public final Object transform(Object obj) {
                        return new ImmutableEntry(obj, anonymousClass1.apply(obj));
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean remove(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() != null && (entry.getValue() instanceof Map) && RowMap.this.this$0.backingMap.entrySet().remove(entry);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final int size() {
                return RowMap.this.this$0.backingMap.size();
            }
        }

        public RowMap(HashBasedTable hashBasedTable) {
            this.this$0 = hashBasedTable;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean containsKey(Object obj) {
            boolean zContainsKey;
            HashBasedTable hashBasedTable = this.this$0;
            if (obj == null) {
                return false;
            }
            Map<R, Map<C, V>> map = hashBasedTable.backingMap;
            map.getClass();
            try {
                zContainsKey = map.containsKey(obj);
            } catch (ClassCastException | NullPointerException unused) {
                zContainsKey = false;
            }
            return zContainsKey;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Set entrySet() {
            EntrySet entrySet = this.entrySet;
            if (entrySet != null) {
                return entrySet;
            }
            EntrySet entrySet2 = new EntrySet();
            this.entrySet = entrySet2;
            return entrySet2;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object get(Object obj) {
            boolean zContainsKey;
            HashBasedTable hashBasedTable = this.this$0;
            if (obj == null) {
                return null;
            }
            Map<R, Map<C, V>> map = hashBasedTable.backingMap;
            map.getClass();
            try {
                zContainsKey = map.containsKey(obj);
            } catch (ClassCastException | NullPointerException unused) {
                zContainsKey = false;
            }
            if (!zContainsKey) {
                return null;
            }
            HashBasedTable hashBasedTable2 = this.this$0;
            Objects.requireNonNull(obj);
            return new Row(hashBasedTable2, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Set keySet() {
            Maps.KeySet keySet = this.keySet;
            if (keySet != null) {
                return keySet;
            }
            Maps.KeySet keySet2 = new Maps.KeySet(this);
            this.keySet = keySet2;
            return keySet2;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object remove(Object obj) {
            if (obj == null) {
                return null;
            }
            return this.this$0.backingMap.remove(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Collection values() {
            Maps.Values values = this.values;
            if (values != null) {
                return values;
            }
            Maps.Values values2 = new Maps.Values(this);
            this.values = values2;
            return values2;
        }
    }

    public StandardTable(Map map, Supplier supplier) {
        this.backingMap = map;
        this.factory = supplier;
    }
}
