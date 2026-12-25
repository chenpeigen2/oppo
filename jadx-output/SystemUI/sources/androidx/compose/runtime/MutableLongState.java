package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MutableLongState extends LongState, MutableState {
    @Override // androidx.compose.runtime.MutableState
    /* synthetic */ Function1 component2();

    @Override // androidx.compose.runtime.LongState
    long getLongValue();

    @Override // androidx.compose.runtime.LongState, androidx.compose.runtime.State
    default Long getValue() {
        return Long.valueOf(((SnapshotMutableLongStateImpl) this).getLongValue());
    }

    void setLongValue(long j);

    @Override // androidx.compose.runtime.MutableState
    /* bridge */ /* synthetic */ default void setValue(Object obj) {
        ((ParcelableSnapshotMutableLongState) this).setValue(((Number) obj).longValue());
    }

    @Override // androidx.compose.runtime.LongState, androidx.compose.runtime.State
    /* bridge */ /* synthetic */ default Object getValue() {
        return ((ParcelableSnapshotMutableLongState) this).getValue();
    }

    default void setValue(long j) {
        ((SnapshotMutableLongStateImpl) this).setLongValue(j);
    }
}
