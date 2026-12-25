package com.oplus.ocs.icdf.commonchannel.netty;

import android.app.ActivityManager;
import android.content.Context;
import android.util.Log;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.ndsf.pocsecuritylib.PocSecurity;
import com.oplus.ocs.icdf.commonchannel.CommonChannel;
import com.oplus.ocs.icdf.e;
import com.oplus.ocs.icdf.model.PeerAgent;
import java.io.IOException;
import java.net.SocketException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class a extends com.oplus.ocs.icdf.commonchannel.c {
    private final Object a;
    private final Context b;
    private final int c;
    private final List<CommonChannel.ChannelListener> d;
    private volatile boolean e;
    private volatile boolean f;
    private volatile boolean g;
    private volatile boolean h;
    private d i;
    private b j;
    private Thread k;
    private CommonChannel.BytesListener l;
    private PocSecurity m;
    private int n;
    private int o;
    private int p;
    private boolean q;
    private byte[] r;
    private final byte[] s;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.ocs.icdf.commonchannel.netty.a$a, reason: collision with other inner class name */
    public class RunnableC0662a implements Runnable {
        public RunnableC0662a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x007b, code lost:
        
            android.util.Log.println(4, "ICDF.CommonChannelTransport", "ReceiveThread exit, peerAgent " + r6.a.getPeerAgent().getAgentId());
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() throws javax.crypto.BadPaddingException, javax.crypto.NoSuchPaddingException, javax.crypto.IllegalBlockSizeException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
            /*
                r6 = this;
                com.oplus.ocs.icdf.commonchannel.netty.a r0 = com.oplus.ocs.icdf.commonchannel.netty.a.this
                com.oplus.ocs.icdf.commonchannel.netty.d r0 = com.oplus.ocs.icdf.commonchannel.netty.a.a(r0)
                if (r0 == 0) goto Lc3
                r0 = 307200(0x4b000, float:4.30479E-40)
                byte[] r0 = new byte[r0]
                java.lang.String r1 = "ICDF.CommonChannelTransport"
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "ReceiveThread start, peerAgent "
                r2.<init>(r3)
                com.oplus.ocs.icdf.commonchannel.netty.a r3 = com.oplus.ocs.icdf.commonchannel.netty.a.this
                com.oplus.ocs.icdf.model.PeerAgent r3 = r3.getPeerAgent()
                java.lang.String r3 = r3.getAgentId()
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                r3 = 4
                android.util.Log.println(r3, r1, r2)
                com.oplus.ocs.icdf.commonchannel.netty.a r1 = com.oplus.ocs.icdf.commonchannel.netty.a.this
                java.lang.Object r1 = com.oplus.ocs.icdf.commonchannel.netty.a.b(r1)
                monitor-enter(r1)
            L32:
                com.oplus.ocs.icdf.commonchannel.netty.a r2 = com.oplus.ocs.icdf.commonchannel.netty.a.this     // Catch: java.lang.Throwable -> L53
                boolean r2 = com.oplus.ocs.icdf.commonchannel.netty.a.c(r2)     // Catch: java.lang.Throwable -> L53
                if (r2 != 0) goto L5a
                java.lang.String r2 = "ICDF.CommonChannelTransport"
                java.lang.String r4 = "ReceiveThread wait, BytesListener is null"
                r5 = 3
                android.util.Log.println(r5, r2, r4)     // Catch: java.lang.Throwable -> L53 java.lang.InterruptedException -> L55
                com.oplus.ocs.icdf.commonchannel.netty.a r2 = com.oplus.ocs.icdf.commonchannel.netty.a.this     // Catch: java.lang.Throwable -> L53 java.lang.InterruptedException -> L55
                java.lang.Object r2 = com.oplus.ocs.icdf.commonchannel.netty.a.b(r2)     // Catch: java.lang.Throwable -> L53 java.lang.InterruptedException -> L55
                r2.wait()     // Catch: java.lang.Throwable -> L53 java.lang.InterruptedException -> L55
                java.lang.String r2 = "ICDF.CommonChannelTransport"
                java.lang.String r4 = "ReceiveThread wake up"
                android.util.Log.println(r5, r2, r4)     // Catch: java.lang.Throwable -> L53 java.lang.InterruptedException -> L55
                goto L32
            L53:
                r6 = move-exception
                goto Lc1
            L55:
                r2 = move-exception
                r2.printStackTrace()     // Catch: java.lang.Throwable -> L53
                goto L32
            L5a:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L53
            L5b:
                com.oplus.ocs.icdf.commonchannel.netty.a r1 = com.oplus.ocs.icdf.commonchannel.netty.a.this
                com.oplus.ocs.icdf.commonchannel.netty.d r1 = com.oplus.ocs.icdf.commonchannel.netty.a.a(r1)
                if (r1 == 0) goto Lc3
                com.oplus.ocs.icdf.commonchannel.netty.a r1 = com.oplus.ocs.icdf.commonchannel.netty.a.this
                com.oplus.ocs.icdf.commonchannel.netty.d r1 = com.oplus.ocs.icdf.commonchannel.netty.a.a(r1)
                boolean r1 = r1.b()
                if (r1 == 0) goto Lc3
                com.oplus.ocs.icdf.commonchannel.netty.a r1 = com.oplus.ocs.icdf.commonchannel.netty.a.this     // Catch: java.io.IOException -> La2
                com.oplus.ocs.icdf.commonchannel.netty.d r1 = com.oplus.ocs.icdf.commonchannel.netty.a.a(r1)     // Catch: java.io.IOException -> La2
                int r1 = r1.a(r0)     // Catch: java.io.IOException -> La2
                if (r1 > 0) goto L9c
                java.lang.String r0 = "ICDF.CommonChannelTransport"
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.io.IOException -> La2
                r1.<init>()     // Catch: java.io.IOException -> La2
                java.lang.String r2 = "ReceiveThread exit, peerAgent "
                r1.append(r2)     // Catch: java.io.IOException -> La2
                com.oplus.ocs.icdf.commonchannel.netty.a r2 = com.oplus.ocs.icdf.commonchannel.netty.a.this     // Catch: java.io.IOException -> La2
                com.oplus.ocs.icdf.model.PeerAgent r2 = r2.getPeerAgent()     // Catch: java.io.IOException -> La2
                java.lang.String r2 = r2.getAgentId()     // Catch: java.io.IOException -> La2
                r1.append(r2)     // Catch: java.io.IOException -> La2
                java.lang.String r1 = r1.toString()     // Catch: java.io.IOException -> La2
                android.util.Log.println(r3, r0, r1)     // Catch: java.io.IOException -> La2
                goto Lc3
            L9c:
                com.oplus.ocs.icdf.commonchannel.netty.a r2 = com.oplus.ocs.icdf.commonchannel.netty.a.this     // Catch: java.io.IOException -> La2
                com.oplus.ocs.icdf.commonchannel.netty.a.a(r2, r0, r1)     // Catch: java.io.IOException -> La2
                goto L5b
            La2:
                java.lang.String r0 = "ICDF.CommonChannelTransport"
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "ReceiveThread exit caused by socket exception, peerAgent "
                r1.<init>(r2)
                com.oplus.ocs.icdf.commonchannel.netty.a r2 = com.oplus.ocs.icdf.commonchannel.netty.a.this
                com.oplus.ocs.icdf.model.PeerAgent r2 = r2.getPeerAgent()
                java.lang.String r2 = r2.getAgentId()
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r2 = 5
                android.util.Log.println(r2, r0, r1)
                goto Lc3
            Lc1:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L53
                throw r6
            Lc3:
                com.oplus.ocs.icdf.commonchannel.netty.a r6 = com.oplus.ocs.icdf.commonchannel.netty.a.this
                r6.close()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.ocs.icdf.commonchannel.netty.a.RunnableC0662a.run():void");
        }
    }

    public a(Context context, PeerAgent peerAgent, d dVar) {
        super(peerAgent);
        this.a = new Object();
        this.d = new ArrayList();
        this.e = false;
        this.f = false;
        this.g = true;
        this.h = false;
        this.m = null;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = false;
        this.r = null;
        this.s = new byte[4];
        com.oplus.ocs.icdf.utils.logging.a.c("ICDF.CommonChannelTransport", "CommonChannelTransport construct, peerAgent " + getPeerAgent().getAgentId());
        this.i = dVar;
        this.b = context;
        this.c = ((ActivityManager) context.getSystemService("activity")).getMemoryClass();
        this.j = new b();
        Thread thread = new Thread(this.j);
        this.k = thread;
        thread.start();
        this.f = true;
        new Thread(new RunnableC0662a()).start();
    }

    public static void a(a aVar, byte[] bArr, int i) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        aVar.getClass();
        int i2 = 0;
        while (i > 0) {
            int i3 = aVar.n;
            if (i + i3 + aVar.o <= 4) {
                System.arraycopy(bArr, i2, aVar.s, i3, i);
                aVar.n += i;
                return;
            }
            if (i3 < 4) {
                System.arraycopy(bArr, i2, aVar.s, i3, 4 - i3);
                int i4 = 4 - aVar.n;
                i2 += i4;
                i -= i4;
                aVar.n = 4;
            }
            if (aVar.n == 4 && aVar.o == 0) {
                byte[] bArr2 = aVar.s;
                int i5 = 0;
                for (int i6 = 0; i6 < 3; i6++) {
                    i5 += (bArr2[i6] & 255) << ((2 - i6) * 8);
                }
                aVar.p = i5;
                aVar.q = ((aVar.s[3] & FastPairConstants.GO_INTENT_NOT_SET) >> 7) == 1;
                aVar.r = new byte[i5];
            }
            int i7 = aVar.o;
            int i8 = i + i7;
            int i9 = aVar.p;
            byte[] bArr3 = aVar.r;
            if (i8 < i9) {
                System.arraycopy(bArr, i2, bArr3, i7, i);
                aVar.o += i;
                return;
            }
            System.arraycopy(bArr, i2, bArr3, i7, i9 - i7);
            int i10 = aVar.p - aVar.o;
            i -= i10;
            i2 += i10;
            aVar.o = 0;
            aVar.n = 0;
            byte[] bArrDoFinal = aVar.r;
            if (aVar.q) {
                PocSecurity pocSecurity = aVar.m;
                if (pocSecurity != null) {
                    try {
                        if (pocSecurity.mIv != null && pocSecurity.mKey != null) {
                            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                            cipher.init(2, pocSecurity.mKey, new GCMParameterSpec(128, pocSecurity.mIv));
                            bArrDoFinal = cipher.doFinal(bArrDoFinal);
                        }
                        PocSecurity.log.severe("decrypt mIv == null || mKey == null failed");
                    } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
                        e.printStackTrace();
                    }
                } else {
                    Log.println(6, "ICDF.CommonChannelTransport", "No security unit found!");
                }
                bArrDoFinal = null;
            }
            if (bArrDoFinal == null) {
                Log.println(6, "ICDF.CommonChannelTransport", "decrypt data failed");
            } else {
                aVar.l.onBytesReceived(bArrDoFinal);
            }
        }
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void close() {
        synchronized (this) {
            try {
                if (this.h) {
                    return;
                }
                this.h = true;
                Log.println(4, "ICDF.CommonChannelTransport", "close, peerAgent " + getPeerAgent().getAgentId());
                if (!this.g) {
                    this.g = true;
                    com.oplus.ocs.icdf.utils.c.a(this.b).a(true);
                }
                b bVar = this.j;
                if (bVar != null) {
                    bVar.a();
                    this.j = null;
                }
                Thread thread = this.k;
                if (thread != null) {
                    thread.interrupt();
                    this.k = null;
                }
                try {
                    d dVar = this.i;
                    if (dVar != null) {
                        dVar.a();
                        this.i = null;
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                Iterator<CommonChannel.ChannelListener> it = this.d.iterator();
                while (it.hasNext()) {
                    it.next().onClosed(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public int getProtocol() {
        return 1;
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public synchronized boolean isClosed() {
        return this.h;
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void sendBytes(byte[] bArr, boolean z) throws BadPaddingException, NoSuchPaddingException, InterruptedException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (!this.f) {
            Log.println(6, "ICDF.CommonChannelTransport", "sendBytes failed, channel closed. ");
            return;
        }
        if (bArr.length > 4194304) {
            Log.println(6, "ICDF.CommonChannelTransport", "sendBytes failed, data length too large, allowed max length 4194304");
            Path$$ExternalSyntheticBUOutline0.m("data length too large");
            return;
        }
        if (z) {
            PocSecurity pocSecurity = this.m;
            if (pocSecurity != null) {
                try {
                    if (pocSecurity.mIv != null && pocSecurity.mKey != null) {
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        cipher.init(1, pocSecurity.mKey, new GCMParameterSpec(128, pocSecurity.mIv));
                        bArr = cipher.doFinal(bArr);
                    }
                    PocSecurity.log.severe("encrypt mIv == null || mKey == null failed");
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
                    e.printStackTrace();
                }
            } else {
                Log.println(6, "ICDF.CommonChannelTransport", "No security unit found!");
            }
            bArr = null;
        }
        if (bArr == null) {
            Log.println(6, "ICDF.CommonChannelTransport", "sendBytes failed, encrypt data failed");
            return;
        }
        byte[] bArrA = a(bArr.length);
        byte[] bArr2 = new byte[bArr.length + 4];
        System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
        bArr2[bArrA.length] = (byte) (z ? 128 : 0);
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        this.j.a(bArr2);
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void setBytesListener(CommonChannel.BytesListener bytesListener) {
        if (bytesListener == null) {
            Log.println(6, "ICDF.CommonChannelTransport", "setBytesListener failed, listener is null.");
            return;
        }
        this.l = bytesListener;
        synchronized (this.a) {
            this.e = true;
            this.a.notifyAll();
        }
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void setChannelListener(CommonChannel.ChannelListener channelListener) {
        if (channelListener == null) {
            Log.println(6, "ICDF.CommonChannelTransport", "setChannelListener failed, listener is null.");
            return;
        }
        synchronized (this) {
            try {
                if (!this.h) {
                    this.d.add(channelListener);
                } else {
                    Log.println(5, "ICDF.CommonChannelTransport", "setChannelListener failed, channel already closed.");
                    channelListener.onClosed(1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public synchronized void setP2pPowerSave(boolean z) {
        getPeerAgent().getAgentId();
        if (this.g != z) {
            this.g = z;
            com.oplus.ocs.icdf.utils.c.a(this.b).a(z);
        }
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void setTcpIpTos(e eVar) throws SocketException {
        d dVar = this.i;
        if (dVar == null) {
            Log.println(5, "ICDF.CommonChannelTransport", "setTcpIpTos failed, transport closed");
        } else {
            dVar.a(eVar.a());
        }
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void setTcpNoDelay(boolean z) throws SocketException {
        d dVar = this.i;
        if (dVar == null) {
            Log.println(5, "ICDF.CommonChannelTransport", "setTcpNoDelay failed, transport closed");
        } else {
            dVar.a(z);
        }
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void sendBytes(int i, byte[] bArr, boolean z) throws BadPaddingException, NoSuchPaddingException, InterruptedException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        sendBytes(bArr, z);
    }

    @Override // com.oplus.ocs.icdf.commonchannel.c
    public void a(byte[] bArr) throws InterruptedException {
        if (!this.f) {
            Log.println(6, "ICDF.CommonChannelTransport", "sendBytes failed, channel closed. ");
            return;
        }
        if (bArr.length <= 4194308 && bArr.length > 4) {
            byte[] bArrA = a(bArr.length - 4);
            System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
            bArr[bArrA.length] = 0;
            this.j.a(bArr);
            return;
        }
        Log.println(6, "ICDF.CommonChannelTransport", "sendBytes failed, illegal data length");
        Path$$ExternalSyntheticBUOutline0.m("illegal data length");
    }

    public void a(PocSecurity pocSecurity) {
        this.m = pocSecurity;
    }

    public static int a(a aVar, byte[] bArr) {
        d dVar = aVar.i;
        if (dVar == null) {
            Log.println(5, "ICDF.CommonChannelTransport", "writes failed, transport closed");
            return 0;
        }
        try {
            return dVar.b(bArr);
        } catch (IOException e) {
            Log.println(6, "ICDF.CommonChannelTransport", " writes error!!!");
            e.printStackTrace();
            aVar.close();
            return 0;
        }
    }

    private byte[] a(int i) {
        return new byte[]{(byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class b implements Runnable {
        private final long a;
        private final long b;
        private final Object c;
        private final BlockingQueue<byte[]> d;
        private volatile long e;
        private volatile boolean f;

        public b() {
            long j = (a.this.c * 4) / 5;
            this.a = j;
            this.b = j / 2;
            this.c = new Object();
            this.d = new LinkedBlockingQueue(256);
            this.e = 0L;
            this.f = false;
        }

        public int a(byte[] bArr) throws InterruptedException {
            long j = (Runtime.getRuntime().totalMemory() / 1024) / 1024;
            for (int i = 0; i < 3 && j >= this.a; i++) {
                synchronized (this.c) {
                    try {
                        try {
                            Log.println(3, "ICDF.CommonChannelTransport", "SendThread.write() wait: curMem = " + j + ", curLen = " + this.e + ", blockNum = " + i);
                            this.f = true;
                            long j2 = this.e;
                            Object obj = this.c;
                            if (j2 < 52428800) {
                                obj.wait(1000L);
                            } else {
                                obj.wait((((this.e / 50) / 1024) / 1024) * 1000);
                            }
                            this.f = false;
                            Log.println(3, "ICDF.CommonChannelTransport", "sendThread.write() wake up: curLen = " + this.e);
                        } catch (InterruptedException e) {
                            Log.println(6, "ICDF.CommonChannelTransport", "SendThread.write() wait exception: " + e);
                            e.printStackTrace();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                System.gc();
                System.runFinalization();
                j = (Runtime.getRuntime().totalMemory() / 1024) / 1024;
                Log.println(3, "ICDF.CommonChannelTransport", PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(j, "Explicitly run GC, curMEM = ", "M"));
            }
            try {
                this.d.put(bArr);
                synchronized (this.c) {
                    this.e += bArr.length;
                }
                return bArr.length;
            } catch (InterruptedException e2) {
                Log.println(6, "ICDF.CommonChannelTransport", "Write failed." + Log.getStackTraceString(e2));
                return 0;
            }
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            Log.println(4, "ICDF.CommonChannelTransport", "SendThread start, peerAgent " + a.this.getPeerAgent().getAgentId());
            while (a.this.f) {
                try {
                    byte[] bArrTake = this.d.take();
                    a.a(a.this, bArrTake);
                    int length = bArrTake.length;
                    synchronized (this.c) {
                        try {
                            this.e -= length;
                            if (this.f && ((Runtime.getRuntime().totalMemory() / 1024) / 1024 <= this.b || this.d.size() == 0)) {
                                this.c.notifyAll();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (InterruptedException unused) {
                    Log.println(6, "ICDF.CommonChannelTransport", "SendThread interrupted.");
                }
            }
            Log.println(4, "ICDF.CommonChannelTransport", "SendThread exit, peerAgent " + a.this.getPeerAgent().getAgentId());
        }

        public void a() {
            a.this.f = false;
            this.d.clear();
        }
    }
}
