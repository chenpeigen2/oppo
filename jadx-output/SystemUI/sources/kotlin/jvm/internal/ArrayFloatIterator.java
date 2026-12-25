package kotlin.jvm.internal;

import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.FloatIterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ArrayFloatIterator extends FloatIterator {
    private final float[] array;
    public int index;

    public ArrayFloatIterator(float[] fArr) {
        this.array = fArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.index < this.array.length;
    }

    @Override // kotlin.collections.FloatIterator
    public final float nextFloat() {
        try {
            float[] fArr = this.array;
            int i = this.index;
            this.index = i + 1;
            return fArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.index--;
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m(e.getMessage());
            return 0.0f;
        }
    }
}
