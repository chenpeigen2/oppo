package kotlin.collections.builders;

import androidx.collection.ArraySet$$ExternalSyntheticBUOutline0;
import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.collections.AbstractList;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ListBuilder<E> extends AbstractMutableList implements List<E>, RandomAccess, Serializable {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final Companion Companion = new Companion();
    private static final ListBuilder Empty;
    private E[] backing;
    private boolean isReadOnly;
    private int length;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Itr implements ListIterator, KMappedMarker {
        public int expectedModCount;
        public int index;
        public int lastIndex = -1;
        private final ListBuilder<Object> list;

        public Itr(ListBuilder<Object> listBuilder, int i) {
            this.list = listBuilder;
            this.index = i;
            this.expectedModCount = ((AbstractList) listBuilder).modCount;
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            checkForComodification$6();
            ListBuilder<Object> listBuilder = this.list;
            int i = this.index;
            this.index = i + 1;
            listBuilder.add(i, obj);
            this.lastIndex = -1;
            this.expectedModCount = ((AbstractList) this.list).modCount;
        }

        public final void checkForComodification$6() {
            if (((AbstractList) this.list).modCount == this.expectedModCount) {
                return;
            }
            ArraySet$$ExternalSyntheticBUOutline0.m();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.index < ((ListBuilder) this.list).length;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.index > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            checkForComodification$6();
            if (this.index >= ((ListBuilder) this.list).length) {
                Regex$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            int i = this.index;
            this.index = i + 1;
            this.lastIndex = i;
            return ((ListBuilder) this.list).backing[this.lastIndex];
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.index;
        }

        @Override // java.util.ListIterator
        public final Object previous() {
            checkForComodification$6();
            int i = this.index;
            if (i <= 0) {
                Regex$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            int i2 = i - 1;
            this.index = i2;
            this.lastIndex = i2;
            return ((ListBuilder) this.list).backing[this.lastIndex];
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.index - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            checkForComodification$6();
            int i = this.lastIndex;
            if (i == -1) {
                Path$$ExternalSyntheticBUOutline0.m$1("Call next() or previous() before removing element from the iterator.");
                return;
            }
            this.list.removeAt(i);
            this.index = this.lastIndex;
            this.lastIndex = -1;
            this.expectedModCount = ((AbstractList) this.list).modCount;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            checkForComodification$6();
            int i = this.lastIndex;
            if (i != -1) {
                this.list.set(i, obj);
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("Call next() or previous() before replacing element from the iterator.");
            }
        }
    }

    static {
        ListBuilder listBuilder = new ListBuilder(0);
        listBuilder.isReadOnly = true;
        Empty = listBuilder;
    }

    public ListBuilder(int i) {
        this.backing = (E[]) ListBuilderKt.arrayOfUninitializedElements(i);
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new SerializedCollection(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        checkIsMutable$1();
        AbstractList.Companion companion = kotlin.collections.AbstractList.Companion;
        int i2 = this.length;
        companion.getClass();
        AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i, i2);
        addAtInternal$1(i, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends E> collection) {
        checkIsMutable$1();
        AbstractList.Companion companion = kotlin.collections.AbstractList.Companion;
        int i2 = this.length;
        companion.getClass();
        AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i, i2);
        int size = collection.size();
        addAllInternal$1(collection, i, size);
        return size > 0;
    }

    public final void addAllInternal$1(Collection collection, int i, int i2) {
        ((java.util.AbstractList) this).modCount++;
        insertAtInternal(i, i2);
        Iterator<E> it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.backing[i + i3] = it.next();
        }
    }

    public final void addAtInternal$1(int i, Object obj) {
        ((java.util.AbstractList) this).modCount++;
        insertAtInternal(i, 1);
        ((E[]) this.backing)[i] = obj;
    }

    public final List<E> build() {
        checkIsMutable$1();
        this.isReadOnly = true;
        return this.length > 0 ? this : Empty;
    }

    public final void checkIsMutable$1() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        checkIsMutable$1();
        removeRangeInternal$1(0, this.length);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            E[] eArr = this.backing;
            int i = this.length;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (Intrinsics.areEqual(eArr[i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        AbstractList.Companion companion = kotlin.collections.AbstractList.Companion;
        int i2 = this.length;
        companion.getClass();
        AbstractList.Companion.checkElementIndex$kotlin_stdlib(i, i2);
        return this.backing[i];
    }

    @Override // kotlin.collections.AbstractMutableList
    public int getSize() {
        return this.length;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        E[] eArr = this.backing;
        int i = this.length;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            E e = eArr[i2];
            iHashCode = (iHashCode * 31) + (e != null ? e.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.length; i++) {
            if (Intrinsics.areEqual(this.backing[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    public final void insertAtInternal(int i, int i2) {
        int i3 = this.length + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.backing;
        if (i3 > eArr.length) {
            AbstractList.Companion companion = kotlin.collections.AbstractList.Companion;
            int length = eArr.length;
            companion.getClass();
            this.backing = (E[]) ListBuilderKt.copyOfUninitializedElements(this.backing, AbstractList.Companion.newCapacity$kotlin_stdlib(length, i3));
        }
        E[] eArr2 = this.backing;
        ArraysKt___ArraysJvmKt.copyInto(eArr2, eArr2, i + i2, i, this.length);
        this.length += i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.length == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.length - 1; i >= 0; i--) {
            if (Intrinsics.areEqual(this.backing[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int i) {
        AbstractList.Companion companion = kotlin.collections.AbstractList.Companion;
        int i2 = this.length;
        companion.getClass();
        AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i, i2);
        return new Itr(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        checkIsMutable$1();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            removeAt(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        checkIsMutable$1();
        return retainOrRemoveAllInternal$1(false, collection, 0, this.length) > 0;
    }

    @Override // kotlin.collections.AbstractMutableList
    public final Object removeAt(int i) {
        checkIsMutable$1();
        AbstractList.Companion companion = kotlin.collections.AbstractList.Companion;
        int i2 = this.length;
        companion.getClass();
        AbstractList.Companion.checkElementIndex$kotlin_stdlib(i, i2);
        return removeAtInternal$1(i);
    }

    public final Object removeAtInternal$1(int i) {
        ((java.util.AbstractList) this).modCount++;
        E[] eArr = this.backing;
        E e = eArr[i];
        ArraysKt___ArraysJvmKt.copyInto(eArr, eArr, i, i + 1, this.length);
        ListBuilderKt.resetAt(this.backing, this.length - 1);
        this.length--;
        return e;
    }

    public final void removeRangeInternal$1(int i, int i2) {
        if (i2 > 0) {
            ((java.util.AbstractList) this).modCount++;
        }
        E[] eArr = this.backing;
        ArraysKt___ArraysJvmKt.copyInto(eArr, eArr, i, i + i2, this.length);
        E[] eArr2 = this.backing;
        int i3 = this.length;
        ListBuilderKt.resetRange(eArr2, i3 - i2, i3);
        this.length -= i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> collection) {
        checkIsMutable$1();
        return retainOrRemoveAllInternal$1(true, collection, 0, this.length) > 0;
    }

    public final int retainOrRemoveAllInternal$1(boolean z, Collection collection, int i, int i2) {
        E[] eArr;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            eArr = this.backing;
            if (i3 >= i2) {
                break;
            }
            int i5 = i + i3;
            if (collection.contains(eArr[i5]) == z) {
                E[] eArr2 = this.backing;
                i3++;
                eArr2[i4 + i] = eArr2[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        ArraysKt___ArraysJvmKt.copyInto(eArr, eArr, i + i4, i2 + i, this.length);
        E[] eArr3 = this.backing;
        int i7 = this.length;
        ListBuilderKt.resetRange(eArr3, i7 - i6, i7);
        if (i6 > 0) {
            ((java.util.AbstractList) this).modCount++;
        }
        this.length -= i6;
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        checkIsMutable$1();
        AbstractList.Companion companion = kotlin.collections.AbstractList.Companion;
        int i2 = this.length;
        companion.getClass();
        AbstractList.Companion.checkElementIndex$kotlin_stdlib(i, i2);
        Object[] objArr = this.backing;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List<E> subList(int i, int i2) {
        AbstractList.Companion companion = kotlin.collections.AbstractList.Companion;
        int i3 = this.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, i3);
        return new BuilderSubList(this.backing, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        int length = tArr.length;
        int i = this.length;
        E[] eArr = this.backing;
        if (length < i) {
            return (T[]) Arrays.copyOfRange(eArr, 0, i, tArr.getClass());
        }
        ArraysKt___ArraysJvmKt.copyInto(eArr, tArr, 0, 0, i);
        return (T[]) CollectionsKt__CollectionsJVMKt.terminateCollectionToArray(this.length, tArr);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return ListBuilderKt.access$subarrayContentToString(this.backing, 0, this.length, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        checkIsMutable$1();
        addAtInternal$1(this.length, obj);
        return true;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class BuilderSubList<E> extends AbstractMutableList implements List<E>, RandomAccess, Serializable {
        private E[] backing;
        private int length;
        private final int offset;
        private final BuilderSubList<E> parent;
        private final ListBuilder<E> root;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Itr implements ListIterator, KMappedMarker {
            public int expectedModCount;
            public int index;
            public int lastIndex = -1;
            private final BuilderSubList<Object> list;

            public Itr(BuilderSubList<Object> builderSubList, int i) {
                this.list = builderSubList;
                this.index = i;
                this.expectedModCount = ((java.util.AbstractList) builderSubList).modCount;
            }

            @Override // java.util.ListIterator
            public final void add(Object obj) {
                checkForComodification$5();
                BuilderSubList<Object> builderSubList = this.list;
                int i = this.index;
                this.index = i + 1;
                builderSubList.add(i, obj);
                this.lastIndex = -1;
                this.expectedModCount = ((java.util.AbstractList) this.list).modCount;
            }

            public final void checkForComodification$5() {
                if (((java.util.AbstractList) ((BuilderSubList) this.list).root).modCount == this.expectedModCount) {
                    return;
                }
                ArraySet$$ExternalSyntheticBUOutline0.m();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final boolean hasNext() {
                return this.index < ((BuilderSubList) this.list).length;
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                return this.index > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final Object next() {
                checkForComodification$5();
                if (this.index >= ((BuilderSubList) this.list).length) {
                    Regex$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                int i = this.index;
                this.index = i + 1;
                this.lastIndex = i;
                return ((BuilderSubList) this.list).backing[((BuilderSubList) this.list).offset + this.lastIndex];
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                return this.index;
            }

            @Override // java.util.ListIterator
            public final Object previous() {
                checkForComodification$5();
                int i = this.index;
                if (i <= 0) {
                    Regex$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                int i2 = i - 1;
                this.index = i2;
                this.lastIndex = i2;
                return ((BuilderSubList) this.list).backing[((BuilderSubList) this.list).offset + this.lastIndex];
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                return this.index - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final void remove() {
                checkForComodification$5();
                int i = this.lastIndex;
                if (i == -1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                this.list.removeAt(i);
                this.index = this.lastIndex;
                this.lastIndex = -1;
                this.expectedModCount = ((java.util.AbstractList) this.list).modCount;
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                checkForComodification$5();
                int i = this.lastIndex;
                if (i != -1) {
                    this.list.set(i, obj);
                } else {
                    Path$$ExternalSyntheticBUOutline0.m$1("Call next() or previous() before replacing element from the iterator.");
                }
            }
        }

        public BuilderSubList(E[] eArr, int i, int i2, BuilderSubList<E> builderSubList, ListBuilder<E> listBuilder) {
            this.backing = eArr;
            this.offset = i;
            this.length = i2;
            this.parent = builderSubList;
            this.root = listBuilder;
            ((java.util.AbstractList) this).modCount = ((java.util.AbstractList) listBuilder).modCount;
        }

        private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        private final Object writeReplace() throws NotSerializableException {
            if (((ListBuilder) this.root).isReadOnly) {
                return new SerializedCollection(this, 0);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }

        @Override // java.util.AbstractList, java.util.List
        public final void add(int i, Object obj) {
            checkIsMutable();
            checkForComodification$7();
            AbstractList.Companion companion = kotlin.collections.AbstractList.Companion;
            int i2 = this.length;
            companion.getClass();
            AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i, i2);
            addAtInternal(this.offset + i, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i, Collection<? extends E> collection) {
            checkIsMutable();
            checkForComodification$7();
            AbstractList.Companion companion = kotlin.collections.AbstractList.Companion;
            int i2 = this.length;
            companion.getClass();
            AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i, i2);
            int size = collection.size();
            addAllInternal(collection, this.offset + i, size);
            return size > 0;
        }

        public final void addAllInternal(Collection collection, int i, int i2) {
            ((java.util.AbstractList) this).modCount++;
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.addAllInternal(collection, i, i2);
            } else {
                ListBuilder<E> listBuilder = this.root;
                int i3 = ListBuilder.$r8$clinit;
                listBuilder.addAllInternal$1(collection, i, i2);
            }
            this.backing = (E[]) ((ListBuilder) this.root).backing;
            this.length += i2;
        }

        public final void addAtInternal(int i, Object obj) {
            ((java.util.AbstractList) this).modCount++;
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.addAtInternal(i, obj);
            } else {
                ListBuilder<E> listBuilder = this.root;
                int i2 = ListBuilder.$r8$clinit;
                listBuilder.addAtInternal$1(i, obj);
            }
            this.backing = (E[]) ((ListBuilder) this.root).backing;
            this.length++;
        }

        public final void checkForComodification$7() {
            if (((java.util.AbstractList) this.root).modCount == ((java.util.AbstractList) this).modCount) {
                return;
            }
            ArraySet$$ExternalSyntheticBUOutline0.m();
        }

        public final void checkIsMutable() {
            if (((ListBuilder) this.root).isReadOnly) {
                throw new UnsupportedOperationException();
            }
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            checkIsMutable();
            checkForComodification$7();
            removeRangeInternal(this.offset, this.length);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            checkForComodification$7();
            if (obj == this) {
                return true;
            }
            if (obj instanceof List) {
                List list = (List) obj;
                E[] eArr = this.backing;
                int i = this.offset;
                int i2 = this.length;
                if (i2 == list.size()) {
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (Intrinsics.areEqual(eArr[i + i3], list.get(i3))) {
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i) {
            checkForComodification$7();
            AbstractList.Companion companion = kotlin.collections.AbstractList.Companion;
            int i2 = this.length;
            companion.getClass();
            AbstractList.Companion.checkElementIndex$kotlin_stdlib(i, i2);
            return this.backing[this.offset + i];
        }

        @Override // kotlin.collections.AbstractMutableList
        public int getSize() {
            checkForComodification$7();
            return this.length;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            checkForComodification$7();
            E[] eArr = this.backing;
            int i = this.offset;
            int i2 = this.length;
            int iHashCode = 1;
            for (int i3 = 0; i3 < i2; i3++) {
                E e = eArr[i + i3];
                iHashCode = (iHashCode * 31) + (e != null ? e.hashCode() : 0);
            }
            return iHashCode;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            checkForComodification$7();
            for (int i = 0; i < this.length; i++) {
                if (Intrinsics.areEqual(this.backing[this.offset + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
            checkForComodification$7();
            return this.length == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<E> iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            checkForComodification$7();
            for (int i = this.length - 1; i >= 0; i--) {
                if (Intrinsics.areEqual(this.backing[this.offset + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator(int i) {
            checkForComodification$7();
            AbstractList.Companion companion = kotlin.collections.AbstractList.Companion;
            int i2 = this.length;
            companion.getClass();
            AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i, i2);
            return new Itr(this, i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean remove(Object obj) {
            checkIsMutable();
            checkForComodification$7();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                removeAt(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection<?> collection) {
            checkIsMutable();
            checkForComodification$7();
            return retainOrRemoveAllInternal(false, collection, this.offset, this.length) > 0;
        }

        @Override // kotlin.collections.AbstractMutableList
        public final Object removeAt(int i) {
            checkIsMutable();
            checkForComodification$7();
            AbstractList.Companion companion = kotlin.collections.AbstractList.Companion;
            int i2 = this.length;
            companion.getClass();
            AbstractList.Companion.checkElementIndex$kotlin_stdlib(i, i2);
            return removeAtInternal(this.offset + i);
        }

        public final Object removeAtInternal(int i) {
            Object objRemoveAtInternal$1;
            ((java.util.AbstractList) this).modCount++;
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                objRemoveAtInternal$1 = builderSubList.removeAtInternal(i);
            } else {
                ListBuilder<E> listBuilder = this.root;
                int i2 = ListBuilder.$r8$clinit;
                objRemoveAtInternal$1 = listBuilder.removeAtInternal$1(i);
            }
            this.length--;
            return objRemoveAtInternal$1;
        }

        public final void removeRangeInternal(int i, int i2) {
            if (i2 > 0) {
                ((java.util.AbstractList) this).modCount++;
            }
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.removeRangeInternal(i, i2);
            } else {
                ListBuilder<E> listBuilder = this.root;
                int i3 = ListBuilder.$r8$clinit;
                listBuilder.removeRangeInternal$1(i, i2);
            }
            this.length -= i2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection<?> collection) {
            checkIsMutable();
            checkForComodification$7();
            return retainOrRemoveAllInternal(true, collection, this.offset, this.length) > 0;
        }

        public final int retainOrRemoveAllInternal(boolean z, Collection collection, int i, int i2) {
            int iRetainOrRemoveAllInternal$1;
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                iRetainOrRemoveAllInternal$1 = builderSubList.retainOrRemoveAllInternal(z, collection, i, i2);
            } else {
                ListBuilder<E> listBuilder = this.root;
                int i3 = ListBuilder.$r8$clinit;
                iRetainOrRemoveAllInternal$1 = listBuilder.retainOrRemoveAllInternal$1(z, collection, i, i2);
            }
            if (iRetainOrRemoveAllInternal$1 > 0) {
                ((java.util.AbstractList) this).modCount++;
            }
            this.length -= iRetainOrRemoveAllInternal$1;
            return iRetainOrRemoveAllInternal$1;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object set(int i, Object obj) {
            checkIsMutable();
            checkForComodification$7();
            AbstractList.Companion companion = kotlin.collections.AbstractList.Companion;
            int i2 = this.length;
            companion.getClass();
            AbstractList.Companion.checkElementIndex$kotlin_stdlib(i, i2);
            Object[] objArr = this.backing;
            int i3 = this.offset + i;
            Object obj2 = objArr[i3];
            objArr[i3] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<E> subList(int i, int i2) {
            AbstractList.Companion companion = kotlin.collections.AbstractList.Companion;
            int i3 = this.length;
            companion.getClass();
            AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, i3);
            return new BuilderSubList(this.backing, this.offset + i, i2 - i, this, this.root);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public <T> T[] toArray(T[] tArr) {
            checkForComodification$7();
            int length = tArr.length;
            int i = this.length;
            E[] eArr = this.backing;
            if (length < i) {
                int i2 = this.offset;
                return (T[]) Arrays.copyOfRange(eArr, i2, i + i2, tArr.getClass());
            }
            int i3 = this.offset;
            ArraysKt___ArraysJvmKt.copyInto(eArr, tArr, 0, i3, i + i3);
            return (T[]) CollectionsKt__CollectionsJVMKt.terminateCollectionToArray(this.length, tArr);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            checkForComodification$7();
            return ListBuilderKt.access$subarrayContentToString(this.backing, this.offset, this.length, this);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean add(Object obj) {
            checkIsMutable();
            checkForComodification$7();
            addAtInternal(this.offset + this.length, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection<? extends E> collection) {
            checkIsMutable();
            checkForComodification$7();
            int size = collection.size();
            addAllInternal(collection, this.offset + this.length, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            checkForComodification$7();
            E[] eArr = this.backing;
            int i = this.offset;
            return ArraysKt___ArraysJvmKt.copyOfRange(eArr, i, this.length + i);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> collection) {
        checkIsMutable$1();
        int size = collection.size();
        addAllInternal$1(collection, this.length, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return ArraysKt___ArraysJvmKt.copyOfRange(this.backing, 0, this.length);
    }
}
