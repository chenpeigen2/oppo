package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.internal.System_jvmKt;
import androidx.compose.runtime.internal.WeakReference;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SnapshotWeakSet {
    public int size;
    private int[] hashes = new int[16];
    private WeakReference[] values = new WeakReference[16];

    public final boolean add(Object obj) {
        int i = this.size;
        int iIdentityHashCode = System_jvmKt.identityHashCode(obj);
        int i2 = -1;
        if (i > 0) {
            int i3 = this.size - 1;
            int i4 = 0;
            while (true) {
                if (i4 > i3) {
                    i2 = -(i4 + 1);
                    break;
                }
                int i5 = (i4 + i3) >>> 1;
                int i6 = this.hashes[i5];
                if (i6 < iIdentityHashCode) {
                    i4 = i5 + 1;
                } else if (i6 <= iIdentityHashCode) {
                    WeakReference weakReference = this.values[i5];
                    if (obj != (weakReference != null ? weakReference.get() : null)) {
                        for (int i7 = i5 - 1; -1 < i7 && this.hashes[i7] == iIdentityHashCode; i7--) {
                            WeakReference weakReference2 = this.values[i7];
                            if ((weakReference2 != null ? weakReference2.get() : null) == obj) {
                                i2 = i7;
                                break;
                            }
                        }
                        i5++;
                        int i8 = this.size;
                        while (true) {
                            if (i5 >= i8) {
                                i2 = -(this.size + 1);
                                break;
                            }
                            if (this.hashes[i5] != iIdentityHashCode) {
                                i2 = -(i5 + 1);
                                break;
                            }
                            WeakReference weakReference3 = this.values[i5];
                            if ((weakReference3 != null ? weakReference3.get() : null) == obj) {
                                break;
                            }
                            i5++;
                        }
                    } else {
                        i2 = i5;
                    }
                } else {
                    i3 = i5 - 1;
                }
            }
            if (i2 >= 0) {
                return false;
            }
        }
        int i9 = -(i2 + 1);
        WeakReference[] weakReferenceArr = this.values;
        int length = weakReferenceArr.length;
        if (i == length) {
            int i10 = length * 2;
            WeakReference[] weakReferenceArr2 = new WeakReference[i10];
            int[] iArr = new int[i10];
            int i11 = i9 + 1;
            System.arraycopy(weakReferenceArr, i9, weakReferenceArr2, i11, i - i9);
            System.arraycopy(this.values, 0, weakReferenceArr2, 0, i9);
            ArraysKt___ArraysJvmKt.copyInto(this.hashes, iArr, i11, i9, i);
            ArraysKt___ArraysJvmKt.copyInto$default(0, i9, this.hashes, iArr, 6);
            this.values = weakReferenceArr2;
            this.hashes = iArr;
        } else {
            int i12 = i9 + 1;
            System.arraycopy(weakReferenceArr, i9, weakReferenceArr, i12, i - i9);
            int[] iArr2 = this.hashes;
            ArraysKt___ArraysJvmKt.copyInto(iArr2, iArr2, i12, i9, i);
        }
        this.values[i9] = new WeakReference(obj);
        this.hashes[i9] = iIdentityHashCode;
        this.size++;
        return true;
    }

    public final int[] getHashes$runtime() {
        return this.hashes;
    }

    public final int getSize$runtime() {
        return this.size;
    }

    public final WeakReference[] getValues$runtime() {
        return this.values;
    }

    public final boolean isValid$runtime() {
        WeakReference weakReference;
        int i = this.size;
        WeakReference[] weakReferenceArr = this.values;
        int[] iArr = this.hashes;
        int length = weakReferenceArr.length;
        if (i > length) {
            return false;
        }
        int i2 = Integer.MIN_VALUE;
        int i3 = 0;
        while (i3 < i) {
            int i4 = iArr[i3];
            if (i4 < i2 || (weakReference = weakReferenceArr[i3]) == null) {
                return false;
            }
            T t = weakReference.get();
            if (t != 0 && i4 != System_jvmKt.identityHashCode(t)) {
                return false;
            }
            i3++;
            i2 = i4;
        }
        while (i < length) {
            if (iArr[i] != 0 || weakReferenceArr[i] != null) {
                return false;
            }
            i++;
        }
        return true;
    }

    public final void removeIf(Function1 function1) {
        int size$runtime = getSize$runtime();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= size$runtime) {
                break;
            }
            WeakReference weakReference = getValues$runtime()[i];
            Object obj = weakReference != null ? weakReference.get() : null;
            if (obj != null && !((Boolean) function1.invoke(obj)).booleanValue()) {
                if (i2 != i) {
                    getValues$runtime()[i2] = weakReference;
                    getHashes$runtime()[i2] = getHashes$runtime()[i];
                }
                i2++;
            }
            i++;
        }
        for (int i3 = i2; i3 < size$runtime; i3++) {
            getValues$runtime()[i3] = null;
            getHashes$runtime()[i3] = 0;
        }
        if (i2 != size$runtime) {
            setSize$runtime(i2);
        }
    }

    public final void setHashes$runtime(int[] iArr) {
        this.hashes = iArr;
    }

    public final void setSize$runtime(int i) {
        this.size = i;
    }

    public final void setValues$runtime(WeakReference[] weakReferenceArr) {
        this.values = weakReferenceArr;
    }
}
