package androidx.compose.runtime.snapshots;

import androidx.collection.ArraySet$$ExternalSyntheticBUOutline0;
import androidx.media3.common.Timeline$$ExternalSyntheticBUOutline0;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class StateMapMutableIterator {
    private Map.Entry<Object, Object> current;
    private final Iterator<Map.Entry<Object, Object>> iterator;
    private final SnapshotStateMap map;
    public int modification;
    private Map.Entry<Object, Object> next;

    /* JADX WARN: Multi-variable type inference failed */
    public StateMapMutableIterator(SnapshotStateMap snapshotStateMap, Iterator<? extends Map.Entry<Object, Object>> it) {
        this.map = snapshotStateMap;
        this.iterator = it;
        this.modification = snapshotStateMap.getModification$runtime();
        advance$1();
    }

    public final void advance$1() {
        this.current = this.next;
        this.next = this.iterator.hasNext() ? this.iterator.next() : null;
    }

    public final Map.Entry<Object, Object> getCurrent() {
        return this.current;
    }

    public final Iterator<Map.Entry<Object, Object>> getIterator() {
        return this.iterator;
    }

    public final SnapshotStateMap getMap() {
        return this.map;
    }

    public final int getModification() {
        return this.modification;
    }

    public final Map.Entry<Object, Object> getNext() {
        return this.next;
    }

    public final boolean hasNext() {
        return this.next != null;
    }

    public final <T> T modify(Function0 function0) {
        if (getMap().getModification$runtime() != this.modification) {
            ArraySet$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        T t = (T) function0.invoke();
        this.modification = getMap().getModification$runtime();
        return t;
    }

    public final void remove() {
        if (getMap().getModification$runtime() != this.modification) {
            ArraySet$$ExternalSyntheticBUOutline0.m();
            return;
        }
        Map.Entry<Object, Object> entry = this.current;
        if (entry == null) {
            Timeline$$ExternalSyntheticBUOutline0.m();
            return;
        }
        this.map.remove(entry.getKey());
        this.current = null;
        this.modification = getMap().getModification$runtime();
    }

    public final void setCurrent(Map.Entry<Object, Object> entry) {
        this.current = entry;
    }

    public final void setModification(int i) {
        this.modification = i;
    }

    public final void setNext(Map.Entry<Object, Object> entry) {
        this.next = entry;
    }
}
