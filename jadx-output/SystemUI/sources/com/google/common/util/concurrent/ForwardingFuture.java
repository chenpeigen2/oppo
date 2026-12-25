package com.google.common.util.concurrent;

import com.google.common.collect.ForwardingObject;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ForwardingFuture extends ForwardingObject implements Future {
    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return ((MoreExecutors.ScheduledListeningDecorator.ListenableScheduledTask) this).delegate.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return ((MoreExecutors.ScheduledListeningDecorator.ListenableScheduledTask) this).delegate.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return ((MoreExecutors.ScheduledListeningDecorator.ListenableScheduledTask) this).delegate.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return ((MoreExecutors.ScheduledListeningDecorator.ListenableScheduledTask) this).delegate.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return ((MoreExecutors.ScheduledListeningDecorator.ListenableScheduledTask) this).delegate.get(j, timeUnit);
    }
}
