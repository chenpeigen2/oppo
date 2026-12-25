package com.android.systemui.compose;

import androidx.collection.IntSetKt;
import androidx.collection.MutableIntSet;
import androidx.compose.runtime.RecomposeScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScopeData {
    private final MutableIntSet invalidationIds = IntSetKt.mutableIntSetOf();
    private final MutableIntSet readIds = IntSetKt.mutableIntSetOf();
    private final RecomposeScope scope;
    public boolean startedSlice;

    public ScopeData(RecomposeScope recomposeScope) {
        this.scope = recomposeScope;
    }

    public final boolean getStartedSlice() {
        return this.startedSlice;
    }

    public final boolean hasInvalidations() {
        return this.invalidationIds._size != 0;
    }

    public final boolean hasRead(Object obj) {
        return this.readIds.contains(RecompositionTracerKt.identityHashCode(obj));
    }

    public final void invalidateWith(Object obj) {
        this.invalidationIds.plusAssign(RecompositionTracerKt.identityHashCode(obj));
    }

    public final long[] invalidationFlowIds() {
        int i;
        int i2;
        int i3;
        int i4;
        long[] jArr = new long[this.invalidationIds.getSize()];
        MutableIntSet mutableIntSet = this.invalidationIds;
        int[] iArr = mutableIntSet.elements;
        long[] jArr2 = mutableIntSet.metadata;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                long j = jArr2[i5];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8;
                    int i8 = 8 - ((~(i5 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((255 & j) < 128) {
                            i2 = i5;
                            i3 = i7;
                            i4 = i9;
                            jArr[i6] = (RecompositionTracerKt.identityHashCode(this.scope) << 32) | iArr[(i5 << 3) + i9];
                            i6++;
                        } else {
                            i2 = i5;
                            i3 = i7;
                            i4 = i9;
                        }
                        j >>= i3;
                        i9 = i4 + 1;
                        i7 = i3;
                        i5 = i2;
                    }
                    int i10 = i5;
                    if (i8 != i7) {
                        break;
                    }
                    i = i10;
                } else {
                    i = i5;
                }
                if (i == length) {
                    break;
                }
                i5 = i + 1;
            }
        }
        return jArr;
    }

    public final void read(Object obj) {
        this.readIds.plusAssign(RecompositionTracerKt.identityHashCode(obj));
    }

    public final void resetInvalidations() {
        this.invalidationIds.clear();
    }

    public final void resetReads() {
        this.readIds.clear();
    }

    public final void setStartedSlice(boolean z) {
        this.startedSlice = z;
    }
}
