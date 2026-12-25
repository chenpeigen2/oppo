package com.oplus.ocs.icdf.commonchannel.netty;

import android.util.Log;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;
import com.oplus.transition.OplusAnimationController;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class d {
    private Socket a;
    private DataOutputStream b;
    private DataInputStream c;

    public d(Socket socket) throws SocketException {
        this.a = socket;
        try {
            if (b()) {
                com.oplus.ocs.icdf.utils.logging.a.c("ICDF.SocketTransport", "SocketTransport server init success");
                socket.setSendBufferSize(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
                socket.setReceiveBufferSize(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
                socket.setTcpNoDelay(true);
                this.b = new DataOutputStream(socket.getOutputStream());
                this.c = new DataInputStream(socket.getInputStream());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void a(String str, int i) throws IOException {
        InetSocketAddress inetSocketAddress = new InetSocketAddress(str, i);
        this.a.setSendBufferSize(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
        this.a.setReceiveBufferSize(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
        this.a.setTcpNoDelay(true);
        this.a.connect(inetSocketAddress, 3000);
        this.b = new DataOutputStream(this.a.getOutputStream());
        this.c = new DataInputStream(this.a.getInputStream());
        Log.println(4, "ICDF.SocketTransport", "Socket connect succeed, " + com.oplus.ocs.icdf.utils.b.a(str) + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + i);
    }

    public int b(byte[] bArr) throws IOException {
        Boolean bool;
        try {
            bool = Boolean.FALSE;
        } catch (Exception unused) {
            bool = Boolean.TRUE;
        }
        if (bool.booleanValue()) {
            Log.println(6, "ICDF.SocketTransport", "write error");
            throw new IOException();
        }
        this.b.write(bArr);
        this.b.flush();
        return bArr.length;
    }

    public boolean b() {
        Socket socket = this.a;
        if (socket != null) {
            return socket.isConnected() && !this.a.isClosed();
        }
        Log.println(5, "ICDF.SocketTransport", "socket not connected, it's already closed");
        return false;
    }

    public void a() {
        Log.println(4, "ICDF.SocketTransport", KeyBaseController.VALUE_START_RESULT_CLOSE);
        synchronized (this) {
            try {
                if (this.a != null) {
                    this.b.close();
                    this.c.close();
                    this.a.close();
                    this.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int a(byte[] bArr) {
        return this.c.read(bArr);
    }

    public void a(boolean z) throws SocketException {
        try {
            Log.println(3, "ICDF.SocketTransport", "setTcpNoDelay " + z);
            this.a.setTcpNoDelay(z);
        } catch (SocketException e) {
            e.printStackTrace();
        }
    }

    public void a(int i) throws SocketException {
        try {
            Log.println(3, "ICDF.SocketTransport", "setTcpIpTos " + i);
            this.a.setTrafficClass(i);
        } catch (SocketException e) {
            e.printStackTrace();
        }
    }
}
