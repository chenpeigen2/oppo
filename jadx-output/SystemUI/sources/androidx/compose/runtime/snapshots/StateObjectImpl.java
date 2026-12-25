package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.internal.AtomicInt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class StateObjectImpl implements StateObject {
    private final AtomicInt readerKind = new AtomicInt(0);

    @Override // androidx.compose.runtime.snapshots.StateObject
    public abstract /* synthetic */ StateRecord getFirstStateRecord();

    /* renamed from: isReadIn-h_f27i8$runtime, reason: not valid java name */
    public final boolean m2708isReadInh_f27i8$runtime(int i) {
        return (this.readerKind.get() & i) != 0;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public /* bridge */ /* synthetic */ StateRecord mergeRecords(StateRecord stateRecord, StateRecord stateRecord2, StateRecord stateRecord3) {
        return super.mergeRecords(stateRecord, stateRecord2, stateRecord3);
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public abstract /* synthetic */ void prependStateRecord(StateRecord stateRecord);

    /* renamed from: recordReadIn-h_f27i8$runtime, reason: not valid java name */
    public final void m2709recordReadInh_f27i8$runtime(int i) {
        int i2;
        do {
            i2 = this.readerKind.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!this.readerKind.compareAndSet(i2, i2 | i));
    }
}
