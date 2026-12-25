package androidx.compose.runtime;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface IntState extends State {
    int getIntValue();

    @Override // androidx.compose.runtime.State
    default Integer getValue() {
        return Integer.valueOf(((SnapshotMutableIntStateImpl) this).getIntValue());
    }

    @Override // androidx.compose.runtime.State
    /* bridge */ /* synthetic */ default Object getValue() {
        return ((ParcelableSnapshotMutableIntState) this).getValue();
    }
}
