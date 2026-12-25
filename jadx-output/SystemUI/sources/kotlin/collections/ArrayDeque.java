package kotlin.collections;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import java.util.Collection;
import java.util.Iterator;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.AbstractList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ArrayDeque extends AbstractMutableList {
    public static final Companion Companion = new Companion();
    private static final Object[] emptyElementData = new Object[0];
    private Object[] elementData;
    public int head;
    public int size;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public ArrayDeque(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = emptyElementData;
        } else {
            if (i <= 0) {
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Illegal Capacity: "));
                throw null;
            }
            objArr = new Object[i];
        }
        this.elementData = objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        AbstractList.Companion companion = AbstractList.Companion;
        int size = getSize();
        companion.getClass();
        AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i, size);
        if (i == getSize()) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        registerModification();
        ensureCapacity$1(getSize() + 1);
        int iPositiveMod = positiveMod(this.head + i);
        if (i < ((getSize() + 1) >> 1)) {
            int lastIndex = iPositiveMod == 0 ? ArraysKt___ArraysKt.getLastIndex(this.elementData) : iPositiveMod - 1;
            int i2 = this.head;
            int lastIndex2 = i2 == 0 ? ArraysKt___ArraysKt.getLastIndex(this.elementData) : i2 - 1;
            int i3 = this.head;
            Object[] objArr = this.elementData;
            if (lastIndex >= i3) {
                objArr[lastIndex2] = objArr[i3];
                ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i3, i3 + 1, lastIndex + 1);
            } else {
                ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i3 - 1, i3, objArr.length);
                Object[] objArr2 = this.elementData;
                objArr2[objArr2.length - 1] = objArr2[0];
                ArraysKt___ArraysJvmKt.copyInto(objArr2, objArr2, 0, 1, lastIndex + 1);
            }
            this.elementData[lastIndex] = obj;
            this.head = lastIndex2;
        } else {
            int iPositiveMod2 = positiveMod(getSize() + this.head);
            Object[] objArr3 = this.elementData;
            if (iPositiveMod < iPositiveMod2) {
                ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr3, iPositiveMod + 1, iPositiveMod, iPositiveMod2);
            } else {
                ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr3, 1, 0, iPositiveMod2);
                Object[] objArr4 = this.elementData;
                objArr4[0] = objArr4[objArr4.length - 1];
                ArraysKt___ArraysJvmKt.copyInto(objArr4, objArr4, iPositiveMod + 1, iPositiveMod, objArr4.length - 1);
            }
            this.elementData[iPositiveMod] = obj;
        }
        this.size = getSize() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<Object> collection) {
        AbstractList.Companion companion = AbstractList.Companion;
        int size = getSize();
        companion.getClass();
        AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i, size);
        if (collection.isEmpty()) {
            return false;
        }
        if (i == getSize()) {
            return addAll(collection);
        }
        registerModification();
        ensureCapacity$1(collection.size() + getSize());
        int iPositiveMod = positiveMod(getSize() + this.head);
        int iPositiveMod2 = positiveMod(this.head + i);
        int size2 = collection.size();
        if (i >= ((getSize() + 1) >> 1)) {
            int i2 = iPositiveMod2 + size2;
            Object[] objArr = this.elementData;
            if (iPositiveMod2 < iPositiveMod) {
                int i3 = size2 + iPositiveMod;
                if (i3 <= objArr.length) {
                    ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i2, iPositiveMod2, iPositiveMod);
                } else if (i2 >= objArr.length) {
                    ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i2 - objArr.length, iPositiveMod2, iPositiveMod);
                } else {
                    int length = iPositiveMod - (i3 - objArr.length);
                    ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, 0, length, iPositiveMod);
                    Object[] objArr2 = this.elementData;
                    ArraysKt___ArraysJvmKt.copyInto(objArr2, objArr2, i2, iPositiveMod2, length);
                }
            } else {
                ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, size2, 0, iPositiveMod);
                Object[] objArr3 = this.elementData;
                if (i2 >= objArr3.length) {
                    ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr3, i2 - objArr3.length, iPositiveMod2, objArr3.length);
                } else {
                    ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr3, 0, objArr3.length - size2, objArr3.length);
                    Object[] objArr4 = this.elementData;
                    ArraysKt___ArraysJvmKt.copyInto(objArr4, objArr4, i2, iPositiveMod2, objArr4.length - size2);
                }
            }
            copyCollectionElements(iPositiveMod2, collection);
            return true;
        }
        int i4 = this.head;
        int length2 = i4 - size2;
        Object[] objArr5 = this.elementData;
        if (iPositiveMod2 < i4) {
            ArraysKt___ArraysJvmKt.copyInto(objArr5, objArr5, length2, i4, objArr5.length);
            Object[] objArr6 = this.elementData;
            if (size2 >= iPositiveMod2) {
                ArraysKt___ArraysJvmKt.copyInto(objArr6, objArr6, objArr6.length - size2, 0, iPositiveMod2);
            } else {
                ArraysKt___ArraysJvmKt.copyInto(objArr6, objArr6, objArr6.length - size2, 0, size2);
                Object[] objArr7 = this.elementData;
                ArraysKt___ArraysJvmKt.copyInto(objArr7, objArr7, 0, size2, iPositiveMod2);
            }
        } else if (length2 >= 0) {
            ArraysKt___ArraysJvmKt.copyInto(objArr5, objArr5, length2, i4, iPositiveMod2);
        } else {
            length2 += objArr5.length;
            int i5 = iPositiveMod2 - i4;
            int length3 = objArr5.length - length2;
            if (length3 >= i5) {
                ArraysKt___ArraysJvmKt.copyInto(objArr5, objArr5, length2, i4, iPositiveMod2);
            } else {
                ArraysKt___ArraysJvmKt.copyInto(objArr5, objArr5, length2, i4, i4 + length3);
                Object[] objArr8 = this.elementData;
                ArraysKt___ArraysJvmKt.copyInto(objArr8, objArr8, 0, this.head + length3, iPositiveMod2);
            }
        }
        this.head = length2;
        copyCollectionElements(negativeMod(iPositiveMod2 - size2), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        registerModification();
        ensureCapacity$1(getSize() + 1);
        int i = this.head;
        int lastIndex = i == 0 ? ArraysKt___ArraysKt.getLastIndex(this.elementData) : i - 1;
        this.head = lastIndex;
        this.elementData[lastIndex] = obj;
        this.size = getSize() + 1;
    }

    public final void addLast(Object obj) {
        registerModification();
        ensureCapacity$1(getSize() + 1);
        this.elementData[positiveMod(getSize() + this.head)] = obj;
        this.size = getSize() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            registerModification();
            nullifyNonEmpty(this.head, positiveMod(getSize() + this.head));
        }
        this.head = 0;
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void copyCollectionElements(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.elementData.length;
        while (i < length && it.hasNext()) {
            this.elementData[i] = it.next();
            i++;
        }
        int i2 = this.head;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.elementData[i3] = it.next();
        }
        this.size = collection.size() + getSize();
    }

    public final void ensureCapacity$1(int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("Deque is too big.");
            return;
        }
        Object[] objArr = this.elementData;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == emptyElementData) {
            if (i < 10) {
                i = 10;
            }
            this.elementData = new Object[i];
            return;
        }
        AbstractList.Companion companion = AbstractList.Companion;
        int length = objArr.length;
        companion.getClass();
        Object[] objArr2 = new Object[AbstractList.Companion.newCapacity$kotlin_stdlib(length, i)];
        Object[] objArr3 = this.elementData;
        ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr2, 0, this.head, objArr3.length);
        Object[] objArr4 = this.elementData;
        int length2 = objArr4.length;
        int i2 = this.head;
        ArraysKt___ArraysJvmKt.copyInto(objArr4, objArr2, length2 - i2, 0, i2);
        this.head = 0;
        this.elementData = objArr2;
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.elementData[this.head];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("ArrayDeque is empty.");
        return null;
    }

    public final Object firstOrNull() {
        if (isEmpty()) {
            return null;
        }
        return this.elementData[this.head];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        AbstractList.Companion companion = AbstractList.Companion;
        int size = getSize();
        companion.getClass();
        AbstractList.Companion.checkElementIndex$kotlin_stdlib(i, size);
        return this.elementData[positiveMod(this.head + i)];
    }

    @Override // kotlin.collections.AbstractMutableList
    public int getSize() {
        return this.size;
    }

    public final int incremented(int i) {
        if (i == ArraysKt___ArraysKt.getLastIndex(this.elementData)) {
            return 0;
        }
        return i + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iPositiveMod = positiveMod(getSize() + this.head);
        int length = this.head;
        if (length < iPositiveMod) {
            while (length < iPositiveMod) {
                if (Intrinsics.areEqual(obj, this.elementData[length])) {
                    i = this.head;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iPositiveMod) {
            return -1;
        }
        int length2 = this.elementData.length;
        while (true) {
            if (length >= length2) {
                for (int i2 = 0; i2 < iPositiveMod; i2++) {
                    if (Intrinsics.areEqual(obj, this.elementData[i2])) {
                        length = i2 + this.elementData.length;
                        i = this.head;
                    }
                }
                return -1;
            }
            if (Intrinsics.areEqual(obj, this.elementData[length])) {
                i = this.head;
                break;
            }
            length++;
        }
        return length - i;
    }

    public final void internalStructure$kotlin_stdlib(Function2 function2) {
        int i;
        function2.invoke(Integer.valueOf((isEmpty() || (i = this.head) < positiveMod(getSize() + this.head)) ? this.head : i - this.elementData.length), toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return getSize() == 0;
    }

    public final Object last() {
        if (isEmpty()) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("ArrayDeque is empty.");
            return null;
        }
        return this.elementData[positiveMod(CollectionsKt__CollectionsKt.getLastIndex(this) + this.head)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int lastIndex;
        int i;
        int iPositiveMod = positiveMod(getSize() + this.head);
        int i2 = this.head;
        if (i2 < iPositiveMod) {
            lastIndex = iPositiveMod - 1;
            if (i2 <= lastIndex) {
                while (!Intrinsics.areEqual(obj, this.elementData[lastIndex])) {
                    if (lastIndex != i2) {
                        lastIndex--;
                    }
                }
                i = this.head;
                return lastIndex - i;
            }
            return -1;
        }
        if (i2 > iPositiveMod) {
            while (true) {
                iPositiveMod--;
                Object[] objArr = this.elementData;
                if (-1 >= iPositiveMod) {
                    lastIndex = ArraysKt___ArraysKt.getLastIndex(objArr);
                    int i3 = this.head;
                    if (i3 <= lastIndex) {
                        while (!Intrinsics.areEqual(obj, this.elementData[lastIndex])) {
                            if (lastIndex != i3) {
                                lastIndex--;
                            }
                        }
                        i = this.head;
                    }
                } else if (Intrinsics.areEqual(obj, objArr[iPositiveMod])) {
                    lastIndex = iPositiveMod + this.elementData.length;
                    i = this.head;
                    break;
                }
            }
            return lastIndex - i;
        }
        return -1;
    }

    public final Object lastOrNull() {
        if (isEmpty()) {
            return null;
        }
        return this.elementData[positiveMod(CollectionsKt__CollectionsKt.getLastIndex(this) + this.head)];
    }

    public final int negativeMod(int i) {
        return i < 0 ? i + this.elementData.length : i;
    }

    public final void nullifyNonEmpty(int i, int i2) {
        Object[] objArr = this.elementData;
        if (i < i2) {
            ArraysKt___ArraysJvmKt.fill(objArr, (Object) null, i, i2);
        } else {
            ArraysKt___ArraysJvmKt.fill(objArr, (Object) null, i, objArr.length);
            ArraysKt___ArraysJvmKt.fill(this.elementData, (Object) null, 0, i2);
        }
    }

    public final int positiveMod(int i) {
        Object[] objArr = this.elementData;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final void registerModification() {
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        int iPositiveMod;
        Object[] objArr;
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iPositiveMod2 = positiveMod(getSize() + this.head);
            int i = this.head;
            if (i < iPositiveMod2) {
                iPositiveMod = i;
                while (true) {
                    objArr = this.elementData;
                    if (i >= iPositiveMod2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.elementData[iPositiveMod] = obj;
                        iPositiveMod++;
                    }
                    i++;
                }
                ArraysKt___ArraysJvmKt.fill(objArr, (Object) null, iPositiveMod, iPositiveMod2);
            } else {
                int length = this.elementData.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.elementData;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.elementData[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iPositiveMod = positiveMod(i2);
                for (int i3 = 0; i3 < iPositiveMod2; i3++) {
                    Object[] objArr3 = this.elementData;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.elementData[iPositiveMod] = obj3;
                        iPositiveMod = incremented(iPositiveMod);
                    }
                }
                z = z2;
            }
            if (z) {
                registerModification();
                this.size = negativeMod(iPositiveMod - this.head);
            }
        }
        return z;
    }

    @Override // kotlin.collections.AbstractMutableList
    public final Object removeAt(int i) {
        AbstractList.Companion companion = AbstractList.Companion;
        int size = getSize();
        companion.getClass();
        AbstractList.Companion.checkElementIndex$kotlin_stdlib(i, size);
        if (i == CollectionsKt__CollectionsKt.getLastIndex(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        registerModification();
        int iPositiveMod = positiveMod(this.head + i);
        Object obj = this.elementData[iPositiveMod];
        int size2 = getSize() >> 1;
        int i2 = this.head;
        if (i < size2) {
            Object[] objArr = this.elementData;
            if (iPositiveMod >= i2) {
                ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i2 + 1, i2, iPositiveMod);
            } else {
                ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, 1, 0, iPositiveMod);
                Object[] objArr2 = this.elementData;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i3 = this.head;
                ArraysKt___ArraysJvmKt.copyInto(objArr2, objArr2, i3 + 1, i3, objArr2.length - 1);
            }
            Object[] objArr3 = this.elementData;
            int i4 = this.head;
            objArr3[i4] = null;
            this.head = incremented(i4);
        } else {
            int iPositiveMod2 = positiveMod(CollectionsKt__CollectionsKt.getLastIndex(this) + i2);
            Object[] objArr4 = this.elementData;
            if (iPositiveMod <= iPositiveMod2) {
                ArraysKt___ArraysJvmKt.copyInto(objArr4, objArr4, iPositiveMod, iPositiveMod + 1, iPositiveMod2 + 1);
            } else {
                ArraysKt___ArraysJvmKt.copyInto(objArr4, objArr4, iPositiveMod, iPositiveMod + 1, objArr4.length);
                Object[] objArr5 = this.elementData;
                objArr5[objArr5.length - 1] = objArr5[0];
                ArraysKt___ArraysJvmKt.copyInto(objArr5, objArr5, 0, 1, iPositiveMod2 + 1);
            }
            this.elementData[iPositiveMod2] = null;
        }
        this.size = getSize() - 1;
        return obj;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("ArrayDeque is empty.");
            return null;
        }
        registerModification();
        Object[] objArr = this.elementData;
        int i = this.head;
        Object obj = objArr[i];
        objArr[i] = null;
        this.head = incremented(i);
        this.size = getSize() - 1;
        return obj;
    }

    public final Object removeFirstOrNull() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    public final Object removeLast() {
        if (isEmpty()) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("ArrayDeque is empty.");
            return null;
        }
        registerModification();
        int iPositiveMod = positiveMod(CollectionsKt__CollectionsKt.getLastIndex(this) + this.head);
        Object[] objArr = this.elementData;
        Object obj = objArr[iPositiveMod];
        objArr[iPositiveMod] = null;
        this.size = getSize() - 1;
        return obj;
    }

    public final Object removeLastOrNull() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int size = getSize();
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, size);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == getSize()) {
            clear();
            return;
        }
        if (i3 == 1) {
            removeAt(i);
            return;
        }
        registerModification();
        int size2 = getSize() - i2;
        int i4 = this.head;
        if (i < size2) {
            int iPositiveMod = positiveMod((i - 1) + i4);
            int iPositiveMod2 = positiveMod(this.head + (i2 - 1));
            while (i > 0) {
                int i5 = iPositiveMod + 1;
                int iMin = Math.min(i, Math.min(i5, iPositiveMod2 + 1));
                Object[] objArr = this.elementData;
                int i6 = iPositiveMod2 - iMin;
                int i7 = iPositiveMod - iMin;
                ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i6 + 1, i7 + 1, i5);
                iPositiveMod = negativeMod(i7);
                iPositiveMod2 = negativeMod(i6);
                i -= iMin;
            }
            int iPositiveMod3 = positiveMod(this.head + i3);
            nullifyNonEmpty(this.head, iPositiveMod3);
            this.head = iPositiveMod3;
        } else {
            int iPositiveMod4 = positiveMod(i4 + i2);
            int iPositiveMod5 = positiveMod(this.head + i);
            int size3 = getSize();
            while (true) {
                size3 -= i2;
                if (size3 <= 0) {
                    break;
                }
                Object[] objArr2 = this.elementData;
                i2 = Math.min(size3, Math.min(objArr2.length - iPositiveMod4, objArr2.length - iPositiveMod5));
                Object[] objArr3 = this.elementData;
                int i8 = iPositiveMod4 + i2;
                ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr3, iPositiveMod5, iPositiveMod4, i8);
                iPositiveMod4 = positiveMod(i8);
                iPositiveMod5 = positiveMod(iPositiveMod5 + i2);
            }
            int iPositiveMod6 = positiveMod(getSize() + this.head);
            nullifyNonEmpty(negativeMod(iPositiveMod6 - i3), iPositiveMod6);
        }
        this.size = getSize() - i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> collection) {
        int iPositiveMod;
        Object[] objArr;
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iPositiveMod2 = positiveMod(getSize() + this.head);
            int i = this.head;
            if (i < iPositiveMod2) {
                iPositiveMod = i;
                while (true) {
                    objArr = this.elementData;
                    if (i >= iPositiveMod2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.elementData[iPositiveMod] = obj;
                        iPositiveMod++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                ArraysKt___ArraysJvmKt.fill(objArr, (Object) null, iPositiveMod, iPositiveMod2);
            } else {
                int length = this.elementData.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.elementData;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.elementData[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iPositiveMod = positiveMod(i2);
                for (int i3 = 0; i3 < iPositiveMod2; i3++) {
                    Object[] objArr3 = this.elementData;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.elementData[iPositiveMod] = obj3;
                        iPositiveMod = incremented(iPositiveMod);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                registerModification();
                this.size = negativeMod(iPositiveMod - this.head);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        AbstractList.Companion companion = AbstractList.Companion;
        int size = getSize();
        companion.getClass();
        AbstractList.Companion.checkElementIndex$kotlin_stdlib(i, size);
        int iPositiveMod = positiveMod(this.head + i);
        Object[] objArr = this.elementData;
        Object obj2 = objArr[iPositiveMod];
        objArr[iPositiveMod] = obj;
        return obj2;
    }

    public final <T> T[] testToArray$kotlin_stdlib(T[] tArr) {
        return (T[]) toArray(tArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < getSize()) {
            tArr = (T[]) ArraysKt__ArraysJVMKt.arrayOfNulls(tArr, getSize());
        }
        T[] tArr2 = tArr;
        int iPositiveMod = positiveMod(getSize() + this.head);
        int i = this.head;
        if (i < iPositiveMod) {
            ArraysKt___ArraysJvmKt.copyInto$default(this.elementData, tArr2, 0, i, iPositiveMod, 2);
        } else if (!isEmpty()) {
            Object[] objArr = this.elementData;
            ArraysKt___ArraysJvmKt.copyInto(objArr, tArr2, 0, this.head, objArr.length);
            Object[] objArr2 = this.elementData;
            ArraysKt___ArraysJvmKt.copyInto(objArr2, tArr2, objArr2.length - this.head, 0, iPositiveMod);
        }
        return (T[]) CollectionsKt__CollectionsJVMKt.terminateCollectionToArray(getSize(), tArr2);
    }

    public final Object[] testToArray$kotlin_stdlib() {
        return toArray();
    }

    public ArrayDeque() {
        this.elementData = emptyElementData;
    }

    public ArrayDeque(Collection<Object> collection) {
        Object[] array = collection.toArray(new Object[0]);
        this.elementData = array;
        this.size = array.length;
        if (array.length == 0) {
            this.elementData = emptyElementData;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[getSize()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<Object> collection) {
        if (collection.isEmpty()) {
            return false;
        }
        registerModification();
        ensureCapacity$1(collection.size() + getSize());
        copyCollectionElements(positiveMod(getSize() + this.head), collection);
        return true;
    }
}
