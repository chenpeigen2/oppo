package com.oplus.ocs.icdf.grpcchannel.inner;

import android.util.Log;
import com.google.common.base.MoreObjects;
import com.oplus.channel.client.data.Action;
import com.oplus.ocs.icdf.commonchannel.CommonChannel;
import com.oplus.ocs.icdf.grpcchannel.inner.m;
import com.oplus.systemui.qs.slider.detail.data.EarphoneController;
import io.grpc.InternalInstrumented;
import io.grpc.ServerStreamTracer$Factory;
import io.grpc.Status;
import io.grpc.internal.InternalServer;
import io.grpc.internal.ObjectPool;
import io.grpc.internal.ServerImpl;
import io.grpc.internal.ServerListener;
import io.grpc.internal.ServerTransport;
import java.lang.invoke.VarHandle;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class j implements InternalServer {
    private final String a;
    private final k b;
    private final List<ServerStreamTracer$Factory> c;
    private final ObjectPool d;
    private ScheduledExecutorService e;
    private ServerListener f;
    private final Set<m> g = new CopyOnWriteArraySet();
    private final m.d h = new a();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a implements m.d {
        public a() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class b implements com.oplus.ocs.icdf.grpcchannel.inner.a {
        public b() {
        }

        @Override // com.oplus.ocs.icdf.grpcchannel.inner.a
        public void a(CommonChannel commonChannel) {
            Log.println(4, "ICDF.GrpcServer", "CommonChannel ready, create GrpcServerTransport");
            m mVar = new m(j.this.a, commonChannel, j.this.h, j.this.d, j.this.c);
            ServerImpl.ServerListenerImpl serverListenerImpl = (ServerImpl.ServerListenerImpl) j.this.f;
            synchronized (((ServerImpl) serverListenerImpl.this$0).lock) {
                ((ServerImpl) serverListenerImpl.this$0).transports.add(mVar);
            }
            ServerImpl serverImpl = (ServerImpl) serverListenerImpl.this$0;
            ServerImpl.ServerTransportListenerImpl serverTransportListenerImpl = new ServerImpl.ServerTransportListenerImpl();
            serverTransportListenerImpl.this$0 = serverImpl;
            serverTransportListenerImpl.transport = mVar;
            VarHandle.storeStoreFence();
            if (serverImpl.handshakeTimeoutMillis != Long.MAX_VALUE) {
                ScheduledExecutorService scheduledExecutorService = mVar.getScheduledExecutorService();
                ServerImpl.ServerTransportListenerImpl.C1TransportShutdownNow c1TransportShutdownNow = new ServerImpl.ServerTransportListenerImpl.C1TransportShutdownNow();
                c1TransportShutdownNow.this$1 = serverTransportListenerImpl;
                VarHandle.storeStoreFence();
                serverTransportListenerImpl.handshakeTimeoutFuture = scheduledExecutorService.schedule(c1TransportShutdownNow, serverImpl.handshakeTimeoutMillis, TimeUnit.MILLISECONDS);
            } else {
                serverTransportListenerImpl.handshakeTimeoutFuture = new FutureTask(new ServerImpl.ServerTransportListenerImpl.AnonymousClass1(), null);
            }
            serverImpl.channelz.addServerSocket(serverImpl, mVar);
            mVar.a(serverTransportListenerImpl);
            j.this.g.add(mVar);
        }
    }

    public j(l lVar, List<? extends ServerStreamTracer$Factory> list) {
        list.getClass();
        this.c = Collections.unmodifiableList(list);
        this.a = lVar.b;
        this.b = lVar.c;
        this.d = lVar.d;
    }

    @Override // io.grpc.internal.InternalServer
    public SocketAddress getListenSocketAddress() {
        return new g(this.a);
    }

    @Override // io.grpc.internal.InternalServer
    public List<? extends SocketAddress> getListenSocketAddresses() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new g(this.a));
        return arrayList;
    }

    @Override // io.grpc.internal.InternalServer
    public InternalInstrumented getListenSocketStats() {
        return null;
    }

    @Override // io.grpc.internal.InternalServer
    public List<InternalInstrumented> getListenSocketStatsList() {
        return null;
    }

    @Override // io.grpc.internal.InternalServer
    public void shutdown() {
        this.d.returnObject(this.e);
        this.e = null;
        ServerImpl.ServerListenerImpl serverListenerImpl = (ServerImpl.ServerListenerImpl) this.f;
        synchronized (((ServerImpl) serverListenerImpl.this$0).lock) {
            try {
                if (!((ServerImpl) serverListenerImpl.this$0).serverShutdownCallbackInvoked) {
                    ArrayList arrayList = new ArrayList(((ServerImpl) serverListenerImpl.this$0).transports);
                    ServerImpl serverImpl = (ServerImpl) serverListenerImpl.this$0;
                    Status status = serverImpl.shutdownNowStatus;
                    serverImpl.serverShutdownCallbackInvoked = true;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ServerTransport serverTransport = (ServerTransport) obj;
                        if (status == null) {
                            serverTransport.shutdown();
                        } else {
                            serverTransport.shutdownNow(status);
                        }
                    }
                    synchronized (((ServerImpl) serverListenerImpl.this$0).lock) {
                        ServerImpl serverImpl2 = (ServerImpl) serverListenerImpl.this$0;
                        serverImpl2.transportServersTerminated = true;
                        serverImpl2.checkForTermination();
                    }
                }
            } finally {
            }
        }
        synchronized (this) {
            try {
                k kVar = this.b;
                if (kVar != null) {
                    kVar.a();
                }
            } finally {
            }
        }
    }

    @Override // io.grpc.internal.InternalServer
    public void start(ServerListener serverListener) {
        Log.println(4, "ICDF.GrpcServer", Action.LIFE_CIRCLE_VALUE_START);
        this.f = serverListener;
        this.e = (ScheduledExecutorService) this.d.getObject();
        this.b.a(new b());
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add(this.a, EarphoneController.COLUMN_NAME);
        return stringHelper.toString();
    }
}
