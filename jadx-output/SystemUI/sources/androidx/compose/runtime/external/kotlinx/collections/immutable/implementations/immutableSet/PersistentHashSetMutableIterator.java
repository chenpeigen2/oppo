package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import androidx.collection.ArraySet$$ExternalSyntheticBUOutline0;
import androidx.media3.common.Timeline$$ExternalSyntheticBUOutline0;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PersistentHashSetMutableIterator extends PersistentHashSetIterator implements Iterator {
    private final PersistentHashSetBuilder builder;
    public int expectedModCount;
    private Object lastIteratedElement;
    public boolean nextWasInvoked;

    public PersistentHashSetMutableIterator(PersistentHashSetBuilder persistentHashSetBuilder) {
        super(persistentHashSetBuilder.getNode$runtime());
        this.builder = persistentHashSetBuilder;
        this.expectedModCount = persistentHashSetBuilder.getModCount$runtime();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetIterator, java.util.Iterator
    public final Object next() {
        if (this.builder.getModCount$runtime() != this.expectedModCount) {
            ArraySet$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        Object next = super.next();
        this.lastIteratedElement = next;
        this.nextWasInvoked = true;
        return next;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetIterator, java.util.Iterator
    public final void remove() {
        if (!this.nextWasInvoked) {
            Timeline$$ExternalSyntheticBUOutline0.m();
            return;
        }
        if (this.hasNext) {
            Object objCurrentElement = currentElement();
            TypeIntrinsics.asMutableCollection(this.builder).remove(this.lastIteratedElement);
            resetPath(objCurrentElement != null ? objCurrentElement.hashCode() : 0, this.builder.getNode$runtime(), objCurrentElement, 0);
        } else {
            TypeIntrinsics.asMutableCollection(this.builder).remove(this.lastIteratedElement);
        }
        this.lastIteratedElement = null;
        this.nextWasInvoked = false;
        this.expectedModCount = this.builder.getModCount$runtime();
    }

    public final void resetPath(int i, TrieNode trieNode, Object obj, int i2) {
        if (trieNode.getBitmap() == 0) {
            getPath().get(i2).reset(trieNode.getBuffer(), ArraysKt___ArraysKt.indexOf(trieNode.getBuffer(), obj));
            setPathLastIndex(i2);
            return;
        }
        int iIndexOfCellAt$runtime = trieNode.indexOfCellAt$runtime(1 << TrieNodeKt.indexSegment(i, i2 * 5));
        getPath().get(i2).reset(trieNode.getBuffer(), iIndexOfCellAt$runtime);
        Object obj2 = trieNode.getBuffer()[iIndexOfCellAt$runtime];
        if (obj2 instanceof TrieNode) {
            resetPath(i, (TrieNode) obj2, obj, i2 + 1);
        } else {
            setPathLastIndex(i2);
        }
    }
}
