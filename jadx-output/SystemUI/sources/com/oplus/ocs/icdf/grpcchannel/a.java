package com.oplus.ocs.icdf.grpcchannel;

import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.ocs.icdf.BaseAgent$$ExternalSyntheticOutline0;
import com.oplus.ocs.icdf.a;
import com.oplus.ocs.icdf.commonchannel.CommonChannel;
import com.oplus.ocs.icdf.grpcchannel.inner.f;
import com.oplus.ocs.icdf.grpcchannel.inner.p;
import com.oplus.ocs.icdf.model.PeerAgent;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;
import io.grpc.Channel;
import io.grpc.ManagedChannel;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class a {
    private final com.oplus.ocs.icdf.commonchannel.a g;
    private final Map<String, Boolean> a = new ConcurrentHashMap();
    private final Map<String, Channel> b = new ConcurrentHashMap();
    private final Map<String, a.InterfaceC0661a> c = new ConcurrentHashMap();
    private final Map<String, CommonChannel> d = new ConcurrentHashMap();
    private final Map<String, p> e = new ConcurrentHashMap();
    private final Map<PeerAgent, Boolean> f = new ConcurrentHashMap();
    private final com.oplus.ocs.icdf.grpcchannel.inner.b h = new c();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.ocs.icdf.grpcchannel.a$a, reason: collision with other inner class name */
    class C0665a implements a.b {
        final /* synthetic */ String a;
        final /* synthetic */ a.d b;
        final /* synthetic */ PeerAgent c;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.ocs.icdf.grpcchannel.a$a$a, reason: collision with other inner class name */
        class C0666a implements CommonChannel.ChannelListener {
            public C0666a() {
            }

            @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel.ChannelListener
            public void onClosed(int i) {
                BaseAgent$$ExternalSyntheticOutline0.m(i, 3, "onClosed, reason ", "ICDF.GrpcClientAdapter");
                a.this.d.remove(C0665a.this.a);
                C0665a c0665a = C0665a.this;
                a.this.a(c0665a.c);
            }
        }

        public C0665a(String str, a.d dVar, PeerAgent peerAgent) {
            this.a = str;
            this.b = dVar;
            this.c = peerAgent;
        }

        @Override // com.oplus.ocs.icdf.a.b
        public void a(int i, CommonChannel commonChannel) {
            if (i == 10005 || i == 10009) {
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "create CommonChannel failed, ret ", ", peerAgent ");
                sbM.append(this.a);
                Log.println(6, "ICDF.GrpcClientAdapter", sbM.toString());
                a.this.a.remove(this.a);
                this.b.a(3, null);
                return;
            }
            if (commonChannel == null) {
                StringBuilder sbM2 = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "create CommonChannel failed, ret ", ", peerAgent ");
                sbM2.append(this.a);
                Log.println(6, "ICDF.GrpcClientAdapter", sbM2.toString());
                a.this.a.remove(this.a);
                this.b.a(i, null);
                return;
            }
            Log.println(4, "ICDF.GrpcClientAdapter", "create CommonChannel succeed, peerAgent " + this.a);
            if (a.this.e.size() > 0) {
                Log.println(4, "ICDF.GrpcClientAdapter", "send RPC Method configurations to provider");
                commonChannel.sendBytes(a.c(a.this), true);
            }
            ManagedChannel managedChannelBuild = ((f) f.a(this.c).a(a.this.h).a(a.this.e).a(5242880).idleTimeout(30L, TimeUnit.DAYS)).build();
            String str = this.a;
            if (managedChannelBuild == null) {
                Log.println(6, "ICDF.GrpcClientAdapter", "create gRPC Channel failed, peerAgent " + str);
                commonChannel.close();
                a.this.a.remove(this.a);
                this.b.a(1, null);
                return;
            }
            Log.println(4, "ICDF.GrpcClientAdapter", "create gRPC Channel succeed, peerAgent " + str);
            a.this.d.put(this.a, commonChannel);
            a.this.b.put(this.a, managedChannelBuild);
            a.this.c.put(this.a, this.b);
            commonChannel.setChannelListener(new C0666a());
            a.this.a.remove(this.a);
            this.b.a(i, managedChannelBuild);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class b implements Runnable {
        final /* synthetic */ a.InterfaceC0661a a;

        public b(a aVar, a.InterfaceC0661a interfaceC0661a) {
            this.a = interfaceC0661a;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class c implements com.oplus.ocs.icdf.grpcchannel.inner.b {
        public c() {
        }

        @Override // com.oplus.ocs.icdf.grpcchannel.inner.b
        public CommonChannel a(PeerAgent peerAgent) {
            a.this.f.put(peerAgent, Boolean.TRUE);
            return (CommonChannel) a.this.d.get(peerAgent.getAgentId());
        }

        @Override // com.oplus.ocs.icdf.grpcchannel.inner.b
        public void b(PeerAgent peerAgent) {
            a.this.f.remove(peerAgent);
            a.this.a(peerAgent);
        }
    }

    public a(com.oplus.ocs.icdf.commonchannel.a aVar) {
        this.g = aVar;
    }

    public static byte[] c(a aVar) {
        int size = aVar.e.size();
        int length = (size * 16) + 4;
        Iterator<Map.Entry<String, p>> it = aVar.e.entrySet().iterator();
        while (it.hasNext()) {
            length += it.next().getValue().a.length();
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.put(com.oplus.ocs.icdf.grpcchannel.inner.c.a(size));
        Iterator<Map.Entry<String, p>> it2 = aVar.e.entrySet().iterator();
        while (it2.hasNext()) {
            p value = it2.next().getValue();
            Log.println(3, "ICDF.GrpcClientAdapter", "rpc method " + value.a + ",type " + value.b + ",channelId: " + value.c + ",compress " + value.d + ",encrypt " + value.e);
            byteBufferAllocate.put(com.oplus.ocs.icdf.grpcchannel.inner.c.a(value.a.length()));
            byteBufferAllocate.put(value.a.getBytes(StandardCharsets.UTF_8));
            byteBufferAllocate.put(com.oplus.ocs.icdf.grpcchannel.inner.c.a((short) value.b));
            byteBufferAllocate.put(com.oplus.ocs.icdf.grpcchannel.inner.c.a((short) value.c));
            byteBufferAllocate.put(com.oplus.ocs.icdf.grpcchannel.inner.c.a((true == value.e ? 2 : 0) | (true == value.d ? 1 : 0)));
            byteBufferAllocate.put(com.oplus.ocs.icdf.grpcchannel.inner.c.a(0));
        }
        return com.oplus.ocs.icdf.grpcchannel.inner.c.a(0, FastPairConstants.GO_INTENT_MAX, byteBufferAllocate.array(), false);
    }

    public void a(PeerAgent peerAgent) {
        ManagedChannel managedChannel;
        String agentId = peerAgent.getAgentId();
        CommonChannel commonChannel = this.d.get(agentId);
        if (commonChannel != null) {
            Log.println(3, "ICDF.GrpcClientAdapter", "destroy CommonChannel " + agentId);
            commonChannel.close();
        }
        this.d.remove(agentId);
        if (this.f.containsKey(peerAgent) || (managedChannel = (ManagedChannel) this.b.get(agentId)) == null) {
            return;
        }
        try {
            Log.println(3, "ICDF.GrpcClientAdapter", "try to shutdown rpcChannel " + agentId);
            Log.println(3, "ICDF.GrpcClientAdapter", "shutdown rpcChannel " + agentId + ", status " + managedChannel.shutdownNow().awaitTermination());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.b.remove(agentId);
        a.InterfaceC0661a interfaceC0661aRemove = this.c.remove(agentId);
        if (interfaceC0661aRemove != null) {
            ((ScheduledThreadPoolExecutor) com.oplus.ocs.icdf.utils.a.a).execute(new b(this, interfaceC0661aRemove));
        }
    }

    public void a(String str, p pVar) {
        this.e.put(str, pVar);
    }

    public void a(PeerAgent peerAgent, int i, a.d dVar) {
        String agentId = peerAgent.getAgentId();
        Channel channel = this.b.get(agentId);
        if (channel != null) {
            Log.println(3, "ICDF.GrpcClientAdapter", "createChannel, grpc channel already exist, peerAgent " + agentId);
            dVar.a(10005, channel);
            return;
        }
        if (this.a.containsKey(agentId)) {
            Log.println(3, "ICDF.GrpcClientAdapter", "createChannel, request too frequently, peerAgent " + agentId);
            dVar.a(10009, null);
            return;
        }
        this.a.put(agentId, Boolean.TRUE);
        Log.println(4, "ICDF.GrpcClientAdapter", "createChannel request " + agentId);
        this.g.a(peerAgent, i, 2, new C0665a(agentId, dVar, peerAgent));
    }

    public void a() {
        Log.println(4, "ICDF.GrpcClientAdapter", KeyBaseController.VALUE_START_RESULT_CLOSE);
        Iterator<Map.Entry<String, CommonChannel>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().close();
        }
        this.d.clear();
    }
}
