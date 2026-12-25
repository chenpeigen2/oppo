package androidx.datastore.preferences.protobuf;

import java.lang.invoke.VarHandle;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SmallSortedMap extends AbstractMap {
    public static final /* synthetic */ int $r8$clinit = 0;
    public Object[] entries;
    public int entriesSize;
    public boolean isImmutable;
    public volatile EntrySet lazyEntrySet;
    public Map overflowEntries;
    public Map overflowEntriesDescending;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.preferences.protobuf.SmallSortedMap$1, reason: invalid class name */
    public final class AnonymousClass1 extends SmallSortedMap {
        public AnonymousClass1() {
            Map map = Collections.EMPTY_MAP;
            this.overflowEntries = map;
            this.overflowEntriesDescending = map;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return put((Comparable) obj, obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EntryIterator implements Iterator {
        public Iterator lazyOverflowIterator;
        public boolean nextCalledBeforeRemove;
        public int pos;
        public /* synthetic */ SmallSortedMap this$0;

        private Iterator<Map.Entry<Comparable<Object>, Object>> getOverflowIterator() {
            if (this.lazyOverflowIterator == null) {
                this.lazyOverflowIterator = this.this$0.overflowEntries.entrySet().iterator();
            }
            return this.lazyOverflowIterator;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i = this.pos + 1;
            SmallSortedMap smallSortedMap = this.this$0;
            return i < smallSortedMap.entriesSize || (!smallSortedMap.overflowEntries.isEmpty() && getOverflowIterator().hasNext());
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.nextCalledBeforeRemove = true;
            int i = this.pos + 1;
            this.pos = i;
            SmallSortedMap smallSortedMap = this.this$0;
            return i < smallSortedMap.entriesSize ? (Entry) smallSortedMap.entries[i] : getOverflowIterator().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.nextCalledBeforeRemove) {
                Path$$ExternalSyntheticBUOutline0.m$1("remove() was called before next()");
                return;
            }
            this.nextCalledBeforeRemove = false;
            SmallSortedMap smallSortedMap = this.this$0;
            int i = SmallSortedMap.$r8$clinit;
            smallSortedMap.checkMutable();
            int i2 = this.pos;
            SmallSortedMap smallSortedMap2 = this.this$0;
            if (i2 >= smallSortedMap2.entriesSize) {
                getOverflowIterator().remove();
            } else {
                this.pos = i2 - 1;
                smallSortedMap2.removeArrayEntryAt(i2);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class EntrySet extends AbstractSet {
        public EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (contains(entry)) {
                return false;
            }
            SmallSortedMap.this.put((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            SmallSortedMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = SmallSortedMap.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            SmallSortedMap smallSortedMap = SmallSortedMap.this;
            EntryIterator entryIterator = new EntryIterator();
            entryIterator.this$0 = smallSortedMap;
            entryIterator.pos = -1;
            VarHandle.storeStoreFence();
            return entryIterator;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            SmallSortedMap.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return SmallSortedMap.this.size();
        }
    }

    private SortedMap<Comparable<Object>, Object> getOverflowEntriesMutable() {
        checkMutable();
        if (this.overflowEntries.isEmpty() && !(this.overflowEntries instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.overflowEntries = treeMap;
            this.overflowEntriesDescending = treeMap.descendingMap();
        }
        return (SortedMap) this.overflowEntries;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int binarySearchInArray(java.lang.Comparable r5) {
        /*
            r4 = this;
            int r0 = r4.entriesSize
            int r1 = r0 + (-1)
            if (r1 < 0) goto L1d
            java.lang.Object[] r2 = r4.entries
            r2 = r2[r1]
            androidx.datastore.preferences.protobuf.SmallSortedMap$Entry r2 = (androidx.datastore.preferences.protobuf.SmallSortedMap.Entry) r2
            java.lang.Comparable r2 = r2.getKey()
            int r2 = r5.compareTo(r2)
            if (r2 <= 0) goto L1a
            int r0 = r0 + 1
        L18:
            int r4 = -r0
            return r4
        L1a:
            if (r2 != 0) goto L1d
            return r1
        L1d:
            r0 = 0
        L1e:
            if (r0 > r1) goto L3f
            int r2 = r0 + r1
            int r2 = r2 / 2
            java.lang.Object[] r3 = r4.entries
            r3 = r3[r2]
            androidx.datastore.preferences.protobuf.SmallSortedMap$Entry r3 = (androidx.datastore.preferences.protobuf.SmallSortedMap.Entry) r3
            java.lang.Comparable r3 = r3.getKey()
            int r3 = r5.compareTo(r3)
            if (r3 >= 0) goto L38
            int r2 = r2 + (-1)
            r1 = r2
            goto L1e
        L38:
            if (r3 <= 0) goto L3e
            int r2 = r2 + 1
            r0 = r2
            goto L1e
        L3e:
            return r2
        L3f:
            int r0 = r0 + 1
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.SmallSortedMap.binarySearchInArray(java.lang.Comparable):int");
    }

    public final void checkMutable() {
        if (this.isImmutable) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        checkMutable();
        if (this.entriesSize != 0) {
            this.entries = null;
            this.entriesSize = 0;
        }
        if (this.overflowEntries.isEmpty()) {
            return;
        }
        this.overflowEntries.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return binarySearchInArray(comparable) >= 0 || this.overflowEntries.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.lazyEntrySet == null) {
            this.lazyEntrySet = new EntrySet();
        }
        return this.lazyEntrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmallSortedMap)) {
            return super.equals(obj);
        }
        SmallSortedMap smallSortedMap = (SmallSortedMap) obj;
        int size = size();
        if (size == smallSortedMap.size()) {
            int numArrayEntries = getNumArrayEntries();
            if (numArrayEntries != smallSortedMap.getNumArrayEntries()) {
                return ((AbstractSet) entrySet()).equals(smallSortedMap.entrySet());
            }
            for (int i = 0; i < numArrayEntries; i++) {
                if (getArrayEntryAt(i).equals(smallSortedMap.getArrayEntryAt(i))) {
                }
            }
            if (numArrayEntries != size) {
                return this.overflowEntries.equals(smallSortedMap.overflowEntries);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iBinarySearchInArray = binarySearchInArray(comparable);
        return iBinarySearchInArray >= 0 ? ((Entry) this.entries[iBinarySearchInArray]).getValue() : this.overflowEntries.get(comparable);
    }

    public final Entry getArrayEntryAt(int i) {
        if (i < this.entriesSize) {
            return (Entry) this.entries[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    public int getNumArrayEntries() {
        return this.entriesSize;
    }

    public int getNumOverflowEntries() {
        return this.overflowEntries.size();
    }

    public Iterable<Map.Entry<Comparable<Object>, Object>> getOverflowEntries() {
        return this.overflowEntries.isEmpty() ? Collections.EMPTY_SET : this.overflowEntries.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int numArrayEntries = getNumArrayEntries();
        int iHashCode = 0;
        for (int i = 0; i < numArrayEntries; i++) {
            iHashCode += this.entries[i].hashCode();
        }
        return getNumOverflowEntries() > 0 ? this.overflowEntries.hashCode() + iHashCode : iHashCode;
    }

    public final Object put(Comparable comparable, Object obj) {
        checkMutable();
        int iBinarySearchInArray = binarySearchInArray(comparable);
        if (iBinarySearchInArray >= 0) {
            return ((Entry) this.entries[iBinarySearchInArray]).setValue(obj);
        }
        checkMutable();
        if (this.entries == null) {
            this.entries = new Object[16];
        }
        int i = -(iBinarySearchInArray + 1);
        if (i >= 16) {
            return getOverflowEntriesMutable().put(comparable, obj);
        }
        int i2 = this.entriesSize;
        if (i2 == 16) {
            Entry entry = (Entry) this.entries[15];
            this.entriesSize = i2 - 1;
            getOverflowEntriesMutable().put(entry.getKey(), entry.getValue());
        }
        Object[] objArr = this.entries;
        System.arraycopy(objArr, i, objArr, i + 1, (objArr.length - i) - 1);
        this.entries[i] = new Entry(comparable, obj);
        this.entriesSize++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        checkMutable();
        Comparable comparable = (Comparable) obj;
        int iBinarySearchInArray = binarySearchInArray(comparable);
        if (iBinarySearchInArray >= 0) {
            return removeArrayEntryAt(iBinarySearchInArray);
        }
        if (this.overflowEntries.isEmpty()) {
            return null;
        }
        return this.overflowEntries.remove(comparable);
    }

    public final Object removeArrayEntryAt(int i) {
        checkMutable();
        Object value = ((Entry) this.entries[i]).getValue();
        Object[] objArr = this.entries;
        System.arraycopy(objArr, i + 1, objArr, i, (this.entriesSize - i) - 1);
        this.entriesSize--;
        if (!this.overflowEntries.isEmpty()) {
            Iterator<Map.Entry<Comparable<Object>, Object>> it = getOverflowEntriesMutable().entrySet().iterator();
            Object[] objArr2 = this.entries;
            int i2 = this.entriesSize;
            Map.Entry<Comparable<Object>, Object> next = it.next();
            objArr2[i2] = new Entry(next.getKey(), next.getValue());
            this.entriesSize++;
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.overflowEntries.size() + this.entriesSize;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Entry implements Map.Entry, Comparable {
        public final Comparable key;
        public Object value;

        public Entry(Comparable comparable, Object obj) {
            this.key = comparable;
            this.value = obj;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return getKey().compareTo(((Entry) obj).getKey());
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj != this) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Comparable comparable = this.key;
                    Object key = entry.getKey();
                    if (comparable == null ? key == null : comparable.equals(key)) {
                        Object obj2 = this.value;
                        Object value = entry.getValue();
                        if (obj2 == null ? value == null : obj2.equals(value)) {
                        }
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            Comparable comparable = this.key;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.value;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            SmallSortedMap.this.checkMutable();
            Object obj2 = this.value;
            this.value = obj;
            return obj2;
        }

        public final String toString() {
            return this.key + "=" + this.value;
        }

        @Override // java.util.Map.Entry
        public Comparable<Object> getKey() {
            return this.key;
        }
    }
}
