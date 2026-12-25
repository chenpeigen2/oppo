package androidx.room;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ObservedTableStates {
    public volatile boolean inProgressSync;
    public volatile boolean needsSync;
    private final boolean[] tableObservedState;
    private final long[] tableObserversCount;
    private final ReentrantLock lock = new ReentrantLock();
    private final ReentrantLock onSyncLock = new ReentrantLock();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ObserveOp {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ObserveOp[] $VALUES;
        public static final ObserveOp ADD;
        public static final ObserveOp NO_OP;
        public static final ObserveOp REMOVE;

        static {
            ObserveOp observeOp = new ObserveOp("NO_OP", 0);
            NO_OP = observeOp;
            ObserveOp observeOp2 = new ObserveOp("ADD", 1);
            ADD = observeOp2;
            ObserveOp observeOp3 = new ObserveOp("REMOVE", 2);
            REMOVE = observeOp3;
            ObserveOp[] observeOpArr = {observeOp, observeOp2, observeOp3};
            $VALUES = observeOpArr;
            $ENTRIES = EnumEntriesKt.enumEntries(observeOpArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ObserveOp valueOf(String str) {
            return (ObserveOp) Enum.valueOf(ObserveOp.class, str);
        }

        public static ObserveOp[] values() {
            return (ObserveOp[]) $VALUES.clone();
        }
    }

    public ObservedTableStates(int i) {
        this.tableObserversCount = new long[i];
        this.tableObservedState = new boolean[i];
    }

    public final void forceNeedSync$room_runtime() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.needsSync = true;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onObserverAdded$room_runtime(int[] r13) {
        /*
            r12 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r12.lock
            r0.lock()
            int r1 = r13.length     // Catch: java.lang.Throwable -> L21
            r2 = 0
            r3 = r2
            r4 = r3
        L9:
            r5 = 1
            if (r3 >= r1) goto L26
            r6 = r13[r3]     // Catch: java.lang.Throwable -> L21
            long[] r7 = r12.tableObserversCount     // Catch: java.lang.Throwable -> L21
            r8 = r7[r6]     // Catch: java.lang.Throwable -> L21
            r10 = 1
            long r10 = r10 + r8
            r7[r6] = r10     // Catch: java.lang.Throwable -> L21
            r6 = 0
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 != 0) goto L23
            r12.needsSync = r5     // Catch: java.lang.Throwable -> L21
            r4 = r5
            goto L23
        L21:
            r12 = move-exception
            goto L35
        L23:
            int r3 = r3 + 1
            goto L9
        L26:
            if (r4 != 0) goto L30
            boolean r13 = r12.needsSync     // Catch: java.lang.Throwable -> L21
            if (r13 != 0) goto L30
            boolean r12 = r12.inProgressSync     // Catch: java.lang.Throwable -> L21
            if (r12 == 0) goto L31
        L30:
            r2 = r5
        L31:
            r0.unlock()
            return r2
        L35:
            r0.unlock()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.ObservedTableStates.onObserverAdded$room_runtime(int[]):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onObserverRemoved$room_runtime(int[] r15) {
        /*
            r14 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r14.lock
            r0.lock()
            int r1 = r15.length     // Catch: java.lang.Throwable -> L20
            r2 = 0
            r3 = r2
            r4 = r3
        L9:
            r5 = 1
            if (r3 >= r1) goto L25
            r6 = r15[r3]     // Catch: java.lang.Throwable -> L20
            long[] r7 = r14.tableObserversCount     // Catch: java.lang.Throwable -> L20
            r8 = r7[r6]     // Catch: java.lang.Throwable -> L20
            r10 = 1
            long r12 = r8 - r10
            r7[r6] = r12     // Catch: java.lang.Throwable -> L20
            int r6 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r6 != 0) goto L22
            r14.needsSync = r5     // Catch: java.lang.Throwable -> L20
            r4 = r5
            goto L22
        L20:
            r14 = move-exception
            goto L34
        L22:
            int r3 = r3 + 1
            goto L9
        L25:
            if (r4 != 0) goto L2f
            boolean r15 = r14.needsSync     // Catch: java.lang.Throwable -> L20
            if (r15 != 0) goto L2f
            boolean r14 = r14.inProgressSync     // Catch: java.lang.Throwable -> L20
            if (r14 == 0) goto L30
        L2f:
            r2 = r5
        L30:
            r0.unlock()
            return r2
        L34:
            r0.unlock()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.ObservedTableStates.onObserverRemoved$room_runtime(int[]):boolean");
    }

    public final void onSync$room_runtime(Function1 function1) {
        boolean z;
        ObserveOp observeOp;
        ReentrantLock reentrantLock = this.onSyncLock;
        reentrantLock.lock();
        try {
            this.inProgressSync = true;
            ReentrantLock reentrantLock2 = this.lock;
            reentrantLock2.lock();
            try {
                ObserveOp[] observeOpArr = null;
                if (this.needsSync) {
                    this.needsSync = false;
                    int length = this.tableObserversCount.length;
                    ObserveOp[] observeOpArr2 = new ObserveOp[length];
                    int i = 0;
                    boolean z2 = false;
                    while (i < length) {
                        boolean z3 = this.tableObserversCount[i] > 0;
                        boolean[] zArr = this.tableObservedState;
                        if (z3 != zArr[i]) {
                            zArr[i] = z3;
                            observeOp = z3 ? ObserveOp.ADD : ObserveOp.REMOVE;
                            z = true;
                        } else {
                            z = z2;
                            observeOp = ObserveOp.NO_OP;
                        }
                        observeOpArr2[i] = observeOp;
                        i++;
                        z2 = z;
                    }
                    if (z2) {
                        observeOpArr = observeOpArr2;
                    }
                }
                if (observeOpArr != null) {
                    try {
                        if (observeOpArr.length != 0) {
                            function1.invoke(observeOpArr);
                        }
                    } finally {
                        this.inProgressSync = false;
                    }
                }
                reentrantLock.unlock();
            } finally {
                reentrantLock2.unlock();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void resetTriggerState$room_runtime() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            boolean[] zArr = this.tableObservedState;
            ArraysKt___ArraysJvmKt.fill(zArr, false, 0, zArr.length);
            this.needsSync = true;
        } finally {
            reentrantLock.unlock();
        }
    }
}
