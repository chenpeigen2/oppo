package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class CollectionsKt__MutableCollectionsKt extends CollectionsKt__MutableCollectionsJVMKt {
    public static <T> boolean addAll(Collection<? super T> collection, Iterable<? extends T> iterable) {
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    public static <T> Collection<T> convertToListIfNotCollection(Iterable<? extends T> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : CollectionsKt___CollectionsKt.toList(iterable);
    }

    public static final boolean filterInPlace$CollectionsKt__MutableCollectionsKt(List list, Function1 function1, boolean z) {
        int i;
        if (!(list instanceof RandomAccess)) {
            if ((list instanceof KMappedMarker) && !(list instanceof KMutableCollection)) {
                TypeIntrinsics.throwCce(list, "kotlin.collections.MutableIterable");
                throw null;
            }
            try {
                return filterInPlace$CollectionsKt__MutableCollectionsKt((Iterable) list, function1, z);
            } catch (ClassCastException e) {
                Intrinsics.sanitizeStackTrace(TypeIntrinsics.class.getName(), e);
                throw e;
            }
        }
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
        if (lastIndex >= 0) {
            int i2 = 0;
            i = 0;
            while (true) {
                Object obj = list.get(i2);
                if (((Boolean) function1.invoke(obj)).booleanValue() != z) {
                    if (i != i2) {
                        list.set(i, obj);
                    }
                    i++;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        } else {
            i = 0;
        }
        if (i >= list.size()) {
            return false;
        }
        int lastIndex2 = CollectionsKt__CollectionsKt.getLastIndex(list);
        if (i > lastIndex2) {
            return true;
        }
        while (true) {
            list.remove(lastIndex2);
            if (lastIndex2 == i) {
                return true;
            }
            lastIndex2--;
        }
    }

    public static <T> boolean removeAll(Collection<? super T> collection, T[] tArr) {
        return !(tArr.length == 0) && collection.removeAll(ArraysKt___ArraysJvmKt.asList(tArr));
    }

    public static <T> T removeFirst(List<T> list) {
        if (!list.isEmpty()) {
            return list.remove(0);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("List is empty.");
        return null;
    }

    public static <T> T removeFirstOrNull(List<T> list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    public static <T> T removeLast(List<T> list) {
        if (!list.isEmpty()) {
            return list.remove(CollectionsKt__CollectionsKt.getLastIndex(list));
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("List is empty.");
        return null;
    }

    public static <T> T removeLastOrNull(List<T> list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(CollectionsKt__CollectionsKt.getLastIndex(list));
    }

    public static final <T> boolean retainAll(Collection<? super T> collection, Sequence sequence) {
        List list = SequencesKt___SequencesKt.toList(sequence);
        if (!list.isEmpty()) {
            return collection.retainAll(list);
        }
        boolean z = !collection.isEmpty();
        collection.clear();
        return z;
    }

    public static <T> boolean removeAll(Collection<? super T> collection, Sequence sequence) {
        List list = SequencesKt___SequencesKt.toList(sequence);
        return !list.isEmpty() && collection.removeAll(list);
    }

    public static <T> boolean removeAll(Collection<? super T> collection, Iterable<? extends T> iterable) {
        return collection.removeAll(convertToListIfNotCollection(iterable));
    }

    public static <T> boolean removeAll(Iterable<? extends T> iterable, Function1 function1) {
        return filterInPlace$CollectionsKt__MutableCollectionsKt((Iterable) iterable, function1, true);
    }

    public static final <T> boolean retainAll(Collection<? super T> collection, T[] tArr) {
        if (tArr.length == 0) {
            boolean z = !collection.isEmpty();
            collection.clear();
            return z;
        }
        return collection.retainAll(ArraysKt___ArraysJvmKt.asList(tArr));
    }

    public static <T> boolean removeAll(List<T> list, Function1 function1) {
        return filterInPlace$CollectionsKt__MutableCollectionsKt((List) list, function1, true);
    }

    public static <T> boolean retainAll(Collection<? super T> collection, Iterable<? extends T> iterable) {
        return collection.retainAll(convertToListIfNotCollection(iterable));
    }

    public static <T> boolean retainAll(Iterable<? extends T> iterable, Function1 function1) {
        return filterInPlace$CollectionsKt__MutableCollectionsKt((Iterable) iterable, function1, false);
    }

    public static <T> boolean retainAll(List<T> list, Function1 function1) {
        return filterInPlace$CollectionsKt__MutableCollectionsKt((List) list, function1, false);
    }

    public static <T> boolean addAll(Collection<? super T> collection, Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    public static <T> boolean addAll(Collection<? super T> collection, T[] tArr) {
        return collection.addAll(ArraysKt___ArraysJvmKt.asList(tArr));
    }

    public static final boolean filterInPlace$CollectionsKt__MutableCollectionsKt(Iterable iterable, Function1 function1, boolean z) {
        Iterator it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (((Boolean) function1.invoke(it.next())).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }
}
