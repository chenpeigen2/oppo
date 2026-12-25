package androidx.compose.runtime;

import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class SnapshotLongStateKt__SnapshotLongStateKt {
    public static final long getValue(LongState longState, Object obj, KProperty kProperty) {
        return ((SnapshotMutableLongStateImpl) longState).getLongValue();
    }

    public static final MutableLongState mutableLongStateOf(long j) {
        return SnapshotLongState_androidKt.createSnapshotMutableLongState(j);
    }

    public static final void setValue(MutableLongState mutableLongState, Object obj, KProperty kProperty, long j) {
        ((SnapshotMutableLongStateImpl) mutableLongState).setLongValue(j);
    }
}
