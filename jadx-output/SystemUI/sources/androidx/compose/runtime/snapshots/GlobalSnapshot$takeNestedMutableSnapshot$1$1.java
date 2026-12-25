package androidx.compose.runtime.snapshots;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GlobalSnapshot$takeNestedMutableSnapshot$1$1 implements Function1 {
    public /* synthetic */ Function1 $actualReadObserver;
    public /* synthetic */ Function1 $actualWriteObserver;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j;
        SnapshotIdSet snapshotIdSet = (SnapshotIdSet) obj;
        synchronized (SnapshotKt.getLock()) {
            j = SnapshotKt.nextSnapshotId;
            SnapshotKt.nextSnapshotId = 1 + j;
        }
        return new MutableSnapshot(j, snapshotIdSet, this.$actualReadObserver, this.$actualWriteObserver);
    }
}
