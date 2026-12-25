package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class PersistentOrderedMapLinksIterator implements Iterator, KMappedMarker {
    private final Map<Object, LinkedValue> hashMap;
    public int index;
    private Object nextKey;

    public PersistentOrderedMapLinksIterator(Object obj, Map<Object, LinkedValue> map) {
        this.nextKey = obj;
        this.hashMap = map;
    }

    public final int getIndex$runtime() {
        return this.index;
    }

    public final Object getNextKey$runtime() {
        return this.nextKey;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.index < this.hashMap.size();
    }

    @Override // java.util.Iterator
    public LinkedValue next() {
        if (!hasNext()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        LinkedValue linkedValue = this.hashMap.get(this.nextKey);
        if (linkedValue == null) {
            throw new ConcurrentModificationException(PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0.m(new StringBuilder("Hash code of a key ("), this.nextKey, ") has changed after it was added to the persistent map."));
        }
        LinkedValue linkedValue2 = linkedValue;
        this.index++;
        this.nextKey = linkedValue2.getNext();
        return linkedValue2;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setIndex$runtime(int i) {
        this.index = i;
    }

    public final void setNextKey$runtime(Object obj) {
        this.nextKey = obj;
    }
}
