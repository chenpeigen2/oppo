package androidx.window.core.layout;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WindowSizeClassGridCreator {
    public static final Set<WindowSizeClass> addHeightDpBreakpoints(Set<WindowSizeClass> set, Set<Integer> set2) {
        Set<WindowSizeClass> set3 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set3, 10));
        Iterator<T> it = set3.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((WindowSizeClass) it.next()).getMinWidthDp()));
        }
        return SetsKt___SetsKt.plus((Set) set, (Iterable) createGridWindowSizeClassSet(CollectionsKt___CollectionsKt.toSet(arrayList), set2));
    }

    public static final Set<WindowSizeClass> createGridWindowSizeClassSet(Set<Integer> set, Set<Integer> set2) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Set<Integer> set3 = set2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set3, 10));
            Iterator<T> it2 = set3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new WindowSizeClass(iIntValue, ((Number) it2.next()).intValue()));
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }
}
