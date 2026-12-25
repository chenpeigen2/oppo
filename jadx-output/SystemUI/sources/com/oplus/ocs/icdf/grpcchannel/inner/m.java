package com.oplus.ocs.icdf.grpcchannel.inner;

import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.ocs.icdf.BaseAgent$$ExternalSyntheticOutline0;
import com.oplus.ocs.icdf.commonchannel.CommonChannel;
import com.oplus.ocs.icdf.grpcchannel.inner.c;
import com.oplus.ocs.icdf.grpcchannel.inner.q;
import io.grpc.Attributes;
import io.grpc.ClientStreamTracer;
import io.grpc.Compressor;
import io.grpc.Decompressor;
import io.grpc.Grpc;
import io.grpc.InternalLogId;
import io.grpc.InternalMetadata;
import io.grpc.Metadata;
import io.grpc.ServerStreamTracer$Factory;
import io.grpc.Status;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import io.grpc.internal.ObjectPool;
import io.grpc.internal.ServerImpl;
import io.grpc.internal.ServerStream;
import io.grpc.internal.ServerStreamListener;
import io.grpc.internal.ServerTransport;
import io.grpc.internal.ServerTransportListener;
import io.grpc.internal.StatsTraceContext;
import io.perfmark.PerfMark;
import io.perfmark.TaskCloseable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class m implements ServerTransport {
    private final String a;
    private final String b;
    private final d c;
    private final ObjectPool d;
    private final List<ServerStreamTracer$Factory> e;
    private final InternalLogId f;
    private q g;
    private ScheduledExecutorService h;
    private ServerTransportListener i;
    private Attributes j;
    private boolean l;
    private boolean m;
    private boolean n;
    private final Map<Integer, c> k = new ConcurrentHashMap();
    private final q.c o = new a();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (m.this) {
                try {
                    Attributes attributes = Attributes.EMPTY;
                    Attributes.Key key = Grpc.TRANSPORT_ATTR_REMOTE_ADDR;
                    n nVar = new n(m.this.g.a());
                    IdentityHashMap identityHashMap = new IdentityHashMap(1);
                    identityHashMap.put(key, nVar);
                    identityHashMap.put(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, new g(m.this.b));
                    for (Map.Entry entry : attributes.data.entrySet()) {
                        if (!identityHashMap.containsKey(entry.getKey())) {
                            identityHashMap.put((Attributes.Key) entry.getKey(), entry.getValue());
                        }
                    }
                    Attributes attributes2 = new Attributes(identityHashMap);
                    m mVar = m.this;
                    ServerImpl.ServerTransportListenerImpl serverTransportListenerImpl = (ServerImpl.ServerTransportListenerImpl) mVar.i;
                    serverTransportListenerImpl.handshakeTimeoutFuture.cancel(false);
                    serverTransportListenerImpl.handshakeTimeoutFuture = null;
                    Iterator it = serverTransportListenerImpl.this$0.transportFilters.iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                    mVar.j = attributes2;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface d {
    }

    public m(String str, CommonChannel commonChannel, d dVar, ObjectPool objectPool, List<ServerStreamTracer$Factory> list) {
        this.b = str;
        String agentId = commonChannel.getPeerAgent().getAgentId();
        this.a = agentId;
        this.c = dVar;
        q qVar = new q(commonChannel);
        this.g = qVar;
        this.d = objectPool;
        this.e = list;
        this.f = InternalLogId.allocate(m.class, qVar.toString());
        com.oplus.ocs.icdf.utils.logging.a.c("ICDF.GrpcServerTransport", "construct, peerAgent " + agentId);
    }

    public static void a(m mVar, int i, String str, Metadata metadata, String str2) throws Throwable {
        m mVar2;
        Throwable th;
        synchronized (mVar) {
            try {
                try {
                    if (mVar.l) {
                        Log.println(5, "ICDF.GrpcServerTransport", "newStream, already shutdown");
                    } else if (mVar.k.containsKey(Integer.valueOf(i))) {
                        Log.println(5, "ICDF.GrpcServerTransport", "newStream failed, repeat streamId " + i);
                    } else {
                        mVar2 = mVar;
                        try {
                            c cVar = mVar2.new c(i, str, metadata, str2);
                            mVar2.k.put(Integer.valueOf(i), cVar);
                            try {
                                ServerImpl.ServerTransportListenerImpl serverTransportListenerImpl = (ServerImpl.ServerTransportListenerImpl) mVar2.i;
                                serverTransportListenerImpl.getClass();
                                cVar.streamId();
                                PerfMark.impl.getClass();
                                PerfMark.traceTask();
                                TaskCloseable taskCloseable = TaskCloseable.INSTANCE;
                                try {
                                    PerfMark.attachTag();
                                    serverTransportListenerImpl.streamCreatedInternal(cVar, str, metadata);
                                    taskCloseable.close();
                                } finally {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            throw th;
                        }
                    }
                    mVar2 = mVar;
                } catch (Throwable th4) {
                    th = th4;
                    mVar2 = mVar;
                }
            } catch (Throwable th5) {
                th = th5;
                mVar2 = mVar;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b() {
        if (this.m) {
            return;
        }
        Log.println(3, "ICDF.GrpcServerTransport", "terminate, peerAgent " + this.a);
        this.m = true;
        q qVar = this.g;
        if (qVar != null) {
            qVar.b();
            this.g = null;
        }
    }

    public static void f(m mVar) {
        mVar.getClass();
        Log.println(4, "ICDF.GrpcServerTransport", "onDisconnected " + mVar.a);
        synchronized (mVar) {
            try {
                mVar.shutdown();
                if (mVar.m) {
                    mVar.a();
                    return;
                }
                ArrayList arrayList = new ArrayList(mVar.k.values());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    Status status = Status.ABORTED;
                    ((c) obj).a(status, status);
                }
                mVar.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.grpc.internal.ServerTransport, io.grpc.InternalInstrumented, io.grpc.InternalWithLogId
    public InternalLogId getLogId() {
        return this.f;
    }

    @Override // io.grpc.internal.ServerTransport
    public ScheduledExecutorService getScheduledExecutorService() {
        return this.h;
    }

    @Override // io.grpc.internal.ServerTransport, io.grpc.InternalInstrumented
    public ListenableFuture getStats() {
        SettableFuture settableFuture = new SettableFuture();
        settableFuture.set(null);
        return settableFuture;
    }

    @Override // io.grpc.internal.ServerTransport
    public synchronized void shutdown() {
        if (this.l) {
            return;
        }
        Log.println(4, "ICDF.GrpcServerTransport", "shutdown " + this.a);
        this.l = true;
        if (this.k.isEmpty()) {
            b();
        }
    }

    @Override // io.grpc.internal.ServerTransport
    public void shutdownNow(Status status) {
        Log.println(4, "ICDF.GrpcServerTransport", "shutdownNow " + this.a + " reason " + status);
        synchronized (this) {
            try {
                shutdown();
                if (this.m) {
                    Log.println(4, "ICDF.GrpcServerTransport", "already closed");
                    return;
                }
                ArrayList arrayList = new ArrayList(this.k.values());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((c) obj).cancel(status);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a implements q.c {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.ocs.icdf.grpcchannel.inner.m$a$a, reason: collision with other inner class name */
        class RunnableC0669a implements Runnable {
            final /* synthetic */ byte[] a;
            final /* synthetic */ int b;

            public RunnableC0669a(byte[] bArr, int i) {
                this.a = bArr;
                this.b = i;
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                byte[] bArr = this.a;
                int i = this.b;
                byte b = bArr[i + 2];
                int i2 = ((bArr[i] & FastPairConstants.GO_INTENT_NOT_SET) << 8) + (bArr[i + 1] & FastPairConstants.GO_INTENT_NOT_SET);
                c cVar = (c) m.this.k.get(Integer.valueOf(i2));
                if (cVar == null && 7 != b && 15 != b) {
                    Log.println(6, "ICDF.GrpcServerTransport", TextFieldBuffer$$ExternalSyntheticOutline0.m(i2, b, "onRecv, streamId ", ", command "));
                    return;
                }
                if (b == 15) {
                    Log.println(4, "ICDF.GrpcServerTransport", "recv cmd_server_recv_rpc_cfg");
                    synchronized (m.this) {
                        m.this.g.a(bArr, this.b + 3);
                    }
                    return;
                }
                switch (b) {
                    case 7:
                        c.a aVar = new c.a(this.b + 3);
                        byte[] bArrC = com.oplus.ocs.icdf.grpcchannel.inner.c.c(bArr, aVar);
                        if (bArrC == null) {
                            Log.println(6, "ICDF.GrpcServerTransport", "recv cmd_server_recv_head, methodFullName = null");
                            m.f(m.this);
                            return;
                        }
                        Charset charset = StandardCharsets.UTF_8;
                        String str = new String(bArrC, charset);
                        Log.println(4, "ICDF.GrpcServerTransport", "recv cmd_server_recv_head, methodFullName = ".concat(str));
                        byte[][] bArrA = com.oplus.ocs.icdf.grpcchannel.inner.c.a(bArr, aVar);
                        if (bArrA == null) {
                            Log.println(6, "ICDF.GrpcServerTransport", "recv cmd_server_recv_head, headersMD = null");
                            m.f(m.this);
                            return;
                        }
                        int i3 = InternalMetadata.$r8$clinit;
                        int length = bArrA.length / 2;
                        Metadata metadata = new Metadata();
                        metadata.size = length;
                        metadata.namesAndValues = bArrA;
                        byte[] bArrC2 = com.oplus.ocs.icdf.grpcchannel.inner.c.c(bArr, aVar);
                        if (bArrC2 == null) {
                            Log.println(6, "ICDF.GrpcServerTransport", "recv cmd_server_recv_head, authority = null");
                            m.f(m.this);
                            return;
                        } else {
                            m.a(m.this, i2, str, metadata, new String(bArrC2, charset));
                            return;
                        }
                    case 8:
                        int length2 = bArr.length;
                        int i4 = this.b;
                        if (length2 < i4 + 7) {
                            Log.println(6, "ICDF.GrpcServerTransport", "recv cmd_server_recv_data data lost, copyData.length < 7");
                            m.f(m.this);
                            return;
                        }
                        c.a aVar2 = new c.a(i4 + 3);
                        int iD = com.oplus.ocs.icdf.grpcchannel.inner.c.d(bArr, aVar2);
                        InputStream inputStreamB = com.oplus.ocs.icdf.grpcchannel.inner.c.b(bArr, aVar2);
                        if (inputStreamB != null) {
                            cVar.a(iD, inputStreamB);
                            return;
                        }
                        Log.println(6, "ICDF.GrpcServerTransport", "recv cmd_server_recv_data, streamId " + i2 + ", message = null");
                        m.f(m.this);
                        return;
                    case 9:
                        BaseAgent$$ExternalSyntheticOutline0.m(i2, 4, "recv cmd_server_recv_half_close, streamId ", "ICDF.GrpcServerTransport");
                        cVar.a();
                        return;
                    case 10:
                        if (bArr.length < this.b + 4) {
                            Log.println(6, "ICDF.GrpcServerTransport", "recv cmd_server_recv_cancel, streamId " + i2 + " data lost, length < 4");
                            return;
                        }
                        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "recv cmd_server_recv_cancel, streamId ", ", status = ");
                        sbM.append((int) bArr[this.b + 3]);
                        Log.println(4, "ICDF.GrpcServerTransport", sbM.toString());
                        Status statusA = com.oplus.ocs.icdf.grpcchannel.inner.c.a(bArr[this.b + 3]);
                        if (statusA != null) {
                            cVar.a(statusA);
                            return;
                        }
                        Log.println(6, "ICDF.GrpcServerTransport", "recv cmd_server_recv_cancel, streamId " + i2 + ", status = null");
                        m.f(m.this);
                        return;
                    case 11:
                        cVar.b();
                        return;
                    case 12:
                        cVar.c();
                        return;
                    default:
                        BaseAgent$$ExternalSyntheticOutline0.m(b, 6, "server onRecv, unknown cmd ", "ICDF.GrpcServerTransport");
                        return;
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                m.f(m.this);
            }
        }

        public a() {
        }

        @Override // com.oplus.ocs.icdf.grpcchannel.inner.q.c
        public void a(byte[] bArr, int i) {
            if (m.a(m.this, bArr, i)) {
                m.this.a(new RunnableC0669a(bArr, i));
            }
        }

        @Override // com.oplus.ocs.icdf.grpcchannel.inner.q.c
        public void a(int i) {
            m.this.a(new b());
        }
    }

    public static void a(m mVar, int i) {
        synchronized (mVar) {
            q qVar = mVar.g;
            if (qVar != null) {
                qVar.a(i);
            }
        }
    }

    public static boolean a(m mVar, h hVar) {
        synchronized (mVar) {
            q qVar = mVar.g;
            if (qVar == null) {
                return false;
            }
            return qVar.a(hVar);
        }
    }

    public static boolean a(m mVar, byte[] bArr, int i) {
        synchronized (mVar) {
            try {
                if (mVar.n) {
                    Log.println(5, "ICDF.GrpcServerTransport", "onRecv, ServerTransport already terminated");
                    return false;
                }
                if (bArr != null && bArr.length >= i + 3) {
                    c cVar = mVar.k.get(Integer.valueOf(((bArr[i] & FastPairConstants.GO_INTENT_NOT_SET) << 8) + (bArr[i + 1] & FastPairConstants.GO_INTENT_NOT_SET)));
                    if (cVar != null) {
                        cVar.d();
                    }
                    return true;
                }
                Log.println(6, "ICDF.GrpcServerTransport", "checkData error, data == null or copyData.length < 3");
                mVar.g.b();
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class c implements ServerStream {
        private final int a;
        private final StatsTraceContext b;
        private final Object c;
        private final String d;
        private final String e;
        private ServerStreamListener g;
        private int h;
        private int k;
        private final ArrayDeque<i> f = new ArrayDeque<>();
        private boolean i = false;
        private boolean j = false;
        private boolean l = false;

        public c(int i, String str, Metadata metadata, String str2) {
            StatsTraceContext statsTraceContext;
            this.a = i;
            List list = m.this.e;
            StatsTraceContext statsTraceContext2 = StatsTraceContext.NOOP;
            if (list.isEmpty()) {
                statsTraceContext = StatsTraceContext.NOOP;
            } else {
                int size = list.size();
                ClientStreamTracer[] clientStreamTracerArr = new ClientStreamTracer[size];
                if (size > 0) {
                    list.get(0).getClass();
                    Status$$ExternalSyntheticBUOutline0.m();
                    throw null;
                }
                statsTraceContext = new StatsTraceContext(clientStreamTracerArr);
            }
            this.b = statsTraceContext;
            this.d = str2;
            this.e = str;
            this.c = new Object();
            com.oplus.ocs.icdf.utils.logging.a.c("ICDF.GrpcServerStream", "ServerStream create, streamId " + i + ", methodFullName: " + str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Status status, Status status2) {
            synchronized (this) {
                try {
                    if (this.j) {
                        return;
                    }
                    Log.println(4, "ICDF.GrpcServerStream", "doClose, streamId " + this.a + ", listenerStatus: " + status + ", tracerStatus: " + status2 + ", serverReceiveQueue size " + this.f.size());
                    this.j = true;
                    this.b.streamClosed(status2);
                    this.g.closed(status);
                    m.a(m.this, this.a);
                    c cVar = (c) m.this.k.remove(Integer.valueOf(this.a));
                    if (!m.this.k.isEmpty() || cVar == null) {
                        return;
                    }
                    synchronized (m.this) {
                        try {
                            if (m.this.l) {
                                m.this.b();
                            }
                        } finally {
                        }
                    }
                } finally {
                }
            }
        }

        public void b() {
            Log.println(3, "ICDF.GrpcServerStream", "OnReady, streamId " + this.a);
            synchronized (this) {
                this.i = true;
                this.g.onReady();
            }
        }

        public void c() {
            Log.println(3, "ICDF.GrpcServerStream", "OnUnReady, streamId " + this.a);
            synchronized (this) {
                this.i = false;
            }
        }

        @Override // io.grpc.internal.ServerStream
        public synchronized void cancel(Status status) {
            if (this.j) {
                Log.println(5, "ICDF.GrpcServerStream", "cancel, stream already closed, streamId " + this.a);
                return;
            }
            byte[] bArr = {com.oplus.ocs.icdf.grpcchannel.inner.c.b(Status.CANCELLED)};
            Log.println(4, "ICDF.GrpcServerStream", "send cmd_client_recv_cancel, streamId " + this.a + ", status = " + status);
            if (!m.a(m.this, new h(this.e, this.a, (byte) 4, bArr, 2, -1))) {
                Log.println(6, "ICDF.GrpcServerStream", "Server cancel, writeNetData failed, streamId " + this.a);
            }
            a(status, status);
        }

        @Override // io.grpc.internal.ServerStream
        public synchronized void close(Status status, Metadata metadata) {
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
            byte[] bArrA = com.oplus.ocs.icdf.grpcchannel.inner.c.a(InternalMetadata.serialize(metadata));
            byte[] bArr = new byte[bArrA.length + 1];
            byte b = com.oplus.ocs.icdf.grpcchannel.inner.c.b(statusWithDescription);
            bArr[0] = b;
            if (b == 0) {
                Log.println(4, "ICDF.GrpcServerStream", "send cmd_client_recv_close, streamId " + this.a + " state = " + ((int) bArr[0]));
            } else {
                Log.println(5, "ICDF.GrpcServerStream", "send cmd_client_recv_close, streamId " + this.a + " state = " + ((int) bArr[0]));
            }
            System.arraycopy(bArrA, 0, bArr, 1, bArrA.length);
            if (!m.a(m.this, new h(this.e, this.a, (byte) 3, bArr, 2, -1))) {
                Log.println(6, "ICDF.GrpcServerStream", "server close, writeNetData failed, streamId " + this.a);
            }
            a(Status.OK, status);
        }

        public void d() {
            int size;
            synchronized (this) {
                size = this.f.size();
            }
            synchronized (this.c) {
                if (size >= 128) {
                    try {
                        Log.println(3, "ICDF.GrpcServerStream", "serverReceiveQueue wait, receiveQueue size" + size + ", streamId " + this.a);
                        this.l = true;
                        this.c.wait(3000L);
                    } catch (InterruptedException e) {
                        Log.println(6, "ICDF.GrpcServerStream", "serverReceiveQueue wait exception: " + e);
                    }
                    this.l = false;
                    Log.println(3, "ICDF.GrpcServerStream", "serverReceiveQueue wait done, streamId " + this.a);
                }
            }
        }

        @Override // io.grpc.internal.Stream
        public void flush() {
        }

        @Override // io.grpc.internal.ServerStream
        public Attributes getAttributes() {
            return m.this.j;
        }

        @Override // io.grpc.internal.ServerStream
        public String getAuthority() {
            return this.d;
        }

        public synchronized boolean isReady() {
            if (this.j) {
                return false;
            }
            return this.i;
        }

        @Override // io.grpc.internal.Stream
        public void optimizeForDirectExecutor() {
        }

        @Override // io.grpc.internal.Stream
        public synchronized void request(int i) {
            int size;
            if (this.j) {
                Log.println(5, "ICDF.GrpcServerStream", "request, stream already closed, streamId " + this.a);
                return;
            }
            this.h += i;
            while (this.h > 0 && !this.f.isEmpty()) {
                this.h--;
                i iVarPoll = this.f.poll();
                if (iVarPoll != null) {
                    this.g.messagesAvailable(iVarPoll);
                }
                synchronized (this) {
                    size = this.f.size();
                }
            }
            this.f.isEmpty();
            return;
            synchronized (this.c) {
                try {
                    if (this.l) {
                        if (size < 128) {
                            this.c.notifyAll();
                        }
                    }
                } finally {
                }
            }
        }

        @Override // io.grpc.internal.ServerStream, io.grpc.internal.Stream
        public void setCompressor(Compressor compressor) {
        }

        @Override // io.grpc.internal.ServerStream
        public void setDecompressor(Decompressor decompressor) {
        }

        @Override // io.grpc.internal.ServerStream
        public synchronized void setListener(ServerStreamListener serverStreamListener) {
            this.g = serverStreamListener;
        }

        @Override // io.grpc.internal.ServerStream, io.grpc.internal.Stream
        public void setMessageCompression(boolean z) {
        }

        @Override // io.grpc.internal.ServerStream
        public StatsTraceContext statsTraceContext() {
            return this.b;
        }

        @Override // io.grpc.internal.ServerStream
        public int streamId() {
            return -1;
        }

        @Override // io.grpc.internal.ServerStream
        public synchronized void writeHeaders(Metadata metadata, boolean z) {
            if (this.j) {
                Log.println(5, "ICDF.GrpcServerStream", "writeHeaders, stream already closed, streamId " + this.a);
                return;
            }
            byte[][] bArrSerialize = InternalMetadata.serialize(metadata);
            Log.println(4, "ICDF.GrpcServerStream", "writeHeaders, send cmd_client_recv_head, streamId " + this.a);
            if (!m.a(m.this, new h(this.e, this.a, (byte) 1, com.oplus.ocs.icdf.grpcchannel.inner.c.a(bArrSerialize), 0, -1))) {
                Log.println(6, "ICDF.GrpcServerStream", "writeHeaders, writeNetData failed, streamId " + this.a);
            }
        }

        @Override // io.grpc.internal.Stream
        public synchronized void writeMessage(InputStream inputStream) {
            if (this.j) {
                Log.println(5, "ICDF.GrpcServerStream", "writeMessage, stream already closed, streamId " + this.a);
                return;
            }
            if (inputStream != null) {
                try {
                    int iAvailable = inputStream.available();
                    if (iAvailable > 4194309) {
                        Log.println(6, "ICDF.GrpcServerStream", "data length too large " + iAvailable + ", max length 4194304");
                        throw new IllegalArgumentException("data length too large");
                    }
                } catch (IOException e) {
                    Log.println(5, "ICDF.GrpcServerStream", "message.available() Exception: " + e);
                }
            }
            int i = this.k;
            for (ClientStreamTracer clientStreamTracer : this.b.tracers) {
                clientStreamTracer.outboundMessage(i);
            }
            StatsTraceContext statsTraceContext = this.b;
            int i2 = this.k;
            for (ClientStreamTracer clientStreamTracer2 : statsTraceContext.tracers) {
                clientStreamTracer2.outboundMessageSent(i2);
            }
            int i3 = this.k;
            this.k = i3 + 1;
            if (!m.a(m.this, new h(this.e, this.a, (byte) 2, inputStream, 1, i3))) {
                Log.println(6, "ICDF.GrpcServerStream", "writeMessage failed, streamId " + this.a);
            }
        }

        public void a(int i, InputStream inputStream) {
            synchronized (this) {
                try {
                    for (ClientStreamTracer clientStreamTracer : this.b.tracers) {
                        clientStreamTracer.inboundMessage(i);
                    }
                    for (ClientStreamTracer clientStreamTracer2 : this.b.tracers) {
                        clientStreamTracer2.inboundMessageRead(i);
                    }
                    i iVar = new i(inputStream);
                    int i2 = this.h;
                    if (i2 > 0) {
                        this.h = i2 - 1;
                        this.g.messagesAvailable(iVar);
                    } else {
                        this.f.add(iVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void a(Status status) {
            a(status, status);
        }

        public void a() {
            synchronized (this) {
                try {
                    Log.println(4, "ICDF.GrpcServerStream", "OnClientHalfClosed, streamId " + this.a + ", serverReceiveQueue size " + this.f.size());
                    while (!this.f.isEmpty()) {
                        i iVarPoll = this.f.poll();
                        if (iVarPoll != null) {
                            this.g.messagesAvailable(iVarPoll);
                        }
                    }
                    this.g.halfClosed();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Runnable runnable) {
        try {
            this.h.execute(runnable);
        } catch (Exception e) {
            Log.println(5, "ICDF.GrpcServerTransport", "submit task failed, msg: " + e.getMessage());
        }
    }

    public synchronized void a(ServerTransportListener serverTransportListener) {
        Log.println(4, "ICDF.GrpcServerTransport", "start " + this.a);
        this.i = serverTransportListener;
        this.h = (ScheduledExecutorService) this.d.getObject();
        a(new b());
        this.g.a(this.o);
    }

    private synchronized void a() {
        try {
            if (this.n) {
                return;
            }
            Log.println(4, "ICDF.GrpcServerTransport", "notifyTerminated " + this.a);
            this.n = true;
            ScheduledExecutorService scheduledExecutorService = this.h;
            if (scheduledExecutorService != null) {
                this.d.returnObject(scheduledExecutorService);
                this.h = null;
            }
            ServerTransportListener serverTransportListener = this.i;
            if (serverTransportListener != null) {
                ((ServerImpl.ServerTransportListenerImpl) serverTransportListener).transportTerminated();
            }
            j.this.g.remove(this);
        } catch (Throwable th) {
            throw th;
        }
    }
}
