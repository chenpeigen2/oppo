package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MutableIntList extends IntList {
    public MutableIntList(int i) {
        this.content = i == 0 ? IntSetKt.getEmptyIntArray() : new int[i];
    }

    public final void add() {
        if (this._size < 0) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
        }
        ensureCapacity(this._size + 1);
        int[] iArr = this.content;
        int i = this._size;
        if (i != 0) {
            ArraysKt___ArraysJvmKt.copyInto(iArr, iArr, 1, 0, i);
        }
        iArr[0] = 0;
        this._size++;
    }

    public final boolean addAll(int i, IntList intList) {
        if (i < 0 || i > this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("");
        }
        int i2 = intList._size;
        if (i2 == 0) {
            return false;
        }
        ensureCapacity(this._size + i2);
        int[] iArr = this.content;
        int i3 = this._size;
        if (i != i3) {
            ArraysKt___ArraysJvmKt.copyInto(iArr, iArr, intList._size + i, i, i3);
        }
        ArraysKt___ArraysJvmKt.copyInto(intList.content, iArr, i, 0, intList._size);
        this._size += intList._size;
        return true;
    }

    public final void ensureCapacity(int i) {
        int[] iArr = this.content;
        if (iArr.length < i) {
            this.content = Arrays.copyOf(iArr, Math.max(i, (iArr.length * 3) / 2));
        }
    }

    public final int getCapacity() {
        return this.content.length;
    }

    public final void minusAssign(IntList intList) {
        int[] iArr = intList.content;
        int i = intList._size;
        for (int i2 = 0; i2 < i; i2++) {
            remove(iArr[i2]);
        }
    }

    public final void plusAssign(IntList intList) {
        addAll(this._size, intList);
    }

    public final void remove(int i) {
        int[] iArr = this.content;
        int i2 = this._size;
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                i3 = -1;
                break;
            } else if (i == iArr[i3]) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            removeAt(i3);
        }
    }

    public final boolean removeAll(IntList intList) {
        int i = this._size;
        int i2 = intList._size - 1;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                remove(intList.get(i3));
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        return i != this._size;
    }

    public final int removeAt(int i) {
        if (i < 0 || i >= this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
        }
        int[] iArr = this.content;
        int i2 = iArr[i];
        int i3 = this._size;
        if (i != i3 - 1) {
            ArraysKt___ArraysJvmKt.copyInto(iArr, iArr, i, i + 1, i3);
        }
        this._size--;
        return i2;
    }

    public final boolean retainAll(int[] iArr) {
        int i = this._size;
        int[] iArr2 = this.content;
        int i2 = i - 1;
        while (true) {
            int i3 = 0;
            int i4 = -1;
            if (-1 >= i2) {
                break;
            }
            int i5 = iArr2[i2];
            int length = iArr.length;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (iArr[i3] == i5) {
                    i4 = i3;
                    break;
                }
                i3++;
            }
            if (i4 < 0) {
                removeAt(i2);
            }
            i2--;
        }
        return i != this._size;
    }

    public final void set(int i, int i2) {
        if (i < 0 || i >= this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
        }
        int[] iArr = this.content;
        int i3 = iArr[i];
        iArr[i] = i2;
    }

    public final void plusAssign(int[] iArr) {
        addAll(this._size, iArr);
    }

    public /* synthetic */ MutableIntList() {
        this(16);
    }

    public final void minusAssign(int[] iArr) {
        for (int i : iArr) {
            remove(i);
        }
    }

    public final boolean removeAll(int[] iArr) {
        int i = this._size;
        for (int i2 : iArr) {
            remove(i2);
        }
        return i != this._size;
    }

    public final void add(int i) {
        ensureCapacity(this._size + 1);
        int[] iArr = this.content;
        int i2 = this._size;
        iArr[i2] = i;
        this._size = i2 + 1;
    }

    public final boolean retainAll(IntList intList) {
        int i = this._size;
        int[] iArr = this.content;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!intList.contains(iArr[i2])) {
                removeAt(i2);
            }
        }
        return i != this._size;
    }

    public final boolean addAll(int i, int[] iArr) {
        if (i < 0 || i > this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("");
        }
        if (iArr.length == 0) {
            return false;
        }
        ensureCapacity(this._size + iArr.length);
        int[] iArr2 = this.content;
        int i2 = this._size;
        if (i != i2) {
            ArraysKt___ArraysJvmKt.copyInto(iArr2, iArr2, iArr.length + i, i, i2);
        }
        ArraysKt___ArraysJvmKt.copyInto$default(i, 0, iArr, iArr2, 12);
        this._size += iArr.length;
        return true;
    }

    public final boolean addAll(IntList intList) {
        return addAll(this._size, intList);
    }

    public final boolean addAll(int[] iArr) {
        return addAll(this._size, iArr);
    }
}
