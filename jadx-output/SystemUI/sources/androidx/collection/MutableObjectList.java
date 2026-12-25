package androidx.collection;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.internal.RuntimeHelpersKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MutableObjectList extends ObjectList {
    private ObjectListMutableList list;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class MutableObjectListIterator implements ListIterator, KMappedMarker {
        private final List<Object> list;
        public int prevIndex;

        public MutableObjectListIterator(List<Object> list, int i) {
            this.list = list;
            this.prevIndex = i - 1;
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            List<Object> list = this.list;
            int i = this.prevIndex + 1;
            this.prevIndex = i;
            list.add(i, obj);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.prevIndex < this.list.size() - 1;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.prevIndex >= 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            List<Object> list = this.list;
            int i = this.prevIndex + 1;
            this.prevIndex = i;
            return list.get(i);
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.prevIndex + 1;
        }

        @Override // java.util.ListIterator
        public final Object previous() {
            List<Object> list = this.list;
            int i = this.prevIndex;
            this.prevIndex = i - 1;
            return list.get(i);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.prevIndex;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            this.list.remove(this.prevIndex);
            this.prevIndex--;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            this.list.set(this.prevIndex, obj);
        }
    }

    public MutableObjectList(int i) {
        this.content = i == 0 ? ObjectListKt.EmptyArray : new Object[i];
    }

    public final void add(Object obj) {
        int i = this._size + 1;
        Object[] objArr = this.content;
        if (objArr.length < i) {
            resizeStorage(i, objArr);
        }
        Object[] objArr2 = this.content;
        int i2 = this._size;
        objArr2[i2] = obj;
        this._size = i2 + 1;
    }

    public final boolean addAll(int i, Collection<Object> collection) {
        if (i < 0 || i > this._size) {
            throwIndexOutOfBoundsInclusiveException(i);
        }
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size() + this._size;
        Object[] objArr = this.content;
        if (objArr.length < size) {
            resizeStorage(size, objArr);
        }
        Object[] objArr2 = this.content;
        if (i != this._size) {
            ArraysKt___ArraysJvmKt.copyInto(objArr2, objArr2, collection.size() + i, i, this._size);
        }
        for (Object obj : collection) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            objArr2[i2 + i] = obj;
            i2 = i3;
        }
        this._size = collection.size() + this._size;
        return true;
    }

    @Override // androidx.collection.ObjectList
    public List<Object> asList() {
        return asMutableList();
    }

    public final List<Object> asMutableList() {
        ObjectListMutableList objectListMutableList = this.list;
        if (objectListMutableList != null) {
            return objectListMutableList;
        }
        ObjectListMutableList objectListMutableList2 = new ObjectListMutableList(this);
        this.list = objectListMutableList2;
        return objectListMutableList2;
    }

    public final void clear() {
        ArraysKt___ArraysJvmKt.fill(this.content, (Object) null, 0, this._size);
        this._size = 0;
    }

    public final int getCapacity() {
        return this.content.length;
    }

    public final void minusAssign(ScatterSet scatterSet) {
        Object[] objArr = scatterSet.elements;
        long[] jArr = scatterSet.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        remove(objArr[(i << 3) + i3]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void plusAssign(ScatterSet scatterSet) {
        if (scatterSet.isEmpty()) {
            return;
        }
        int size = scatterSet.getSize() + this._size;
        Object[] objArr = this.content;
        if (objArr.length < size) {
            resizeStorage(size, objArr);
        }
        Object[] objArr2 = scatterSet.elements;
        long[] jArr = scatterSet.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        add(objArr2[(i << 3) + i3]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    public final boolean removeAll(Object[] objArr) {
        int i = this._size;
        for (Object obj : objArr) {
            remove(obj);
        }
        return i != this._size;
    }

    public final Object removeAt(int i) {
        if (i < 0 || i >= this._size) {
            throwIndexOutOfBoundsExclusiveException$collection(i);
        }
        Object[] objArr = this.content;
        Object obj = objArr[i];
        int i2 = this._size;
        if (i != i2 - 1) {
            ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i, i + 1, i2);
        }
        int i3 = this._size - 1;
        this._size = i3;
        objArr[i3] = null;
        return obj;
    }

    public final void removeIf(Function1 function1) {
        int i = this._size;
        Object[] objArr = this.content;
        int i2 = 0;
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, i);
        int first = intRangeUntil.getFirst();
        int last = intRangeUntil.getLast();
        if (first <= last) {
            while (true) {
                objArr[first - i2] = objArr[first];
                if (((Boolean) function1.invoke(objArr[first])).booleanValue()) {
                    i2++;
                }
                if (first == last) {
                    break;
                } else {
                    first++;
                }
            }
        }
        ArraysKt___ArraysJvmKt.fill(objArr, (Object) null, i - i2, i);
        this._size -= i2;
    }

    public final void removeRange(int i, int i2) {
        int i3;
        if (i < 0 || i > (i3 = this._size) || i2 < 0 || i2 > i3) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Start (", i, i2, ") and end (", ") must be in 0..");
            sbM.append(this._size);
            RuntimeHelpersKt.throwIndexOutOfBoundsException(sbM.toString());
        }
        if (i2 < i) {
            RuntimeHelpersKt.throwIllegalArgumentException("Start (" + i + ") is more than end (" + i2 + ')');
        }
        if (i2 != i) {
            int i4 = this._size;
            if (i2 < i4) {
                Object[] objArr = this.content;
                ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i, i2, i4);
            }
            int i5 = this._size;
            int i6 = i5 - (i2 - i);
            ArraysKt___ArraysJvmKt.fill(this.content, (Object) null, i6, i5);
            this._size = i6;
        }
    }

    public final void resizeStorage(int i, Object[] objArr) {
        int length = objArr.length;
        this.content = ArraysKt___ArraysJvmKt.copyInto(objArr, new Object[Math.max(i, (length * 3) / 2)], 0, 0, length);
    }

    public final boolean retainAll(Object[] objArr) {
        int i = this._size;
        Object[] objArr2 = this.content;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (ArraysKt___ArraysKt.indexOf(objArr, objArr2[i2]) < 0) {
                removeAt(i2);
            }
        }
        return i != this._size;
    }

    public final Object set(int i, Object obj) {
        if (i < 0 || i >= this._size) {
            throwIndexOutOfBoundsExclusiveException$collection(i);
        }
        Object[] objArr = this.content;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final void throwIndexOutOfBoundsInclusiveException(int i) {
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Index ", " must be in 0..");
        sbM.append(this._size);
        RuntimeHelpersKt.throwIndexOutOfBoundsException(sbM.toString());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class ObjectListMutableList implements List, KMutableList {
        private final MutableObjectList objectList;

        public ObjectListMutableList(MutableObjectList mutableObjectList) {
            this.objectList = mutableObjectList;
        }

        @Override // java.util.List
        public final void add(int i, Object obj) {
            MutableObjectList mutableObjectList = this.objectList;
            if (i < 0 || i > mutableObjectList._size) {
                mutableObjectList.throwIndexOutOfBoundsInclusiveException(i);
            }
            int i2 = mutableObjectList._size + 1;
            Object[] objArr = mutableObjectList.content;
            if (objArr.length < i2) {
                mutableObjectList.resizeStorage(i2, objArr);
            }
            Object[] objArr2 = mutableObjectList.content;
            int i3 = mutableObjectList._size;
            if (i != i3) {
                ArraysKt___ArraysJvmKt.copyInto(objArr2, objArr2, i + 1, i, i3);
            }
            objArr2[i] = obj;
            mutableObjectList._size++;
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection<Object> collection) {
            return this.objectList.addAll(collection);
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
            this.objectList.clear();
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object obj) {
            return this.objectList.contains(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return this.objectList.containsAll(collection);
        }

        @Override // java.util.List
        public final Object get(int i) {
            ObjectListKt.access$checkIndex(i, this);
            return this.objectList.get(i);
        }

        public int getSize() {
            return this.objectList.getSize();
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            return this.objectList.indexOf(obj);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.objectList.isEmpty();
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return new MutableObjectListIterator(this, 0);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            MutableObjectList mutableObjectList = this.objectList;
            Object[] objArr = mutableObjectList.content;
            int i = mutableObjectList._size;
            if (obj == null) {
                for (int i2 = i - 1; -1 < i2; i2--) {
                    if (objArr[i2] == null) {
                        return i2;
                    }
                }
            } else {
                for (int i3 = i - 1; -1 < i3; i3--) {
                    if (obj.equals(objArr[i3])) {
                        return i3;
                    }
                }
            }
            return -1;
        }

        @Override // java.util.List
        public ListIterator<Object> listIterator() {
            return new MutableObjectListIterator(this, 0);
        }

        @Override // java.util.List
        public final Object remove(int i) {
            ObjectListKt.access$checkIndex(i, this);
            return this.objectList.removeAt(i);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return this.objectList.removeAll(collection);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return this.objectList.retainAll((Collection<Object>) collection);
        }

        @Override // java.util.List
        public final Object set(int i, Object obj) {
            ObjectListKt.access$checkIndex(i, this);
            return this.objectList.set(i, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.List
        public List<Object> subList(int i, int i2) {
            ObjectListKt.access$checkSubIndex(i, i2, this);
            return new SubList(this, i, i2);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return CollectionToArray.toArray(this);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray(Object[] objArr) {
            return CollectionToArray.toArray(this, objArr);
        }

        @Override // java.util.List
        public ListIterator<Object> listIterator(int i) {
            return new MutableObjectListIterator(this, i);
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection<Object> collection) {
            return this.objectList.addAll(i, collection);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object obj) {
            return this.objectList.remove(obj);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(Object obj) {
            this.objectList.add(obj);
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class SubList implements List, KMutableList {
        public int end;
        private final List<Object> list;
        public final int start;

        public SubList(List<Object> list, int i, int i2) {
            this.list = list;
            this.start = i;
            this.end = i2;
        }

        @Override // java.util.List
        public final void add(int i, Object obj) {
            this.list.add(i + this.start, obj);
            this.end++;
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection<Object> collection) {
            this.list.addAll(i + this.start, collection);
            this.end = collection.size() + this.end;
            return collection.size() > 0;
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
            int i = this.end - 1;
            int i2 = this.start;
            if (i2 <= i) {
                while (true) {
                    this.list.remove(i);
                    if (i == i2) {
                        break;
                    } else {
                        i--;
                    }
                }
            }
            this.end = this.start;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object obj) {
            int i = this.end;
            for (int i2 = this.start; i2 < i; i2++) {
                if (Intrinsics.areEqual(this.list.get(i2), obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public final Object get(int i) {
            ObjectListKt.access$checkIndex(i, this);
            return this.list.get(i + this.start);
        }

        public int getSize() {
            return this.end - this.start;
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            int i = this.end;
            for (int i2 = this.start; i2 < i; i2++) {
                if (Intrinsics.areEqual(this.list.get(i2), obj)) {
                    return i2 - this.start;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.end == this.start;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return new MutableObjectListIterator(this, 0);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            int i = this.end - 1;
            int i2 = this.start;
            if (i2 > i) {
                return -1;
            }
            while (!Intrinsics.areEqual(this.list.get(i), obj)) {
                if (i == i2) {
                    return -1;
                }
                i--;
            }
            return i - this.start;
        }

        @Override // java.util.List
        public ListIterator<Object> listIterator() {
            return new MutableObjectListIterator(this, 0);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object obj) {
            int i = this.end;
            for (int i2 = this.start; i2 < i; i2++) {
                if (Intrinsics.areEqual(this.list.get(i2), obj)) {
                    this.list.remove(i2);
                    this.end--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int i = this.end;
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i != this.end;
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            int i = this.end;
            int i2 = i - 1;
            int i3 = this.start;
            if (i3 <= i2) {
                while (true) {
                    if (!collection.contains(this.list.get(i2))) {
                        this.list.remove(i2);
                        this.end--;
                    }
                    if (i2 == i3) {
                        break;
                    }
                    i2--;
                }
            }
            return i != this.end;
        }

        @Override // java.util.List
        public final Object set(int i, Object obj) {
            ObjectListKt.access$checkIndex(i, this);
            return this.list.set(i + this.start, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.List
        public List<Object> subList(int i, int i2) {
            ObjectListKt.access$checkSubIndex(i, i2, this);
            return new SubList(this, i, i2);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return CollectionToArray.toArray(this);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray(Object[] objArr) {
            return CollectionToArray.toArray(this, objArr);
        }

        @Override // java.util.List
        public ListIterator<Object> listIterator(int i) {
            return new MutableObjectListIterator(this, i);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(Object obj) {
            List<Object> list = this.list;
            int i = this.end;
            this.end = i + 1;
            list.add(i, obj);
            return true;
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection<Object> collection) {
            this.list.addAll(this.end, collection);
            this.end = collection.size() + this.end;
            return collection.size() > 0;
        }

        @Override // java.util.List
        public final Object remove(int i) {
            ObjectListKt.access$checkIndex(i, this);
            this.end--;
            return this.list.remove(i + this.start);
        }
    }

    public /* synthetic */ MutableObjectList() {
        this(16);
    }

    public final boolean removeAll(ObjectList objectList) {
        int i = this._size;
        minusAssign(objectList);
        return i != this._size;
    }

    public final boolean removeAll(ScatterSet scatterSet) {
        int i = this._size;
        minusAssign(scatterSet);
        return i != this._size;
    }

    public final boolean removeAll(List<Object> list) {
        int i = this._size;
        minusAssign(list);
        return i != this._size;
    }

    public final boolean removeAll(Iterable<Object> iterable) {
        int i = this._size;
        minusAssign(iterable);
        return i != this._size;
    }

    public final boolean retainAll(ObjectList objectList) {
        int i = this._size;
        Object[] objArr = this.content;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!objectList.contains(objArr[i2])) {
                removeAt(i2);
            }
        }
        return i != this._size;
    }

    public final boolean removeAll(Sequence sequence) {
        int i = this._size;
        minusAssign(sequence);
        return i != this._size;
    }

    public final boolean retainAll(Collection<Object> collection) {
        int i = this._size;
        Object[] objArr = this.content;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(objArr[i2])) {
                removeAt(i2);
            }
        }
        return i != this._size;
    }

    public final boolean retainAll(Iterable<Object> iterable) {
        int i = this._size;
        Object[] objArr = this.content;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!CollectionsKt___CollectionsKt.contains(iterable, objArr[i2])) {
                removeAt(i2);
            }
        }
        return i != this._size;
    }

    public final boolean retainAll(Sequence sequence) {
        int i = this._size;
        Object[] objArr = this.content;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!SequencesKt___SequencesKt.contains(sequence, objArr[i2])) {
                removeAt(i2);
            }
        }
        return i != this._size;
    }

    public final void minusAssign(Object[] objArr) {
        for (Object obj : objArr) {
            remove(obj);
        }
    }

    public final void minusAssign(ObjectList objectList) {
        Object[] objArr = objectList.content;
        int i = objectList._size;
        for (int i2 = 0; i2 < i; i2++) {
            remove(objArr[i2]);
        }
    }

    public final void minusAssign(List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            remove(list.get(i));
        }
    }

    public final void minusAssign(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    public final void minusAssign(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    public final void plusAssign(ObjectList objectList) {
        if (objectList.isEmpty()) {
            return;
        }
        int i = this._size + objectList._size;
        Object[] objArr = this.content;
        if (objArr.length < i) {
            resizeStorage(i, objArr);
        }
        ArraysKt___ArraysJvmKt.copyInto(objectList.content, this.content, this._size, 0, objectList._size);
        this._size += objectList._size;
    }

    public final boolean addAll(int i, Object[] objArr) {
        if (i < 0 || i > this._size) {
            throwIndexOutOfBoundsInclusiveException(i);
        }
        if (objArr.length == 0) {
            return false;
        }
        int length = this._size + objArr.length;
        Object[] objArr2 = this.content;
        if (objArr2.length < length) {
            resizeStorage(length, objArr2);
        }
        Object[] objArr3 = this.content;
        int i2 = this._size;
        if (i != i2) {
            ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr3, objArr.length + i, i, i2);
        }
        ArraysKt___ArraysJvmKt.copyInto$default(objArr, objArr3, i, 0, 0, 12);
        this._size += objArr.length;
        return true;
    }

    public final void plusAssign(Object[] objArr) {
        if (objArr.length == 0) {
            return;
        }
        int length = this._size + objArr.length;
        Object[] objArr2 = this.content;
        if (objArr2.length < length) {
            resizeStorage(length, objArr2);
        }
        ArraysKt___ArraysJvmKt.copyInto$default(objArr, this.content, this._size, 0, 0, 12);
        this._size += objArr.length;
    }

    public final boolean addAll(int i, ObjectList objectList) {
        if (i < 0 || i > this._size) {
            throwIndexOutOfBoundsInclusiveException(i);
        }
        if (objectList.isEmpty()) {
            return false;
        }
        int i2 = this._size + objectList._size;
        Object[] objArr = this.content;
        if (objArr.length < i2) {
            resizeStorage(i2, objArr);
        }
        Object[] objArr2 = this.content;
        int i3 = this._size;
        if (i != i3) {
            ArraysKt___ArraysJvmKt.copyInto(objArr2, objArr2, objectList._size + i, i, i3);
        }
        ArraysKt___ArraysJvmKt.copyInto(objectList.content, objArr2, i, 0, objectList._size);
        this._size += objectList._size;
        return true;
    }

    public final void plusAssign(List<Object> list) {
        if (list.isEmpty()) {
            return;
        }
        int i = this._size;
        int size = list.size() + i;
        Object[] objArr = this.content;
        if (objArr.length < size) {
            resizeStorage(size, objArr);
        }
        Object[] objArr2 = this.content;
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            objArr2[i2 + i] = list.get(i2);
        }
        this._size = list.size() + this._size;
    }

    public final boolean addAll(ObjectList objectList) {
        int i = this._size;
        plusAssign(objectList);
        return i != this._size;
    }

    public final void plusAssign(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public final void plusAssign(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public final boolean addAll(ScatterSet scatterSet) {
        int i = this._size;
        plusAssign(scatterSet);
        return i != this._size;
    }

    public final boolean addAll(Object[] objArr) {
        int i = this._size;
        plusAssign(objArr);
        return i != this._size;
    }

    public final boolean addAll(List<Object> list) {
        int i = this._size;
        plusAssign(list);
        return i != this._size;
    }

    public final boolean addAll(Iterable<Object> iterable) {
        int i = this._size;
        plusAssign(iterable);
        return i != this._size;
    }

    public final boolean addAll(Sequence sequence) {
        int i = this._size;
        plusAssign(sequence);
        return i != this._size;
    }
}
