package com.oplus.ocs.icdf.commonchannel.netty;

import android.content.Context;
import android.util.Log;
import com.oplus.ocs.icdf.model.PeerAgent;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class c {
    private final Context a;
    private final Map<PeerAgent, String> b = new ConcurrentHashMap();
    private final Map<String, b> c = new ConcurrentHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a implements BiConsumer<String, b> {
        public a(c cVar) {
        }

        @Override // java.util.function.BiConsumer
        public void accept(String str, b bVar) {
            bVar.c();
        }
    }

    public c(Context context) {
        this.a = context;
    }

    public synchronized com.oplus.ocs.icdf.commonchannel.b a(PeerAgent peerAgent, String str) {
        Log.println(3, "ICDF.SocketServerManager", "acquire CommonChannelServer, peerAgent " + peerAgent.getAgentId());
        b bVar = this.c.get(str);
        if (bVar == null) {
            Log.println(3, "ICDF.SocketServerManager", "Construct new socketServer on " + com.oplus.ocs.icdf.utils.b.a(str));
            bVar = new b(this.a, str);
            if (!bVar.e()) {
                Log.println(6, "ICDF.SocketServerManager", "socketServer start failed");
                bVar.c();
                return null;
            }
            this.c.put(str, bVar);
            this.b.put(peerAgent, str);
        } else if (!this.b.containsKey(peerAgent)) {
            Log.println(3, "ICDF.SocketServerManager", "SocketServer reused on another peerAgent " + peerAgent.getAgentId());
            this.b.put(peerAgent, str);
            bVar.b();
        }
        return bVar;
    }

    public synchronized void a(PeerAgent peerAgent) {
        Log.println(3, "ICDF.SocketServerManager", "release CommonChannelServer, peerAgent " + peerAgent.getAgentId());
        String str = this.b.get(peerAgent);
        if (str == null) {
            return;
        }
        this.b.remove(peerAgent);
        b bVar = this.c.get(str);
        if (bVar == null) {
            return;
        }
        if (bVar.d()) {
            Log.println(3, "ICDF.SocketServerManager", "All associated peerAgents down, close socketServer");
            bVar.c();
            this.c.remove(str);
        }
    }

    public synchronized void a() {
        Log.println(3, "ICDF.SocketServerManager", KeyBaseController.VALUE_START_RESULT_CLOSE);
        this.b.clear();
        this.c.forEach(new a(this));
        this.c.clear();
    }
}
