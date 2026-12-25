package androidx.compose.runtime.snapshots.tooling;

import androidx.collection.ScatterSet;
import androidx.compose.runtime.collection.ScatterSetWrapperKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.snapshots.ObserverHandle;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class SnapshotObserverKt {
    private static PersistentList observers;

    public static void $r8$lambda$6FeJIrb1sl12bOrt6I8AWAZ9RM8(SnapshotObserver snapshotObserver) {
        synchronized (SnapshotKt.getLock()) {
            try {
                PersistentList persistentList = observers;
                PersistentList persistentList2 = null;
                PersistentList persistentListRemove = persistentList != null ? persistentList.remove((Object) snapshotObserver) : null;
                if (persistentListRemove != null && !persistentListRemove.isEmpty()) {
                    persistentList2 = persistentListRemove;
                }
                observers = persistentList2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final <R extends Snapshot> R creatingSnapshot(Snapshot snapshot, Function1 function1, Function1 function12, boolean z, Function2 function2) {
        Map<SnapshotObserver, SnapshotInstanceObservers> second;
        PersistentList persistentList = observers;
        if (persistentList != null) {
            Pair<SnapshotInstanceObservers, Map<SnapshotObserver, SnapshotInstanceObservers>> pairMergeObservers = mergeObservers(persistentList, snapshot, z, function1, function12);
            SnapshotInstanceObservers first = pairMergeObservers.getFirst();
            Function1 readObserver = first.getReadObserver();
            function12 = first.getWriteObserver();
            second = pairMergeObservers.getSecond();
            function1 = readObserver;
        } else {
            second = null;
        }
        R r = (R) function2.invoke(function1, function12);
        if (persistentList != null) {
            dispatchCreatedObservers(persistentList, snapshot, r, second);
        }
        return r;
    }

    public static final void dispatchCreatedObservers(PersistentList persistentList, Snapshot snapshot, Snapshot snapshot2, Map<SnapshotObserver, SnapshotInstanceObservers> map) {
        int size = persistentList.size();
        for (int i = 0; i < size; i++) {
            SnapshotObserver snapshotObserver = (SnapshotObserver) persistentList.get(i);
            snapshotObserver.onCreated(snapshot2, snapshot, map != null ? map.get(snapshotObserver) : null);
        }
    }

    public static final void dispatchObserverOnApplied(Snapshot snapshot, ScatterSet scatterSet) {
        Set<? extends Object> setEmptySet;
        PersistentList persistentList = observers;
        if (persistentList == null || persistentList.isEmpty()) {
            return;
        }
        if (scatterSet == null || (setEmptySet = ScatterSetWrapperKt.wrapIntoSet(scatterSet)) == null) {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        int size = persistentList.size();
        for (int i = 0; i < size; i++) {
            ((SnapshotObserver) persistentList.get(i)).onApplied(snapshot, setEmptySet);
        }
    }

    public static final void dispatchObserverOnPreDispose(Snapshot snapshot) {
        PersistentList persistentList = observers;
        if (persistentList != null) {
            int size = persistentList.size();
            for (int i = 0; i < size; i++) {
                ((SnapshotObserver) persistentList.get(i)).onPreDispose(snapshot);
            }
        }
    }

    private static /* synthetic */ void getObservers$annotations() {
    }

    public static final Pair<SnapshotInstanceObservers, Map<SnapshotObserver, SnapshotInstanceObservers>> mergeObservers(PersistentList persistentList, Snapshot snapshot, boolean z, Function1 function1, Function1 function12) {
        int size = persistentList.size();
        LinkedHashMap linkedHashMap = null;
        for (int i = 0; i < size; i++) {
            SnapshotObserver snapshotObserver = (SnapshotObserver) persistentList.get(i);
            SnapshotInstanceObservers snapshotInstanceObserversOnPreCreate = snapshotObserver.onPreCreate(snapshot, z);
            if (snapshotInstanceObserversOnPreCreate != null) {
                Function1 readObserver = snapshotInstanceObserversOnPreCreate.getReadObserver();
                if (readObserver != null && function1 != null) {
                    SnapshotObserverKt$$ExternalSyntheticLambda0 snapshotObserverKt$$ExternalSyntheticLambda0 = new SnapshotObserverKt$$ExternalSyntheticLambda0();
                    snapshotObserverKt$$ExternalSyntheticLambda0.f$0 = readObserver;
                    snapshotObserverKt$$ExternalSyntheticLambda0.f$1 = function1;
                    VarHandle.storeStoreFence();
                    function1 = snapshotObserverKt$$ExternalSyntheticLambda0;
                } else if (readObserver != null) {
                    function1 = readObserver;
                }
                Function1 writeObserver = snapshotInstanceObserversOnPreCreate.getWriteObserver();
                if (writeObserver != null && function12 != null) {
                    SnapshotObserverKt$$ExternalSyntheticLambda0 snapshotObserverKt$$ExternalSyntheticLambda02 = new SnapshotObserverKt$$ExternalSyntheticLambda0();
                    snapshotObserverKt$$ExternalSyntheticLambda02.f$0 = writeObserver;
                    snapshotObserverKt$$ExternalSyntheticLambda02.f$1 = function12;
                    VarHandle.storeStoreFence();
                    function12 = snapshotObserverKt$$ExternalSyntheticLambda02;
                } else if (writeObserver != null) {
                    function12 = writeObserver;
                }
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(snapshotObserver, snapshotInstanceObserversOnPreCreate);
            }
        }
        return TuplesKt.to(new SnapshotInstanceObservers(function1, function12), linkedHashMap);
    }

    public static final ObserverHandle observeSnapshots(Snapshot.Companion companion, SnapshotObserver snapshotObserver) {
        synchronized (SnapshotKt.getLock()) {
            try {
                PersistentList persistentListPersistentListOf = observers;
                if (persistentListPersistentListOf == null) {
                    persistentListPersistentListOf = ExtensionsKt.persistentListOf();
                }
                observers = persistentListPersistentListOf.add((Object) snapshotObserver);
            } catch (Throwable th) {
                throw th;
            }
        }
        SnapshotObserverKt$$ExternalSyntheticLambda1 snapshotObserverKt$$ExternalSyntheticLambda1 = new SnapshotObserverKt$$ExternalSyntheticLambda1();
        snapshotObserverKt$$ExternalSyntheticLambda1.f$0 = snapshotObserver;
        VarHandle.storeStoreFence();
        return snapshotObserverKt$$ExternalSyntheticLambda1;
    }
}
