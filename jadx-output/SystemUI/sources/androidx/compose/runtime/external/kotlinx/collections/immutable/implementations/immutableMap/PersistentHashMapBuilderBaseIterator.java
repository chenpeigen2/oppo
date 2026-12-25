package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.collection.ArraySet$$ExternalSyntheticBUOutline0;
import androidx.media3.common.Timeline$$ExternalSyntheticBUOutline0;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class PersistentHashMapBuilderBaseIterator extends PersistentHashMapBaseIterator implements Iterator {
    private final PersistentHashMapBuilder builder;
    public int expectedModCount;
    private Object lastIteratedKey;
    public boolean nextWasInvoked;

    public PersistentHashMapBuilderBaseIterator(PersistentHashMapBuilder persistentHashMapBuilder, TrieNodeBaseIterator[] trieNodeBaseIteratorArr) {
        super(persistentHashMapBuilder.getNode$runtime(), trieNodeBaseIteratorArr);
        this.builder = persistentHashMapBuilder;
        this.expectedModCount = persistentHashMapBuilder.getModCount$runtime();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBaseIterator, java.util.Iterator
    public final Object next() {
        if (this.builder.getModCount$runtime() != this.expectedModCount) {
            ArraySet$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        this.lastIteratedKey = currentKey();
        this.nextWasInvoked = true;
        return super.next();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBaseIterator, java.util.Iterator
    public final void remove() {
        if (!this.nextWasInvoked) {
            Timeline$$ExternalSyntheticBUOutline0.m();
            return;
        }
        if (this.hasNext) {
            Object objCurrentKey = currentKey();
            TypeIntrinsics.asMutableMap(this.builder).remove(this.lastIteratedKey);
            resetPath(objCurrentKey != null ? objCurrentKey.hashCode() : 0, this.builder.getNode$runtime(), objCurrentKey, 0);
        } else {
            TypeIntrinsics.asMutableMap(this.builder).remove(this.lastIteratedKey);
        }
        this.lastIteratedKey = null;
        this.nextWasInvoked = false;
        this.expectedModCount = this.builder.getModCount$runtime();
    }

    public final void resetPath(int i, TrieNode trieNode, Object obj, int i2) {
        int i3 = i2 * 5;
        if (i3 > 30) {
            getPath()[i2].reset(trieNode.getBuffer$runtime(), trieNode.getBuffer$runtime().length, 0);
            while (!Intrinsics.areEqual(getPath()[i2].currentKey(), obj)) {
                getPath()[i2].index += 2;
            }
            setPathLastIndex(i2);
            return;
        }
        int iIndexSegment = 1 << TrieNodeKt.indexSegment(i, i3);
        if (trieNode.hasEntryAt$runtime(iIndexSegment)) {
            getPath()[i2].reset(trieNode.getBuffer$runtime(), Integer.bitCount(trieNode.dataMap) * 2, trieNode.entryKeyIndex$runtime(iIndexSegment));
            setPathLastIndex(i2);
        } else {
            int iNodeIndex$runtime = trieNode.nodeIndex$runtime(iIndexSegment);
            TrieNode trieNodeNodeAtIndex$runtime = trieNode.nodeAtIndex$runtime(iNodeIndex$runtime);
            getPath()[i2].reset(trieNode.getBuffer$runtime(), Integer.bitCount(trieNode.dataMap) * 2, iNodeIndex$runtime);
            resetPath(i, trieNodeNodeAtIndex$runtime, obj, i2 + 1);
        }
    }

    public final void setValue(Object obj, Object obj2) {
        if (this.builder.containsKey(obj)) {
            if (this.hasNext) {
                Object objCurrentKey = currentKey();
                this.builder.put(obj, obj2);
                resetPath(objCurrentKey != null ? objCurrentKey.hashCode() : 0, this.builder.getNode$runtime(), objCurrentKey, 0);
            } else {
                this.builder.put(obj, obj2);
            }
            this.expectedModCount = this.builder.getModCount$runtime();
        }
    }
}
