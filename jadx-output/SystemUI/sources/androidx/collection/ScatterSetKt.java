package androidx.collection;

import java.util.Collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ScatterSetKt {
    private static final MutableScatterSet EmptyScatterSet = new MutableScatterSet(0);

    public static final <E> ScatterSet emptyScatterSet() {
        return EmptyScatterSet;
    }

    public static final <E> MutableScatterSet mutableScatterSetOf(E e, E e2, E e3) {
        MutableScatterSet mutableScatterSet = new MutableScatterSet(3);
        mutableScatterSet.plusAssign(e);
        mutableScatterSet.plusAssign(e2);
        mutableScatterSet.plusAssign(e3);
        return mutableScatterSet;
    }

    public static final <E> ScatterSet scatterSetOf(E... eArr) {
        MutableScatterSet mutableScatterSet = new MutableScatterSet(eArr.length);
        mutableScatterSet.plusAssign((Object[]) eArr);
        return mutableScatterSet;
    }

    public static final <E> MutableScatterSet toMutableScatterSet(Collection<? extends E> collection) {
        MutableScatterSet mutableScatterSet = new MutableScatterSet(collection.size());
        mutableScatterSet.addAll(collection);
        return mutableScatterSet;
    }

    public static final <E> ScatterSet toScatterSet(Collection<? extends E> collection) {
        return collection.isEmpty() ? emptyScatterSet() : toMutableScatterSet(collection);
    }

    public static final <E> ScatterSet scatterSetOf(E e) {
        return mutableScatterSetOf(e);
    }

    public static final <E> ScatterSet scatterSetOf(E e, E e2) {
        return mutableScatterSetOf(e, e2);
    }

    public static final <E> ScatterSet scatterSetOf(E e, E e2, E e3) {
        return mutableScatterSetOf(e, e2, e3);
    }

    public static final <E> ScatterSet scatterSetOf() {
        return EmptyScatterSet;
    }

    public static final <E> MutableScatterSet toMutableScatterSet(ScatterSet scatterSet) {
        MutableScatterSet mutableScatterSet = new MutableScatterSet(scatterSet.getSize());
        mutableScatterSet.addAll(scatterSet);
        return mutableScatterSet;
    }

    public static final <E> MutableScatterSet mutableScatterSetOf(E e) {
        MutableScatterSet mutableScatterSet = new MutableScatterSet(1);
        mutableScatterSet.plusAssign(e);
        return mutableScatterSet;
    }

    public static final <E> ScatterSet toScatterSet(ScatterSet scatterSet) {
        return scatterSet.isEmpty() ? emptyScatterSet() : toMutableScatterSet(scatterSet);
    }

    public static final <E> MutableScatterSet mutableScatterSetOf(E e, E e2) {
        MutableScatterSet mutableScatterSet = new MutableScatterSet(2);
        mutableScatterSet.plusAssign(e);
        mutableScatterSet.plusAssign(e2);
        return mutableScatterSet;
    }

    public static final <E> MutableScatterSet mutableScatterSetOf() {
        return new MutableScatterSet();
    }

    public static final <E> MutableScatterSet mutableScatterSetOf(E... eArr) {
        MutableScatterSet mutableScatterSet = new MutableScatterSet(eArr.length);
        mutableScatterSet.plusAssign((Object[]) eArr);
        return mutableScatterSet;
    }
}
