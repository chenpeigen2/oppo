package androidx.compose.runtime.snapshots;

import androidx.collection.ArraySet$$ExternalSyntheticBUOutline0;
import java.util.ListIterator;
import kotlin.jvm.internal.markers.KMappedMarker;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StateListIterator implements ListIterator, KMappedMarker {
    public int index;
    public int lastRequested = -1;
    private final SnapshotStateList list;
    public int structure;

    public StateListIterator(SnapshotStateList snapshotStateList, int i) {
        this.list = snapshotStateList;
        this.index = i - 1;
        this.structure = SnapshotStateListKt.getStructure(snapshotStateList);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        validateModification();
        this.list.add(this.index + 1, obj);
        this.lastRequested = -1;
        this.index++;
        this.structure = SnapshotStateListKt.getStructure(this.list);
    }

    public final SnapshotStateList getList() {
        return this.list;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.index < this.list.getSize() - 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.index >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        validateModification();
        int i = this.index + 1;
        this.lastRequested = i;
        SnapshotStateListKt.access$validateRange(i, this.list.getSize());
        Object obj = this.list.get(i);
        this.index = i;
        return obj;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.index + 1;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        validateModification();
        SnapshotStateListKt.access$validateRange(this.index, this.list.getSize());
        int i = this.index;
        this.lastRequested = i;
        this.index--;
        return this.list.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.index;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        validateModification();
        this.list.remove(this.lastRequested);
        this.index--;
        this.lastRequested = -1;
        this.structure = SnapshotStateListKt.getStructure(this.list);
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        validateModification();
        int i = this.lastRequested;
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
        } else {
            this.list.set(i, obj);
            this.structure = SnapshotStateListKt.getStructure(this.list);
        }
    }

    public final void validateModification() {
        if (SnapshotStateListKt.getStructure(this.list) == this.structure) {
            return;
        }
        ArraySet$$ExternalSyntheticBUOutline0.m();
    }
}
