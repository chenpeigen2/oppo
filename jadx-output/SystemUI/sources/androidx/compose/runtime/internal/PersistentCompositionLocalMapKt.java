package androidx.compose.runtime.internal;

import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.ValueHolder;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class PersistentCompositionLocalMapKt {
    public static final PersistentCompositionLocalMap persistentCompositionLocalHashMapOf(Pair<? extends CompositionLocal, ? extends ValueHolder>... pairArr) {
        PersistentCompositionLocalMap.Builder builder = PersistentCompositionLocalHashMap.Companion.getEmpty().builder();
        MapsKt__MapsKt.putAll(builder, pairArr);
        return builder.build();
    }

    public static final PersistentCompositionLocalHashMap persistentCompositionLocalHashMapOf() {
        return PersistentCompositionLocalHashMap.Companion.getEmpty();
    }
}
