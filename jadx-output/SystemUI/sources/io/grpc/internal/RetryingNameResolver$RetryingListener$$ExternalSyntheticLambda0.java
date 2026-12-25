package io.grpc.internal;

import io.grpc.internal.RetryingNameResolver;
import io.grpc.internal.RetryingNameResolver.DelayedNameResolverRefresh;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class RetryingNameResolver$RetryingListener$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ RetryingNameResolver.RetryingListener f$0;

    @Override // java.lang.Runnable
    public final void run() {
        RetryingNameResolver retryingNameResolver = this.f$0.this$0;
        retryingNameResolver.retryScheduler.schedule(retryingNameResolver.new DelayedNameResolverRefresh());
    }
}
