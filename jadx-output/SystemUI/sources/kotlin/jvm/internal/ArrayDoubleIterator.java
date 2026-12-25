package kotlin.jvm.internal;

import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.DoubleIterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ArrayDoubleIterator extends DoubleIterator {
    private final double[] array;
    public int index;

    public ArrayDoubleIterator(double[] dArr) {
        this.array = dArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.index < this.array.length;
    }

    @Override // kotlin.collections.DoubleIterator
    public final double nextDouble() {
        try {
            double[] dArr = this.array;
            int i = this.index;
            this.index = i + 1;
            return dArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.index--;
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m(e.getMessage());
            return 0.0d;
        }
    }
}
