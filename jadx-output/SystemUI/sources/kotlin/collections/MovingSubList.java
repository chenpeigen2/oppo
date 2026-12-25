package kotlin.collections;

import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.AbstractList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MovingSubList extends AbstractList implements RandomAccess {
    public int _size;
    public int fromIndex;
    private final List<Object> list;

    public MovingSubList(List<Object> list) {
        this.list = list;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractList.Companion companion = AbstractList.Companion;
        int i2 = this._size;
        companion.getClass();
        AbstractList.Companion.checkElementIndex$kotlin_stdlib(i, i2);
        return this.list.get(this.fromIndex + i);
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
        return this._size;
    }

    public final void move$1(int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int size = this.list.size();
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, size);
        this.fromIndex = i;
        this._size = i2 - i;
    }
}
