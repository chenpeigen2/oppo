package kotlin.jvm.internal;

import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.ByteIterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ArrayByteIterator extends ByteIterator {
    private final byte[] array;
    public int index;

    public ArrayByteIterator(byte[] bArr) {
        this.array = bArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.index < this.array.length;
    }

    @Override // kotlin.collections.ByteIterator
    public final byte nextByte() {
        try {
            byte[] bArr = this.array;
            int i = this.index;
            this.index = i + 1;
            return bArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.index--;
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m(e.getMessage());
            return (byte) 0;
        }
    }
}
