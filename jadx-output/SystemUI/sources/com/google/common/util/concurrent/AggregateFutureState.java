package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractFuture;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class AggregateFutureState extends AbstractFuture.TrustedFuture {
    public static final AtomicHelper ATOMIC_HELPER;
    public static final LazyLogger log = new LazyLogger(AggregateFutureState.class);
    public volatile int remaining;
    public volatile Set seenExceptions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class AtomicHelper {
        public abstract void compareAndSetSeenExceptions(AggregateFutureState aggregateFutureState, Set set);

        public abstract int decrementAndGetRemainingCount(CollectionFuture$ListFuture collectionFuture$ListFuture);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SafeAtomicHelper extends AtomicHelper {
        public AtomicIntegerFieldUpdater remainingCountUpdater;
        public AtomicReferenceFieldUpdater seenExceptionsUpdater;

        @Override // com.google.common.util.concurrent.AggregateFutureState.AtomicHelper
        public final void compareAndSetSeenExceptions(AggregateFutureState aggregateFutureState, Set set) {
            this.seenExceptionsUpdater.compareAndSet(aggregateFutureState, null, set);
        }

        @Override // com.google.common.util.concurrent.AggregateFutureState.AtomicHelper
        public final int decrementAndGetRemainingCount(CollectionFuture$ListFuture collectionFuture$ListFuture) {
            return this.remainingCountUpdater.decrementAndGet(collectionFuture$ListFuture);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SynchronizedAtomicHelper extends AtomicHelper {
        @Override // com.google.common.util.concurrent.AggregateFutureState.AtomicHelper
        public final void compareAndSetSeenExceptions(AggregateFutureState aggregateFutureState, Set set) {
            synchronized (aggregateFutureState) {
                try {
                    if (aggregateFutureState.seenExceptions == null) {
                        aggregateFutureState.seenExceptions = set;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AggregateFutureState.AtomicHelper
        public final int decrementAndGetRemainingCount(CollectionFuture$ListFuture collectionFuture$ListFuture) {
            int i;
            synchronized (collectionFuture$ListFuture) {
                i = collectionFuture$ListFuture.remaining - 1;
                collectionFuture$ListFuture.remaining = i;
            }
            return i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Throwable th;
        SynchronizedAtomicHelper synchronizedAtomicHelper;
        try {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater = AtomicReferenceFieldUpdater.newUpdater(AggregateFutureState.class, Set.class, "seenExceptions");
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdaterNewUpdater = AtomicIntegerFieldUpdater.newUpdater(AggregateFutureState.class, "remaining");
            SafeAtomicHelper safeAtomicHelper = new SafeAtomicHelper();
            safeAtomicHelper.seenExceptionsUpdater = atomicReferenceFieldUpdaterNewUpdater;
            safeAtomicHelper.remainingCountUpdater = atomicIntegerFieldUpdaterNewUpdater;
            VarHandle.storeStoreFence();
            th = null;
            synchronizedAtomicHelper = safeAtomicHelper;
        } catch (Throwable th2) {
            th = th2;
            synchronizedAtomicHelper = new SynchronizedAtomicHelper();
        }
        ATOMIC_HELPER = synchronizedAtomicHelper;
        if (th != null) {
            log.get().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }

    public abstract void addInitialException(Set set);

    public final Set<Throwable> getOrInitSeenExceptions() {
        Set<Throwable> set = this.seenExceptions;
        if (set != null) {
            return set;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        addInitialException(setNewSetFromMap);
        ATOMIC_HELPER.compareAndSetSeenExceptions(this, setNewSetFromMap);
        Set<Throwable> set2 = this.seenExceptions;
        Objects.requireNonNull(set2);
        return set2;
    }
}
