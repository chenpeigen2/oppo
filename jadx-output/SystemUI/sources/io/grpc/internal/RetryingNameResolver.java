package io.grpc.internal;

import io.grpc.Attributes;
import io.grpc.NameResolver;
import io.grpc.Status;
import io.grpc.SynchronizationContext;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RetryingNameResolver extends ForwardingNameResolver {
    public static final Attributes.Key RESOLUTION_RESULT_LISTENER_KEY = Attributes.Key.create("io.grpc.internal.RetryingNameResolver.RESOLUTION_RESULT_LISTENER_KEY");
    public NameResolver retriedNameResolver;
    public BackoffPolicyRetryScheduler retryScheduler;
    public SynchronizationContext syncContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DelayedNameResolverRefresh implements Runnable {
        public DelayedNameResolverRefresh() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RetryingNameResolver.this.refresh();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ResolutionResultListener {
        public /* synthetic */ RetryingNameResolver this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RetryingListener extends NameResolver.Listener2 {
        public NameResolver.Listener2 delegateListener;
        public /* synthetic */ RetryingNameResolver this$0;

        @Override // io.grpc.NameResolver.Listener2
        public final void onError(Status status) {
            this.delegateListener.onError(status);
            SynchronizationContext synchronizationContext = this.this$0.syncContext;
            RetryingNameResolver$RetryingListener$$ExternalSyntheticLambda0 retryingNameResolver$RetryingListener$$ExternalSyntheticLambda0 = new RetryingNameResolver$RetryingListener$$ExternalSyntheticLambda0();
            retryingNameResolver$RetryingListener$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            synchronizationContext.queue.add(retryingNameResolver$RetryingListener$$ExternalSyntheticLambda0);
            synchronizationContext.drain();
        }

        @Override // io.grpc.NameResolver.Listener2
        public final void onResult(NameResolver.ResolutionResult resolutionResult) {
            Attributes attributes = resolutionResult.getAttributes();
            Attributes.Key key = RetryingNameResolver.RESOLUTION_RESULT_LISTENER_KEY;
            if (attributes.data.get(key) != null) {
                Path$$ExternalSyntheticBUOutline0.m$1("RetryingNameResolver can only be used once to wrap a NameResolver");
                return;
            }
            NameResolver.Listener2 listener2 = this.delegateListener;
            NameResolver.ResolutionResult.Builder builder = new NameResolver.ResolutionResult.Builder();
            builder.addresses = Collections.EMPTY_LIST;
            builder.attributes = Attributes.EMPTY;
            NameResolver.ResolutionResult.Builder serviceConfig = builder.setAddresses(resolutionResult.addresses).setAttributes(resolutionResult.attributes).setServiceConfig(resolutionResult.serviceConfig);
            Attributes attributes2 = resolutionResult.getAttributes();
            attributes2.getClass();
            RetryingNameResolver retryingNameResolver = this.this$0;
            ResolutionResultListener resolutionResultListener = new ResolutionResultListener();
            resolutionResultListener.this$0 = retryingNameResolver;
            VarHandle.storeStoreFence();
            IdentityHashMap identityHashMap = new IdentityHashMap(1);
            identityHashMap.put(key, resolutionResultListener);
            for (Map.Entry entry : attributes2.data.entrySet()) {
                if (!identityHashMap.containsKey(entry.getKey())) {
                    identityHashMap.put((Attributes.Key) entry.getKey(), entry.getValue());
                }
            }
            listener2.onResult(serviceConfig.setAttributes(new Attributes(identityHashMap)).build());
        }
    }

    public NameResolver getRetriedNameResolver() {
        return this.retriedNameResolver;
    }

    @Override // io.grpc.internal.ForwardingNameResolver, io.grpc.NameResolver
    public final void shutdown() {
        super.shutdown();
        BackoffPolicyRetryScheduler backoffPolicyRetryScheduler = this.retryScheduler;
        SynchronizationContext synchronizationContext = backoffPolicyRetryScheduler.syncContext;
        synchronizationContext.throwIfNotInThisSynchronizationContext();
        BackoffPolicyRetryScheduler$$ExternalSyntheticLambda0 backoffPolicyRetryScheduler$$ExternalSyntheticLambda0 = new BackoffPolicyRetryScheduler$$ExternalSyntheticLambda0();
        backoffPolicyRetryScheduler$$ExternalSyntheticLambda0.f$0 = backoffPolicyRetryScheduler;
        VarHandle.storeStoreFence();
        synchronizationContext.executeLater(backoffPolicyRetryScheduler$$ExternalSyntheticLambda0);
        synchronizationContext.drain();
    }

    @Override // io.grpc.internal.ForwardingNameResolver, io.grpc.NameResolver
    public final void start(NameResolver.Listener2 listener2) {
        RetryingListener retryingListener = new RetryingListener();
        retryingListener.this$0 = this;
        retryingListener.delegateListener = listener2;
        VarHandle.storeStoreFence();
        super.start(retryingListener);
    }
}
