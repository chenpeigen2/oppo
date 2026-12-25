package kotlin.collections;

import java.util.Map;
import kotlin.jvm.internal.markers.KMutableMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface MutableMapWithDefault extends Map, MapWithDefault, KMutableMap {
    @Override // kotlin.collections.MapWithDefault
    Map<Object, Object> getMap();
}
