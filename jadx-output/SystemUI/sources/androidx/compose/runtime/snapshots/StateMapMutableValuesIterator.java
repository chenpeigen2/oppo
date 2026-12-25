package androidx.compose.runtime.snapshots;

import androidx.media3.common.Timeline$$ExternalSyntheticBUOutline0;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StateMapMutableValuesIterator extends StateMapMutableIterator implements Iterator, KMappedMarker {
    public StateMapMutableValuesIterator(SnapshotStateMap snapshotStateMap, Iterator<? extends Map.Entry<Object, Object>> it) {
        super(snapshotStateMap, it);
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry<Object, Object> next = getNext();
        if (next != null) {
            advance$1();
            return next.getValue();
        }
        Timeline$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
