package com.android.systemui.kairos.util;

import com.android.systemui.kairos.util.Maybe;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class MapPatchKt {
    public static final <K, V> Map<K, V> applyPatch(Map<K, ? extends V> map, Map<K, ? extends Maybe> map2) {
        Pair pairPartitionEithers = EitherKt.partitionEithers(SequencesKt___SequencesKt.map(MapsKt___MapsKt.asSequence(map2), new MapPatchKt$$ExternalSyntheticLambda0()));
        return MapsKt__MapsKt.plus(MapsKt__MapsKt.minus((Map) map, (Iterable) CollectionsKt___CollectionsKt.toSet((List) pairPartitionEithers.component2())), (List) pairPartitionEithers.component1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, Maybe> mapPatchFromFullDiff(Map<K, ? extends V> map, Map<K, ? extends V> map2) {
        Set setMinus = SetsKt___SetsKt.minus((Set) map.keySet(), (Iterable) map2.keySet());
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
        for (Map.Entry<K, ? extends V> entry : map2.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            Object objMaybeOf = (map.containsKey(key) && Intrinsics.areEqual(value, map.get(key))) ? MaybeKt.maybeOf() : MaybeKt.maybeOf(value);
            if (objMaybeOf != Maybe.MissingValue.INSTANCE) {
                mapCreateMapBuilder.put(entry.getKey(), objMaybeOf);
            }
        }
        Map mapBuild = MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
        HashMap map3 = new HashMap();
        Iterator it = setMinus.iterator();
        while (it.hasNext()) {
            map3.put(it.next(), new Maybe(MaybeKt.maybeOf()));
        }
        for (Map.Entry<K, V> entry2 : mapBuild.entrySet()) {
            map3.put(entry2.getKey(), new Maybe(MaybeKt.maybeOf(entry2.getValue())));
        }
        return map3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, Maybe> mapPatchFromKeyDiff(Map<K, ? extends V> map, Map<K, ? extends V> map2) {
        Set setMinus = SetsKt___SetsKt.minus((Set) map.keySet(), (Iterable) map2.keySet());
        Map mapMinus = MapsKt__MapsKt.minus((Map) map2, (Iterable) map.keySet());
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
        Iterator it = setMinus.iterator();
        while (it.hasNext()) {
            mapCreateMapBuilder.put(it.next(), new Maybe(MaybeKt.maybeOf()));
        }
        for (Map.Entry<K, V> entry : mapMinus.entrySet()) {
            mapCreateMapBuilder.put(entry.getKey(), new Maybe(MaybeKt.maybeOf(entry.getValue())));
        }
        return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, Maybe> toMapPatch(Map<K, ? extends V> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), new Maybe(MaybeKt.maybeOf(entry.getValue())));
        }
        return linkedHashMap;
    }
}
