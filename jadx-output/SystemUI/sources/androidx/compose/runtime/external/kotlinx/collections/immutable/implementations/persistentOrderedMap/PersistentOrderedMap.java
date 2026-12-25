package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableCollection;
import androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PersistentOrderedMap extends AbstractMap implements PersistentMap {
    public static final Companion Companion = new Companion();
    private static final PersistentOrderedMap EMPTY;
    private final Object firstKey;
    private final PersistentHashMap hashMap;
    private final Object lastKey;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final <K, V> PersistentOrderedMap emptyOf$runtime() {
            return PersistentOrderedMap.EMPTY;
        }
    }

    static {
        EndOfChain endOfChain = EndOfChain.INSTANCE;
        EMPTY = new PersistentOrderedMap(endOfChain, endOfChain, PersistentHashMap.Companion.emptyOf$runtime());
    }

    public PersistentOrderedMap(Object obj, Object obj2, PersistentHashMap persistentHashMap) {
        this.firstKey = obj;
        this.lastKey = obj2;
        this.hashMap = persistentHashMap;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap
    public PersistentMap.Builder builder() {
        return new PersistentOrderedMapBuilder(this);
    }

    @Override // java.util.Map, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap
    public PersistentMap clear() {
        return Companion.emptyOf$runtime();
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.hashMap.containsKey(obj);
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public Object get(Object obj) {
        LinkedValue linkedValue = (LinkedValue) this.hashMap.get(obj);
        if (linkedValue != null) {
            return linkedValue.getValue();
        }
        return null;
    }

    @Override // kotlin.collections.AbstractMap, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap, androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
    public ImmutableSet getEntries() {
        return new PersistentOrderedMapEntries(this);
    }

    public final Object getFirstKey$runtime() {
        return this.firstKey;
    }

    public final PersistentHashMap getHashMap$runtime() {
        return this.hashMap;
    }

    @Override // kotlin.collections.AbstractMap, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap, androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
    public ImmutableSet getKeys() {
        return new PersistentOrderedMapKeys(this);
    }

    public final Object getLastKey$runtime() {
        return this.lastKey;
    }

    @Override // kotlin.collections.AbstractMap
    public int getSize() {
        return this.hashMap.getSize();
    }

    @Override // kotlin.collections.AbstractMap, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap, androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
    public ImmutableCollection getValues() {
        return new PersistentOrderedMapValues(this);
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap
    public PersistentOrderedMap put(Object obj, Object obj2) {
        boolean zIsEmpty = isEmpty();
        PersistentHashMap persistentHashMap = this.hashMap;
        if (zIsEmpty) {
            return new PersistentOrderedMap(obj, obj, persistentHashMap.put(obj, (Object) new LinkedValue(obj2)));
        }
        LinkedValue linkedValue = (LinkedValue) persistentHashMap.get(obj);
        if (linkedValue != null) {
            if (linkedValue.getValue() == obj2) {
                return this;
            }
            return new PersistentOrderedMap(this.firstKey, this.lastKey, this.hashMap.put(obj, (Object) linkedValue.withValue(obj2)));
        }
        Object obj3 = this.lastKey;
        Object obj4 = this.hashMap.get(obj3);
        obj4.getClass();
        return new PersistentOrderedMap(this.firstKey, obj, this.hashMap.put(obj3, (Object) ((LinkedValue) obj4).withNext(obj)).put(obj, (Object) new LinkedValue(obj2, obj3)));
    }

    @Override // java.util.Map, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap
    public PersistentMap putAll(Map<Object, Object> map) {
        PersistentMap.Builder builder = builder();
        builder.putAll(map);
        return builder.build();
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap
    public PersistentOrderedMap remove(Object obj) {
        LinkedValue linkedValue = (LinkedValue) this.hashMap.get(obj);
        if (linkedValue == null) {
            return this;
        }
        PersistentHashMap persistentHashMapRemove = this.hashMap.remove(obj);
        if (linkedValue.getHasPrevious()) {
            Object obj2 = persistentHashMapRemove.get(linkedValue.getPrevious());
            obj2.getClass();
            persistentHashMapRemove = persistentHashMapRemove.put(linkedValue.getPrevious(), (Object) ((LinkedValue) obj2).withNext(linkedValue.getNext()));
        }
        if (linkedValue.getHasNext()) {
            Object obj3 = persistentHashMapRemove.get(linkedValue.getNext());
            obj3.getClass();
            persistentHashMapRemove = persistentHashMapRemove.put(linkedValue.getNext(), (Object) ((LinkedValue) obj3).withPrevious(linkedValue.getPrevious()));
        }
        return new PersistentOrderedMap(!linkedValue.getHasPrevious() ? linkedValue.getNext() : this.firstKey, !linkedValue.getHasNext() ? linkedValue.getPrevious() : this.lastKey, persistentHashMapRemove);
    }

    @Override // kotlin.collections.AbstractMap, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap, androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
    public final Set<Map.Entry<Object, Object>> getEntries() {
        return new PersistentOrderedMapEntries(this);
    }

    @Override // java.util.Map, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap
    public PersistentOrderedMap remove(Object obj, Object obj2) {
        LinkedValue linkedValue = (LinkedValue) this.hashMap.get(obj);
        return (linkedValue != null && Intrinsics.areEqual(linkedValue.getValue(), obj2)) ? remove(obj) : this;
    }
}
