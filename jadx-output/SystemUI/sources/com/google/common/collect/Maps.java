package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.collect.StandardTable;
import java.lang.invoke.VarHandle;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class Maps {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.common.collect.Maps$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 extends TransformedIterator {
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Iterator it, int i) {
            super(it);
            this.$r8$classId = i;
        }

        @Override // com.google.common.collect.TransformedIterator
        public final Object transform(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    return ((Map.Entry) obj).getKey();
                default:
                    return ((Map.Entry) obj).getValue();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Values extends AbstractCollection {
        public final StandardTable.RowMap map;

        public Values(StandardTable.RowMap rowMap) {
            this.map = rowMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            this.map.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return this.map.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return this.map.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            return new AnonymousClass1(this.map.entrySet().iterator(), 1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry entry : this.map.entrySet()) {
                    if (Objects.equal(obj, entry.getValue())) {
                        this.map.remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean removeAll(Collection collection) {
            try {
                collection.getClass();
                return super.removeAll(collection);
            } catch (UnsupportedOperationException unused) {
                HashSet hashSet = new HashSet();
                for (Map.Entry entry : this.map.entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSet.add(entry.getKey());
                    }
                }
                return this.map.keySet().removeAll(hashSet);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean retainAll(Collection collection) {
            try {
                collection.getClass();
                return super.retainAll(collection);
            } catch (UnsupportedOperationException unused) {
                HashSet hashSet = new HashSet();
                for (Map.Entry entry : this.map.entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSet.add(entry.getKey());
                    }
                }
                return this.map.keySet().retainAll(hashSet);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return this.map.size();
        }
    }

    public static int capacity(int i) {
        if (i < 3) {
            CollectPreconditions.checkNonnegative(i, "expectedSize");
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) Math.ceil(i / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class KeySet extends Sets$ImprovedAbstractSet {
        public final /* synthetic */ int $r8$classId = 1;
        public final Object map;

        public KeySet(StandardTable.RowMap rowMap) {
            this.map = rowMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            switch (this.$r8$classId) {
                case 0:
                    ((StandardTable.RowMap) this.map).clear();
                    break;
                default:
                    ((StandardTable.Row) this.map).clear();
                    break;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Object obj2;
            switch (this.$r8$classId) {
                case 0:
                    return ((StandardTable.RowMap) this.map).this$0.containsRow(obj);
                default:
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        Object key = entry.getKey();
                        try {
                            obj2 = ((StandardTable.Row) this.map).get(key);
                        } catch (ClassCastException | NullPointerException unused) {
                            obj2 = null;
                        }
                        if (Objects.equal(obj2, entry.getValue()) && (obj2 != null || ((StandardTable.Row) this.map).containsKey(key))) {
                            return true;
                        }
                    }
                    return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            switch (this.$r8$classId) {
                case 0:
                    return ((StandardTable.RowMap) this.map).isEmpty();
                default:
                    return ((StandardTable.Row) this.map).isEmpty();
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            switch (this.$r8$classId) {
                case 0:
                    return new AnonymousClass1(((StandardTable.RowMap) this.map).entrySet().iterator(), 0);
                default:
                    StandardTable.Row row = (StandardTable.Row) this.map;
                    row.updateBackingRowMapField();
                    Map map = row.backingRowMap;
                    if (map == null) {
                        return Iterators$EmptyModifiableIterator.INSTANCE;
                    }
                    Iterator it = map.entrySet().iterator();
                    StandardTable.Row.AnonymousClass1 anonymousClass1 = new StandardTable.Row.AnonymousClass1();
                    anonymousClass1.this$1 = row;
                    anonymousClass1.val$iterator = it;
                    VarHandle.storeStoreFence();
                    return anonymousClass1;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    if (!((StandardTable.RowMap) this.map).this$0.containsRow(obj)) {
                        return false;
                    }
                    ((StandardTable.RowMap) this.map).remove(obj);
                    return true;
                default:
                    if (contains(obj) && (obj instanceof Map.Entry)) {
                        return ((StandardTable.Row) this.map).keySet().remove(((Map.Entry) obj).getKey());
                    }
                    return false;
            }
        }

        @Override // com.google.common.collect.Sets$ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            switch (this.$r8$classId) {
                case 1:
                    try {
                        collection.getClass();
                        return super.removeAll(collection);
                    } catch (UnsupportedOperationException unused) {
                        Iterator it = collection.iterator();
                        boolean zRemove = false;
                        while (it.hasNext()) {
                            zRemove |= this.remove(it.next());
                        }
                        return zRemove;
                    }
                default:
                    return super.removeAll(collection);
            }
        }

        @Override // com.google.common.collect.Sets$ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            switch (this.$r8$classId) {
                case 1:
                    try {
                        collection.getClass();
                        return super.retainAll(collection);
                    } catch (UnsupportedOperationException unused) {
                        HashSet hashSet = new HashSet(Maps.capacity(collection.size()));
                        for (Object obj : collection) {
                            if (this.contains(obj) && (obj instanceof Map.Entry)) {
                                hashSet.add(((Map.Entry) obj).getKey());
                            }
                        }
                        return ((StandardTable.Row) this.map).keySet().retainAll(hashSet);
                    }
                default:
                    return super.retainAll(collection);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            switch (this.$r8$classId) {
                case 0:
                    return ((StandardTable.RowMap) this.map).size();
                default:
                    return ((StandardTable.Row) this.map).size();
            }
        }

        public KeySet(StandardTable.Row row) {
            this.map = row;
        }
    }
}
