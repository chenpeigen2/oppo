package com.android.systemui.statusbar.notification.collection.listbuilder;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilder$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SemiStableSort {
    public static final Companion Companion = new Companion();
    private final Lazy preallocatedAdditions$delegate;
    private final Lazy preallocatedMapToIndex$delegate;
    private final Lazy preallocatedMapToIndexComparator$delegate;
    private final Lazy preallocatedWorkspace$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public static final void access$insertPreSortedElementsWithFewestMisOrderings(Companion companion, List list, Iterable iterable, Comparator comparator) {
            companion.getClass();
            if (SemiStableSortKt.getDEBUG()) {
                System.out.println((Object) ("  To " + list + " insert " + iterable + " with fewest misordering"));
            }
            int i = 0;
            for (Object obj : iterable) {
                if (SemiStableSortKt.getDEBUG()) {
                    System.out.println((Object) ("    need to add " + obj + " to " + list + ", starting at " + i));
                }
                if (SemiStableSortKt.getDEBUG()) {
                    System.out.print((Object) "      ");
                }
                int size = list.size();
                int iSignum = 0;
                int i2 = 0;
                int i3 = i;
                while (i < size) {
                    iSignum += Integer.signum(comparator.compare(obj, list.get(i)));
                    if (iSignum > i2) {
                        i3 = i + 1;
                        i2 = iSignum;
                    }
                    if (SemiStableSortKt.getDEBUG()) {
                        System.out.print((Object) MutableVectorKt$$ExternalSyntheticOutline0.m("sum[", i, iSignum, "]=", ", "));
                    }
                    i++;
                }
                if (SemiStableSortKt.getDEBUG()) {
                    System.out.println((Object) ("inserting " + obj + " at " + i3));
                }
                list.add(i3, obj);
                i = i3 + 1;
            }
        }

        public final <T> boolean isSorted(List<? extends T> list, Comparator<T> comparator) {
            if (list.size() <= 1) {
                return true;
            }
            Iterator<? extends T> it = list.iterator();
            T next = it.next();
            while (it.hasNext()) {
                T next2 = it.next();
                if (comparator.compare(next, next2) > 0) {
                    return false;
                }
                next = next2;
            }
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface StableOrder {
        Integer getRank(Object obj);
    }

    public SemiStableSort() {
        final int i = 0;
        this.preallocatedWorkspace$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.notification.collection.listbuilder.SemiStableSort$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new ArrayList();
                    case 1:
                        return new ArrayList();
                    default:
                        return new HashMap();
                }
            }
        });
        final int i2 = 1;
        this.preallocatedAdditions$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.notification.collection.listbuilder.SemiStableSort$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new ArrayList();
                    case 1:
                        return new ArrayList();
                    default:
                        return new HashMap();
                }
            }
        });
        final int i3 = 2;
        this.preallocatedMapToIndex$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.statusbar.notification.collection.listbuilder.SemiStableSort$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return new ArrayList();
                    case 1:
                        return new ArrayList();
                    default:
                        return new HashMap();
                }
            }
        });
        SemiStableSort$$ExternalSyntheticLambda3 semiStableSort$$ExternalSyntheticLambda3 = new SemiStableSort$$ExternalSyntheticLambda3();
        semiStableSort$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.preallocatedMapToIndexComparator$delegate = LazyKt__LazyJVMKt.lazy(semiStableSort$$ExternalSyntheticLambda3);
    }

    public final ArrayList<Object> getPreallocatedAdditions() {
        return (ArrayList) this.preallocatedAdditions$delegate.getValue();
    }

    public final HashMap<Object, Integer> getPreallocatedMapToIndex() {
        return (HashMap) this.preallocatedMapToIndex$delegate.getValue();
    }

    public final Comparator<Object> getPreallocatedMapToIndexComparator() {
        return (Comparator) this.preallocatedMapToIndexComparator$delegate.getValue();
    }

    public final ArrayList<Object> getPreallocatedWorkspace() {
        return (ArrayList) this.preallocatedWorkspace$delegate.getValue();
    }

    public final <T> boolean sort(List<T> list, StableOrder stableOrder, Comparator<? super T> comparator) {
        getPreallocatedWorkspace().clear();
        ArrayList<Object> preallocatedWorkspace = getPreallocatedWorkspace();
        boolean zSortTo = sortTo(list, stableOrder, comparator, preallocatedWorkspace);
        list.clear();
        list.addAll(preallocatedWorkspace);
        getPreallocatedWorkspace().clear();
        return zSortTo;
    }

    public final <T> boolean sortTo(Iterable<? extends T> iterable, StableOrder stableOrder, Comparator<? super T> comparator, List<T> list) {
        if (SemiStableSortKt.getDEBUG()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            for (T t : iterable) {
                arrayList.add(TuplesKt.to(t, ((ShadeListBuilder$$ExternalSyntheticLambda0) stableOrder).getRank(t)));
            }
            System.out.println((Object) ("\n> START from " + arrayList));
        }
        List<T> listSubList = list.isEmpty() ? list : null;
        if (listSubList == null) {
            listSubList = list.subList(list.size(), list.size());
        }
        List<T> list2 = listSubList;
        for (T t2 : iterable) {
            if (((ShadeListBuilder$$ExternalSyntheticLambda0) stableOrder).getRank(t2) != null) {
                list2.add(t2);
            }
        }
        if (listSubList.size() > 1) {
            SemiStableSort$sortTo$$inlined$sortBy$1 semiStableSort$sortTo$$inlined$sortBy$1 = new SemiStableSort$sortTo$$inlined$sortBy$1(0);
            semiStableSort$sortTo$$inlined$sortBy$1.$stableOrder$inlined = stableOrder;
            VarHandle.storeStoreFence();
            CollectionsKt__MutableCollectionsJVMKt.sortWith(listSubList, semiStableSort$sortTo$$inlined$sortBy$1);
        }
        boolean zIsSorted = Companion.isSorted(listSubList, comparator);
        getPreallocatedAdditions().clear();
        ArrayList<Object> preallocatedAdditions = getPreallocatedAdditions();
        for (T t3 : iterable) {
            if (((ShadeListBuilder$$ExternalSyntheticLambda0) stableOrder).getRank(t3) == null) {
                preallocatedAdditions.add(t3);
            }
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(preallocatedAdditions, comparator);
        Companion.access$insertPreSortedElementsWithFewestMisOrderings(Companion, listSubList, preallocatedAdditions, comparator);
        getPreallocatedAdditions().clear();
        return zIsSorted;
    }

    public final <T> boolean stabilizeTo(Iterable<? extends T> iterable, StableOrder stableOrder, List<T> list) {
        List<T> listSubList = list.isEmpty() ? list : null;
        if (listSubList == null) {
            listSubList = list.subList(list.size(), list.size());
        }
        List<T> list2 = listSubList;
        for (T t : iterable) {
            if (((ShadeListBuilder$$ExternalSyntheticLambda0) stableOrder).getRank(t) != null) {
                list2.add(t);
            }
        }
        SemiStableSort$sortTo$$inlined$sortBy$1 semiStableSort$sortTo$$inlined$sortBy$1 = new SemiStableSort$sortTo$$inlined$sortBy$1(1);
        semiStableSort$sortTo$$inlined$sortBy$1.$stableOrder$inlined = stableOrder;
        VarHandle.storeStoreFence();
        boolean zIsSorted = Companion.isSorted(listSubList, semiStableSort$sortTo$$inlined$sortBy$1);
        if (!zIsSorted) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(listSubList, semiStableSort$sortTo$$inlined$sortBy$1);
        }
        if (listSubList.isEmpty()) {
            List<T> list3 = listSubList;
            for (T t2 : iterable) {
                if (((ShadeListBuilder$$ExternalSyntheticLambda0) stableOrder).getRank(t2) == null) {
                    list3.add(t2);
                }
            }
            return zIsSorted;
        }
        getPreallocatedAdditions().clear();
        ArrayList<Object> preallocatedAdditions = getPreallocatedAdditions();
        for (T t3 : iterable) {
            if (((ShadeListBuilder$$ExternalSyntheticLambda0) stableOrder).getRank(t3) == null) {
                preallocatedAdditions.add(t3);
            }
        }
        if (!preallocatedAdditions.isEmpty()) {
            getPreallocatedMapToIndex().clear();
            int i = 0;
            for (T t4 : iterable) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                getPreallocatedMapToIndex().put(t4, Integer.valueOf(i));
                i = i2;
            }
            Companion.access$insertPreSortedElementsWithFewestMisOrderings(Companion, listSubList, preallocatedAdditions, getPreallocatedMapToIndexComparator());
            getPreallocatedMapToIndex().clear();
        }
        getPreallocatedAdditions().clear();
        return zIsSorted;
    }
}
