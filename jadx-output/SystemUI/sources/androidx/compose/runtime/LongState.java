package androidx.compose.runtime;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface LongState extends State {
    long getLongValue();

    @Override // androidx.compose.runtime.State
    default Long getValue() {
        return Long.valueOf(((SnapshotMutableLongStateImpl) this).getLongValue());
    }

    @Override // androidx.compose.runtime.State
    /* bridge */ /* synthetic */ default Object getValue() {
        return ((ParcelableSnapshotMutableLongState) this).getValue();
    }
}
