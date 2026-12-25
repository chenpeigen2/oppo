package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BufferIterator extends AbstractListIterator {
    private final Object[] buffer;

    public BufferIterator(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.buffer = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        Object[] objArr = this.buffer;
        int index = getIndex();
        setIndex(index + 1);
        return objArr[index];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        Object[] objArr = this.buffer;
        setIndex(getIndex() - 1);
        return objArr[getIndex()];
    }
}
