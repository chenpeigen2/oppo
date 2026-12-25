package com.android.systemui.util.kotlin;

import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class MapUtilsKt {
    public static final <K, V> Map<K, V> filterValuesNotNull(Map<K, ? extends V> map) {
        return mapValuesNotNull(map, new MapUtilsKt$$ExternalSyntheticLambda0());
    }

    public static final <K, V, R> Map<K, R> mapValuesNotNull(Map<K, ? extends V> map, Function1 function1) {
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
        mapValuesNotNullTo(map, mapCreateMapBuilder, function1);
        return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, R, M extends Map<? super K, ? super R>> M mapValuesNotNullTo(Map<? extends K, ? extends V> map, M m, Function1 function1) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            Object objInvoke = function1.invoke(entry);
            if (objInvoke != null) {
                m.put(entry.getKey(), objInvoke);
            }
        }
        return m;
    }
}
