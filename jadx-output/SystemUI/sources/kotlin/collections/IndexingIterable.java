package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class IndexingIterable implements Iterable, KMappedMarker {
    private final Function0 iteratorFactory;

    public IndexingIterable(Function0 function0) {
        this.iteratorFactory = function0;
    }

    @Override // java.lang.Iterable
    public Iterator<IndexedValue> iterator() {
        return new IndexingIterator((Iterator) this.iteratorFactory.invoke());
    }
}
