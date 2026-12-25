package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet;

import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class PersistentOrderedSetIterator implements Iterator, KMappedMarker {
    public int index;
    private final Map<Object, Links> map;
    private Object nextElement;

    public PersistentOrderedSetIterator(Object obj, Map<Object, Links> map) {
        this.nextElement = obj;
        this.map = map;
    }

    public final int getIndex$runtime() {
        return this.index;
    }

    public final Map<Object, Links> getMap$runtime() {
        return this.map;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.index < this.map.size();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        Object obj = this.nextElement;
        this.index++;
        Links links = this.map.get(obj);
        if (links == null) {
            throw new ConcurrentModificationException(Ripple_androidKt$$ExternalSyntheticOutline0.m(obj, "Hash code of an element (", ") has changed after it was added to the persistent set."));
        }
        this.nextElement = links.getNext();
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setIndex$runtime(int i) {
        this.index = i;
    }
}
