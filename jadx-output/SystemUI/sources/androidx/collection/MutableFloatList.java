package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MutableFloatList extends FloatList {
    public MutableFloatList(int i) {
        this.content = i == 0 ? FloatSetKt.getEmptyFloatArray() : new float[i];
    }

    public final void add(float f) {
        ensureCapacity(this._size + 1);
        float[] fArr = this.content;
        int i = this._size;
        fArr[i] = f;
        this._size = i + 1;
    }

    public final boolean addAll(int i, FloatList floatList) {
        if (i < 0 || i > this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("");
        }
        int i2 = floatList._size;
        if (i2 == 0) {
            return false;
        }
        ensureCapacity(this._size + i2);
        float[] fArr = this.content;
        int i3 = this._size;
        if (i != i3) {
            ArraysKt___ArraysJvmKt.copyInto(fArr, fArr, floatList._size + i, i, i3);
        }
        ArraysKt___ArraysJvmKt.copyInto(floatList.content, fArr, i, 0, floatList._size);
        this._size += floatList._size;
        return true;
    }

    public final void ensureCapacity(int i) {
        float[] fArr = this.content;
        if (fArr.length < i) {
            this.content = Arrays.copyOf(fArr, Math.max(i, (fArr.length * 3) / 2));
        }
    }

    public final int getCapacity() {
        return this.content.length;
    }

    public final void minusAssign(FloatList floatList) {
        float[] fArr = floatList.content;
        int i = floatList._size;
        for (int i2 = 0; i2 < i; i2++) {
            remove(fArr[i2]);
        }
    }

    public final void plusAssign(FloatList floatList) {
        addAll(this._size, floatList);
    }

    public final void remove(float f) {
        float[] fArr = this.content;
        int i = this._size;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                i2 = -1;
                break;
            } else if (f == fArr[i2]) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            removeAt(i2);
        }
    }

    public final boolean removeAll(FloatList floatList) {
        int i = this._size;
        int i2 = floatList._size - 1;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                remove(floatList.get(i3));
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
        float[] fArr = this.content;
        float f = fArr[i];
        int i2 = this._size;
        if (i != i2 - 1) {
            ArraysKt___ArraysJvmKt.copyInto(fArr, fArr, i, i + 1, i2);
        }
        this._size--;
    }

    public final boolean retainAll(float[] fArr) {
        int i = this._size;
        float[] fArr2 = this.content;
        int i2 = i - 1;
        while (true) {
            int i3 = 0;
            int i4 = -1;
            if (-1 >= i2) {
                break;
            }
            float f = fArr2[i2];
            int length = fArr.length;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (fArr[i3] == f) {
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

    public final void plusAssign(float[] fArr) {
        addAll(this._size, fArr);
    }

    public /* synthetic */ MutableFloatList() {
        this(16);
    }

    public final void minusAssign(float[] fArr) {
        for (float f : fArr) {
            remove(f);
        }
    }

    public final boolean removeAll(float[] fArr) {
        int i = this._size;
        for (float f : fArr) {
            remove(f);
        }
        return i != this._size;
    }

    public final boolean retainAll(FloatList floatList) {
        int i = this._size;
        float[] fArr = this.content;
        int i2 = i - 1;
        while (true) {
            int i3 = 0;
            if (-1 >= i2) {
                break;
            }
            float f = fArr[i2];
            float[] fArr2 = floatList.content;
            int i4 = floatList._size;
            while (true) {
                if (i3 >= i4) {
                    removeAt(i2);
                    break;
                }
                if (fArr2[i3] == f) {
                    break;
                }
                i3++;
            }
            i2--;
        }
        return i != this._size;
    }

    public final boolean addAll(int i, float[] fArr) {
        if (i < 0 || i > this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("");
        }
        if (fArr.length == 0) {
            return false;
        }
        ensureCapacity(this._size + fArr.length);
        float[] fArr2 = this.content;
        int i2 = this._size;
        if (i != i2) {
            ArraysKt___ArraysJvmKt.copyInto(fArr2, fArr2, fArr.length + i, i, i2);
        }
        ArraysKt___ArraysJvmKt.copyInto$default(i, 12, fArr, fArr2);
        this._size += fArr.length;
        return true;
    }

    public final boolean addAll(FloatList floatList) {
        return addAll(this._size, floatList);
    }

    public final boolean addAll(float[] fArr) {
        return addAll(this._size, fArr);
    }
}
