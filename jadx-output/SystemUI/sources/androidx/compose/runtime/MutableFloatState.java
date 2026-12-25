package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MutableFloatState extends FloatState, MutableState {
    @Override // androidx.compose.runtime.MutableState
    /* synthetic */ Function1 component2();

    @Override // androidx.compose.runtime.FloatState
    float getFloatValue();

    @Override // androidx.compose.runtime.FloatState, androidx.compose.runtime.State
    default Float getValue() {
        return Float.valueOf(((SnapshotMutableFloatStateImpl) this).getFloatValue());
    }

    void setFloatValue(float f);

    @Override // androidx.compose.runtime.MutableState
    /* bridge */ /* synthetic */ default void setValue(Object obj) {
        ((ParcelableSnapshotMutableFloatState) this).setValue(((Number) obj).floatValue());
    }

    @Override // androidx.compose.runtime.FloatState, androidx.compose.runtime.State
    /* bridge */ /* synthetic */ default Object getValue() {
        return ((ParcelableSnapshotMutableFloatState) this).getValue();
    }

    default void setValue(float f) {
        ((SnapshotMutableFloatStateImpl) this).setFloatValue(f);
    }
}
