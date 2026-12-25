package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class PersistentHashMapBaseIterator implements Iterator, KMappedMarker {
    public boolean hasNext = true;
    private final TrieNodeBaseIterator[] path;
    public int pathLastIndex;

    public PersistentHashMapBaseIterator(TrieNode trieNode, TrieNodeBaseIterator[] trieNodeBaseIteratorArr) {
        this.path = trieNodeBaseIteratorArr;
        trieNodeBaseIteratorArr[0].reset(trieNode.getBuffer$runtime(), Integer.bitCount(trieNode.dataMap) * 2);
        this.pathLastIndex = 0;
        ensureNextEntryIsReady();
    }

    public final Object currentKey() {
        if (this.hasNext) {
            return this.path[this.pathLastIndex].currentKey();
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final void ensureNextEntryIsReady() {
        TrieNodeBaseIterator[] trieNodeBaseIteratorArr = this.path;
        int i = this.pathLastIndex;
        TrieNodeBaseIterator trieNodeBaseIterator = trieNodeBaseIteratorArr[i];
        if (trieNodeBaseIterator.index < trieNodeBaseIterator.dataSize) {
            return;
        }
        while (-1 < i) {
            int iMoveToNextNodeWithData = moveToNextNodeWithData(i);
            if (iMoveToNextNodeWithData == -1 && this.path[i].hasNextNode()) {
                TrieNodeBaseIterator trieNodeBaseIterator2 = this.path[i];
                trieNodeBaseIterator2.hasNextNode();
                trieNodeBaseIterator2.index++;
                iMoveToNextNodeWithData = moveToNextNodeWithData(i);
            }
            if (iMoveToNextNodeWithData != -1) {
                this.pathLastIndex = iMoveToNextNodeWithData;
                return;
            }
            if (i > 0) {
                TrieNodeBaseIterator trieNodeBaseIterator3 = this.path[i - 1];
                trieNodeBaseIterator3.hasNextNode();
                trieNodeBaseIterator3.index++;
            }
            this.path[i].reset(TrieNode.Companion.getEMPTY$runtime().getBuffer$runtime(), 0);
            i--;
        }
        this.hasNext = false;
    }

    public final TrieNodeBaseIterator[] getPath() {
        return this.path;
    }

    public final int getPathLastIndex() {
        return this.pathLastIndex;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.hasNext;
    }

    public final int moveToNextNodeWithData(int i) {
        TrieNodeBaseIterator trieNodeBaseIterator = this.path[i];
        if (trieNodeBaseIterator.index < trieNodeBaseIterator.dataSize) {
            return i;
        }
        if (!trieNodeBaseIterator.hasNextNode()) {
            return -1;
        }
        TrieNode trieNodeCurrentNode = this.path[i].currentNode();
        TrieNodeBaseIterator[] trieNodeBaseIteratorArr = this.path;
        if (i == 6) {
            trieNodeBaseIteratorArr[i + 1].reset(trieNodeCurrentNode.getBuffer$runtime(), trieNodeCurrentNode.getBuffer$runtime().length);
        } else {
            trieNodeBaseIteratorArr[i + 1].reset(trieNodeCurrentNode.getBuffer$runtime(), Integer.bitCount(trieNodeCurrentNode.dataMap) * 2);
        }
        return moveToNextNodeWithData(i + 1);
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.hasNext) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        Object next = this.path[this.pathLastIndex].next();
        ensureNextEntryIsReady();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setPathLastIndex(int i) {
        this.pathLastIndex = i;
    }
}
