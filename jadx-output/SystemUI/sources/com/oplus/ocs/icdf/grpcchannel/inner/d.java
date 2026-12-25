package com.oplus.ocs.icdf.grpcchannel.inner;

import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.ocs.icdf.BaseAgent$$ExternalSyntheticOutline0;
import com.oplus.ocs.icdf.commonchannel.CommonChannel;
import com.oplus.ocs.icdf.grpcchannel.inner.c;
import com.oplus.ocs.icdf.grpcchannel.inner.q;
import com.oplus.ocs.icdf.model.PeerAgent;
import io.grpc.Attributes;
import io.grpc.CallOptions;
import io.grpc.ClientStreamTracer;
import io.grpc.Compressor;
import io.grpc.Deadline;
import io.grpc.DecompressorRegistry;
import io.grpc.InternalLogId;
import io.grpc.InternalMetadata;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import io.grpc.internal.ClientStream;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.ClientTransport;
import io.grpc.internal.ClientTransportFactory;
import io.grpc.internal.ConnectionClientTransport;
import io.grpc.internal.DelayedStream$DelayedStreamListener;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.InUseStateAggregator;
import io.grpc.internal.InsightBuilder;
import io.grpc.internal.ManagedChannelImpl;
import io.grpc.internal.ManagedClientTransport;
import io.grpc.internal.StatsTraceContext;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class d implements ConnectionClientTransport {
    private final String a;
    private final PeerAgent b;
    private final com.oplus.ocs.icdf.grpcchannel.inner.b c;
    private final Attributes d;
    private final String e;
    private final String f;
    private final InternalLogId g;
    private final ScheduledExecutorService h;
    private final Map<String, p> i;
    private final q.c j;
    private final Map<Integer, f> k;
    private final InUseStateAggregator l;
    private Status m;
    private boolean n;
    private boolean o;
    private boolean p;
    private ManagedClientTransport.Listener q;
    private q r;
    private int s;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class b extends InUseStateAggregator {
        public b() {
        }

        @Override // io.grpc.internal.InUseStateAggregator
        public void handleInUse() {
            ManagedChannelImpl managedChannelImpl = ((ManagedChannelImpl.DelayedTransportListener) d.this.q).this$0;
            managedChannelImpl.inUseStateAggregator.updateObjectInUse(managedChannelImpl.delayedTransport, true);
        }

        @Override // io.grpc.internal.InUseStateAggregator
        public void handleNotInUse() {
            ManagedChannelImpl managedChannelImpl = ((ManagedChannelImpl.DelayedTransportListener) d.this.q).this$0;
            managedChannelImpl.inUseStateAggregator.updateObjectInUse(managedChannelImpl.delayedTransport, false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class c implements Runnable {
        final /* synthetic */ ClientTransport.PingCallback a;
        final /* synthetic */ Status b;

        public c(d dVar, ClientTransport.PingCallback pingCallback, Status status) {
            this.b = status;
        }

        @Override // java.lang.Runnable
        public void run() {
            Status status = this.b;
            status.getClass();
            new StatusRuntimeException(status, true);
            throw null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.ocs.icdf.grpcchannel.inner.d$d, reason: collision with other inner class name */
    class RunnableC0668d implements Runnable {
        final /* synthetic */ ClientTransport.PingCallback a;

        public RunnableC0668d(d dVar, ClientTransport.PingCallback pingCallback) {
        }

        @Override // java.lang.Runnable
        public void run() {
            throw null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class e implements Runnable {
        final /* synthetic */ CommonChannel a;

        public e(CommonChannel commonChannel) {
            this.a = commonChannel;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (d.this) {
                try {
                    CommonChannel commonChannel = this.a;
                    d dVar = d.this;
                    if (commonChannel == null) {
                        d.f(dVar);
                        return;
                    }
                    dVar.r = new q(commonChannel);
                    d.this.r.a(d.this.j);
                    d.this.r.a(d.this.i);
                    d.k(d.this);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public d(PeerAgent peerAgent, com.oplus.ocs.icdf.grpcchannel.inner.b bVar, Map<String, p> map, ScheduledExecutorService scheduledExecutorService, ClientTransportFactory.ClientTransportOptions clientTransportOptions) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.i = concurrentHashMap;
        this.j = new a();
        this.k = new ConcurrentHashMap();
        this.l = new b();
        this.s = 0;
        concurrentHashMap.putAll(map);
        this.b = peerAgent;
        this.a = peerAgent.getAgentId();
        this.c = bVar;
        this.h = scheduledExecutorService;
        throw null;
    }

    public static boolean a(d dVar, byte[] bArr, int i) {
        dVar.getClass();
        if (bArr == null || bArr.length < i + 3) {
            synchronized (dVar) {
                dVar.r.b();
            }
            Log.println(6, "ICDF.GrpcClientTransport", "checkData error, data==null or copyData.length < 3");
            return false;
        }
        f fVar = dVar.k.get(Integer.valueOf(((bArr[i] & FastPairConstants.GO_INTENT_NOT_SET) << 8) + (bArr[i + 1] & FastPairConstants.GO_INTENT_NOT_SET)));
        if (fVar != null) {
            fVar.c();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b() {
        if (this.o) {
            return;
        }
        Log.println(3, "ICDF.GrpcClientTransport", "terminate, peerAgent " + this.a);
        this.o = true;
        q qVar = this.r;
        if (qVar != null) {
            qVar.b();
            this.r = null;
        }
    }

    public static void f(d dVar) {
        dVar.getClass();
        Log.println(4, "ICDF.GrpcClientTransport", "onDisconnected, peerAgent " + dVar.a);
        synchronized (dVar) {
            try {
                dVar.shutdown(Status.ABORTED);
                if (dVar.o) {
                    dVar.a();
                    return;
                }
                ArrayList arrayList = new ArrayList(dVar.k.values());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((f) obj).a(Status.ABORTED, new Metadata(), ClientStreamListener.RpcProgress.PROCESSED);
                }
                dVar.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void k(d dVar) {
        synchronized (dVar) {
            dVar.q.getClass();
        }
    }

    @Override // io.grpc.internal.ConnectionClientTransport
    public Attributes getAttributes() {
        return this.d;
    }

    @Override // io.grpc.internal.ConnectionClientTransport, io.grpc.internal.ManagedClientTransport, io.grpc.internal.ClientTransport, io.grpc.InternalInstrumented, io.grpc.InternalWithLogId
    public InternalLogId getLogId() {
        return this.g;
    }

    @Override // io.grpc.internal.ConnectionClientTransport, io.grpc.internal.ManagedClientTransport, io.grpc.internal.ClientTransport, io.grpc.InternalInstrumented
    public ListenableFuture getStats() {
        SettableFuture settableFuture = new SettableFuture();
        settableFuture.set(null);
        return settableFuture;
    }

    public synchronized ClientStream newStream(MethodDescriptor methodDescriptor, Metadata metadata, CallOptions callOptions, ClientStreamTracer[] clientStreamTracerArr) throws Throwable {
        d dVar;
        Throwable th;
        try {
            try {
                if (!this.n) {
                    metadata.put(GrpcUtil.USER_AGENT_KEY, this.f);
                    int i = this.s + 1;
                    this.s = i;
                    return new f(this, i, methodDescriptor, metadata, callOptions, this.e, clientStreamTracerArr, null);
                }
                try {
                    Attributes attributes = this.d;
                    StatsTraceContext statsTraceContext = new StatsTraceContext(clientStreamTracerArr);
                    for (ClientStreamTracer clientStreamTracer : clientStreamTracerArr) {
                        clientStreamTracer.streamCreated(attributes, metadata);
                    }
                    return new com.oplus.ocs.icdf.grpcchannel.inner.e(this, statsTraceContext, this.m);
                } catch (Throwable th2) {
                    th = th2;
                    dVar = this;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            dVar = this;
            th = th;
            throw th;
        }
    }

    public synchronized void ping(ClientTransport.PingCallback pingCallback, Executor executor) {
        try {
            if (this.p) {
                executor.execute(new c(this, pingCallback, this.m));
            } else {
                executor.execute(new RunnableC0668d(this, pingCallback));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void shutdown(Status status) {
        if (this.n) {
            return;
        }
        Log.println(4, "ICDF.GrpcClientTransport", "ClientTransport shutdown, reason: " + status + ", peerAgent " + this.a);
        this.m = status;
        this.n = true;
        Preconditions.checkState(((ManagedChannelImpl.DelayedTransportListener) this.q).this$0.shutdown.get(), "Channel must have been shut down");
        if (this.k.isEmpty()) {
            b();
        }
    }

    public void shutdownNow(Status status) {
        status.getClass();
        Log.println(4, "ICDF.GrpcClientTransport", "ClientTransport shutdownNow, reason: " + status + ", peerAgent " + this.a);
        synchronized (this) {
            try {
                shutdown(status);
                if (this.o) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.k.values());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((f) obj).cancel(status);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized Runnable start(ManagedClientTransport.Listener listener) {
        Log.println(4, "ICDF.GrpcClientTransport", "ClientTransport start " + this.a);
        this.q = listener;
        return new e(this.c.a(this.b));
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add(this.g.getId(), "logId");
        stringHelper.add(this.b.toString(), "peerAgent");
        return stringHelper.toString();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a implements q.c {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.ocs.icdf.grpcchannel.inner.d$a$a, reason: collision with other inner class name */
        class RunnableC0667a implements Runnable {
            final /* synthetic */ byte[] a;
            final /* synthetic */ int b;

            public RunnableC0667a(byte[] bArr, int i) {
                this.a = bArr;
                this.b = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                Metadata metadata;
                byte[] bArr = this.a;
                int i = this.b;
                int i2 = ((bArr[i] & FastPairConstants.GO_INTENT_NOT_SET) << 8) + (bArr[i + 1] & FastPairConstants.GO_INTENT_NOT_SET);
                f fVar = (f) d.this.k.get(Integer.valueOf(i2));
                if (fVar == null) {
                    BaseAgent$$ExternalSyntheticOutline0.m(i2, 6, "onRecv, not find stream, streamId ", "ICDF.GrpcClientTransport");
                }
                int i3 = this.b;
                switch (bArr[i3 + 2]) {
                    case 1:
                        byte[][] bArrA = com.oplus.ocs.icdf.grpcchannel.inner.c.a(bArr, new c.a(i3 + 3));
                        if (bArrA == null) {
                            Log.println(6, "ICDF.GrpcClientTransport", "recv cmd_client_recv_head, streamId " + i2 + " Metadata = null");
                            fVar.a(new Metadata());
                            break;
                        } else {
                            BaseAgent$$ExternalSyntheticOutline0.m(i2, 4, "recv cmd_client_recv_head, streamId ", "ICDF.GrpcClientTransport");
                            int i4 = InternalMetadata.$r8$clinit;
                            int length = bArrA.length / 2;
                            Metadata metadata2 = new Metadata();
                            metadata2.size = length;
                            metadata2.namesAndValues = bArrA;
                            fVar.a(metadata2);
                            break;
                        }
                    case 2:
                        if (bArr.length >= i3 + 7) {
                            c.a aVar = new c.a(i3 + 3);
                            int iD = com.oplus.ocs.icdf.grpcchannel.inner.c.d(bArr, aVar);
                            InputStream inputStreamB = com.oplus.ocs.icdf.grpcchannel.inner.c.b(bArr, aVar);
                            if (inputStreamB != null) {
                                fVar.a(iD, inputStreamB);
                                break;
                            } else {
                                BaseAgent$$ExternalSyntheticOutline0.m(i2, 6, "recv cmd_client_recv_data, message = null, streamId ", "ICDF.GrpcClientTransport");
                                d.f(d.this);
                                break;
                            }
                        } else {
                            BaseAgent$$ExternalSyntheticOutline0.m(i2, 6, "recv cmd_client_recv_data, copyData.length < 7, streamId ", "ICDF.GrpcClientTransport");
                            d.f(d.this);
                            break;
                        }
                    case 3:
                        if (bArr.length >= i3 + 4) {
                            byte b = bArr[i3 + 3];
                            if (b == 0) {
                                Log.println(4, "ICDF.GrpcClientTransport", TextFieldBuffer$$ExternalSyntheticOutline0.m(i2, b, "recv cmd_client_recv_close, streamId ", " status = "));
                            } else {
                                Log.println(5, "ICDF.GrpcClientTransport", TextFieldBuffer$$ExternalSyntheticOutline0.m(i2, b, "recv cmd_client_recv_close, streamId ", " status = "));
                            }
                            byte[][] bArrA2 = com.oplus.ocs.icdf.grpcchannel.inner.c.a(bArr, new c.a(this.b + 4));
                            if (bArrA2 != null) {
                                int i5 = InternalMetadata.$r8$clinit;
                                int length2 = bArrA2.length / 2;
                                metadata = new Metadata();
                                metadata.size = length2;
                                metadata.namesAndValues = bArrA2;
                            } else {
                                metadata = new Metadata();
                            }
                            fVar.a(com.oplus.ocs.icdf.grpcchannel.inner.c.a(bArr[this.b + 3]), metadata);
                            break;
                        } else {
                            Log.println(6, "ICDF.GrpcClientTransport", "recv cmd_client_recv_close, streamId " + i2 + " data lost");
                            fVar.a(Status.UNKNOWN, new Metadata());
                            break;
                        }
                    case 4:
                        if (bArr.length >= i3 + 4) {
                            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "recv cmd_client_recv_cancel, streamId ", " status = ");
                            sbM.append((int) bArr[this.b + 3]);
                            Log.println(4, "ICDF.GrpcClientTransport", sbM.toString());
                            fVar.a(com.oplus.ocs.icdf.grpcchannel.inner.c.a(bArr[this.b + 3]));
                            break;
                        } else {
                            Log.println(6, "ICDF.GrpcClientTransport", "recv cmd_client_recv_cancel, streamId " + i2 + " data lost");
                            fVar.a(Status.UNKNOWN);
                            break;
                        }
                    case 5:
                        fVar.a();
                        break;
                    case 6:
                        fVar.b();
                        break;
                    default:
                        Preconditions.checkState(false, "client onRecv : unknown cmd!");
                        break;
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.f(d.this);
            }
        }

        public a() {
        }

        @Override // com.oplus.ocs.icdf.grpcchannel.inner.q.c
        public void a(byte[] bArr, int i) {
            if (d.a(d.this, bArr, i)) {
                d.a(d.this, new RunnableC0667a(bArr, i));
            }
        }

        @Override // com.oplus.ocs.icdf.grpcchannel.inner.q.c
        public void a(int i) {
            d.a(d.this, new b());
        }
    }

    public static void b(d dVar, int i) {
        synchronized (dVar) {
            q qVar = dVar.r;
            if (qVar != null) {
                qVar.a(i);
            }
        }
    }

    public static boolean a(d dVar, h hVar) {
        synchronized (dVar) {
            q qVar = dVar.r;
            if (qVar == null) {
                return false;
            }
            return qVar.a(hVar);
        }
    }

    public static void a(d dVar, Runnable runnable) {
        dVar.getClass();
        try {
            dVar.h.execute(runnable);
        } catch (Exception e2) {
            Log.println(5, "ICDF.GrpcClientTransport", "submit task failed, msg: " + e2.getMessage());
        }
    }

    private synchronized void a() {
        if (this.p) {
            return;
        }
        Log.println(4, "ICDF.GrpcClientTransport", "notifyTerminated, peerAgent " + this.a);
        this.p = true;
        ((ManagedChannelImpl.DelayedTransportListener) this.q).transportTerminated();
        this.c.b(this.b);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class f implements ClientStream {
        private final int a;
        private final StatsTraceContext b;
        private final Object c;
        private final CallOptions d;
        private final Metadata e;
        private final MethodDescriptor f;
        private final ArrayDeque<i> g;
        private ClientStreamListener h;
        private int i;
        private boolean j;
        private boolean k;
        private int l;
        private volatile String m;
        private boolean n;

        private f(int i, MethodDescriptor methodDescriptor, Metadata metadata, CallOptions callOptions, String str, ClientStreamTracer[] clientStreamTracerArr) {
            this.g = new ArrayDeque<>();
            this.j = false;
            this.k = false;
            this.n = false;
            if (i > 65535) {
                i -= 65535;
                d.this.s = i;
            }
            this.a = i;
            methodDescriptor.getClass();
            this.f = methodDescriptor;
            metadata.getClass();
            this.e = metadata;
            callOptions.getClass();
            this.d = callOptions;
            this.m = str;
            this.c = new Object();
            Attributes attributes = d.this.d;
            StatsTraceContext statsTraceContext = new StatsTraceContext(clientStreamTracerArr);
            for (ClientStreamTracer clientStreamTracer : clientStreamTracerArr) {
                clientStreamTracer.streamCreated(attributes, metadata);
            }
            this.b = statsTraceContext;
            com.oplus.ocs.icdf.utils.logging.a.c("ICDF.GrpcClientStream", "create client stream, streamId " + i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Status status, Metadata metadata, ClientStreamListener.RpcProgress rpcProgress) {
            synchronized (this) {
                try {
                    if (this.k) {
                        return;
                    }
                    Log.println(4, "ICDF.GrpcClientStream", "doClose, streamId " + this.a + ", clientReceiveQueue size " + this.g.size());
                    this.k = true;
                    this.b.streamClosed(status);
                    ((DelayedStream$DelayedStreamListener) this.h).closed(status, metadata, rpcProgress);
                    d.b(d.this, this.a);
                    f fVar = (f) d.this.k.remove(Integer.valueOf(this.a));
                    if (GrpcUtil.shouldBeCountedForInUse(this.d)) {
                        d.this.l.updateObjectInUse(this, false);
                    }
                    if (!d.this.k.isEmpty() || fVar == null) {
                        return;
                    }
                    synchronized (d.this) {
                        try {
                            if (d.this.n) {
                                d.this.b();
                            }
                        } finally {
                        }
                    }
                } finally {
                }
            }
        }

        public void appendTimeoutInsight(InsightBuilder insightBuilder) {
        }

        public void b() {
            synchronized (this) {
                this.j = false;
            }
        }

        public void c() {
            int size;
            synchronized (this) {
                size = this.g.size();
            }
            synchronized (this.c) {
                if (size >= 128) {
                    try {
                        Log.println(3, "ICDF.GrpcClientStream", "clientReceiveQueue wait, receiveQueue size" + size + ", streamId " + this.a);
                        this.n = true;
                        this.c.wait(3000L);
                    } catch (InterruptedException e) {
                        Log.println(6, "ICDF.GrpcClientStream", "clientReceiveQueue wait exception: " + e);
                    }
                    this.n = false;
                    Log.println(3, "ICDF.GrpcClientStream", "clientReceiveQueue wait done, streamId " + this.a);
                }
            }
        }

        @Override // io.grpc.internal.ClientStream
        public synchronized void cancel(Status status) {
            Status statusWithDescription;
            if (status != null) {
                try {
                    statusWithDescription = Status.fromCodeValue(status.getCode().value()).withDescription(status.getDescription());
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                statusWithDescription = null;
            }
            byte[] bArr = {com.oplus.ocs.icdf.grpcchannel.inner.c.b(statusWithDescription)};
            Log.println(4, "ICDF.GrpcClientStream", "send cmd_server_recv_cancel, streamId " + this.a + ", status = " + status);
            if (!d.a(d.this, new h(this.f.getFullMethodName(), this.a, (byte) 10, bArr, 2, -1))) {
                Log.println(6, "ICDF.GrpcClientStream", "client cancel, writeNetData failed! streamId " + this.a);
            }
            a(status, new Metadata(), ClientStreamListener.RpcProgress.PROCESSED);
        }

        @Override // io.grpc.internal.Stream
        public void flush() {
        }

        @Override // io.grpc.internal.ClientStream
        public Attributes getAttributes() {
            return Attributes.EMPTY;
        }

        public synchronized void halfClose() {
            if (this.k) {
                Log.println(5, "ICDF.GrpcClientStream", "halfClose, stream already closed, streamId " + this.a);
                return;
            }
            Log.println(4, "ICDF.GrpcClientStream", "send cmd_server_recv_half_close, streamId " + this.a);
            if (!d.a(d.this, new h(this.f.getFullMethodName(), this.a, (byte) 9, (byte[]) null, 2, -1))) {
                Log.println(6, "ICDF.GrpcClientStream", "client halfClose, writeNetData failed, streamId " + this.a);
            }
        }

        public synchronized boolean isReady() {
            if (this.k) {
                return false;
            }
            return this.j;
        }

        @Override // io.grpc.internal.Stream
        public void optimizeForDirectExecutor() {
        }

        @Override // io.grpc.internal.Stream
        public synchronized void request(int i) {
            int size;
            if (this.k) {
                Log.println(5, "ICDF.GrpcClientStream", "request, stream already closed, streamId " + this.a);
                return;
            }
            this.i += i;
            while (this.i > 0 && !this.g.isEmpty()) {
                this.i--;
                ((DelayedStream$DelayedStreamListener) this.h).messagesAvailable(this.g.poll());
                synchronized (this) {
                    size = this.g.size();
                }
            }
            this.g.isEmpty();
            return;
            synchronized (this.c) {
                try {
                    if (this.n) {
                        if (size < 128) {
                            this.c.notifyAll();
                        }
                    }
                } finally {
                }
            }
        }

        @Override // io.grpc.internal.ClientStream
        public void setAuthority(String str) {
            this.m = str;
        }

        @Override // io.grpc.internal.ClientStream, io.grpc.internal.Stream
        public void setCompressor(Compressor compressor) {
        }

        @Override // io.grpc.internal.ClientStream
        public void setDeadline(Deadline deadline) {
            Metadata metadata = this.e;
            Metadata.AsciiKey asciiKey = GrpcUtil.TIMEOUT_KEY;
            metadata.discardAll(asciiKey);
            this.e.put(asciiKey, Long.valueOf(Math.max(0L, deadline.timeRemaining())));
        }

        @Override // io.grpc.internal.ClientStream
        public void setDecompressorRegistry(DecompressorRegistry decompressorRegistry) {
        }

        @Override // io.grpc.internal.ClientStream
        public void setFullStreamDecompression(boolean z) {
        }

        @Override // io.grpc.internal.ClientStream
        public void setMaxInboundMessageSize(int i) {
            BaseAgent$$ExternalSyntheticOutline0.m(i, 4, "setMaxInboundMessageSize: ", "ICDF.GrpcClientStream");
        }

        @Override // io.grpc.internal.ClientStream
        public void setMaxOutboundMessageSize(int i) {
            BaseAgent$$ExternalSyntheticOutline0.m(i, 4, "setMaxOutboundMessageSize: ", "ICDF.GrpcClientStream");
        }

        @Override // io.grpc.internal.ClientStream, io.grpc.internal.Stream
        public void setMessageCompression(boolean z) {
        }

        public void start(ClientStreamListener clientStreamListener) {
            d.this.k.put(Integer.valueOf(this.a), this);
            synchronized (this) {
                try {
                    this.h = clientStreamListener;
                    for (ClientStreamTracer clientStreamTracer : this.b.tracers) {
                        clientStreamTracer.outboundHeaders();
                    }
                    if (GrpcUtil.shouldBeCountedForInUse(this.d)) {
                        d.this.l.updateObjectInUse(this, true);
                    }
                    Log.println(4, "ICDF.GrpcClientStream", "send cmd_server_recv_head, streamId " + this.a + ", methodFullName = " + this.f.getFullMethodName());
                    String fullMethodName = this.f.getFullMethodName();
                    Charset charset = StandardCharsets.UTF_8;
                    byte[] bArrA = com.oplus.ocs.icdf.grpcchannel.inner.c.a(fullMethodName.getBytes(charset));
                    byte[] bArrA2 = com.oplus.ocs.icdf.grpcchannel.inner.c.a(InternalMetadata.serialize(this.e));
                    byte[] bArrA3 = com.oplus.ocs.icdf.grpcchannel.inner.c.a(this.m.getBytes(charset));
                    byte[] bArr = new byte[bArrA.length + bArrA2.length + bArrA3.length];
                    System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
                    System.arraycopy(bArrA2, 0, bArr, bArrA.length, bArrA2.length);
                    System.arraycopy(bArrA3, 0, bArr, bArrA2.length + bArrA.length, bArrA3.length);
                    if (!d.a(d.this, new h(this.f.getFullMethodName(), this.a, (byte) 7, bArr, 0, -1))) {
                        Log.println(6, "ICDF.GrpcClientStream", "client start, writeNetData failed! streamId " + this.a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.grpc.internal.Stream
        public synchronized void writeMessage(InputStream inputStream) {
            if (this.k) {
                Log.println(5, "ICDF.GrpcClientStream", "writeMessage, stream already closed, streamId " + this.a);
                return;
            }
            if (inputStream != null) {
                try {
                    int iAvailable = inputStream.available();
                    if (iAvailable > 4194309) {
                        Log.println(6, "ICDF.GrpcClientStream", "data length too large " + iAvailable + ", allowed max length 4194304");
                        throw new IllegalArgumentException("data length too large");
                    }
                } catch (IOException e) {
                    Log.println(5, "ICDF.GrpcClientStream", "message.available() Exception: " + e);
                }
            }
            int i = this.l;
            for (ClientStreamTracer clientStreamTracer : this.b.tracers) {
                clientStreamTracer.outboundMessage(i);
            }
            StatsTraceContext statsTraceContext = this.b;
            int i2 = this.l;
            for (ClientStreamTracer clientStreamTracer2 : statsTraceContext.tracers) {
                clientStreamTracer2.outboundMessageSent(i2);
            }
            this.l++;
            if (!d.a(d.this, new h(this.f.getFullMethodName(), this.a, (byte) 8, inputStream, 1, this.l - 1))) {
                Log.println(6, "ICDF.GrpcClientStream", "writeMessage failed, streamId " + this.a);
            }
        }

        public /* synthetic */ f(d dVar, int i, MethodDescriptor methodDescriptor, Metadata metadata, CallOptions callOptions, String str, ClientStreamTracer[] clientStreamTracerArr, a aVar) {
            this(i, methodDescriptor, metadata, callOptions, str, clientStreamTracerArr);
        }

        public void a(Metadata metadata) {
            synchronized (this) {
                try {
                    if (this.k) {
                        Log.println(5, "ICDF.GrpcClientStream", "OnHeadersRead, stream already closed, streamId " + this.a);
                        return;
                    }
                    for (ClientStreamTracer clientStreamTracer : this.b.tracers) {
                        clientStreamTracer.inboundHeaders();
                    }
                    DelayedStream$DelayedStreamListener delayedStream$DelayedStreamListener = (DelayedStream$DelayedStreamListener) this.h;
                    delayedStream$DelayedStreamListener.getClass();
                    DelayedStream$DelayedStreamListener.AnonymousClass3 anonymousClass3 = new DelayedStream$DelayedStreamListener.AnonymousClass3();
                    anonymousClass3.this$0 = delayedStream$DelayedStreamListener;
                    anonymousClass3.val$headers = metadata;
                    VarHandle.storeStoreFence();
                    delayedStream$DelayedStreamListener.delayOrExecute(anonymousClass3);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void a(int i, InputStream inputStream) {
            synchronized (this) {
                try {
                    if (this.k) {
                        Log.println(5, "ICDF.GrpcClientStream", "OnMessageRead, stream already closed, streamId " + this.a);
                        return;
                    }
                    for (ClientStreamTracer clientStreamTracer : this.b.tracers) {
                        clientStreamTracer.inboundHeaders();
                    }
                    ClientStreamListener clientStreamListener = this.h;
                    Metadata metadata = this.e;
                    DelayedStream$DelayedStreamListener delayedStream$DelayedStreamListener = (DelayedStream$DelayedStreamListener) clientStreamListener;
                    delayedStream$DelayedStreamListener.getClass();
                    DelayedStream$DelayedStreamListener.AnonymousClass3 anonymousClass3 = new DelayedStream$DelayedStreamListener.AnonymousClass3();
                    anonymousClass3.this$0 = delayedStream$DelayedStreamListener;
                    anonymousClass3.val$headers = metadata;
                    VarHandle.storeStoreFence();
                    delayedStream$DelayedStreamListener.delayOrExecute(anonymousClass3);
                    for (ClientStreamTracer clientStreamTracer2 : this.b.tracers) {
                        clientStreamTracer2.inboundMessage(i);
                    }
                    for (ClientStreamTracer clientStreamTracer3 : this.b.tracers) {
                        clientStreamTracer3.inboundMessageRead(i);
                    }
                    i iVar = new i(inputStream);
                    int i2 = this.i;
                    if (i2 > 0) {
                        this.i = i2 - 1;
                        ((DelayedStream$DelayedStreamListener) this.h).messagesAvailable(iVar);
                    } else {
                        this.g.add(iVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void a(Status status, Metadata metadata) {
            synchronized (this) {
                try {
                    if (!this.k) {
                        Log.println(4, "ICDF.GrpcClientStream", "OnServerClosed, streamId " + this.a + ", clientReceiveQueue size " + this.g.size());
                        int i = 0;
                        if (this.g.isEmpty()) {
                            ClientStreamTracer[] clientStreamTracerArr = this.b.tracers;
                            int length = clientStreamTracerArr.length;
                            while (i < length) {
                                clientStreamTracerArr[i].inboundTrailers(metadata);
                                i++;
                            }
                            a(status, metadata, ClientStreamListener.RpcProgress.PROCESSED);
                        } else {
                            while (!this.g.isEmpty()) {
                                ((DelayedStream$DelayedStreamListener) this.h).messagesAvailable(this.g.poll());
                            }
                            ClientStreamTracer[] clientStreamTracerArr2 = this.b.tracers;
                            int length2 = clientStreamTracerArr2.length;
                            while (i < length2) {
                                clientStreamTracerArr2[i].inboundTrailers(metadata);
                                i++;
                            }
                            a(status, metadata, ClientStreamListener.RpcProgress.PROCESSED);
                        }
                        return;
                    }
                    Log.println(5, "ICDF.GrpcClientStream", "OnServerClosed, stream already closed, streamId " + this.a);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void a(Status status) {
            Log.println(4, "ICDF.GrpcClientStream", "call OnServerCanceled, streamId " + this.a);
            a(status, new Metadata(), ClientStreamListener.RpcProgress.PROCESSED);
        }

        public void a() {
            synchronized (this) {
                this.j = true;
                ((DelayedStream$DelayedStreamListener) this.h).onReady();
            }
        }
    }
}
