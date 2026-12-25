package kotlin.collections;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class GroupingKt__GroupingJVMKt {
    public static <T, K> Map<K, Integer> eachCount(Grouping grouping) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Object> itSourceIterator = grouping.sourceIterator();
        while (itSourceIterator.hasNext()) {
            Object objKeyOf = grouping.keyOf(itSourceIterator.next());
            Object ref$IntRef = linkedHashMap.get(objKeyOf);
            if (ref$IntRef == null && !linkedHashMap.containsKey(objKeyOf)) {
                ref$IntRef = new Ref$IntRef();
            }
            Ref$IntRef ref$IntRef2 = (Ref$IntRef) ref$IntRef;
            ref$IntRef2.element++;
            linkedHashMap.put(objKeyOf, ref$IntRef2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if ((entry instanceof KMappedMarker) && !(entry instanceof KMutableMap.Entry)) {
                TypeIntrinsics.throwCce(entry, "kotlin.collections.MutableMap.MutableEntry");
                throw null;
            }
            entry.setValue(Integer.valueOf(((Ref$IntRef) entry.getValue()).element));
        }
        return TypeIntrinsics.asMutableMap(linkedHashMap);
    }
}
