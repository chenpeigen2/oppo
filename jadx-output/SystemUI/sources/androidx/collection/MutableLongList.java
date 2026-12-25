package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MutableLongList extends LongList {
    public MutableLongList(int i) {
        this.content = i == 0 ? LongSetKt.getEmptyLongArray() : new long[i];
    }

    public final void add(long j) {
        ensureCapacity(this._size + 1);
        long[] jArr = this.content;
        int i = this._size;
        jArr[i] = j;
        this._size = i + 1;
    }

    public final boolean addAll(int i, LongList longList) {
        if (i < 0 || i > this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("");
        }
        int i2 = longList._size;
        if (i2 == 0) {
            return false;
        }
        ensureCapacity(this._size + i2);
        long[] jArr = this.content;
        int i3 = this._size;
        if (i != i3) {
            ArraysKt___ArraysJvmKt.copyInto(jArr, jArr, longList._size + i, i, i3);
        }
        ArraysKt___ArraysJvmKt.copyInto(longList.content, jArr, i, 0, longList._size);
        this._size += longList._size;
        return true;
    }

    public final void ensureCapacity(int i) {
        long[] jArr = this.content;
        if (jArr.length < i) {
            this.content = Arrays.copyOf(jArr, Math.max(i, (jArr.length * 3) / 2));
        }
    }

    public final int getCapacity() {
        return this.content.length;
    }

    public final void minusAssign(LongList longList) {
        long[] jArr = longList.content;
        int i = longList._size;
        for (int i2 = 0; i2 < i; i2++) {
            remove(jArr[i2]);
        }
    }

    public final void plusAssign(LongList longList) {
        addAll(this._size, longList);
    }

    public final void remove(long j) {
        long[] jArr = this.content;
        int i = this._size;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                i2 = -1;
                break;
            } else if (j == jArr[i2]) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            removeAt(i2);
        }
    }

    public final boolean removeAll(LongList longList) {
        int i = this._size;
        int i2 = longList._size - 1;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                remove(longList.get(i3));
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        return i != this._size;
    }

    public final void removeAt(int i) {
        if (i < 0 || i >= this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
        }
        long[] jArr = this.content;
        long j = jArr[i];
        int i2 = this._size;
        if (i != i2 - 1) {
            ArraysKt___ArraysJvmKt.copyInto(jArr, jArr, i, i + 1, i2);
        }
        this._size--;
    }

    public final boolean retainAll(long[] jArr) {
        int i = this._size;
        long[] jArr2 = this.content;
        int i2 = i - 1;
        while (true) {
            int i3 = 0;
            int i4 = -1;
            if (-1 >= i2) {
                break;
            }
            long j = jArr2[i2];
            int length = jArr.length;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (jArr[i3] == j) {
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

    public final void plusAssign(long[] jArr) {
        addAll(this._size, jArr);
    }

    public /* synthetic */ MutableLongList() {
        this(16);
    }

    public final void minusAssign(long[] jArr) {
        for (long j : jArr) {
            remove(j);
        }
    }

    public final boolean removeAll(long[] jArr) {
        int i = this._size;
        for (long j : jArr) {
            remove(j);
        }
        return i != this._size;
    }

    public final boolean retainAll(LongList longList) {
        int i = this._size;
        long[] jArr = this.content;
        int i2 = i - 1;
        while (true) {
            int i3 = 0;
            if (-1 >= i2) {
                break;
            }
            long j = jArr[i2];
            long[] jArr2 = longList.content;
            int i4 = longList._size;
            while (true) {
                if (i3 >= i4) {
                    removeAt(i2);
                    break;
                }
                if (jArr2[i3] == j) {
                    break;
                }
                i3++;
            }
            i2--;
        }
        return i != this._size;
    }

    public final boolean addAll(int i, long[] jArr) {
        if (i < 0 || i > this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("");
        }
        if (jArr.length == 0) {
            return false;
        }
        ensureCapacity(this._size + jArr.length);
        long[] jArr2 = this.content;
        int i2 = this._size;
        if (i != i2) {
            ArraysKt___ArraysJvmKt.copyInto(jArr2, jArr2, jArr.length + i, i, i2);
        }
        ArraysKt___ArraysJvmKt.copyInto(jArr, jArr2, i, 0, jArr.length);
        this._size += jArr.length;
        return true;
    }

    public final boolean addAll(LongList longList) {
        return addAll(this._size, longList);
    }

    public final boolean addAll(long[] jArr) {
        return addAll(this._size, jArr);
    }
}
