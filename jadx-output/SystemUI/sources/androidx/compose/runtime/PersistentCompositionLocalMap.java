package androidx.compose.runtime;

import androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableCollection;
import androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface PersistentCompositionLocalMap extends PersistentMap, CompositionLocalMap, CompositionLocalAccessorScope {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Builder extends PersistentMap.Builder {
        @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap.Builder
        PersistentCompositionLocalMap build();

        @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap.Builder
        /* synthetic */ PersistentMap build();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap
    Builder builder();

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap
    /* synthetic */ PersistentMap.Builder builder();

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap, java.util.Map
    /* synthetic */ PersistentMap clear();

    @Override // androidx.compose.runtime.CompositionLocalMap
    /* synthetic */ Object get(CompositionLocal compositionLocal);

    @Override // androidx.compose.runtime.CompositionLocalAccessorScope
    default <T> T getCurrentValue(CompositionLocal compositionLocal) {
        return (T) CompositionLocalMapKt.read(this, compositionLocal);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap, androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
    /* synthetic */ ImmutableSet getEntries();

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap, androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
    /* synthetic */ ImmutableSet getKeys();

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap, androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
    /* synthetic */ ImmutableCollection getValues();

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap, java.util.Map
    /* synthetic */ PersistentMap put(Object obj, Object obj2);

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap, java.util.Map
    /* synthetic */ PersistentMap putAll(Map map);

    PersistentCompositionLocalMap putValue(CompositionLocal compositionLocal, ValueHolder valueHolder);

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap, java.util.Map
    /* synthetic */ PersistentMap remove(Object obj);

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap, java.util.Map
    /* synthetic */ PersistentMap remove(Object obj, Object obj2);
}
