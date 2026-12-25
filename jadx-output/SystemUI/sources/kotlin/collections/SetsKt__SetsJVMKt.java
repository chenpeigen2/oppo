package kotlin.collections;

import java.util.Collections;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.builders.SetBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SetsKt__SetsJVMKt {
    public static <E> Set<E> build(Set<E> set) {
        return ((SetBuilder) set).build();
    }

    public static <E> Set<E> createSetBuilder(int i) {
        return new SetBuilder(new MapBuilder(i));
    }

    public static <T> Set<T> setOf(T t) {
        return Collections.singleton(t);
    }

    public static <T> TreeSet<T> sortedSetOf(T... tArr) {
        return (TreeSet) ArraysKt___ArraysKt.toCollection(tArr, new TreeSet());
    }

    public static <E> Set<E> createSetBuilder() {
        return new SetBuilder();
    }

    public static final <T> TreeSet<T> sortedSetOf(Comparator<? super T> comparator, T... tArr) {
        return (TreeSet) ArraysKt___ArraysKt.toCollection(tArr, new TreeSet(comparator));
    }
}
