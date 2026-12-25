package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Map;
import kotlin.collections.AbstractMutableSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AbstractMapBuilderEntries extends AbstractMutableSet {
    public final boolean contains(Map.Entry<Object, Object> entry) {
        if ((entry != null ? entry : null) == null) {
            return false;
        }
        return containsEntry(entry);
    }

    public abstract boolean containsEntry(Map.Entry<Object, Object> entry);

    public final boolean remove(Map.Entry<Object, Object> entry) {
        if ((entry != null ? entry : null) == null) {
            return false;
        }
        return removeEntry(entry);
    }

    public abstract boolean removeEntry(Map.Entry<Object, Object> entry);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return contains((Map.Entry<Object, Object>) obj);
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return remove((Map.Entry<Object, Object>) obj);
        }
        return false;
    }
}
