package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.CollectPreconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.AbstractTransformFuture;
import com.google.common.util.concurrent.TimeoutFuture;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class Futures {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CallbackListener implements Runnable {
        public FutureCallback callback;
        public ListenableFuture future;

        @Override // java.lang.Runnable
        public final void run() {
            Throwable thTryInternalFastPathGetFailure;
            ListenableFuture listenableFuture = this.future;
            if ((listenableFuture instanceof AbstractFuture) && (thTryInternalFastPathGetFailure = ((AbstractFuture) listenableFuture).tryInternalFastPathGetFailure()) != null) {
                this.callback.onFailure(thTryInternalFastPathGetFailure);
                return;
            }
            try {
                this.callback.onSuccess(Futures.getDone(this.future));
            } catch (ExecutionException e) {
                this.callback.onFailure(e.getCause());
            } catch (Throwable th) {
                this.callback.onFailure(th);
            }
        }

        public final String toString() {
            MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
            FutureCallback futureCallback = this.callback;
            MoreObjects.ToStringHelper.ValueHolder valueHolder = new MoreObjects.ToStringHelper.ValueHolder();
            stringHelper.holderTail.next = valueHolder;
            stringHelper.holderTail = valueHolder;
            valueHolder.value = futureCallback;
            return stringHelper.toString();
        }
    }

    public static void addCallback(ListenableFuture listenableFuture, FutureCallback futureCallback, Executor executor) {
        CallbackListener callbackListener = new CallbackListener();
        callbackListener.future = listenableFuture;
        callbackListener.callback = futureCallback;
        VarHandle.storeStoreFence();
        listenableFuture.addListener(executor, callbackListener);
    }

    public static CollectionFuture$ListFuture allAsList(Iterable iterable) {
        List arrayList;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(iterable);
        int size = immutableListCopyOf.size();
        CollectionFuture$ListFuture collectionFuture$ListFuture = new CollectionFuture$ListFuture();
        collectionFuture$ListFuture.seenExceptions = null;
        collectionFuture$ListFuture.remaining = size;
        collectionFuture$ListFuture.futures = immutableListCopyOf;
        collectionFuture$ListFuture.allMustSucceed = true;
        collectionFuture$ListFuture.collectsValues = true;
        if (immutableListCopyOf.isEmpty()) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            int size2 = immutableListCopyOf.size();
            CollectPreconditions.checkNonnegative(size2, "initialArraySize");
            arrayList = new ArrayList(size2);
        }
        int i = 0;
        for (int i2 = 0; i2 < immutableListCopyOf.size(); i2++) {
            arrayList.add(null);
        }
        collectionFuture$ListFuture.values = arrayList;
        Objects.requireNonNull(collectionFuture$ListFuture.futures);
        if (collectionFuture$ListFuture.futures.isEmpty()) {
            collectionFuture$ListFuture.handleAllCompleted();
            return collectionFuture$ListFuture;
        }
        if (collectionFuture$ListFuture.allMustSucceed) {
            ImmutableList.Itr itrListIterator = collectionFuture$ListFuture.futures.listIterator(0);
            while (itrListIterator.hasNext()) {
                ListenableFuture listenableFuture = (ListenableFuture) itrListIterator.next();
                int i3 = i + 1;
                if (listenableFuture.isDone()) {
                    collectionFuture$ListFuture.processAllMustSucceedDoneFuture(i, listenableFuture);
                } else {
                    AggregateFuture$$ExternalSyntheticLambda0 aggregateFuture$$ExternalSyntheticLambda0 = new AggregateFuture$$ExternalSyntheticLambda0();
                    aggregateFuture$$ExternalSyntheticLambda0.f$0 = collectionFuture$ListFuture;
                    aggregateFuture$$ExternalSyntheticLambda0.f$1 = i;
                    aggregateFuture$$ExternalSyntheticLambda0.f$2 = listenableFuture;
                    VarHandle.storeStoreFence();
                    listenableFuture.addListener(DirectExecutor.INSTANCE, aggregateFuture$$ExternalSyntheticLambda0);
                }
                i = i3;
            }
        } else {
            ImmutableList immutableList = collectionFuture$ListFuture.collectsValues ? collectionFuture$ListFuture.futures : null;
            AggregateFuture$$ExternalSyntheticLambda1 aggregateFuture$$ExternalSyntheticLambda1 = new AggregateFuture$$ExternalSyntheticLambda1();
            aggregateFuture$$ExternalSyntheticLambda1.f$0 = collectionFuture$ListFuture;
            aggregateFuture$$ExternalSyntheticLambda1.f$1 = immutableList;
            VarHandle.storeStoreFence();
            ImmutableList.Itr itrListIterator2 = collectionFuture$ListFuture.futures.listIterator(0);
            while (itrListIterator2.hasNext()) {
                ListenableFuture listenableFuture2 = (ListenableFuture) itrListIterator2.next();
                if (listenableFuture2.isDone()) {
                    collectionFuture$ListFuture.decrementCountAndMaybeComplete(immutableList);
                } else {
                    listenableFuture2.addListener(DirectExecutor.INSTANCE, aggregateFuture$$ExternalSyntheticLambda1);
                }
            }
        }
        return collectionFuture$ListFuture;
    }

    public static Object getDone(Future future) {
        Preconditions.checkState(future, future.isDone(), "Future was expected to be done: %s");
        return Uninterruptibles.getUninterruptibly(future);
    }

    public static ImmediateFuture immediateFuture(Object obj) {
        return obj == null ? ImmediateFuture.NULL : new ImmediateFuture(obj);
    }

    public static AbstractTransformFuture.TransformFuture transform(ListenableFuture listenableFuture, Function function, Executor executor) {
        int i = AbstractTransformFuture.$r8$clinit;
        AbstractTransformFuture.TransformFuture transformFuture = new AbstractTransformFuture.TransformFuture();
        transformFuture.inputFuture = listenableFuture;
        transformFuture.function = function;
        listenableFuture.addListener(MoreExecutors.rejectionPropagatingExecutor(executor, transformFuture), transformFuture);
        return transformFuture;
    }

    public static ListenableFuture withTimeout(SettableFuture settableFuture, ScheduledExecutorService scheduledExecutorService) {
        if (settableFuture.isDone()) {
            return settableFuture;
        }
        TimeoutFuture timeoutFuture = new TimeoutFuture();
        timeoutFuture.delegateRef = settableFuture;
        TimeoutFuture.Fire fire = new TimeoutFuture.Fire();
        fire.timeoutFutureRef = timeoutFuture;
        timeoutFuture.timer = scheduledExecutorService.schedule(fire, 5L, TimeUnit.SECONDS);
        settableFuture.addListener(DirectExecutor.INSTANCE, fire);
        return timeoutFuture;
    }
}
