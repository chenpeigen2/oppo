package androidx.compose.runtime.snapshots;

import androidx.collection.ArraySet$$ExternalSyntheticBUOutline0;
import androidx.media3.common.Timeline$$ExternalSyntheticBUOutline0;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StateSetIterator implements Iterator, KMappedMarker {
    private Object current;
    private final Iterator<Object> iterator;
    public int modification;
    private Object next;
    private final SnapshotStateSet set;

    public StateSetIterator(SnapshotStateSet snapshotStateSet, Iterator<Object> it) {
        this.set = snapshotStateSet;
        this.iterator = it;
        this.modification = SnapshotStateSetKt.getModification(snapshotStateSet);
        this.current = this.next;
        this.next = it.hasNext() ? it.next() : null;
    }

    public final Object getCurrent() {
        return this.current;
    }

    public final Iterator<Object> getIterator() {
        return this.iterator;
    }

    public final int getModification() {
        return this.modification;
    }

    public final Object getNext() {
        return this.next;
    }

    public final SnapshotStateSet getSet() {
        return this.set;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.next != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (SnapshotStateSetKt.getModification(this.set) != this.modification) {
            ArraySet$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        this.current = this.next;
        this.next = this.iterator.hasNext() ? this.iterator.next() : null;
        Object obj = this.current;
        if (obj != null) {
            return obj;
        }
        Timeline$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (SnapshotStateSetKt.getModification(this.set) != this.modification) {
            ArraySet$$ExternalSyntheticBUOutline0.m();
            return;
        }
        Object obj = this.current;
        if (obj == null) {
            Timeline$$ExternalSyntheticBUOutline0.m();
            return;
        }
        this.set.remove(obj);
        this.current = null;
        this.modification = SnapshotStateSetKt.getModification(this.set);
    }

    public final void setCurrent(Object obj) {
        this.current = obj;
    }

    public final void setModification(int i) {
        this.modification = i;
    }

    public final void setNext(Object obj) {
        this.next = obj;
    }
}
