package androidx.lifecycle;

import androidx.collection.MutableScatterMap;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FastSafeIterableMap {
    private Entry head;
    private final MutableScatterMap map = new MutableScatterMap();
    private Entry tail;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Entry implements Map.Entry, KMappedMarker {
        public boolean isRemoved;
        public final Object key;
        private Entry next;
        private Entry prev;
        public final Object value;

        public Entry(Object obj, Object obj2) {
            this.key = obj;
            this.value = obj2;
        }

        public final Entry copy(Object obj, Object obj2) {
            return new Entry(obj, obj2);
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) obj;
            return Intrinsics.areEqual(this.key, entry.key) && Intrinsics.areEqual(this.value, entry.value);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.key;
        }

        public final Entry getNext() {
            return this.next;
        }

        public final Entry getPrev() {
            return this.prev;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            Object obj = this.key;
            int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
            Object obj2 = this.value;
            return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
        }

        public final void setNext(Entry entry) {
            this.next = entry;
        }

        public final void setPrev(Entry entry) {
            this.prev = entry;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public String toString() {
            return "Entry(key=" + this.key + ", value=" + this.value + ')';
        }
    }

    public final Map.Entry<Object, Object> ceil(Object obj) {
        Entry entry = (Entry) this.map.get(obj);
        if (entry != null) {
            return entry.getPrev();
        }
        return null;
    }

    public final boolean contains(Object obj) {
        return this.map.containsKey(obj);
    }

    public final Map.Entry<Object, Object> first() {
        Entry entry = this.head;
        if (entry != null) {
            return entry;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Collection is empty.");
        return null;
    }

    public final void forEachReversed(Function1 function1) {
        for (Entry prev = this.tail; prev != null; prev = prev.getPrev()) {
            if (!prev.isRemoved) {
                function1.invoke(prev);
            }
        }
    }

    public final void forEachWithAdditions(Function1 function1) {
        for (Entry next = this.head; next != null; next = next.getNext()) {
            if (!next.isRemoved) {
                function1.invoke(next);
            }
        }
    }

    public final Map.Entry<Object, Object> last() {
        Entry entry = this.tail;
        if (entry != null) {
            return entry;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Collection is empty.");
        return null;
    }

    public final Map.Entry<Object, Object> lastOrNull() {
        return this.tail;
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Entry entry = (Entry) this.map.get(obj);
        if (entry != null) {
            return entry.getValue();
        }
        Entry entry2 = new Entry(obj, obj2);
        this.map.set(obj, entry2);
        Entry entry3 = this.tail;
        if (entry3 == null) {
            this.head = entry2;
            this.tail = entry2;
            return null;
        }
        if (entry3 != null) {
            entry3.setNext(entry2);
        }
        entry2.setPrev(this.tail);
        this.tail = entry2;
        return null;
    }

    public final Object remove(Object obj) {
        Entry entry = (Entry) this.map.remove(obj);
        if (entry == null) {
            return null;
        }
        if (entry.getPrev() == null) {
            this.head = entry.getNext();
        } else {
            Entry prev = entry.getPrev();
            if (prev != null) {
                prev.setNext(entry.getNext());
            }
        }
        if (entry.getNext() == null) {
            this.tail = entry.getPrev();
        } else {
            Entry next = entry.getNext();
            if (next != null) {
                next.setPrev(entry.getPrev());
            }
        }
        entry.isRemoved = true;
        return entry.getValue();
    }

    public final int size() {
        return this.map.getSize();
    }
}
