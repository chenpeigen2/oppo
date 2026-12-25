package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ObjectListKt {
    private static final Object[] EmptyArray = new Object[0];
    private static final ObjectList EmptyObjectList = new MutableObjectList(0);

    public static final void access$checkIndex(int i, List list) {
        int size = list.size();
        if (i < 0 || i >= size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("Index " + i + " is out of bounds. The list has " + size + " elements.");
        }
    }

    public static final void access$checkSubIndex(int i, int i2, List list) {
        int size = list.size();
        if (i > i2) {
            RuntimeHelpersKt.throwIllegalArgumentException("Indices are out of order. fromIndex (" + i + ") is greater than toIndex (" + i2 + ").");
        }
        if (i < 0) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("fromIndex (" + i + ") is less than 0.");
        }
        if (i2 > size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("toIndex (" + i2 + ") is more than than the list size (" + size + ')');
        }
    }

    public static final <E> ObjectList emptyObjectList() {
        return EmptyObjectList;
    }

    public static final <E> MutableObjectList mutableObjectListOf(E e, E e2, E e3) {
        MutableObjectList mutableObjectList = new MutableObjectList(3);
        mutableObjectList.add(e);
        mutableObjectList.add(e2);
        mutableObjectList.add(e3);
        return mutableObjectList;
    }

    public static final <E> ObjectList objectListOf(E... eArr) {
        MutableObjectList mutableObjectList = new MutableObjectList(eArr.length);
        mutableObjectList.plusAssign(eArr);
        return mutableObjectList;
    }

    public static final <E> ObjectList objectListOf(E e) {
        return mutableObjectListOf(e);
    }

    public static final <E> ObjectList objectListOf(E e, E e2) {
        return mutableObjectListOf(e, e2);
    }

    public static final <E> ObjectList objectListOf(E e, E e2, E e3) {
        return mutableObjectListOf(e, e2, e3);
    }

    public static final <E> ObjectList objectListOf() {
        return EmptyObjectList;
    }

    public static final <E> MutableObjectList mutableObjectListOf(E e) {
        MutableObjectList mutableObjectList = new MutableObjectList(1);
        mutableObjectList.add(e);
        return mutableObjectList;
    }

    public static final <E> MutableObjectList mutableObjectListOf(E e, E e2) {
        MutableObjectList mutableObjectList = new MutableObjectList(2);
        mutableObjectList.add(e);
        mutableObjectList.add(e2);
        return mutableObjectList;
    }

    public static final <E> MutableObjectList mutableObjectListOf() {
        return new MutableObjectList();
    }

    public static final <E> MutableObjectList mutableObjectListOf(E... eArr) {
        MutableObjectList mutableObjectList = new MutableObjectList(eArr.length);
        mutableObjectList.plusAssign(eArr);
        return mutableObjectList;
    }
}
