package androidx.compose.runtime.external.kotlinx.collections.immutable;

import java.util.Map;
import kotlin.jvm.internal.markers.KMutableMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PersistentMap extends ImmutableMap {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Builder extends Map, KMutableMap {
        PersistentMap build();
    }

    Builder builder();

    @Override // java.util.Map
    PersistentMap clear();

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
    /* synthetic */ ImmutableSet getEntries();

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
    /* synthetic */ ImmutableSet getKeys();

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
    /* synthetic */ ImmutableCollection getValues();

    @Override // java.util.Map
    PersistentMap put(Object obj, Object obj2);

    @Override // java.util.Map
    PersistentMap putAll(Map<Object, Object> map);

    @Override // java.util.Map
    PersistentMap remove(Object obj);

    @Override // java.util.Map
    PersistentMap remove(Object obj, Object obj2);
}
