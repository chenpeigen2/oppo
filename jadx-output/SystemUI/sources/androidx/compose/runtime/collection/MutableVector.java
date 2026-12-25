package androidx.compose.runtime.collection;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.KotlinNothingValueException;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MutableVector implements RandomAccess {
    public Object[] content;
    private List<Object> list;
    public int size;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class VectorListIterator implements ListIterator, KMappedMarker {
        public int index;
        private final List<Object> list;

        public VectorListIterator(List<Object> list, int i) {
            this.list = list;
            this.index = i;
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            this.list.add(this.index, obj);
            this.index++;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.index < this.list.size();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.index > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            List<Object> list = this.list;
            int i = this.index;
            this.index = i + 1;
            return list.get(i);
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.index;
        }

        @Override // java.util.ListIterator
        public final Object previous() {
            int i = this.index - 1;
            this.index = i;
            return this.list.get(i);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.index - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            int i = this.index - 1;
            this.index = i;
            this.list.remove(i);
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            this.list.set(this.index, obj);
        }
    }

    public MutableVector(Object[] objArr, int i) {
        this.content = objArr;
        this.size = i;
    }

    public static /* synthetic */ void getContent$annotations() {
    }

    public final void add(int i, Object obj) {
        int i2 = this.size + 1;
        if (this.content.length < i2) {
            resizeStorage(i2);
        }
        Object[] objArr = this.content;
        int i3 = this.size;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + 1, i3 - i);
        }
        objArr[i] = obj;
        this.size++;
    }

    public final boolean addAll(int i, Collection<Object> collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i3 = this.size + size;
        if (this.content.length < i3) {
            resizeStorage(i3);
        }
        Object[] objArr = this.content;
        int i4 = this.size;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + size, i4 - i);
        }
        for (Object obj : collection) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            objArr[i2 + i] = obj;
            i2 = i5;
        }
        this.size += size;
        return true;
    }

    public final boolean any(Function1 function1) {
        Object[] objArr = this.content;
        int size = getSize();
        for (int i = 0; i < size; i++) {
            if (((Boolean) function1.invoke(objArr[i])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final List<Object> asMutableList() {
        List<Object> list = this.list;
        if (list != null) {
            return list;
        }
        MutableVectorList mutableVectorList = new MutableVectorList(this);
        this.list = mutableVectorList;
        return mutableVectorList;
    }

    public final void clear() {
        Object[] objArr = this.content;
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.size = 0;
    }

    public final boolean contains(Object obj) {
        int size = getSize() - 1;
        if (size >= 0) {
            for (int i = 0; !Intrinsics.areEqual(this.content[i], obj); i++) {
                if (i != size) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean containsAll(MutableVector mutableVector) {
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, mutableVector.getSize());
        int first = intRangeUntil.getFirst();
        int last = intRangeUntil.getLast();
        if (first > last) {
            return true;
        }
        while (contains(mutableVector.content[first])) {
            if (first == last) {
                return true;
            }
            first++;
        }
        return false;
    }

    public final boolean contentEquals(MutableVector mutableVector) {
        if (mutableVector.size != this.size) {
            return false;
        }
        int size = getSize() - 1;
        if (size >= 0) {
            for (int i = 0; Intrinsics.areEqual(mutableVector.content[i], this.content[i]); i++) {
                if (i != size) {
                }
            }
            return false;
        }
        return true;
    }

    public final Object first(Function1 function1) {
        Object[] objArr = this.content;
        int size = getSize();
        for (int i = 0; i < size; i++) {
            Object obj = objArr[i];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                return obj;
            }
        }
        throwNoSuchElementException("MutableVector contains no element matching the predicate.");
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    public final Object firstOrNull(Function1 function1) {
        Object[] objArr = this.content;
        int size = getSize();
        for (int i = 0; i < size; i++) {
            Object obj = objArr[i];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                return obj;
            }
        }
        return null;
    }

    public final <R> R fold(R r, Function2 function2) {
        Object[] objArr = this.content;
        int size = getSize();
        for (int i = 0; i < size; i++) {
            r = (R) function2.invoke(r, objArr[i]);
        }
        return r;
    }

    public final <R> R foldIndexed(R r, Function3 function3) {
        Object[] objArr = this.content;
        int size = getSize();
        for (int i = 0; i < size; i++) {
            r = (R) function3.invoke(Integer.valueOf(i), r, objArr[i]);
        }
        return r;
    }

    public final <R> R foldRight(R r, Function2 function2) {
        int size = getSize() - 1;
        Object[] objArr = this.content;
        if (size >= objArr.length) {
            return r;
        }
        while (size >= 0) {
            r = (R) function2.invoke(objArr[size], r);
            size--;
        }
        return r;
    }

    public final <R> R foldRightIndexed(R r, Function3 function3) {
        int size = getSize() - 1;
        Object[] objArr = this.content;
        if (size >= objArr.length) {
            return r;
        }
        while (size >= 0) {
            r = (R) function3.invoke(Integer.valueOf(size), objArr[size], r);
            size--;
        }
        return r;
    }

    public final void forEach(Function1 function1) {
        Object[] objArr = this.content;
        int size = getSize();
        for (int i = 0; i < size; i++) {
            function1.invoke(objArr[i]);
        }
    }

    public final void forEachIndexed(Function2 function2) {
        Object[] objArr = this.content;
        int size = getSize();
        for (int i = 0; i < size; i++) {
            function2.invoke(Integer.valueOf(i), objArr[i]);
        }
    }

    public final void forEachReversed(Function1 function1) {
        int size = getSize() - 1;
        Object[] objArr = this.content;
        if (size >= objArr.length) {
            return;
        }
        while (size >= 0) {
            function1.invoke(objArr[size]);
            size--;
        }
    }

    public final void forEachReversedIndexed(Function2 function2) {
        int size = getSize() - 1;
        Object[] objArr = this.content;
        if (size >= objArr.length) {
            return;
        }
        while (size >= 0) {
            function2.invoke(Integer.valueOf(size), objArr[size]);
            size--;
        }
    }

    public final Object[] getContent() {
        return this.content;
    }

    public final IntRange getIndices() {
        return RangesKt___RangesKt.until(0, getSize());
    }

    public final int getLastIndex() {
        return getSize() - 1;
    }

    public final int getSize() {
        return this.size;
    }

    public final int indexOf(Object obj) {
        Object[] objArr = this.content;
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (Intrinsics.areEqual(obj, objArr[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public final int indexOfFirst(Function1 function1) {
        Object[] objArr = this.content;
        int size = getSize();
        for (int i = 0; i < size; i++) {
            if (((Boolean) function1.invoke(objArr[i])).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public final int indexOfLast(Function1 function1) {
        int size = getSize() - 1;
        Object[] objArr = this.content;
        if (size >= objArr.length) {
            return -1;
        }
        while (size >= 0) {
            if (((Boolean) function1.invoke(objArr[size])).booleanValue()) {
                return size;
            }
            size--;
        }
        return -1;
    }

    public final Object last(Function1 function1) {
        Object[] objArr = this.content;
        for (int size = getSize() - 1; size >= 0; size--) {
            Object obj = objArr[size];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                return obj;
            }
        }
        throwNoSuchElementException("MutableVector contains no element matching the predicate.");
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    public final Object lastOrNull(Function1 function1) {
        Object[] objArr = this.content;
        for (int size = getSize() - 1; size >= 0; size--) {
            Object obj = objArr[size];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                return obj;
            }
        }
        return null;
    }

    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    public final boolean removeAll(Collection<Object> collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int i = this.size;
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i != this.size;
    }

    public final Object removeAt(int i) {
        Object[] objArr = this.content;
        Object obj = objArr[i];
        if (i != getSize() - 1) {
            int i2 = i + 1;
            System.arraycopy(objArr, i2, objArr, i, this.size - i2);
        }
        int i3 = this.size - 1;
        this.size = i3;
        objArr[i3] = null;
        return obj;
    }

    public final void removeIf(Function1 function1) {
        int size = getSize();
        int i = 0;
        int i2 = 0;
        while (true) {
            Object[] objArr = this.content;
            if (i >= size) {
                int i3 = size - i2;
                ArraysKt___ArraysJvmKt.fill(objArr, (Object) null, i3, size);
                setSize(i3);
                return;
            } else {
                if (((Boolean) function1.invoke(objArr[i])).booleanValue()) {
                    i2++;
                } else if (i2 > 0) {
                    Object[] objArr2 = this.content;
                    objArr2[i - i2] = objArr2[i];
                }
                i++;
            }
        }
    }

    public final void removeRange(int i, int i2) {
        if (i2 > i) {
            int i3 = this.size;
            if (i2 < i3) {
                Object[] objArr = this.content;
                System.arraycopy(objArr, i2, objArr, i, i3 - i2);
            }
            int i4 = this.size - (i2 - i);
            int size = getSize() - 1;
            if (i4 <= size) {
                int i5 = i4;
                while (true) {
                    this.content[i5] = null;
                    if (i5 == size) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            this.size = i4;
        }
    }

    public final void resizeStorage(int i) {
        Object[] objArr = this.content;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, length * 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.content = objArr2;
    }

    public final boolean retainAll(Collection<Object> collection) {
        int i = this.size;
        for (int size = getSize() - 1; -1 < size; size--) {
            if (!collection.contains(this.content[size])) {
                removeAt(size);
            }
        }
        return i != this.size;
    }

    public final boolean reversedAny(Function1 function1) {
        Object[] objArr = this.content;
        for (int size = getSize() - 1; size >= 0; size--) {
            if (((Boolean) function1.invoke(objArr[size])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final Object set(int i, Object obj) {
        Object[] objArr = this.content;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final void setSize(int i) {
        this.size = i;
    }

    public final void sortWith(Comparator<Object> comparator) {
        ArraysKt___ArraysJvmKt.sortWith(this.content, comparator, 0, this.size);
    }

    public final int sumBy(Function1 function1) {
        Object[] objArr = this.content;
        int iIntValue = 0;
        for (int i = 0; i < getSize(); i++) {
            iIntValue += ((Number) function1.invoke(objArr[i])).intValue();
        }
        return iIntValue;
    }

    public final Void throwNoSuchElementException() {
        throwNoSuchElementException("MutableVector is empty.");
        throw new KotlinNothingValueException();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MutableVectorList implements List, KMutableList {
        private final MutableVector vector;

        public MutableVectorList(MutableVector mutableVector) {
            this.vector = mutableVector;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(Object obj) {
            this.vector.add(obj);
            return true;
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection<Object> collection) {
            return this.vector.addAll(i, collection);
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
            this.vector.clear();
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object obj) {
            return this.vector.contains(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return this.vector.containsAll(collection);
        }

        @Override // java.util.List
        public final Object get(int i) {
            MutableVectorKt.checkIndex(this, i);
            return this.vector.content[i];
        }

        public int getSize() {
            return this.vector.getSize();
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            return this.vector.indexOf(obj);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.vector.getSize() == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return new VectorListIterator(this, 0);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            MutableVector mutableVector = this.vector;
            Object[] objArr = mutableVector.content;
            for (int i = mutableVector.size - 1; i >= 0; i--) {
                if (Intrinsics.areEqual(obj, objArr[i])) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.List
        public ListIterator<Object> listIterator() {
            return new VectorListIterator(this, 0);
        }

        @Override // java.util.List
        public final Object remove(int i) {
            MutableVectorKt.checkIndex(this, i);
            return this.vector.removeAt(i);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return this.vector.removeAll(collection);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return this.vector.retainAll(collection);
        }

        @Override // java.util.List
        public final Object set(int i, Object obj) {
            MutableVectorKt.checkIndex(this, i);
            return this.vector.set(i, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.List
        public List<Object> subList(int i, int i2) {
            MutableVectorKt.checkSubIndex(this, i, i2);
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
        public final void add(int i, Object obj) {
            this.vector.add(i, obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection<Object> collection) {
            return this.vector.addAll(collection);
        }

        @Override // java.util.List
        public ListIterator<Object> listIterator(int i) {
            return new VectorListIterator(this, i);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object obj) {
            return this.vector.remove(obj);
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
            int size = collection.size();
            this.end += size;
            return size > 0;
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
            MutableVectorKt.checkIndex(this, i);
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
            return new VectorListIterator(this, 0);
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
            return new VectorListIterator(this, 0);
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
            MutableVectorKt.checkIndex(this, i);
            return this.list.set(i + this.start, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.List
        public List<Object> subList(int i, int i2) {
            MutableVectorKt.checkSubIndex(this, i, i2);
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
            return new VectorListIterator(this, i);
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
            int size = collection.size();
            this.end += size;
            return size > 0;
        }

        @Override // java.util.List
        public final Object remove(int i) {
            MutableVectorKt.checkIndex(this, i);
            this.end--;
            return this.list.remove(i + this.start);
        }
    }

    public final Void throwNoSuchElementException(String str) {
        throw new NoSuchElementException(str);
    }

    public final Object firstOrNull() {
        if (getSize() == 0) {
            return null;
        }
        return this.content[0];
    }

    public final Object lastOrNull() {
        if (getSize() == 0) {
            return null;
        }
        return this.content[getSize() - 1];
    }

    public final void add(Object obj) {
        int i = this.size + 1;
        if (this.content.length < i) {
            resizeStorage(i);
        }
        Object[] objArr = this.content;
        int i2 = this.size;
        objArr[i2] = obj;
        this.size = i2 + 1;
    }

    public final boolean containsAll(Collection<Object> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean removeAll(MutableVector mutableVector) {
        int i = this.size;
        int size = mutableVector.getSize() - 1;
        if (size >= 0) {
            int i2 = 0;
            while (true) {
                remove(mutableVector.content[i2]);
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return i != this.size;
    }

    public final Object last() {
        if (getSize() != 0) {
            return this.content[getSize() - 1];
        }
        throwNoSuchElementException("MutableVector is empty.");
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    public final boolean containsAll(List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!contains(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final boolean removeAll(List<Object> list) {
        int i = this.size;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            remove(list.get(i2));
        }
        return i != this.size;
    }

    public final boolean addAll(int i, MutableVector mutableVector) {
        int i2 = mutableVector.size;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.size + i2;
        if (this.content.length < i3) {
            resizeStorage(i3);
        }
        Object[] objArr = this.content;
        int i4 = this.size;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + i2, i4 - i);
        }
        System.arraycopy(mutableVector.content, 0, objArr, i, i2);
        this.size += i2;
        return true;
    }

    public final boolean addAll(List<Object> list) {
        return addAll(getSize(), list);
    }

    public final boolean addAll(MutableVector mutableVector) {
        return addAll(getSize(), mutableVector);
    }

    public final boolean addAll(Object[] objArr) {
        int length = objArr.length;
        if (length == 0) {
            return false;
        }
        int i = this.size + length;
        if (this.content.length < i) {
            resizeStorage(i);
        }
        System.arraycopy(objArr, 0, this.content, this.size, length);
        this.size += length;
        return true;
    }

    public final boolean addAll(int i, List<Object> list) {
        if (list.isEmpty()) {
            return false;
        }
        int size = list.size();
        int i2 = this.size + size;
        if (this.content.length < i2) {
            resizeStorage(i2);
        }
        Object[] objArr = this.content;
        int i3 = this.size;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + size, i3 - i);
        }
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            objArr[i + i4] = list.get(i4);
        }
        this.size += size;
        return true;
    }

    public final boolean addAll(Collection<Object> collection) {
        return addAll(this.size, collection);
    }
}
