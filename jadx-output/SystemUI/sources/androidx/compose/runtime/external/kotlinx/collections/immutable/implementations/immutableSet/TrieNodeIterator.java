package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TrieNodeIterator {
    private Object[] buffer = TrieNode.Companion.getEMPTY$runtime().getBuffer();
    public int index;

    public final Object currentElement() {
        hasNextElement();
        return this.buffer[this.index];
    }

    public final TrieNode currentNode() {
        hasNextNode();
        return (TrieNode) this.buffer[this.index];
    }

    public final boolean hasNextCell() {
        return this.index < this.buffer.length;
    }

    public final boolean hasNextElement() {
        return hasNextCell() && !(this.buffer[this.index] instanceof TrieNode);
    }

    public final boolean hasNextNode() {
        return hasNextCell() && (this.buffer[this.index] instanceof TrieNode);
    }

    public final Object nextElement() {
        hasNextElement();
        Object[] objArr = this.buffer;
        int i = this.index;
        this.index = i + 1;
        return objArr[i];
    }

    public final void reset(Object[] objArr, int i) {
        this.buffer = objArr;
        this.index = i;
    }
}
