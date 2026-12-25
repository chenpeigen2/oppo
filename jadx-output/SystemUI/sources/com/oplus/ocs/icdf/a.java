package com.oplus.ocs.icdf;

import android.content.Context;
import com.oplus.ocs.icdf.commonchannel.CommonChannel;
import com.oplus.ocs.icdf.grpcchannel.inner.p;
import com.oplus.ocs.icdf.model.PeerAgent;
import io.grpc.BindableService;
import io.grpc.Channel;
import io.grpc.Server;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class a {
    private com.oplus.ocs.icdf.commonchannel.a a;
    private com.oplus.ocs.icdf.grpcchannel.b b = new com.oplus.ocs.icdf.grpcchannel.b();
    private com.oplus.ocs.icdf.grpcchannel.a c;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.ocs.icdf.a$a, reason: collision with other inner class name */
    public interface InterfaceC0661a {
        void a();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface b {
        void a(int i, CommonChannel commonChannel);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface c {
        void a(int i, com.oplus.ocs.icdf.commonchannel.b bVar);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface d extends InterfaceC0661a {
        void a(int i, Channel channel);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface e {
        void a(int i, Server server, com.oplus.ocs.icdf.grpcchannel.b bVar);
    }

    public a(Context context, BaseAgent baseAgent) {
        this.a = new com.oplus.ocs.icdf.commonchannel.a(context, baseAgent);
        this.c = new com.oplus.ocs.icdf.grpcchannel.a(this.a);
    }

    public void a() {
        this.a.a();
        this.c.a();
        this.b.a();
    }

    public void b(PeerAgent peerAgent, int i, b bVar) {
        this.a.b(peerAgent, i, bVar);
    }

    public void a(BindableService bindableService, e eVar) {
        this.b.a(bindableService, eVar);
    }

    public void a(PeerAgent peerAgent, int i, d dVar) {
        this.c.a(peerAgent, i, dVar);
    }

    public void a(PeerAgent peerAgent) {
        this.c.a(peerAgent);
    }

    public void a(PeerAgent peerAgent, c cVar) {
        this.a.a(cVar);
    }

    public void a(PeerAgent peerAgent, int i, b bVar) {
        this.a.a(peerAgent, i, bVar);
    }

    public void a(String str, p pVar) {
        this.c.a(str, pVar);
    }

    public a(Context context, BaseJobAgent baseJobAgent) {
        this.a = new com.oplus.ocs.icdf.commonchannel.a(context, baseJobAgent);
        this.c = new com.oplus.ocs.icdf.grpcchannel.a(this.a);
    }
}
