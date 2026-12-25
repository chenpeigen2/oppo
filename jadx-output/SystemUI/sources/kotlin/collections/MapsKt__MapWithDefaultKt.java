package kotlin.collections;

import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class MapsKt__MapWithDefaultKt {
    public static final <K, V> V getOrImplicitDefaultNullable(Map<K, ? extends V> map, K k) {
        if (map instanceof MapWithDefault) {
            return (V) ((MapWithDefault) map).getOrImplicitDefault(k);
        }
        V v = map.get(k);
        if (v != null || map.containsKey(k)) {
            return v;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m(Ripple_androidKt$$ExternalSyntheticOutline0.m(k, "Key ", " is missing in the map."));
        return null;
    }

    public static <K, V> Map<K, V> withDefault(Map<K, ? extends V> map, Function1 function1) {
        return map instanceof MapWithDefault ? withDefault(((MapWithDefault) map).getMap(), function1) : new MapWithDefaultImpl(map, function1);
    }

    public static <K, V> Map<K, V> withDefaultMutable(Map<K, V> map, Function1 function1) {
        return map instanceof MutableMapWithDefault ? withDefaultMutable(((MutableMapWithDefault) map).getMap(), function1) : new MutableMapWithDefaultImpl(map, function1);
    }
}
