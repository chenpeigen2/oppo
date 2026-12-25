package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SnapshotStateSetKt {
    private static final Object sync = new Object();

    public static final <T> boolean attemptUpdate(StateSetStateRecord stateSetStateRecord, int i, PersistentSet persistentSet) {
        boolean z;
        synchronized (sync) {
            if (stateSetStateRecord.getModification$runtime() == i) {
                stateSetStateRecord.setSet$runtime(persistentSet);
                z = true;
                stateSetStateRecord.setModification$runtime(stateSetStateRecord.getModification$runtime() + 1);
            } else {
                z = false;
            }
        }
        return z;
    }

    public static final <T> void clearImpl(SnapshotStateSet snapshotStateSet) {
        Snapshot current;
        StateSetStateRecord stateSetStateRecord = (StateSetStateRecord) snapshotStateSet.getFirstStateRecord();
        synchronized (SnapshotKt.getLock()) {
            current = Snapshot.Companion.getCurrent();
            StateSetStateRecord stateSetStateRecord2 = (StateSetStateRecord) SnapshotKt.writableRecord(stateSetStateRecord, snapshotStateSet, current);
            synchronized (sync) {
                stateSetStateRecord2.setSet$runtime(ExtensionsKt.persistentSetOf());
                stateSetStateRecord2.setModification$runtime(stateSetStateRecord2.getModification$runtime() + 1);
            }
        }
        SnapshotKt.notifyWrite(current, snapshotStateSet);
    }

    public static final <T> boolean conditionalUpdate(SnapshotStateSet snapshotStateSet, Function1 function1) {
        int modification$runtime;
        PersistentSet set$runtime;
        Snapshot current;
        boolean zAttemptUpdate;
        do {
            synchronized (sync) {
                StateSetStateRecord stateSetStateRecord = (StateSetStateRecord) SnapshotKt.current((StateSetStateRecord) snapshotStateSet.getFirstStateRecord());
                modification$runtime = stateSetStateRecord.getModification$runtime();
                set$runtime = stateSetStateRecord.getSet$runtime();
            }
            set$runtime.getClass();
            PersistentSet persistentSet = (PersistentSet) function1.invoke(set$runtime);
            if (Intrinsics.areEqual(persistentSet, set$runtime)) {
                return false;
            }
            StateSetStateRecord stateSetStateRecord2 = (StateSetStateRecord) snapshotStateSet.getFirstStateRecord();
            synchronized (SnapshotKt.getLock()) {
                current = Snapshot.Companion.getCurrent();
                zAttemptUpdate = attemptUpdate((StateSetStateRecord) SnapshotKt.writableRecord(stateSetStateRecord2, snapshotStateSet, current), modification$runtime, persistentSet);
            }
            SnapshotKt.notifyWrite(current, snapshotStateSet);
        } while (!zAttemptUpdate);
        return true;
    }

    public static final <T> int getModification(SnapshotStateSet snapshotStateSet) {
        return ((StateSetStateRecord) SnapshotKt.current((StateSetStateRecord) snapshotStateSet.getFirstStateRecord())).getModification$runtime();
    }

    public static final <T> StateSetStateRecord getReadable(SnapshotStateSet snapshotStateSet) {
        return (StateSetStateRecord) SnapshotKt.readable((StateSetStateRecord) snapshotStateSet.getFirstStateRecord(), snapshotStateSet);
    }

    public static final <R, T> R mutate(SnapshotStateSet snapshotStateSet, Function1 function1) {
        int modification$runtime;
        PersistentSet set$runtime;
        PersistentSet.Builder builder;
        R r;
        Snapshot current;
        boolean zAttemptUpdate;
        do {
            synchronized (sync) {
                StateSetStateRecord stateSetStateRecord = (StateSetStateRecord) SnapshotKt.current((StateSetStateRecord) snapshotStateSet.getFirstStateRecord());
                modification$runtime = stateSetStateRecord.getModification$runtime();
                set$runtime = stateSetStateRecord.getSet$runtime();
            }
            if (set$runtime != null && (builder = set$runtime.builder()) != null) {
                r = (R) function1.invoke(builder);
                PersistentSet persistentSetBuild = builder.build();
                if (Intrinsics.areEqual(persistentSetBuild, set$runtime)) {
                    break;
                }
                StateSetStateRecord stateSetStateRecord2 = (StateSetStateRecord) snapshotStateSet.getFirstStateRecord();
                synchronized (SnapshotKt.getLock()) {
                    current = Snapshot.Companion.getCurrent();
                    zAttemptUpdate = attemptUpdate((StateSetStateRecord) SnapshotKt.writableRecord(stateSetStateRecord2, snapshotStateSet, current), modification$runtime, persistentSetBuild);
                }
                SnapshotKt.notifyWrite(current, snapshotStateSet);
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("No set to mutate");
                return null;
            }
        } while (!zAttemptUpdate);
        return r;
    }

    public static final <T> boolean mutateBoolean(SnapshotStateSet snapshotStateSet, Function1 function1) {
        int modification$runtime;
        PersistentSet set$runtime;
        PersistentSet.Builder builder;
        Object objInvoke;
        Snapshot current;
        boolean zAttemptUpdate;
        do {
            synchronized (sync) {
                StateSetStateRecord stateSetStateRecord = (StateSetStateRecord) SnapshotKt.current((StateSetStateRecord) snapshotStateSet.getFirstStateRecord());
                modification$runtime = stateSetStateRecord.getModification$runtime();
                set$runtime = stateSetStateRecord.getSet$runtime();
            }
            if (set$runtime != null && (builder = set$runtime.builder()) != null) {
                objInvoke = function1.invoke(builder);
                PersistentSet persistentSetBuild = builder.build();
                if (Intrinsics.areEqual(persistentSetBuild, set$runtime)) {
                    break;
                }
                StateSetStateRecord stateSetStateRecord2 = (StateSetStateRecord) snapshotStateSet.getFirstStateRecord();
                synchronized (SnapshotKt.getLock()) {
                    current = Snapshot.Companion.getCurrent();
                    zAttemptUpdate = attemptUpdate((StateSetStateRecord) SnapshotKt.writableRecord(stateSetStateRecord2, snapshotStateSet, current), modification$runtime, persistentSetBuild);
                }
                SnapshotKt.notifyWrite(current, snapshotStateSet);
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("No set to mutate");
                return false;
            }
        } while (!zAttemptUpdate);
        return ((Boolean) objInvoke).booleanValue();
    }

    public static final <T> StateRecord stateRecordWith(SnapshotStateSet snapshotStateSet, PersistentSet persistentSet) {
        StateSetStateRecord stateSetStateRecord = new StateSetStateRecord(SnapshotKt.currentSnapshot().getSnapshotId(), persistentSet);
        Snapshot.Companion.getClass();
        if (SnapshotKt.threadSnapshot.get() != null) {
            stateSetStateRecord.setNext$runtime(new StateSetStateRecord(1L, persistentSet));
        }
        return stateSetStateRecord;
    }

    public static final <R, T> R withCurrent(SnapshotStateSet snapshotStateSet, Function1 function1) {
        return (R) function1.invoke(SnapshotKt.current((StateSetStateRecord) snapshotStateSet.getFirstStateRecord()));
    }

    public static final <R, T> R writable(SnapshotStateSet snapshotStateSet, Function1 function1) {
        Snapshot current;
        R r;
        StateSetStateRecord stateSetStateRecord = (StateSetStateRecord) snapshotStateSet.getFirstStateRecord();
        synchronized (SnapshotKt.getLock()) {
            current = Snapshot.Companion.getCurrent();
            r = (R) function1.invoke(SnapshotKt.writableRecord(stateSetStateRecord, snapshotStateSet, current));
        }
        SnapshotKt.notifyWrite(current, snapshotStateSet);
        return r;
    }
}
