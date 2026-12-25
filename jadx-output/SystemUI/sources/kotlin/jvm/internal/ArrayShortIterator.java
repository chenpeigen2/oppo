package kotlin.jvm.internal;

import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.ShortIterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ArrayShortIterator extends ShortIterator {
    private final short[] array;
    public int index;

    public ArrayShortIterator(short[] sArr) {
        this.array = sArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.index < this.array.length;
    }

    @Override // kotlin.collections.ShortIterator
    public final short nextShort() {
        try {
            short[] sArr = this.array;
            int i = this.index;
            this.index = i + 1;
            return sArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.index--;
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m(e.getMessage());
            return (short) 0;
        }
    }
}
