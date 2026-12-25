package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.collect.CollectPreconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.util.concurrent.AbstractFuture;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CollectionFuture$ListFuture extends AggregateFutureState {
    public static final LazyLogger logger = new LazyLogger(CollectionFuture$ListFuture.class);
    public boolean allMustSucceed;
    public boolean collectsValues;
    public ImmutableList futures;
    public List values;

    @Override // com.google.common.util.concurrent.AggregateFutureState
    public final void addInitialException(Set set) {
        set.getClass();
        if (this.value instanceof AbstractFuture.Cancellation) {
            return;
        }
        Throwable thTryInternalFastPathGetFailure = tryInternalFastPathGetFailure();
        Objects.requireNonNull(thTryInternalFastPathGetFailure);
        while (thTryInternalFastPathGetFailure != null && set.add(thTryInternalFastPathGetFailure)) {
            thTryInternalFastPathGetFailure = thTryInternalFastPathGetFailure.getCause();
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void afterDone() {
        ImmutableList immutableList = this.futures;
        this.futures = null;
        this.values = null;
        if ((this.value instanceof AbstractFuture.Cancellation) && (immutableList != null)) {
            boolean zWasInterrupted = wasInterrupted();
            ImmutableList.Itr itrListIterator = immutableList.listIterator(0);
            while (itrListIterator.hasNext()) {
                ((Future) itrListIterator.next()).cancel(zWasInterrupted);
            }
        }
    }

    public final void collectValueFromNonCancelledFuture(int i, Future future) {
        try {
            Object uninterruptibly = Uninterruptibles.getUninterruptibly(future);
            List list = this.values;
            if (list != null) {
                CollectionFuture$Present collectionFuture$Present = new CollectionFuture$Present();
                collectionFuture$Present.value = uninterruptibly;
                VarHandle.storeStoreFence();
                list.set(i, collectionFuture$Present);
            }
        } catch (ExecutionException e) {
            handleException(e.getCause());
        } catch (Throwable th) {
            handleException(th);
        }
    }

    public final void decrementCountAndMaybeComplete(ImmutableCollection immutableCollection) {
        int iDecrementAndGetRemainingCount = AggregateFutureState.ATOMIC_HELPER.decrementAndGetRemainingCount(this);
        int i = 0;
        Preconditions.checkState(iDecrementAndGetRemainingCount >= 0, "Less than 0 remaining futures");
        if (iDecrementAndGetRemainingCount == 0) {
            if (immutableCollection != null) {
                UnmodifiableIterator it = immutableCollection.iterator();
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        collectValueFromNonCancelledFuture(i, future);
                    }
                    i++;
                }
            }
            this.seenExceptions = null;
            handleAllCompleted();
            this.futures = null;
            this.values = null;
        }
    }

    public final void handleAllCompleted() {
        List<CollectionFuture$Present> list = this.values;
        if (list != null) {
            int size = list.size();
            CollectPreconditions.checkNonnegative(size, "initialArraySize");
            ArrayList arrayList = new ArrayList(size);
            for (CollectionFuture$Present collectionFuture$Present : list) {
                arrayList.add(collectionFuture$Present != null ? collectionFuture$Present.value : null);
            }
            set(Collections.unmodifiableList(arrayList));
        }
    }

    public final void handleException(Throwable th) {
        th.getClass();
        if (this.allMustSucceed && !setException(th)) {
            Set<Throwable> orInitSeenExceptions = getOrInitSeenExceptions();
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                if (orInitSeenExceptions.add(cause)) {
                }
            }
            logger.get().log(Level.SEVERE, th instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
            return;
        }
        boolean z = th instanceof Error;
        if (z) {
            logger.get().log(Level.SEVERE, z ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String pendingToString() {
        ImmutableList immutableList = this.futures;
        if (immutableList == null) {
            return super.pendingToString();
        }
        return "futures=" + immutableList;
    }

    public final void processAllMustSucceedDoneFuture(int i, ListenableFuture listenableFuture) {
        try {
            if (listenableFuture.isCancelled()) {
                this.futures = null;
                cancel(false);
            } else {
                collectValueFromNonCancelledFuture(i, listenableFuture);
            }
            decrementCountAndMaybeComplete(null);
        } catch (Throwable th) {
            decrementCountAndMaybeComplete(null);
            throw th;
        }
    }
}
