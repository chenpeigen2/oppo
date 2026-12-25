package androidx.collection;

import java.util.Collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class OrderedScatterSetKt {
    private static final MutableOrderedScatterSet EmptyOrderedScatterSet = new MutableOrderedScatterSet(0);

    public static final <E> OrderedScatterSet emptyOrderedScatterSet() {
        return EmptyOrderedScatterSet;
    }

    public static final <E> MutableOrderedScatterSet mutableOrderedScatterSetOf(E e, E e2, E e3) {
        MutableOrderedScatterSet mutableOrderedScatterSet = new MutableOrderedScatterSet(3);
        mutableOrderedScatterSet.plusAssign(e);
        mutableOrderedScatterSet.plusAssign(e2);
        mutableOrderedScatterSet.plusAssign(e3);
        return mutableOrderedScatterSet;
    }

    public static final <E> OrderedScatterSet orderedScatterSetOf(E... eArr) {
        MutableOrderedScatterSet mutableOrderedScatterSet = new MutableOrderedScatterSet(eArr.length);
        mutableOrderedScatterSet.plusAssign((Object[]) eArr);
        return mutableOrderedScatterSet;
    }

    public static final <E> MutableOrderedScatterSet toMutableOrderedScatterSet(Collection<? extends E> collection) {
        MutableOrderedScatterSet mutableOrderedScatterSet = new MutableOrderedScatterSet(collection.size());
        mutableOrderedScatterSet.addAll(collection);
        return mutableOrderedScatterSet;
    }

    public static final <E> OrderedScatterSet toOrderedScatterSet(Collection<? extends E> collection) {
        return collection.isEmpty() ? emptyOrderedScatterSet() : toMutableOrderedScatterSet(collection);
    }

    public static final <E> OrderedScatterSet orderedScatterSetOf(E e) {
        return mutableOrderedScatterSetOf(e);
    }

    public static final <E> OrderedScatterSet orderedScatterSetOf(E e, E e2) {
        return mutableOrderedScatterSetOf(e, e2);
    }

    public static final <E> OrderedScatterSet orderedScatterSetOf(E e, E e2, E e3) {
        return mutableOrderedScatterSetOf(e, e2, e3);
    }

    public static final <E> OrderedScatterSet orderedScatterSetOf() {
        return EmptyOrderedScatterSet;
    }

    public static final <E> MutableOrderedScatterSet toMutableOrderedScatterSet(OrderedScatterSet orderedScatterSet) {
        MutableOrderedScatterSet mutableOrderedScatterSet = new MutableOrderedScatterSet(orderedScatterSet.getSize());
        mutableOrderedScatterSet.addAll(orderedScatterSet);
        return mutableOrderedScatterSet;
    }

    public static final <E> MutableOrderedScatterSet mutableOrderedScatterSetOf(E e) {
        MutableOrderedScatterSet mutableOrderedScatterSet = new MutableOrderedScatterSet(1);
        mutableOrderedScatterSet.plusAssign(e);
        return mutableOrderedScatterSet;
    }

    public static final <E> OrderedScatterSet toOrderedScatterSet(OrderedScatterSet orderedScatterSet) {
        return orderedScatterSet._size == 0 ? emptyOrderedScatterSet() : toMutableOrderedScatterSet(orderedScatterSet);
    }

    public static final <E> MutableOrderedScatterSet mutableOrderedScatterSetOf(E e, E e2) {
        MutableOrderedScatterSet mutableOrderedScatterSet = new MutableOrderedScatterSet(2);
        mutableOrderedScatterSet.plusAssign(e);
        mutableOrderedScatterSet.plusAssign(e2);
        return mutableOrderedScatterSet;
    }

    public static final <E> MutableOrderedScatterSet mutableOrderedScatterSetOf() {
        return new MutableOrderedScatterSet(6);
    }

    public static final <E> MutableOrderedScatterSet mutableOrderedScatterSetOf(E... eArr) {
        MutableOrderedScatterSet mutableOrderedScatterSet = new MutableOrderedScatterSet(eArr.length);
        mutableOrderedScatterSet.plusAssign((Object[]) eArr);
        return mutableOrderedScatterSet;
    }
}
