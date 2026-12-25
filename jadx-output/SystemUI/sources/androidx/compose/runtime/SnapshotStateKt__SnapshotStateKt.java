package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.runtime.snapshots.SnapshotStateSet;
import java.util.Collection;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class SnapshotStateKt__SnapshotStateKt {
    public static final <T> T getValue(State state, Object obj, KProperty kProperty) {
        return (T) state.getValue();
    }

    public static final <T> SnapshotStateList mutableStateListOf(T... tArr) {
        SnapshotStateList snapshotStateList = new SnapshotStateList();
        snapshotStateList.addAll(ArraysKt___ArraysKt.toList(tArr));
        return snapshotStateList;
    }

    public static final <K, V> SnapshotStateMap mutableStateMapOf(Pair<? extends K, ? extends V>... pairArr) {
        SnapshotStateMap snapshotStateMap = new SnapshotStateMap();
        snapshotStateMap.putAll(MapsKt__MapsKt.toMap(pairArr));
        return snapshotStateMap;
    }

    public static final <T> MutableState mutableStateOf(T t, SnapshotMutationPolicy snapshotMutationPolicy) {
        return SnapshotState_androidKt.createSnapshotMutableState(t, snapshotMutationPolicy);
    }

    public static final <T> SnapshotStateSet mutableStateSetOf(T... tArr) {
        SnapshotStateSet snapshotStateSet = new SnapshotStateSet();
        snapshotStateSet.addAll(ArraysKt___ArraysKt.toSet(tArr));
        return snapshotStateSet;
    }

    public static final <T> State rememberUpdatedState(T t, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1058319986, i, -1, "androidx.compose.runtime.rememberUpdatedState (SnapshotState.kt:340)");
        }
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.mutableStateOf(t, SnapshotStateKt.structuralEqualityPolicy());
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState = (MutableState) objRememberedValue;
        mutableState.setValue(t);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return mutableState;
    }

    public static final <T> void setValue(MutableState mutableState, Object obj, KProperty kProperty, T t) {
        mutableState.setValue(t);
    }

    public static final <T> SnapshotStateList toMutableStateList(Collection<? extends T> collection) {
        SnapshotStateList snapshotStateList = new SnapshotStateList();
        snapshotStateList.addAll(collection);
        return snapshotStateList;
    }

    public static final <K, V> SnapshotStateMap toMutableStateMap(Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        SnapshotStateMap snapshotStateMap = new SnapshotStateMap();
        snapshotStateMap.putAll(MapsKt__MapsKt.toMap(iterable));
        return snapshotStateMap;
    }

    public static final <K, V> SnapshotStateMap mutableStateMapOf() {
        return new SnapshotStateMap();
    }

    public static final <T> SnapshotStateList mutableStateListOf() {
        return new SnapshotStateList();
    }

    public static final <T> SnapshotStateSet mutableStateSetOf() {
        return new SnapshotStateSet();
    }
}
