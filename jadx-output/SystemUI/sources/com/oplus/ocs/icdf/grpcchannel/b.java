package com.oplus.ocs.icdf.grpcchannel;

import android.util.Log;
import com.oplus.ocs.icdf.a;
import com.oplus.ocs.icdf.commonchannel.CommonChannel;
import com.oplus.ocs.icdf.grpcchannel.inner.k;
import com.oplus.ocs.icdf.grpcchannel.inner.l;
import io.grpc.BindableService;
import io.grpc.Server;
import io.grpc.internal.ServerImpl;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class b {
    private com.oplus.ocs.icdf.grpcchannel.inner.a b;
    private Server c;
    private final ArrayList<CommonChannel> d = new ArrayList<>();
    private final l a = l.a("icdfchannel").a(new a());

    public void a() {
        boolean z;
        Log.println(4, "ICDF.GrpcServerAdapter", "close. ");
        Server server = this.c;
        if (server != null) {
            try {
                server.shutdownNow();
                ServerImpl serverImpl = (ServerImpl) server;
                synchronized (serverImpl.lock) {
                    try {
                        long jNanoTime = System.nanoTime() + 500000000;
                        while (!serverImpl.terminated) {
                            long jNanoTime2 = jNanoTime - System.nanoTime();
                            if (jNanoTime2 <= 0) {
                                break;
                            } else {
                                TimeUnit.NANOSECONDS.timedWait(serverImpl.lock, jNanoTime2);
                            }
                        }
                        z = serverImpl.terminated;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Log.println(3, "ICDF.GrpcServerAdapter", "shutdown gRPC server, status " + z);
                this.c = null;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a implements k {
        public a() {
        }

        @Override // com.oplus.ocs.icdf.grpcchannel.inner.k
        public void a() {
            synchronized (b.this) {
                b.a(b.this, (com.oplus.ocs.icdf.grpcchannel.inner.a) null);
            }
        }

        @Override // com.oplus.ocs.icdf.grpcchannel.inner.k
        public void a(com.oplus.ocs.icdf.grpcchannel.inner.a aVar) {
            b.this.a(aVar);
        }
    }

    public void a(BindableService bindableService, a.e eVar) {
        if (this.c == null) {
            Server serverBuild = ((l) this.a.addService(bindableService)).build();
            try {
                serverBuild.start();
            } catch (IOException e) {
                Log.println(6, "ICDF.GrpcServerAdapter", "start server exception: " + e);
            }
            this.c = serverBuild;
        }
        Server server = this.c;
        eVar.a(server != null ? 0 : 1, server, this);
    }

    public synchronized void a(CommonChannel commonChannel) {
        try {
            com.oplus.ocs.icdf.grpcchannel.inner.a aVar = this.b;
            if (aVar != null) {
                aVar.a(commonChannel);
            } else {
                this.d.add(commonChannel);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(com.oplus.ocs.icdf.grpcchannel.inner.a aVar) {
        try {
            this.b = aVar;
            for (int i = 0; i < this.d.size(); i++) {
                this.b.a(this.d.get(i));
            }
            this.d.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ com.oplus.ocs.icdf.grpcchannel.inner.a a(b bVar, com.oplus.ocs.icdf.grpcchannel.inner.a aVar) {
        bVar.b = null;
        return null;
    }
}
