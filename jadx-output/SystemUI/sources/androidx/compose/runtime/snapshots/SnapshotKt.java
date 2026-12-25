package androidx.compose.runtime.snapshots;

import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.internal.AtomicInt;
import androidx.compose.runtime.internal.SnapshotThreadLocal;
import androidx.compose.runtime.internal.WeakReference;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotIdSet;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class SnapshotKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static List<? extends Function2> applyObservers;
    private static final SnapshotWeakSet extraStateObjects;
    private static final GlobalSnapshot globalSnapshot;
    private static List<? extends Function1> globalWriteObservers;
    public static long nextSnapshotId;
    private static SnapshotIdSet openSnapshots;
    private static AtomicInt pendingApplyObserverCount;
    private static final SnapshotDoubleIndexHeap pinningTable;
    private static final Snapshot snapshotInitializer;
    private static final Function1 emptyLambda = new SnapshotKt$$ExternalSyntheticLambda1();
    private static final SnapshotThreadLocal threadSnapshot = new SnapshotThreadLocal();
    private static final Object lock = new Object();

    public static Snapshot $r8$lambda$ZS1PuAm6Lqpkpu6zI50FMEgFhZw(Function1 function1, SnapshotIdSet snapshotIdSet) {
        Snapshot snapshot = (Snapshot) function1.invoke(snapshotIdSet);
        synchronized (getLock()) {
            openSnapshots = openSnapshots.set(snapshot.getSnapshotId());
        }
        return snapshot;
    }

    static {
        SnapshotIdSet.Companion companion = SnapshotIdSet.Companion;
        openSnapshots = companion.getEMPTY();
        nextSnapshotId = 2L;
        pinningTable = new SnapshotDoubleIndexHeap();
        extraStateObjects = new SnapshotWeakSet();
        applyObservers = CollectionsKt__CollectionsKt.emptyList();
        globalWriteObservers = CollectionsKt__CollectionsKt.emptyList();
        long j = nextSnapshotId;
        nextSnapshotId = 1 + j;
        GlobalSnapshot globalSnapshot2 = new GlobalSnapshot(j, companion.getEMPTY());
        openSnapshots = openSnapshots.set(globalSnapshot2.getSnapshotId());
        globalSnapshot = globalSnapshot2;
        snapshotInitializer = globalSnapshot2;
        pendingApplyObserverCount = new AtomicInt(0);
    }

    public static final Map access$optimisticMerges(long j, MutableSnapshot mutableSnapshot, SnapshotIdSet snapshotIdSet) {
        long[] jArr;
        SnapshotIdSet snapshotIdSet2;
        Object[] objArr;
        int i;
        long[] jArr2;
        SnapshotIdSet snapshotIdSet3;
        Object[] objArr2;
        int i2;
        int i3;
        MutableScatterSet modified$runtime = mutableSnapshot.getModified$runtime();
        if (modified$runtime != null) {
            long snapshotId = mutableSnapshot.getSnapshotId();
            SnapshotIdSet snapshotIdSetOr = mutableSnapshot.getInvalid$runtime().set(snapshotId).or(mutableSnapshot.getPreviousIds$runtime());
            Object[] objArr3 = modified$runtime.elements;
            long[] jArr3 = modified$runtime.metadata;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                HashMap map = null;
                while (true) {
                    long j2 = jArr3[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((255 & j2) < 128) {
                                StateObject stateObject = (StateObject) objArr3[(i4 << 3) + i7];
                                StateRecord firstStateRecord = stateObject.getFirstStateRecord();
                                jArr2 = jArr3;
                                i2 = i4;
                                i3 = i5;
                                StateRecord stateRecord = readable(firstStateRecord, j, snapshotIdSet);
                                if (stateRecord == null) {
                                    objArr2 = objArr3;
                                } else {
                                    objArr2 = objArr3;
                                    StateRecord stateRecord2 = readable(firstStateRecord, snapshotId, snapshotIdSetOr);
                                    if (stateRecord2 != null && !stateRecord.equals(stateRecord2)) {
                                        snapshotIdSet3 = snapshotIdSetOr;
                                        StateRecord stateRecord3 = readable(firstStateRecord, snapshotId, mutableSnapshot.getInvalid$runtime());
                                        if (stateRecord3 == null) {
                                            readError();
                                            throw null;
                                        }
                                        StateRecord stateRecordMergeRecords = stateObject.mergeRecords(stateRecord2, stateRecord, stateRecord3);
                                        if (stateRecordMergeRecords == null) {
                                            return null;
                                        }
                                        if (map == null) {
                                            map = new HashMap();
                                        }
                                        map.put(stateRecord, stateRecordMergeRecords);
                                        map = map;
                                    }
                                }
                                snapshotIdSet3 = snapshotIdSetOr;
                            } else {
                                jArr2 = jArr3;
                                snapshotIdSet3 = snapshotIdSetOr;
                                objArr2 = objArr3;
                                i2 = i4;
                                i3 = i5;
                            }
                            j2 >>= i3;
                            i7++;
                            i4 = i2;
                            i5 = i3;
                            jArr3 = jArr2;
                            objArr3 = objArr2;
                            snapshotIdSetOr = snapshotIdSet3;
                        }
                        jArr = jArr3;
                        snapshotIdSet2 = snapshotIdSetOr;
                        objArr = objArr3;
                        i = i4;
                        if (i6 != i5) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        snapshotIdSet2 = snapshotIdSetOr;
                        objArr = objArr3;
                        i = i4;
                    }
                    int i8 = i;
                    if (i8 == length) {
                        return map;
                    }
                    i4 = i8 + 1;
                    jArr3 = jArr;
                    objArr3 = objArr;
                    snapshotIdSetOr = snapshotIdSet2;
                }
            }
        }
        return null;
    }

    public static final void access$validateOpen(Snapshot snapshot) {
        long jLowestOrDefault;
        if (openSnapshots.get(snapshot.getSnapshotId())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: snapshotId=");
        sb.append(snapshot.getSnapshotId());
        sb.append(", disposed=");
        sb.append(snapshot.getDisposed$runtime());
        sb.append(", applied=");
        MutableSnapshot mutableSnapshot = snapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshot : null;
        sb.append(mutableSnapshot != null ? Boolean.valueOf(mutableSnapshot.getApplied$runtime()) : "read-only");
        sb.append(", lowestPin=");
        synchronized (getLock()) {
            jLowestOrDefault = pinningTable.lowestOrDefault(-1L);
        }
        sb.append(jLowestOrDefault);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final SnapshotIdSet addRange(SnapshotIdSet snapshotIdSet, long j, long j2) {
        while (Intrinsics.compare(j, j2) < 0) {
            snapshotIdSet = snapshotIdSet.set(j);
            j++;
        }
        return snapshotIdSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object advanceGlobalSnapshot(kotlin.jvm.functions.Function1 r15) {
        /*
            androidx.compose.runtime.snapshots.GlobalSnapshot r0 = androidx.compose.runtime.snapshots.SnapshotKt.globalSnapshot
            java.lang.Object r1 = getLock()
            monitor-enter(r1)
            androidx.collection.MutableScatterSet r2 = r0.getModified$runtime()     // Catch: java.lang.Throwable -> L14
            if (r2 == 0) goto L17
            androidx.compose.runtime.internal.AtomicInt r3 = androidx.compose.runtime.snapshots.SnapshotKt.pendingApplyObserverCount     // Catch: java.lang.Throwable -> L14
            r4 = 1
            r3.addAndGet(r4)     // Catch: java.lang.Throwable -> L14
            goto L17
        L14:
            r15 = move-exception
            goto L9f
        L17:
            java.lang.Object r15 = resetGlobalSnapshotLocked(r0, r15)     // Catch: java.lang.Throwable -> L14
            monitor-exit(r1)
            r1 = 0
            if (r2 == 0) goto L4a
            r3 = -1
            java.util.List<? extends kotlin.jvm.functions.Function2> r4 = androidx.compose.runtime.snapshots.SnapshotKt.applyObservers     // Catch: java.lang.Throwable -> L3c
            java.util.Set r5 = androidx.compose.runtime.collection.ScatterSetWrapperKt.wrapIntoSet(r2)     // Catch: java.lang.Throwable -> L3c
            r6 = r4
            java.util.Collection r6 = (java.util.Collection) r6     // Catch: java.lang.Throwable -> L3c
            int r6 = r6.size()     // Catch: java.lang.Throwable -> L3c
            r7 = r1
        L2e:
            if (r7 >= r6) goto L3e
            java.lang.Object r8 = r4.get(r7)     // Catch: java.lang.Throwable -> L3c
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8     // Catch: java.lang.Throwable -> L3c
            r8.invoke(r5, r0)     // Catch: java.lang.Throwable -> L3c
            int r7 = r7 + 1
            goto L2e
        L3c:
            r15 = move-exception
            goto L44
        L3e:
            androidx.compose.runtime.internal.AtomicInt r0 = androidx.compose.runtime.snapshots.SnapshotKt.pendingApplyObserverCount
            r0.addAndGet(r3)
            goto L4a
        L44:
            androidx.compose.runtime.internal.AtomicInt r0 = androidx.compose.runtime.snapshots.SnapshotKt.pendingApplyObserverCount
            r0.addAndGet(r3)
            throw r15
        L4a:
            java.lang.Object r0 = getLock()
            monitor-enter(r0)
            checkAndOverwriteUnusedRecordsLocked()     // Catch: java.lang.Throwable -> L8e
            if (r2 == 0) goto L9b
            java.lang.Object[] r3 = r2.elements     // Catch: java.lang.Throwable -> L8e
            long[] r2 = r2.metadata     // Catch: java.lang.Throwable -> L8e
            int r4 = r2.length     // Catch: java.lang.Throwable -> L8e
            int r4 = r4 + (-2)
            if (r4 < 0) goto L9b
            r5 = r1
        L5e:
            r6 = r2[r5]     // Catch: java.lang.Throwable -> L8e
            long r8 = ~r6     // Catch: java.lang.Throwable -> L8e
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L96
            int r8 = r5 - r4
            int r8 = ~r8     // Catch: java.lang.Throwable -> L8e
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r1
        L78:
            if (r10 >= r8) goto L94
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L90
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]     // Catch: java.lang.Throwable -> L8e
            androidx.compose.runtime.snapshots.StateObject r11 = (androidx.compose.runtime.snapshots.StateObject) r11     // Catch: java.lang.Throwable -> L8e
            processForUnusedRecordsLocked(r11)     // Catch: java.lang.Throwable -> L8e
            goto L90
        L8e:
            r15 = move-exception
            goto L9d
        L90:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L78
        L94:
            if (r8 != r9) goto L9b
        L96:
            if (r5 == r4) goto L9b
            int r5 = r5 + 1
            goto L5e
        L9b:
            monitor-exit(r0)
            return r15
        L9d:
            monitor-exit(r0)
            throw r15
        L9f:
            monitor-exit(r1)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotKt.advanceGlobalSnapshot(kotlin.jvm.functions.Function1):java.lang.Object");
    }

    public static final void checkAndOverwriteUnusedRecordsLocked() {
        SnapshotWeakSet snapshotWeakSet = extraStateObjects;
        int size$runtime = snapshotWeakSet.getSize$runtime();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= size$runtime) {
                break;
            }
            WeakReference weakReference = snapshotWeakSet.getValues$runtime()[i];
            Object obj = weakReference != null ? weakReference.get() : null;
            if (obj != null && overwriteUnusedRecordsLocked((StateObject) obj)) {
                if (i2 != i) {
                    snapshotWeakSet.getValues$runtime()[i2] = weakReference;
                    snapshotWeakSet.getHashes$runtime()[i2] = snapshotWeakSet.getHashes$runtime()[i];
                }
                i2++;
            }
            i++;
        }
        for (int i3 = i2; i3 < size$runtime; i3++) {
            snapshotWeakSet.getValues$runtime()[i3] = null;
            snapshotWeakSet.getHashes$runtime()[i3] = 0;
        }
        if (i2 != size$runtime) {
            snapshotWeakSet.setSize$runtime(i2);
        }
    }

    public static final Snapshot createTransparentSnapshotWithNoParentReadObserver(Snapshot snapshot, Function1 function1, boolean z) {
        boolean z2 = snapshot instanceof MutableSnapshot;
        if (z2 || snapshot == null) {
            return new TransparentObserverMutableSnapshot(z2 ? (MutableSnapshot) snapshot : null, function1, null, false, z);
        }
        return new TransparentObserverSnapshot(snapshot, function1, false, z);
    }

    public static final <T extends StateRecord> T current(T t) {
        T t2;
        Snapshot.Companion companion = Snapshot.Companion;
        Snapshot current = companion.getCurrent();
        T t3 = (T) readable(t, current.getSnapshotId(), current.getInvalid$runtime());
        if (t3 != null) {
            return t3;
        }
        synchronized (getLock()) {
            Snapshot current2 = companion.getCurrent();
            t2 = (T) readable(t, current2.getSnapshotId(), current2.getInvalid$runtime());
        }
        if (t2 != null) {
            return t2;
        }
        readError();
        throw null;
    }

    public static final Snapshot currentSnapshot() {
        Snapshot snapshot = (Snapshot) threadSnapshot.get();
        return snapshot == null ? globalSnapshot : snapshot;
    }

    public static final Object getLock() {
        return lock;
    }

    public static /* synthetic */ void getLock$annotations() {
    }

    public static final Snapshot getSnapshotInitializer() {
        return snapshotInitializer;
    }

    public static /* synthetic */ void getSnapshotInitializer$annotations() {
    }

    public static final Function1 mergedReadObserver(Function1 function1, Function1 function12, boolean z) {
        if (!z) {
            function12 = null;
        }
        if (function1 == null || function12 == null || function1 == function12) {
            return function1 == null ? function12 : function1;
        }
        SnapshotKt$$ExternalSyntheticLambda0 snapshotKt$$ExternalSyntheticLambda0 = new SnapshotKt$$ExternalSyntheticLambda0(0);
        snapshotKt$$ExternalSyntheticLambda0.f$0 = function1;
        snapshotKt$$ExternalSyntheticLambda0.f$1 = function12;
        VarHandle.storeStoreFence();
        return snapshotKt$$ExternalSyntheticLambda0;
    }

    public static final Function1 mergedWriteObserver(Function1 function1, Function1 function12) {
        if (function1 == null || function12 == null || function1 == function12) {
            return function1 == null ? function12 : function1;
        }
        SnapshotKt$$ExternalSyntheticLambda0 snapshotKt$$ExternalSyntheticLambda0 = new SnapshotKt$$ExternalSyntheticLambda0(1);
        snapshotKt$$ExternalSyntheticLambda0.f$0 = function1;
        snapshotKt$$ExternalSyntheticLambda0.f$1 = function12;
        VarHandle.storeStoreFence();
        return snapshotKt$$ExternalSyntheticLambda0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        r4 = (T) r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T extends androidx.compose.runtime.snapshots.StateRecord> T newOverwritableRecordLocked(T r10, androidx.compose.runtime.snapshots.StateObject r11) {
        /*
            androidx.compose.runtime.snapshots.StateRecord r0 = r11.getFirstStateRecord()
            androidx.compose.runtime.snapshots.SnapshotDoubleIndexHeap r1 = androidx.compose.runtime.snapshots.SnapshotKt.pinningTable
            long r2 = androidx.compose.runtime.snapshots.SnapshotKt.nextSnapshotId
            long r1 = r1.lowestOrDefault(r2)
            r3 = 1
            long r1 = r1 - r3
            androidx.compose.runtime.snapshots.SnapshotIdSet$Companion r3 = androidx.compose.runtime.snapshots.SnapshotIdSet.Companion
            androidx.compose.runtime.snapshots.SnapshotIdSet r3 = r3.getEMPTY()
            r4 = 0
            r5 = r4
        L17:
            if (r0 == 0) goto L53
            long r6 = r0.getSnapshotId$runtime()
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L24
            goto L4a
        L24:
            long r6 = r0.getSnapshotId$runtime()
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 == 0) goto L4e
            int r8 = kotlin.jvm.internal.Intrinsics.compare(r6, r1)
            if (r8 > 0) goto L4e
            boolean r6 = r3.get(r6)
            if (r6 != 0) goto L4e
            if (r5 != 0) goto L3c
            r5 = r0
            goto L4e
        L3c:
            long r1 = r0.getSnapshotId$runtime()
            long r3 = r5.getSnapshotId$runtime()
            int r1 = kotlin.jvm.internal.Intrinsics.compare(r1, r3)
            if (r1 >= 0) goto L4c
        L4a:
            r4 = r0
            goto L53
        L4c:
            r4 = r5
            goto L53
        L4e:
            androidx.compose.runtime.snapshots.StateRecord r0 = r0.getNext$runtime()
            goto L17
        L53:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r4 == 0) goto L5e
            r4.setSnapshotId$runtime(r0)
            return r4
        L5e:
            androidx.compose.runtime.snapshots.StateRecord r10 = r10.create(r0)
            androidx.compose.runtime.snapshots.StateRecord r0 = r11.getFirstStateRecord()
            r10.setNext$runtime(r0)
            r11.prependStateRecord(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked(androidx.compose.runtime.snapshots.StateRecord, androidx.compose.runtime.snapshots.StateObject):androidx.compose.runtime.snapshots.StateRecord");
    }

    public static final <T extends StateRecord> T newWritableRecord(T t, StateObject stateObject, Snapshot snapshot) {
        T t2;
        synchronized (getLock()) {
            t2 = (T) newOverwritableRecordLocked(t, stateObject);
            t2.assign(t);
            t2.setSnapshotId$runtime(snapshot.getSnapshotId());
        }
        return t2;
    }

    public static final void notifyWrite(Snapshot snapshot, StateObject stateObject) {
        snapshot.setWriteCount$runtime(snapshot.getWriteCount$runtime() + 1);
        Function1 writeObserver$runtime = snapshot.getWriteObserver$runtime();
        if (writeObserver$runtime != null) {
            writeObserver$runtime.invoke(stateObject);
        }
    }

    public static final <T extends StateRecord, R> R overwritable(T t, StateObject stateObject, T t2, Function1 function1) {
        Snapshot current;
        R r;
        synchronized (getLock()) {
            current = Snapshot.Companion.getCurrent();
            r = (R) function1.invoke(overwritableRecord(t, stateObject, current, t2));
        }
        notifyWrite(current, stateObject);
        return r;
    }

    public static final <T extends StateRecord> T overwritableRecord(T t, StateObject stateObject, Snapshot snapshot, T t2) {
        T t3;
        if (snapshot.getReadOnly()) {
            snapshot.mo2706recordModified$runtime(stateObject);
        }
        long snapshotId = snapshot.getSnapshotId();
        if (t2.getSnapshotId$runtime() == snapshotId) {
            return t2;
        }
        synchronized (getLock()) {
            t3 = (T) newOverwritableRecordLocked(t, stateObject);
        }
        t3.setSnapshotId$runtime(snapshotId);
        if (t2.getSnapshotId$runtime() != 1) {
            snapshot.mo2706recordModified$runtime(stateObject);
        }
        return t3;
    }

    public static final boolean overwriteUnusedRecordsLocked(StateObject stateObject) {
        StateRecord stateRecord;
        long jLowestOrDefault = pinningTable.lowestOrDefault(nextSnapshotId);
        StateRecord stateRecord2 = null;
        StateRecord firstStateRecord = null;
        int i = 0;
        for (StateRecord firstStateRecord2 = stateObject.getFirstStateRecord(); firstStateRecord2 != null; firstStateRecord2 = firstStateRecord2.getNext$runtime()) {
            long snapshotId$runtime = firstStateRecord2.getSnapshotId$runtime();
            if (snapshotId$runtime != 0) {
                if (Intrinsics.compare(snapshotId$runtime, jLowestOrDefault) >= 0) {
                    i++;
                } else if (stateRecord2 == null) {
                    i++;
                    stateRecord2 = firstStateRecord2;
                } else {
                    if (Intrinsics.compare(firstStateRecord2.getSnapshotId$runtime(), stateRecord2.getSnapshotId$runtime()) < 0) {
                        stateRecord = stateRecord2;
                        stateRecord2 = firstStateRecord2;
                    } else {
                        stateRecord = firstStateRecord2;
                    }
                    if (firstStateRecord == null) {
                        firstStateRecord = stateObject.getFirstStateRecord();
                        StateRecord stateRecord3 = firstStateRecord;
                        while (true) {
                            if (firstStateRecord == null) {
                                firstStateRecord = stateRecord3;
                                break;
                            }
                            if (Intrinsics.compare(firstStateRecord.getSnapshotId$runtime(), jLowestOrDefault) >= 0) {
                                break;
                            }
                            if (Intrinsics.compare(stateRecord3.getSnapshotId$runtime(), firstStateRecord.getSnapshotId$runtime()) < 0) {
                                stateRecord3 = firstStateRecord;
                            }
                            firstStateRecord = firstStateRecord.getNext$runtime();
                        }
                    }
                    stateRecord2.setSnapshotId$runtime(0L);
                    stateRecord2.assign(firstStateRecord);
                    stateRecord2 = stateRecord;
                }
            }
        }
        return i > 1;
    }

    public static final void processForUnusedRecordsLocked(StateObject stateObject) {
        if (overwriteUnusedRecordsLocked(stateObject)) {
            extraStateObjects.add(stateObject);
        }
    }

    public static final void readError() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final <T extends StateRecord> T readable(T t, StateObject stateObject) {
        T t2;
        Snapshot.Companion companion = Snapshot.Companion;
        Snapshot current = companion.getCurrent();
        Function1 readObserver = current.getReadObserver();
        if (readObserver != null) {
            readObserver.invoke(stateObject);
        }
        T t3 = (T) readable(t, current.getSnapshotId(), current.getInvalid$runtime());
        if (t3 != null) {
            return t3;
        }
        synchronized (getLock()) {
            Snapshot current2 = companion.getCurrent();
            t2 = (T) readable(stateObject.getFirstStateRecord(), current2.getSnapshotId(), current2.getInvalid$runtime());
            if (t2 == null) {
                readError();
                throw null;
            }
        }
        return t2;
    }

    public static final void releasePinningLocked(int i) {
        pinningTable.remove(i);
    }

    public static final Object resetGlobalSnapshotLocked(GlobalSnapshot globalSnapshot2, Function1 function1) {
        long snapshotId = globalSnapshot2.getSnapshotId();
        Object objInvoke = function1.invoke(openSnapshots.clear(snapshotId));
        long j = nextSnapshotId;
        nextSnapshotId = 1 + j;
        openSnapshots = openSnapshots.clear(snapshotId);
        globalSnapshot2.setSnapshotId$runtime(j);
        globalSnapshot2.setInvalid$runtime(openSnapshots);
        globalSnapshot2.setWriteCount$runtime(0);
        globalSnapshot2.setModified$runtime(null);
        globalSnapshot2.releasePinnedSnapshotLocked$runtime();
        openSnapshots = openSnapshots.set(j);
        return objInvoke;
    }

    public static final <T> T sync(Function0 function0) {
        T t;
        synchronized (getLock()) {
            t = (T) function0.invoke();
        }
        return t;
    }

    public static final int trackPinning(long j, SnapshotIdSet snapshotIdSet) {
        int iAdd;
        long jLowest = snapshotIdSet.lowest(j);
        synchronized (getLock()) {
            iAdd = pinningTable.add(jLowest);
        }
        return iAdd;
    }

    public static final <T extends StateRecord, R> R withCurrent(T t, Function1 function1) {
        return (R) function1.invoke(current(t));
    }

    public static final <T extends StateRecord, R> R writable(T t, StateObject stateObject, Function1 function1) {
        Snapshot current;
        R r;
        synchronized (getLock()) {
            current = Snapshot.Companion.getCurrent();
            r = (R) function1.invoke(writableRecord(t, stateObject, current));
        }
        notifyWrite(current, stateObject);
        return r;
    }

    public static final <T extends StateRecord> T writableRecord(T t, StateObject stateObject, Snapshot snapshot) {
        T t2;
        if (snapshot.getReadOnly()) {
            snapshot.mo2706recordModified$runtime(stateObject);
        }
        long snapshotId = snapshot.getSnapshotId();
        T t3 = (T) readable(t, snapshotId, snapshot.getInvalid$runtime());
        if (t3 == null) {
            readError();
            throw null;
        }
        if (t3.getSnapshotId$runtime() == snapshot.getSnapshotId()) {
            return t3;
        }
        synchronized (getLock()) {
            t2 = (T) readable(stateObject.getFirstStateRecord(), snapshotId, snapshot.getInvalid$runtime());
            if (t2 == null) {
                readError();
                throw null;
            }
            if (t2.getSnapshotId$runtime() != snapshotId) {
                StateRecord stateRecordNewOverwritableRecordLocked = newOverwritableRecordLocked(t2, stateObject);
                stateRecordNewOverwritableRecordLocked.assign(t2);
                stateRecordNewOverwritableRecordLocked.setSnapshotId$runtime(snapshot.getSnapshotId());
                t2 = (T) stateRecordNewOverwritableRecordLocked;
            }
        }
        if (t3.getSnapshotId$runtime() != 1) {
            snapshot.mo2706recordModified$runtime(stateObject);
        }
        return t2;
    }

    public static final <T extends StateRecord, R> R writable(T t, StateObject stateObject, Snapshot snapshot, Function1 function1) {
        R r;
        synchronized (getLock()) {
            r = (R) function1.invoke(writableRecord(t, stateObject, snapshot));
        }
        notifyWrite(snapshot, stateObject);
        return r;
    }

    public static final <T extends StateRecord> T current(T t, Snapshot snapshot) {
        T t2;
        T t3 = (T) readable(t, snapshot.getSnapshotId(), snapshot.getInvalid$runtime());
        if (t3 != null) {
            return t3;
        }
        synchronized (getLock()) {
            t2 = (T) readable(t, snapshot.getSnapshotId(), snapshot.getInvalid$runtime());
        }
        if (t2 != null) {
            return t2;
        }
        readError();
        throw null;
    }

    public static final StateRecord readable(StateRecord stateRecord, long j, SnapshotIdSet snapshotIdSet) {
        StateRecord stateRecord2 = null;
        while (stateRecord != null) {
            long snapshotId$runtime = stateRecord.getSnapshotId$runtime();
            if (snapshotId$runtime != 0 && Intrinsics.compare(snapshotId$runtime, j) <= 0 && !snapshotIdSet.get(snapshotId$runtime) && (stateRecord2 == null || Intrinsics.compare(stateRecord2.getSnapshotId$runtime(), stateRecord.getSnapshotId$runtime()) < 0)) {
                stateRecord2 = stateRecord;
            }
            stateRecord = stateRecord.getNext$runtime();
        }
        if (stateRecord2 != null) {
            return stateRecord2;
        }
        return null;
    }

    public static final <T extends StateRecord> T readable(T t, StateObject stateObject, Snapshot snapshot) {
        T t2;
        Function1 readObserver = snapshot.getReadObserver();
        if (readObserver != null) {
            readObserver.invoke(stateObject);
        }
        T t3 = (T) readable(t, snapshot.getSnapshotId(), snapshot.getInvalid$runtime());
        if (t3 != null) {
            return t3;
        }
        synchronized (getLock()) {
            Snapshot current = Snapshot.Companion.getCurrent();
            t2 = (T) readable(stateObject.getFirstStateRecord(), current.getSnapshotId(), current.getInvalid$runtime());
            if (t2 == null) {
                readError();
                throw null;
            }
        }
        return t2;
    }
}
