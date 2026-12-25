package dagger.internal;

import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MapBuilder {
    public Map contributions;

    public static MapBuilder newMapBuilder(int i) {
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.contributions = new LinkedHashMap(i < 3 ? i + 1 : i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : Integer.MAX_VALUE);
        VarHandle.storeStoreFence();
        return mapBuilder;
    }

    public final Map build() {
        return this.contributions.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.contributions);
    }

    public final void put(Object obj, Object obj2) {
        this.contributions.put(obj, obj2);
    }
}
