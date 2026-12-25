package kotlin.collections;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.collections.AbstractList;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RingBuffer extends AbstractList implements RandomAccess {
    private final Object[] buffer;
    public final int capacity;
    public int size;
    public int startIndex;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.collections.RingBuffer$iterator$1, reason: invalid class name */
    public final class AnonymousClass1 extends AbstractIterator {
        public int count;
        public int index;
        public /* synthetic */ RingBuffer this$0;

        @Override // kotlin.collections.AbstractIterator
        public final void computeNext() {
            if (this.count == 0) {
                this.state = 2;
                return;
            }
            setNext(this.this$0.buffer[this.index]);
            this.index = (this.index + 1) % this.this$0.capacity;
            this.count--;
        }
    }

    public RingBuffer(Object[] objArr, int i) {
        this.buffer = objArr;
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "ring buffer filled size should not be negative but it is "));
            throw null;
        }
        if (i <= objArr.length) {
            this.capacity = objArr.length;
            this.size = i;
        } else {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            sbM.append(objArr.length);
            throw new IllegalArgumentException(sbM.toString().toString());
        }
    }

    @Override // java.util.Collection, java.util.List
    public final void add(Object obj) {
        if (getSize() == this.capacity) {
            Path$$ExternalSyntheticBUOutline0.m$1("ring buffer is full");
            return;
        }
        this.buffer[(getSize() + this.startIndex) % this.capacity] = obj;
        this.size = getSize() + 1;
    }

    public final RingBuffer expanded(int i) {
        int i2 = this.capacity;
        int i3 = i2 + (i2 >> 1) + 1;
        if (i3 <= i) {
            i = i3;
        }
        return new RingBuffer(this.startIndex == 0 ? Arrays.copyOf(this.buffer, i) : toArray(new Object[i]), getSize());
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractList.Companion companion = AbstractList.Companion;
        int size = getSize();
        companion.getClass();
        AbstractList.Companion.checkElementIndex$kotlin_stdlib(i, size);
        return this.buffer[(this.startIndex + i) % this.capacity];
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.size;
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<Object> iterator() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.count = getSize();
        anonymousClass1.index = this.startIndex;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final void removeFirst(int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "n shouldn't be negative but it is "));
            return;
        }
        if (i > getSize()) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            sbM.append(getSize());
            throw new IllegalArgumentException(sbM.toString().toString());
        }
        if (i > 0) {
            int i2 = this.startIndex;
            int i3 = this.capacity;
            int i4 = (i2 + i) % i3;
            Object[] objArr = this.buffer;
            if (i2 > i4) {
                ArraysKt___ArraysJvmKt.fill(objArr, (Object) null, i2, i3);
                ArraysKt___ArraysJvmKt.fill(this.buffer, (Object) null, 0, i4);
            } else {
                ArraysKt___ArraysJvmKt.fill(objArr, (Object) null, i2, i4);
            }
            this.startIndex = i4;
            this.size = getSize() - i;
        }
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        int length = tArr.length;
        Object[] objArr = tArr;
        if (length < getSize()) {
            objArr = (T[]) Arrays.copyOf(tArr, getSize());
        }
        int size = getSize();
        int i = 0;
        int i2 = 0;
        for (int i3 = this.startIndex; i2 < size && i3 < this.capacity; i3++) {
            objArr[i2] = this.buffer[i3];
            i2++;
        }
        while (i2 < size) {
            objArr[i2] = this.buffer[i];
            i2++;
            i++;
        }
        return (T[]) CollectionsKt__CollectionsJVMKt.terminateCollectionToArray(size, objArr);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return toArray(new Object[getSize()]);
    }
}
