package com.oplus.ocs.icdf.commonchannel.netty;

import android.content.Context;
import android.util.Log;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.oplus.ocs.icdf.a;
import com.oplus.ocs.icdf.model.PeerAgent;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;
import com.oplus.transition.OplusAnimationController;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class b extends com.oplus.ocs.icdf.commonchannel.b {
    private final Context a;
    private final String b;
    private ServerSocket c;
    private volatile int d = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a extends Thread {
        final /* synthetic */ a.b a;
        final /* synthetic */ PeerAgent b;

        public a(a.b bVar, PeerAgent peerAgent) {
            this.a = bVar;
            this.b = peerAgent;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (b.this) {
                Log.println(3, "ICDF.SocketCommonChannelServer", "acceptThread start");
                try {
                    Socket socketAccept = b.this.c.accept();
                    com.oplus.ocs.icdf.utils.b.a(socketAccept.getInetAddress().getHostAddress());
                    this.a.a(0, new com.oplus.ocs.icdf.commonchannel.netty.a(b.this.a, this.b, new d(socketAccept)));
                } catch (IOException e) {
                    Log.println(6, "ICDF.SocketCommonChannelServer", "timeout: catch close exception!");
                    e.printStackTrace();
                    this.a.a(1, null);
                }
            }
        }
    }

    public b(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    @Override // com.oplus.ocs.icdf.commonchannel.b
    public int a() {
        ServerSocket serverSocket = this.c;
        if (serverSocket != null) {
            return serverSocket.getLocalPort();
        }
        Log.println(5, "ICDF.SocketCommonChannelServer", "getPort, ServerSocket is null");
        return 0;
    }

    public synchronized void b() {
        this.d++;
    }

    public synchronized void c() {
        Log.println(4, "ICDF.SocketCommonChannelServer", KeyBaseController.VALUE_START_RESULT_CLOSE);
        ServerSocket serverSocket = this.c;
        if (serverSocket == null) {
            return;
        }
        try {
            serverSocket.close();
            this.c = null;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public synchronized boolean d() {
        this.d--;
        return this.d == 0;
    }

    public synchronized boolean e() {
        ServerSocket serverSocket = this.c;
        if (serverSocket != null && !serverSocket.isClosed()) {
            return true;
        }
        try {
            ServerSocket serverSocket2 = new ServerSocket();
            this.c = serverSocket2;
            serverSocket2.setReceiveBufferSize(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
            this.c.bind(new InetSocketAddress(InetAddress.getByName(this.b), 0));
            this.c.setSoTimeout(5000);
            Log.println(3, "ICDF.SocketCommonChannelServer", "ServerSocket started, " + com.oplus.ocs.icdf.utils.b.a(this.c.getInetAddress().getHostAddress()) + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + a());
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.oplus.ocs.icdf.commonchannel.b
    public synchronized void a(PeerAgent peerAgent, a.b bVar) {
        new a(bVar, peerAgent).start();
    }
}
