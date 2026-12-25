package com.google.common.primitives;

import com.google.common.base.Preconditions;
import com.oplus.utrace.lib.SdkConfigData;
import java.io.Serializable;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ImmutableIntArray implements Serializable {
    public static final ImmutableIntArray EMPTY = new ImmutableIntArray(new int[0]);
    private final int[] array;
    private final int end;

    public ImmutableIntArray(int[] iArr) {
        int length = iArr.length;
        this.array = iArr;
        this.end = length;
    }

    public final boolean contains() {
        int i = 0;
        while (true) {
            if (i >= this.end) {
                i = -1;
                break;
            }
            if (this.array[i] == 6) {
                break;
            }
            i++;
        }
        return i >= 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ImmutableIntArray) {
            ImmutableIntArray immutableIntArray = (ImmutableIntArray) obj;
            if (this.end == immutableIntArray.end) {
                for (int i = 0; i < this.end; i++) {
                    if (get(i) == immutableIntArray.get(i)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int get(int i) {
        Preconditions.checkElementIndex(i, this.end);
        return this.array[i];
    }

    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.end; i2++) {
            i = (i * 31) + this.array[i2];
        }
        return i;
    }

    public final int length() {
        return this.end;
    }

    public Object readResolve() {
        return this.end == 0 ? EMPTY : this;
    }

    public final String toString() {
        int i = this.end;
        if (i == 0) {
            return SdkConfigData.EMPTY_JSON_ARRAY;
        }
        StringBuilder sb = new StringBuilder(i * 5);
        sb.append('[');
        sb.append(this.array[0]);
        for (int i2 = 1; i2 < this.end; i2++) {
            sb.append(", ");
            sb.append(this.array[i2]);
        }
        sb.append(']');
        return sb.toString();
    }

    public Object writeReplace() {
        return this.end < this.array.length ? new ImmutableIntArray(Arrays.copyOfRange(this.array, 0, this.end)) : this;
    }
}
