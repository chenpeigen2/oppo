package androidx.compose.runtime;

import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class SnapshotIntStateKt__SnapshotIntStateKt {
    public static final int getValue(IntState intState, Object obj, KProperty kProperty) {
        return ((SnapshotMutableIntStateImpl) intState).getIntValue();
    }

    public static final MutableIntState mutableIntStateOf(int i) {
        return SnapshotIntState_androidKt.createSnapshotMutableIntState(i);
    }

    public static final void setValue(MutableIntState mutableIntState, Object obj, KProperty kProperty, int i) {
        ((SnapshotMutableIntStateImpl) mutableIntState).setIntValue(i);
    }
}
