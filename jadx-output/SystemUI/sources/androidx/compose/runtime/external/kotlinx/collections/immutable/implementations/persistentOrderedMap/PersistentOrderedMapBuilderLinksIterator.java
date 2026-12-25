package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap;

import androidx.collection.ArraySet$$ExternalSyntheticBUOutline0;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain;
import androidx.media3.common.Timeline$$ExternalSyntheticBUOutline0;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class PersistentOrderedMapBuilderLinksIterator implements Iterator, KMappedMarker {
    private final PersistentOrderedMapBuilder builder;
    public int expectedModCount;
    public int index;
    private Object lastIteratedKey = EndOfChain.INSTANCE;
    private Object nextKey;
    public boolean nextWasInvoked;

    public PersistentOrderedMapBuilderLinksIterator(Object obj, PersistentOrderedMapBuilder persistentOrderedMapBuilder) {
        this.nextKey = obj;
        this.builder = persistentOrderedMapBuilder;
        this.expectedModCount = persistentOrderedMapBuilder.getHashMapBuilder$runtime().getModCount$runtime();
    }

    public final PersistentOrderedMapBuilder getBuilder$runtime() {
        return this.builder;
    }

    public final int getIndex$runtime() {
        return this.index;
    }

    public final Object getLastIteratedKey$runtime() {
        return this.lastIteratedKey;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.index < this.builder.getSize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Iterator
    public LinkedValue next() {
        if (this.builder.getHashMapBuilder$runtime().getModCount$runtime() != this.expectedModCount) {
            ArraySet$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        if (!hasNext()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        this.lastIteratedKey = this.nextKey;
        this.nextWasInvoked = true;
        this.index++;
        V v = this.builder.getHashMapBuilder$runtime().get(this.nextKey);
        if (v == 0) {
            throw new ConcurrentModificationException(PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0.m(new StringBuilder("Hash code of a key ("), this.nextKey, ") has changed after it was added to the persistent map."));
        }
        LinkedValue linkedValue = (LinkedValue) v;
        this.nextKey = linkedValue.getNext();
        return linkedValue;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.nextWasInvoked) {
            Timeline$$ExternalSyntheticBUOutline0.m();
            return;
        }
        TypeIntrinsics.asMutableMap(this.builder).remove(this.lastIteratedKey);
        this.lastIteratedKey = null;
        this.nextWasInvoked = false;
        this.expectedModCount = this.builder.getHashMapBuilder$runtime().getModCount$runtime();
        this.index--;
    }

    public final void setIndex$runtime(int i) {
        this.index = i;
    }

    public final void setLastIteratedKey$runtime(Object obj) {
        this.lastIteratedKey = obj;
    }
}
