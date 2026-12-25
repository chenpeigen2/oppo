package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MutableIntState extends IntState, MutableState {
    @Override // androidx.compose.runtime.MutableState
    /* synthetic */ Function1 component2();

    @Override // androidx.compose.runtime.IntState
    int getIntValue();

    @Override // androidx.compose.runtime.IntState, androidx.compose.runtime.State
    default Integer getValue() {
        return Integer.valueOf(((SnapshotMutableIntStateImpl) this).getIntValue());
    }

    void setIntValue(int i);

    @Override // androidx.compose.runtime.MutableState
    /* bridge */ /* synthetic */ default void setValue(Object obj) {
        ((ParcelableSnapshotMutableIntState) this).setValue(((Number) obj).intValue());
    }

    @Override // androidx.compose.runtime.IntState, androidx.compose.runtime.State
    /* bridge */ /* synthetic */ default Object getValue() {
        return ((ParcelableSnapshotMutableIntState) this).getValue();
    }

    default void setValue(int i) {
        ((SnapshotMutableIntStateImpl) this).setIntValue(i);
    }
}
