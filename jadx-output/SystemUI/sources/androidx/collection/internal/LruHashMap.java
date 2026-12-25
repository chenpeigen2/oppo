package androidx.collection.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LruHashMap {
    private final LinkedHashMap<Object, Object> map;

    public LruHashMap(LruHashMap lruHashMap) {
        this(16);
        for (Map.Entry<Object, Object> entry : lruHashMap.getEntries()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public final Object get(Object obj) {
        return this.map.get(obj);
    }

    public final Set<Map.Entry<Object, Object>> getEntries() {
        return this.map.entrySet();
    }

    public final boolean isEmpty() {
        return this.map.isEmpty();
    }

    public final Object put(Object obj, Object obj2) {
        return this.map.put(obj, obj2);
    }

    public final Object remove(Object obj) {
        return this.map.remove(obj);
    }

    public LruHashMap(int i) {
        this.map = new LinkedHashMap<>(i, 0.75f, true);
    }
}
