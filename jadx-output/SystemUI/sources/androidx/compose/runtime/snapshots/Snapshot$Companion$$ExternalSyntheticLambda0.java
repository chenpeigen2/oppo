package androidx.compose.runtime.snapshots;

import kotlin.Function;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class Snapshot$Companion$$ExternalSyntheticLambda0 implements ObserverHandle {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function f$0;

    public /* synthetic */ Snapshot$Companion$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.runtime.snapshots.ObserverHandle
    public final void dispose() {
        int i = this.$r8$classId;
        Function function = this.f$0;
        switch (i) {
            case 0:
                Function2 function2 = (Function2) function;
                synchronized (SnapshotKt.getLock()) {
                    SnapshotKt.applyObservers = CollectionsKt___CollectionsKt.minus(SnapshotKt.applyObservers, function2);
                }
                return;
            default:
                Function1 function1 = (Function1) function;
                synchronized (SnapshotKt.getLock()) {
                    SnapshotKt.globalWriteObservers = CollectionsKt___CollectionsKt.minus(SnapshotKt.globalWriteObservers, function1);
                }
                SnapshotKt.advanceGlobalSnapshot(SnapshotKt.emptyLambda);
                return;
        }
    }
}
