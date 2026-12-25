package io.grpc.internal;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import io.grpc.InternalLogId;
import io.grpc.LoadBalancer;
import io.grpc.Status;
import io.grpc.SynchronizationContext;
import io.grpc.internal.ManagedChannelImpl;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DelayedClientTransport implements ManagedClientTransport {
    public Executor defaultAppExecutor;
    public ManagedChannelImpl.DelayedTransportListener listener;
    public Object lock;
    public InternalLogId logId;
    public Collection pendingStreams;
    public AnonymousClass1 reportTransportInUse;
    public AnonymousClass1 reportTransportNotInUse;
    public AnonymousClass1 reportTransportTerminated;
    public Status shutdownStatus;
    public SynchronizationContext syncContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.DelayedClientTransport$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ManagedChannelImpl.DelayedTransportListener val$listener;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() throws IOException {
            switch (this.$r8$classId) {
                case 0:
                    ManagedChannelImpl managedChannelImpl = this.val$listener.this$0;
                    managedChannelImpl.inUseStateAggregator.updateObjectInUse(managedChannelImpl.delayedTransport, true);
                    break;
                case 1:
                    ManagedChannelImpl managedChannelImpl2 = this.val$listener.this$0;
                    managedChannelImpl2.inUseStateAggregator.updateObjectInUse(managedChannelImpl2.delayedTransport, false);
                    break;
                default:
                    this.val$listener.transportTerminated();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.DelayedClientTransport$4, reason: invalid class name */
    public final class AnonymousClass4 implements Runnable {
        public /* synthetic */ DelayedClientTransport this$0;
        public /* synthetic */ Status val$status;

        @Override // java.lang.Runnable
        public final void run() {
            Preconditions.checkState(this.this$0.listener.this$0.shutdown.get(), "Channel must have been shut down");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class PendingStream implements ClientStream {
        public abstract Runnable setStream(ClientStream clientStream);
    }

    @Override // io.grpc.internal.ManagedClientTransport, io.grpc.internal.ClientTransport, io.grpc.InternalInstrumented, io.grpc.InternalWithLogId
    public InternalLogId getLogId() {
        return this.logId;
    }

    public final int getPendingStreamsCount() {
        int size;
        synchronized (this.lock) {
            size = this.pendingStreams.size();
        }
        return size;
    }

    @Override // io.grpc.internal.ManagedClientTransport, io.grpc.internal.ClientTransport, io.grpc.InternalInstrumented
    public ListenableFuture getStats() {
        SettableFuture settableFuture = new SettableFuture();
        settableFuture.set(null);
        return settableFuture;
    }

    public final boolean hasPendingStreams() {
        boolean z;
        synchronized (this.lock) {
            z = !this.pendingStreams.isEmpty();
        }
        return z;
    }

    public final void reprocess(LoadBalancer.SubchannelPicker subchannelPicker) {
        AnonymousClass1 anonymousClass1;
        synchronized (this.lock) {
            if (subchannelPicker != null) {
                if (hasPendingStreams()) {
                    ArrayList arrayList = new ArrayList(this.pendingStreams);
                    ArrayList arrayList2 = new ArrayList();
                    if (arrayList.size() > 0) {
                        ((PendingStream) arrayList.get(0)).getClass();
                        subchannelPicker.pickSubchannel(null);
                        throw null;
                    }
                    synchronized (this.lock) {
                        try {
                            if (hasPendingStreams()) {
                                this.pendingStreams.removeAll(arrayList2);
                                if (this.pendingStreams.isEmpty()) {
                                    this.pendingStreams = new LinkedHashSet();
                                }
                                if (!hasPendingStreams()) {
                                    this.syncContext.executeLater(this.reportTransportNotInUse);
                                    if (this.shutdownStatus != null && (anonymousClass1 = this.reportTransportTerminated) != null) {
                                        this.syncContext.queue.add(anonymousClass1);
                                        this.reportTransportTerminated = null;
                                    }
                                }
                                this.syncContext.drain();
                            }
                        } finally {
                        }
                    }
                }
            }
        }
    }

    public final void shutdown(Status status) {
        AnonymousClass1 anonymousClass1;
        synchronized (this.lock) {
            try {
                if (this.shutdownStatus != null) {
                    return;
                }
                this.shutdownStatus = status;
                SynchronizationContext synchronizationContext = this.syncContext;
                AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                anonymousClass4.this$0 = this;
                anonymousClass4.val$status = status;
                VarHandle.storeStoreFence();
                synchronizationContext.queue.add(anonymousClass4);
                if (!hasPendingStreams() && (anonymousClass1 = this.reportTransportTerminated) != null) {
                    this.syncContext.queue.add(anonymousClass1);
                    this.reportTransportTerminated = null;
                }
                this.syncContext.drain();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
