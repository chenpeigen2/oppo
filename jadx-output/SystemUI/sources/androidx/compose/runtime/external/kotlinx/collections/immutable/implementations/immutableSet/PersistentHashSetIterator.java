package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class PersistentHashSetIterator implements Iterator, KMappedMarker {
    public boolean hasNext;
    private final List<TrieNodeIterator> path;
    public int pathLastIndex;

    public PersistentHashSetIterator(TrieNode trieNode) {
        List<TrieNodeIterator> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new TrieNodeIterator());
        this.path = listMutableListOf;
        this.hasNext = true;
        listMutableListOf.get(0).reset(trieNode.getBuffer(), 0);
        this.pathLastIndex = 0;
        ensureNextElementIsReady();
    }

    public final Object currentElement() {
        return this.path.get(this.pathLastIndex).currentElement();
    }

    public final void ensureNextElementIsReady() {
        if (this.path.get(this.pathLastIndex).hasNextElement()) {
            return;
        }
        for (int i = this.pathLastIndex; -1 < i; i--) {
            int iMoveToNextNodeWithData$1 = moveToNextNodeWithData$1(i);
            if (iMoveToNextNodeWithData$1 == -1 && this.path.get(i).hasNextCell()) {
                TrieNodeIterator trieNodeIterator = this.path.get(i);
                trieNodeIterator.hasNextCell();
                trieNodeIterator.index++;
                iMoveToNextNodeWithData$1 = moveToNextNodeWithData$1(i);
            }
            if (iMoveToNextNodeWithData$1 != -1) {
                this.pathLastIndex = iMoveToNextNodeWithData$1;
                return;
            }
            if (i > 0) {
                TrieNodeIterator trieNodeIterator2 = this.path.get(i - 1);
                trieNodeIterator2.hasNextCell();
                trieNodeIterator2.index++;
            }
            this.path.get(i).reset(TrieNode.Companion.getEMPTY$runtime().getBuffer(), 0);
        }
        this.hasNext = false;
    }

    public final List<TrieNodeIterator> getPath() {
        return this.path;
    }

    public final int getPathLastIndex() {
        return this.pathLastIndex;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.hasNext;
    }

    public final int moveToNextNodeWithData$1(int i) {
        if (this.path.get(i).hasNextElement()) {
            return i;
        }
        if (!this.path.get(i).hasNextNode()) {
            return -1;
        }
        TrieNode trieNodeCurrentNode = this.path.get(i).currentNode();
        int i2 = i + 1;
        if (i2 == this.path.size()) {
            this.path.add(new TrieNodeIterator());
        }
        this.path.get(i2).reset(trieNodeCurrentNode.getBuffer(), 0);
        return moveToNextNodeWithData$1(i2);
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.hasNext) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        Object objNextElement = this.path.get(this.pathLastIndex).nextElement();
        ensureNextElementIsReady();
        return objNextElement;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setPathLastIndex(int i) {
        this.pathLastIndex = i;
    }
}
