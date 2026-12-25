package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PersistentOrderedMapBuilderKeysIterator implements Iterator, KMappedMarker {
    private final PersistentOrderedMapBuilderLinksIterator internal;

    public PersistentOrderedMapBuilderKeysIterator(PersistentOrderedMapBuilder persistentOrderedMapBuilder) {
        this.internal = new PersistentOrderedMapBuilderLinksIterator(persistentOrderedMapBuilder.getFirstKey$runtime(), persistentOrderedMapBuilder);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.internal.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.internal.next();
        return this.internal.getLastIteratedKey$runtime();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.internal.remove();
    }
}
