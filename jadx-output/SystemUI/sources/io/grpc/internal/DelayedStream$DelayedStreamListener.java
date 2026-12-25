package io.grpc.internal;

import io.grpc.Metadata;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class DelayedStream$DelayedStreamListener implements ClientStreamListener {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.DelayedStream$DelayedStreamListener$3, reason: invalid class name */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ DelayedStream$DelayedStreamListener this$0;
        public /* synthetic */ Metadata val$headers;

        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    public abstract void closed(Status status, Metadata metadata, ClientStreamListener.RpcProgress rpcProgress);

    public abstract void delayOrExecute(Runnable runnable);
}
