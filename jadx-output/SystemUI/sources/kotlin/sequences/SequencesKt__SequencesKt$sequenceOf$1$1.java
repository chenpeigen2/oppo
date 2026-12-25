package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SequencesKt__SequencesKt$sequenceOf$1$1 implements Iterator, KMappedMarker {
    public /* synthetic */ Object $element;
    public boolean _hasNext;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this._hasNext;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this._hasNext) {
            this._hasNext = false;
            return this.$element;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
