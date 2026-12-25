package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.snapshots.tooling.SnapshotInstanceObservers;
import androidx.compose.runtime.snapshots.tooling.SnapshotObserver;
import androidx.compose.runtime.snapshots.tooling.SnapshotObserverKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GlobalSnapshot extends MutableSnapshot {
    public GlobalSnapshot(long j, SnapshotIdSet snapshotIdSet) {
        super(j, snapshotIdSet, null, new GlobalSnapshot$$ExternalSyntheticLambda1());
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public SnapshotApplyResult apply() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void dispose() {
        synchronized (SnapshotKt.getLock()) {
            releasePinnedSnapshotLocked$runtime();
        }
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* renamed from: nestedActivated$runtime, reason: merged with bridge method [inline-methods] */
    public Void mo2704nestedActivated$runtime(Snapshot snapshot) {
        throw GlobalSnapshot$$ExternalSyntheticOutline0.m();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* renamed from: nestedDeactivated$runtime, reason: merged with bridge method [inline-methods] */
    public Void mo2705nestedDeactivated$runtime(Snapshot snapshot) {
        throw GlobalSnapshot$$ExternalSyntheticOutline0.m();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void notifyObjectsInitialized$runtime() {
        SnapshotKt.advanceGlobalSnapshot(SnapshotKt.emptyLambda);
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public MutableSnapshot takeNestedMutableSnapshot(Function1 function1, Function1 function12) {
        Function1 function13;
        Map<SnapshotObserver, SnapshotInstanceObservers> second;
        PersistentList persistentList = SnapshotObserverKt.observers;
        if (persistentList != null) {
            Pair<SnapshotInstanceObservers, Map<SnapshotObserver, SnapshotInstanceObservers>> pairMergeObservers = SnapshotObserverKt.mergeObservers(persistentList, null, false, function1, function12);
            SnapshotInstanceObservers first = pairMergeObservers.getFirst();
            Function1 readObserver = first.getReadObserver();
            Function1 writeObserver = first.getWriteObserver();
            second = pairMergeObservers.getSecond();
            function1 = readObserver;
            function13 = writeObserver;
        } else {
            function13 = function12;
            second = null;
        }
        GlobalSnapshot$takeNestedMutableSnapshot$1$1 globalSnapshot$takeNestedMutableSnapshot$1$1 = new GlobalSnapshot$takeNestedMutableSnapshot$1$1();
        globalSnapshot$takeNestedMutableSnapshot$1$1.$actualReadObserver = function1;
        globalSnapshot$takeNestedMutableSnapshot$1$1.$actualWriteObserver = function13;
        VarHandle.storeStoreFence();
        int i = SnapshotKt.$r8$clinit;
        SnapshotKt$$ExternalSyntheticLambda3 snapshotKt$$ExternalSyntheticLambda3 = new SnapshotKt$$ExternalSyntheticLambda3();
        snapshotKt$$ExternalSyntheticLambda3.f$0 = globalSnapshot$takeNestedMutableSnapshot$1$1;
        VarHandle.storeStoreFence();
        MutableSnapshot mutableSnapshot = (MutableSnapshot) ((Snapshot) SnapshotKt.advanceGlobalSnapshot(snapshotKt$$ExternalSyntheticLambda3));
        if (persistentList != null) {
            SnapshotObserverKt.dispatchCreatedObservers(persistentList, null, mutableSnapshot, second);
        }
        return mutableSnapshot;
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public Snapshot takeNestedSnapshot(Function1 function1) {
        Map<SnapshotObserver, SnapshotInstanceObservers> second;
        PersistentList persistentList = SnapshotObserverKt.observers;
        if (persistentList != null) {
            Pair<SnapshotInstanceObservers, Map<SnapshotObserver, SnapshotInstanceObservers>> pairMergeObservers = SnapshotObserverKt.mergeObservers(persistentList, null, true, function1, null);
            SnapshotInstanceObservers first = pairMergeObservers.getFirst();
            Function1 readObserver = first.getReadObserver();
            first.getWriteObserver();
            second = pairMergeObservers.getSecond();
            function1 = readObserver;
        } else {
            second = null;
        }
        GlobalSnapshot$takeNestedSnapshot$1$1 globalSnapshot$takeNestedSnapshot$1$1 = new GlobalSnapshot$takeNestedSnapshot$1$1();
        globalSnapshot$takeNestedSnapshot$1$1.$actualReadObserver = function1;
        VarHandle.storeStoreFence();
        int i = SnapshotKt.$r8$clinit;
        SnapshotKt$$ExternalSyntheticLambda3 snapshotKt$$ExternalSyntheticLambda3 = new SnapshotKt$$ExternalSyntheticLambda3();
        snapshotKt$$ExternalSyntheticLambda3.f$0 = globalSnapshot$takeNestedSnapshot$1$1;
        VarHandle.storeStoreFence();
        ReadonlySnapshot readonlySnapshot = (ReadonlySnapshot) ((Snapshot) SnapshotKt.advanceGlobalSnapshot(snapshotKt$$ExternalSyntheticLambda3));
        if (persistentList != null) {
            SnapshotObserverKt.dispatchCreatedObservers(persistentList, null, readonlySnapshot, second);
        }
        return readonlySnapshot;
    }
}
