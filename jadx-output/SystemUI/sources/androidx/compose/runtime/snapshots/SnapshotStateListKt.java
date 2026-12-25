package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class SnapshotStateListKt {
    private static final Object sync = new Object();

    public static final <T> SnapshotStateList SnapshotStateList(int i, Function1 function1) {
        if (i == 0) {
            return new SnapshotStateList();
        }
        PersistentList.Builder builder = ExtensionsKt.persistentListOf().builder();
        for (int i2 = 0; i2 < i; i2++) {
            builder.add(function1.invoke(Integer.valueOf(i2)));
        }
        return new SnapshotStateList(builder.build());
    }

    public static final void access$validateRange(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException("index (" + i + ") is out of bound of [0, " + i2 + ')');
        }
    }

    public static final <T> boolean attemptUpdate(StateListStateRecord stateListStateRecord, int i, PersistentList persistentList, boolean z) {
        boolean z2;
        synchronized (sync) {
            try {
                if (stateListStateRecord.getModification$runtime() == i) {
                    stateListStateRecord.setList$runtime(persistentList);
                    z2 = true;
                    if (z) {
                        stateListStateRecord.setStructuralChange$runtime(stateListStateRecord.getStructuralChange$runtime() + 1);
                    }
                    stateListStateRecord.setModification$runtime(stateListStateRecord.getModification$runtime() + 1);
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public static final <T> void clearImpl(SnapshotStateList snapshotStateList) {
        Snapshot current;
        StateListStateRecord stateListStateRecord = (StateListStateRecord) snapshotStateList.getFirstStateRecord();
        synchronized (SnapshotKt.getLock()) {
            current = Snapshot.Companion.getCurrent();
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord, snapshotStateList, current);
            synchronized (sync) {
                stateListStateRecord2.setList$runtime(ExtensionsKt.persistentListOf());
                stateListStateRecord2.setModification$runtime(stateListStateRecord2.getModification$runtime() + 1);
                stateListStateRecord2.setStructuralChange$runtime(stateListStateRecord2.getStructuralChange$runtime() + 1);
            }
        }
        SnapshotKt.notifyWrite(current, snapshotStateList);
    }

    public static final <T> boolean conditionalUpdate(SnapshotStateList snapshotStateList, boolean z, Function1 function1) {
        int modification$runtime;
        PersistentList list$runtime;
        Snapshot current;
        boolean zAttemptUpdate;
        do {
            synchronized (sync) {
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.current((StateListStateRecord) snapshotStateList.getFirstStateRecord());
                modification$runtime = stateListStateRecord.getModification$runtime();
                list$runtime = stateListStateRecord.getList$runtime();
            }
            list$runtime.getClass();
            PersistentList persistentList = (PersistentList) function1.invoke(list$runtime);
            if (Intrinsics.areEqual(persistentList, list$runtime)) {
                return false;
            }
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) snapshotStateList.getFirstStateRecord();
            synchronized (SnapshotKt.getLock()) {
                current = Snapshot.Companion.getCurrent();
                zAttemptUpdate = attemptUpdate((StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord2, snapshotStateList, current), modification$runtime, persistentList, z);
            }
            SnapshotKt.notifyWrite(current, snapshotStateList);
        } while (!zAttemptUpdate);
        return true;
    }

    public static final <T> StateListStateRecord getReadable(SnapshotStateList snapshotStateList) {
        return (StateListStateRecord) SnapshotKt.readable((StateListStateRecord) snapshotStateList.getFirstStateRecord(), snapshotStateList);
    }

    public static final <T> int getStructure(SnapshotStateList snapshotStateList) {
        return ((StateListStateRecord) SnapshotKt.current((StateListStateRecord) snapshotStateList.getFirstStateRecord())).getStructuralChange$runtime();
    }

    public static final <R, T> R mutate(SnapshotStateList snapshotStateList, Function1 function1) {
        int modification$runtime;
        PersistentList list$runtime;
        R r;
        Snapshot current;
        boolean zAttemptUpdate;
        do {
            synchronized (sync) {
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.current((StateListStateRecord) snapshotStateList.getFirstStateRecord());
                modification$runtime = stateListStateRecord.getModification$runtime();
                list$runtime = stateListStateRecord.getList$runtime();
            }
            list$runtime.getClass();
            PersistentList.Builder builder = list$runtime.builder();
            r = (R) function1.invoke(builder);
            PersistentList persistentListBuild = builder.build();
            if (Intrinsics.areEqual(persistentListBuild, list$runtime)) {
                break;
            }
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) snapshotStateList.getFirstStateRecord();
            synchronized (SnapshotKt.getLock()) {
                current = Snapshot.Companion.getCurrent();
                zAttemptUpdate = attemptUpdate((StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord2, snapshotStateList, current), modification$runtime, persistentListBuild, true);
            }
            SnapshotKt.notifyWrite(current, snapshotStateList);
        } while (!zAttemptUpdate);
        return r;
    }

    public static final <T> boolean mutateBoolean(SnapshotStateList snapshotStateList, Function1 function1) {
        int modification$runtime;
        PersistentList list$runtime;
        Object objInvoke;
        Snapshot current;
        boolean zAttemptUpdate;
        do {
            synchronized (sync) {
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.current((StateListStateRecord) snapshotStateList.getFirstStateRecord());
                modification$runtime = stateListStateRecord.getModification$runtime();
                list$runtime = stateListStateRecord.getList$runtime();
            }
            list$runtime.getClass();
            PersistentList.Builder builder = list$runtime.builder();
            objInvoke = function1.invoke(builder);
            PersistentList persistentListBuild = builder.build();
            if (Intrinsics.areEqual(persistentListBuild, list$runtime)) {
                break;
            }
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) snapshotStateList.getFirstStateRecord();
            synchronized (SnapshotKt.getLock()) {
                current = Snapshot.Companion.getCurrent();
                zAttemptUpdate = attemptUpdate((StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord2, snapshotStateList, current), modification$runtime, persistentListBuild, true);
            }
            SnapshotKt.notifyWrite(current, snapshotStateList);
        } while (!zAttemptUpdate);
        return ((Boolean) objInvoke).booleanValue();
    }

    public static final <T> StateRecord stateRecordWith(SnapshotStateList snapshotStateList, PersistentList persistentList) {
        Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
        StateListStateRecord stateListStateRecord = new StateListStateRecord(snapshotCurrentSnapshot.getSnapshotId(), persistentList);
        if (!(snapshotCurrentSnapshot instanceof GlobalSnapshot)) {
            stateListStateRecord.setNext$runtime(new StateListStateRecord(1L, persistentList));
        }
        return stateListStateRecord;
    }

    public static final <T> void update(SnapshotStateList snapshotStateList, boolean z, Function1 function1) {
        int modification$runtime;
        PersistentList list$runtime;
        Snapshot current;
        boolean zAttemptUpdate;
        do {
            synchronized (sync) {
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.current((StateListStateRecord) snapshotStateList.getFirstStateRecord());
                modification$runtime = stateListStateRecord.getModification$runtime();
                list$runtime = stateListStateRecord.getList$runtime();
            }
            list$runtime.getClass();
            PersistentList persistentList = (PersistentList) function1.invoke(list$runtime);
            if (Intrinsics.areEqual(persistentList, list$runtime)) {
                return;
            }
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) snapshotStateList.getFirstStateRecord();
            synchronized (SnapshotKt.getLock()) {
                current = Snapshot.Companion.getCurrent();
                zAttemptUpdate = attemptUpdate((StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord2, snapshotStateList, current), modification$runtime, persistentList, z);
            }
            SnapshotKt.notifyWrite(current, snapshotStateList);
        } while (!zAttemptUpdate);
    }

    public static final <R, T> R withCurrent(SnapshotStateList snapshotStateList, Function1 function1) {
        return (R) function1.invoke(SnapshotKt.current((StateListStateRecord) snapshotStateList.getFirstStateRecord()));
    }

    public static final <R, T> R writable(SnapshotStateList snapshotStateList, Function1 function1) {
        Snapshot current;
        R r;
        StateListStateRecord stateListStateRecord = (StateListStateRecord) snapshotStateList.getFirstStateRecord();
        synchronized (SnapshotKt.getLock()) {
            current = Snapshot.Companion.getCurrent();
            r = (R) function1.invoke(SnapshotKt.writableRecord(stateListStateRecord, snapshotStateList, current));
        }
        SnapshotKt.notifyWrite(current, snapshotStateList);
        return r;
    }
}
