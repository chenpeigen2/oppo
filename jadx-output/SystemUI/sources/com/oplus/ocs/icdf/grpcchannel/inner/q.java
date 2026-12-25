package com.oplus.ocs.icdf.grpcchannel.inner;

import android.os.ParcelFileDescriptor;
import android.util.ArrayMap;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import androidx.core.view.DisplayShapeCompat$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.heytap.accessory.bean.UnSupportException;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.ocs.icdf.BaseAgent$$ExternalSyntheticOutline0;
import com.oplus.ocs.icdf.commonchannel.CommonChannel;
import com.oplus.ocs.icdf.grpcchannel.inner.c;
import com.oplus.ocs.icdf.model.PeerAgent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class q {
    private final Map<String, p> a = new ConcurrentHashMap();
    private final b b;
    private final a c;
    private final PeerAgent d;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface c {
        void a(int i);

        void a(byte[] bArr, int i);
    }

    public q(CommonChannel commonChannel) {
        this.b = new b(commonChannel);
        this.c = new a(commonChannel);
        this.d = commonChannel.getPeerAgent();
    }

    public void a(byte[] bArr, int i) {
        int i2;
        boolean z;
        Log.println(4, "ICDF.TransportAdapter", "sync rpc method configs from consumer");
        c.a aVar = new c.a(i);
        int iD = com.oplus.ocs.icdf.grpcchannel.inner.c.d(bArr, aVar);
        if (iD <= 0) {
            Log.println(6, "ICDF.TransportAdapter", "invalid rpc method number");
            return;
        }
        for (int i3 = 0; i3 < iD; i3++) {
            byte[] bArrC = com.oplus.ocs.icdf.grpcchannel.inner.c.c(bArr, aVar);
            if (bArrC == null) {
                Log.println(6, "ICDF.TransportAdapter", "invalid rpc name");
                return;
            }
            String str = new String(bArrC, StandardCharsets.UTF_8);
            short sE = com.oplus.ocs.icdf.grpcchannel.inner.c.e(bArr, aVar);
            if (sE == -1) {
                Log.println(6, "ICDF.TransportAdapter", "invalid rpc type");
                return;
            }
            short sE2 = com.oplus.ocs.icdf.grpcchannel.inner.c.e(bArr, aVar);
            if (sE2 == -1) {
                Log.println(6, "ICDF.TransportAdapter", "invalid rpc channel");
                return;
            }
            int iD2 = com.oplus.ocs.icdf.grpcchannel.inner.c.d(bArr, aVar);
            if (iD2 == -1) {
                Log.println(6, "ICDF.TransportAdapter", "invalid rpc optMask");
                return;
            }
            if ((iD2 & 1) != 0) {
                i2 = iD2;
                z = true;
            } else {
                i2 = iD2;
                z = false;
            }
            boolean z2 = (i2 & 2) != 0;
            if (com.oplus.ocs.icdf.grpcchannel.inner.c.d(bArr, aVar) == -1) {
                Log.println(6, "ICDF.TransportAdapter", "invalid rpc reserved");
                return;
            }
            this.a.put(str, new p(str, sE, sE2, z, z2));
            StringBuilder sb = new StringBuilder("cfg rpc method ");
            sb.append(str);
            DisplayShapeCompat$$ExternalSyntheticOutline0.m(sE, sE2, ",type ", ",channelId ", sb);
            sb.append(",compress ");
            sb.append(z);
            sb.append(",encrypt ");
            sb.append(z2);
            Log.println(4, "ICDF.TransportAdapter", sb.toString());
        }
    }

    public void b() {
        Log.println(3, "ICDF.TransportAdapter", "stop " + this.d.getAgentId());
        this.c.a();
        this.b.a();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class b {
        private final CommonChannel c;
        private final String d;
        private final Map<String, d> a = new ArrayMap();
        private final AtomicInteger b = new AtomicInteger(0);
        private boolean e = false;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class a implements CommonChannel.StreamListener {
            final /* synthetic */ c a;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.ocs.icdf.grpcchannel.inner.q$b$a$a, reason: collision with other inner class name */
            class RunnableC0671a implements Runnable {
                final /* synthetic */ InputStream a;

                public RunnableC0671a(InputStream inputStream) {
                    this.a = inputStream;
                }

                @Override // java.lang.Runnable
                public void run() throws IOException {
                    a aVar = a.this;
                    b.a(b.this, this.a, aVar.a);
                }
            }

            public a(c cVar) {
                this.a = cVar;
            }

            @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel.StreamListener
            public void onRequest(PeerAgent peerAgent, int i) {
                String agentId = peerAgent.getAgentId();
                Log.println(4, "ICDF.StreamTransfer", KeyguardLogger$$ExternalSyntheticOutline0.m("onTransferRequested, peerAgent: ", agentId, ", transId: ", i));
                if (q.this.b == null) {
                    Log.println(6, "ICDF.StreamTransfer", "streamTransfer obj is null, ignore");
                } else if (agentId != null && agentId.equals(b.this.d)) {
                    b.this.c.receiveStream(i);
                } else {
                    Log.println(6, "ICDF.StreamTransfer", "nobody listening socket event, reject transfer request");
                    b.this.c.rejectStream(i);
                }
            }

            @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel.StreamListener
            public void onStreamReceived(InputStream inputStream) {
                new Thread(new RunnableC0671a(inputStream)).start();
            }

            @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel.StreamListener
            public void onTransportCanceled(int i, int i2) {
                if (i2 == 0) {
                    BaseAgent$$ExternalSyntheticOutline0.m(i, 4, "onCancelAllCompleted, transId: ", "ICDF.StreamTransfer");
                } else {
                    Log.println(6, "ICDF.StreamTransfer", TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "stream trans cancel all error, transId: ", ", err: "));
                }
                b.a(b.this, i);
            }

            @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel.StreamListener
            public void onTransportCompleted(int i, int i2) {
                if (i2 == 0) {
                    BaseAgent$$ExternalSyntheticOutline0.m(i, 4, "onTransferCompleted, transaction id: ", "ICDF.StreamTransfer");
                } else {
                    Log.println(6, "ICDF.StreamTransfer", TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "stream trans error, transaction id: ", ", err: "));
                }
                b.a(b.this, i);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.ocs.icdf.grpcchannel.inner.q$b$b, reason: collision with other inner class name */
        class C0672b implements CommonChannel.ChannelListener {
            public C0672b() {
            }

            @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel.ChannelListener
            public void onClosed(int i) {
                BaseAgent$$ExternalSyntheticOutline0.m(i, 4, "onClosed, reason ", "ICDF.StreamTransfer");
                b.this.a();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class c implements BiConsumer<String, d> {
            public c(b bVar) {
            }

            @Override // java.util.function.BiConsumer
            public void accept(String str, d dVar) throws IOException {
                dVar.a();
            }
        }

        public b(CommonChannel commonChannel) {
            this.c = commonChannel;
            this.d = commonChannel.getPeerAgent().getAgentId();
        }

        public boolean a(int i, byte[] bArr, int i2) throws IOException {
            int iSendStream;
            if (bArr == null || bArr.length == 0) {
                Log.println(6, "ICDF.StreamTransfer", "write failed, invalid args");
                return false;
            }
            String agentId = this.c.getPeerAgent().getAgentId();
            String strM = PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(i, agentId, "_");
            synchronized (this) {
                try {
                    if (!this.e) {
                        Log.println(5, "ICDF.StreamTransfer", "refuse to send stream message on ".concat(strM));
                        return false;
                    }
                    d dVar = this.a.get(strM);
                    if (dVar == null) {
                        Log.println(4, "ICDF.StreamTransfer", "stream start to peerAgent " + agentId + ", streamId " + i + ", stage " + i2);
                        dVar = new d(this, i);
                        try {
                            iSendStream = this.c.sendStream(dVar.d);
                        } catch (UnSupportException e) {
                            Log.println(6, "ICDF.StreamTransfer", "streamTransfer.send exception: " + e);
                            iSendStream = -1;
                        }
                        if (-1 == iSendStream) {
                            Log.println(6, "ICDF.StreamTransfer", "send stream data failed");
                            dVar.a();
                            return false;
                        }
                        Log.println(4, "ICDF.StreamTransfer", "stream transaction id " + iSendStream);
                        dVar.a(iSendStream);
                        this.a.put(strM, dVar);
                    }
                    if (dVar.a(bArr)) {
                        if (2 != i2) {
                            return true;
                        }
                        dVar.b();
                        return true;
                    }
                    Log.println(6, "ICDF.StreamTransfer", KeyguardLogger$$ExternalSyntheticOutline0.m("write data failed, peerAgent ", agentId, ", streamId ", i));
                    dVar.a();
                    synchronized (this) {
                        this.a.remove(strM);
                    }
                    return false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class d {
            private final int a;
            private int b;
            private OutputStream c;
            private InputStream d;

            public d(b bVar, int i) throws IOException {
                com.oplus.ocs.icdf.utils.logging.a.c("ICDF.StreamParcel", "StreamParcel construct, streamId " + i);
                try {
                    ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
                    this.d = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptorArrCreatePipe[0]);
                    this.c = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptorArrCreatePipe[1]);
                    this.a = i;
                } catch (IOException e) {
                    com.oplus.ocs.icdf.utils.logging.a.b("ICDF.StreamParcel", "new StreamParcel exception: " + e);
                    Path$$ExternalSyntheticBUOutline0.m("new StreamParcel failed");
                    throw null;
                }
            }

            public boolean a(byte[] bArr) throws IOException {
                OutputStream outputStream = this.c;
                if (outputStream == null) {
                    Log.println(6, "ICDF.StreamParcel", "outputStream is null");
                    return false;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    outputStream.write(bArr, 0, bArr.length);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (jCurrentTimeMillis2 < 3000) {
                        return true;
                    }
                    Log.println(5, "ICDF.StreamParcel", PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(jCurrentTimeMillis2, "outputStream write blocked ", "(ms)"));
                    return true;
                } catch (IOException e) {
                    Log.println(6, "ICDF.StreamParcel", "outputStream write exception: " + e);
                    return false;
                }
            }

            public void b() throws IOException {
                OutputStream outputStream = this.c;
                if (outputStream != null) {
                    try {
                        Log.println(4, "ICDF.StreamParcel", "write done, streamId " + this.a);
                        outputStream.flush();
                        outputStream.close();
                        this.c = null;
                    } catch (IOException e) {
                        Log.println(6, "ICDF.StreamParcel", "outputStream flush/close exception: " + e);
                    }
                }
            }

            public void a() throws IOException {
                Log.println(4, "ICDF.StreamParcel", "StreamParcel close, streamId " + this.a);
                OutputStream outputStream = this.c;
                InputStream inputStream = this.d;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                        this.d = null;
                    } catch (IOException e) {
                        Log.println(6, "ICDF.StreamParcel", "Input/Output Stream close exception: " + e);
                        return;
                    }
                }
                if (outputStream != null) {
                    outputStream.close();
                    this.c = null;
                }
            }

            public void a(int i) {
                this.b = i;
            }
        }

        public void a(c cVar) {
            Log.println(4, "ICDF.StreamTransfer", "start, peerAgentId " + this.d);
            synchronized (this) {
                this.e = true;
            }
            this.c.setStreamListener(new a(cVar));
            this.c.setChannelListener(new C0672b());
        }

        public synchronized void a() {
            if (!this.e) {
                Log.println(4, "ICDF.StreamTransfer", "already stopped");
                return;
            }
            this.e = false;
            Log.println(4, "ICDF.StreamTransfer", "stop, peerAgentId " + this.d);
            this.a.forEach(new c(this));
            this.a.clear();
        }

        public void a(int i) {
            synchronized (this) {
                try {
                    d dVar = this.a.get(this.c.getPeerAgent().getAgentId() + "_" + i);
                    if (dVar != null) {
                        dVar.b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public static void a(b bVar, int i) {
            synchronized (bVar) {
                try {
                    Iterator<Map.Entry<String, d>> it = bVar.a.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<String, d> next = it.next();
                        if (i == next.getValue().b) {
                            next.getValue().a();
                            it.remove();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public static void a(b bVar, InputStream inputStream, c cVar) throws IOException {
            int i;
            bVar.getClass();
            Log.println(4, "ICDF.StreamTransfer", "start process inputStream from " + bVar.d + ", curSize " + bVar.b.addAndGet(1));
            int i2 = 0;
            while (true) {
                byte[] bArrA = bVar.a(inputStream, 8);
                if (bArrA != null) {
                    i2 += 8;
                    int i3 = ((bArrA[0] & FastPairConstants.GO_INTENT_NOT_SET) << 24) + ((bArrA[1] & FastPairConstants.GO_INTENT_NOT_SET) << 16) + ((bArrA[2] & FastPairConstants.GO_INTENT_NOT_SET) << 8) + (bArrA[3] & FastPairConstants.GO_INTENT_NOT_SET);
                    if (1229145158 != i3) {
                        Log.println(6, "ICDF.StreamTransfer", "invalid msg header flag " + i3 + " stop receive");
                        break;
                    }
                    i = ((bArrA[4] & FastPairConstants.GO_INTENT_NOT_SET) << 24) + ((bArrA[5] & FastPairConstants.GO_INTENT_NOT_SET) << 16) + ((bArrA[6] & FastPairConstants.GO_INTENT_NOT_SET) << 8) + (bArrA[7] & FastPairConstants.GO_INTENT_NOT_SET);
                    if (i <= 0 || i > 4195328) {
                        break;
                    }
                    byte[] bArrA2 = bVar.a(inputStream, i);
                    if (bArrA2 != null) {
                        i2 += i;
                        cVar.a(bArrA2, 0);
                    }
                }
            }
            Log.println(6, "ICDF.StreamTransfer", "invalid msg len " + i + " stop receive");
            try {
                inputStream.close();
            } catch (IOException e) {
                Log.println(6, "ICDF.StreamTransfer", "close input stream exception: " + e);
            }
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "receive complete, totalLen ", ", curSize ");
            sbM.append(bVar.b.addAndGet(-1));
            Log.println(4, "ICDF.StreamTransfer", sbM.toString());
        }

        private byte[] a(InputStream inputStream, int i) throws IOException {
            byte[] bArr = new byte[i];
            int i2 = 0;
            do {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    int i3 = inputStream.read(bArr, i2, i - i2);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (jCurrentTimeMillis2 >= 3000) {
                        Log.println(5, "ICDF.StreamTransfer", PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(jCurrentTimeMillis2, "inputStream.read blocked ", "(ms)"));
                    }
                    if (-1 == i3) {
                        Log.println(4, "ICDF.StreamTransfer", "inputStream read end");
                        return null;
                    }
                    i2 += i3;
                } catch (IOException e) {
                    Log.println(6, "ICDF.StreamTransfer", "inputStream read error: " + e);
                    return null;
                }
            } while (i2 < i);
            return bArr;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a {
        private final o a = new o();
        private final CommonChannel b;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.ocs.icdf.grpcchannel.inner.q$a$a, reason: collision with other inner class name */
        class C0670a implements CommonChannel.BytesListener {
            final /* synthetic */ c a;

            public C0670a(c cVar) {
                this.a = cVar;
            }

            @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel.BytesListener
            public void onBytesReceived(byte[] bArr) {
                if (a.this.b.getProtocol() == 1) {
                    this.a.a(bArr, 8);
                    return;
                }
                byte[] bArrA = a.this.a.a(bArr);
                if (bArrA != null) {
                    this.a.a(bArrA, 8);
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class b implements CommonChannel.ChannelListener {
            final /* synthetic */ c a;

            public b(a aVar, c cVar) {
                this.a = cVar;
            }

            @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel.ChannelListener
            public void onClosed(int i) {
                BaseAgent$$ExternalSyntheticOutline0.m(i, 4, "onClosed, reason ", "ICDF.BytesTransfer");
                this.a.a(i);
            }
        }

        public a(CommonChannel commonChannel) {
            this.b = commonChannel;
        }

        public static boolean a(a aVar, int i, h hVar, boolean z) throws IOException {
            if (aVar.b.getProtocol() != 1) {
                byte[] bArrA = hVar.a(false);
                if (bArrA.length <= 64888) {
                    try {
                        aVar.b.sendBytes(i, bArrA, z);
                    } catch (UnSupportException e) {
                        e.printStackTrace();
                    }
                } else {
                    int length = bArrA.length;
                    int i2 = 0;
                    do {
                        int i3 = length >= 64888 ? 64888 : length;
                        byte[] bArr = new byte[i3];
                        System.arraycopy(bArrA, i2, bArr, 0, i3);
                        i2 += i3;
                        length -= i3;
                        try {
                            aVar.b.sendBytes(i, bArr, z);
                        } catch (UnSupportException e2) {
                            e2.printStackTrace();
                        }
                    } while (length != 0);
                }
            } else if (z) {
                aVar.b.sendBytes(hVar.a(false), z);
            } else {
                ((com.oplus.ocs.icdf.commonchannel.c) aVar.b).a(hVar.a(true));
            }
            return true;
        }

        public void a(c cVar) {
            this.b.setBytesListener(new C0670a(cVar));
            this.b.setChannelListener(new b(this, cVar));
            Log.println(3, "ICDF.BytesTransfer", "start " + q.this.d.getAgentId());
        }

        public void a() {
            Log.println(3, "ICDF.BytesTransfer", "stop " + q.this.d.getAgentId());
            this.b.close();
        }
    }

    public PeerAgent a() {
        return this.d;
    }

    public void a(c cVar) {
        if (cVar == null) {
            Log.println(6, "ICDF.TransportAdapter", "start failed, listener is null");
            return;
        }
        this.c.a(cVar);
        this.b.a(cVar);
        Log.println(3, "ICDF.TransportAdapter", "start " + this.d.getAgentId());
    }

    public boolean a(h hVar) throws IOException {
        int i;
        int i2;
        boolean z;
        p pVar = this.a.get(hVar.a());
        if (pVar != null) {
            i2 = pVar.b;
            i = pVar.c;
            z = pVar.e;
        } else {
            i = -1;
            i2 = 1;
            z = false;
        }
        if (i2 == 2) {
            return this.b.a(hVar.c(), hVar.a(false), hVar.b());
        }
        a.a(this.c, i, hVar, z);
        return true;
    }

    public void a(int i) {
        this.b.a(i);
    }

    public void a(Map<String, p> map) {
        if (map.size() == 0) {
            return;
        }
        this.a.putAll(map);
    }
}
