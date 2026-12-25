package com.oplus.ocs.icdf.commonchannel.oaf;

import android.util.Log;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.heytap.accessory.bean.PeerAgent;
import com.oplus.ocs.icdf.BaseAgent$$ExternalSyntheticOutline0;
import com.oplus.ocs.icdf.commonchannel.CommonChannel;
import com.oplus.ocs.icdf.commonchannel.oaf.inner.OAFConnectionSocket;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class i extends com.oplus.ocs.icdf.commonchannel.c {
    private final com.oplus.ocs.icdf.commonchannel.oaf.inner.a a;
    private final com.oplus.ocs.icdf.d b;
    private final OAFConnectionSocket c;
    private final String d;
    private CommonChannel.StreamListener e;
    private CommonChannel.BytesListener f;
    private d g;
    private int h;
    private com.oplus.ocs.icdf.commonchannel.c i;
    private List<CommonChannel.ChannelListener> j;
    private ConcurrentHashMap<Integer, Long> k;
    private volatile boolean l;
    private volatile boolean m;
    private volatile boolean n;
    private volatile com.oplus.ocs.icdf.e o;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a implements e {
        public a() {
        }

        @Override // com.oplus.ocs.icdf.commonchannel.oaf.i.e
        public void a(byte[] bArr) {
            String unused = i.this.d;
            int length = bArr.length;
            if (i.this.g != null ? i.this.g.onBytesReceived(bArr) : false) {
                return;
            }
            if (i.this.f != null) {
                i.this.f.onBytesReceived(bArr);
            } else {
                Log.println(6, "ICDF.OafCommonChannelTransport", "bytesListener is null");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class b implements OAFConnectionSocket.b {
        public b() {
        }

        @Override // com.oplus.ocs.icdf.commonchannel.oaf.inner.OAFConnectionSocket.b
        public void a(PeerAgent peerAgent, int i) {
            i.this.a(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface d {
        boolean onBytesReceived(byte[] bArr);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface e {
        void a(byte[] bArr);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface f {
        void a(InputStream inputStream);

        void a(String str, long j, int i);

        void onTransportCanceled(int i, int i2);

        void onTransportCompleted(int i, int i2);
    }

    public i(com.oplus.ocs.icdf.model.a aVar, OAFConnectionSocket oAFConnectionSocket, com.oplus.ocs.icdf.commonchannel.oaf.inner.a aVar2, int i, com.oplus.ocs.icdf.d dVar) {
        super(aVar);
        this.j = new ArrayList();
        new ConcurrentHashMap();
        this.k = new ConcurrentHashMap<>();
        this.l = false;
        this.m = false;
        this.n = true;
        this.o = com.oplus.ocs.icdf.e.BEST_EFFORT;
        this.b = dVar;
        this.c = oAFConnectionSocket;
        this.h = i;
        this.a = aVar2;
        this.d = aVar.getAgentId();
        oAFConnectionSocket.a(new a());
        oAFConnectionSocket.a(new b());
        aVar2.a(getPeerAgent().getAgentId(), new c(aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        ArrayList arrayList;
        String agentId = getPeerAgent().getAgentId();
        synchronized (this) {
            try {
                if (this.l) {
                    Log.println(4, "ICDF.OafCommonChannelTransport", "already closed, peerAgent " + agentId);
                    return;
                }
                this.l = true;
                Log.println(4, "ICDF.OafCommonChannelTransport", "close, peerAgent " + agentId + ", notify listeners " + this.j.size());
                if (this.j.size() > 0) {
                    arrayList = new ArrayList(this.j);
                    this.j.clear();
                } else {
                    arrayList = null;
                }
                com.oplus.ocs.icdf.commonchannel.c cVar = this.i;
                if (cVar != null) {
                    cVar.close();
                    this.i = null;
                }
                this.c.close();
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((CommonChannel.ChannelListener) obj).onClosed(i);
                    }
                }
                this.b.a((com.oplus.ocs.icdf.model.a) getPeerAgent());
                this.a.b(agentId);
                Log.println(3, "ICDF.OafCommonChannelTransport", "close finished, peerAgent " + agentId);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void cancelAllStreamTransport() {
        this.a.a();
        this.k.clear();
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void cancelStreamTransport(int i) throws JSONException {
        this.a.a(this.k.get(Integer.valueOf(i)).longValue(), i);
        this.k.remove(Integer.valueOf(i));
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void close() {
        a(0);
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public int getProtocol() {
        com.oplus.ocs.icdf.commonchannel.c cVar = this.i;
        if (cVar != null) {
            return cVar.getProtocol();
        }
        return 0;
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public synchronized boolean isClosed() {
        return this.l;
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void receiveStream(int i) {
        this.a.b(this.k.get(Integer.valueOf(i)).longValue(), i);
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void rejectStream(int i) {
        this.a.c(this.k.get(Integer.valueOf(i)).longValue(), i);
        this.k.remove(Integer.valueOf(i));
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void sendBytes(int i, byte[] bArr, boolean z) throws Throwable {
        com.oplus.ocs.icdf.commonchannel.c cVar = this.i;
        if (cVar != null) {
            cVar.sendBytes(bArr, z);
            return;
        }
        OAFConnectionSocket oAFConnectionSocket = this.c;
        if (oAFConnectionSocket == null) {
            Log.println(6, "ICDF.OafCommonChannelTransport", "send Bytes through OAF failed. ");
            return;
        }
        int length = bArr.length;
        if (i == -1) {
            i = this.h;
        }
        try {
            if (z) {
                oAFConnectionSocket.secureSend(i, bArr);
            } else {
                oAFConnectionSocket.send(i, bArr);
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public int sendStream(InputStream inputStream) {
        int iA = this.a.a(((com.oplus.ocs.icdf.model.a) getPeerAgent()).a(), inputStream);
        BaseAgent$$ExternalSyntheticOutline0.m(iA, 3, "streamTransaction id = ", "ICDF.OafCommonChannelTransport");
        return iA;
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void setBytesListener(CommonChannel.BytesListener bytesListener) {
        com.oplus.ocs.icdf.commonchannel.c cVar = this.i;
        if (cVar != null) {
            cVar.setBytesListener(bytesListener);
        } else {
            this.f = bytesListener;
        }
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public synchronized void setChannelListener(CommonChannel.ChannelListener channelListener) {
        if (channelListener == null) {
            Log.println(6, "ICDF.OafCommonChannelTransport", "setChannelListener failed, listener is null.");
        } else if (!this.l) {
            this.j.add(channelListener);
        } else {
            Log.println(5, "ICDF.OafCommonChannelTransport", "setChannelListener failed, channel already closed.");
            channelListener.onClosed(1);
        }
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void setP2pPowerSave(boolean z) {
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("setP2pPowerSave ", ", peerAgent ", z);
        sbM.append(getPeerAgent().getAgentId());
        Log.println(4, "ICDF.OafCommonChannelTransport", sbM.toString());
        this.n = z;
        com.oplus.ocs.icdf.commonchannel.c cVar = this.i;
        if (cVar != null) {
            cVar.setP2pPowerSave(z);
        }
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void setStreamListener(CommonChannel.StreamListener streamListener) {
        Log.println(4, "ICDF.OafCommonChannelTransport", "setStreamListener");
        this.e = streamListener;
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void setTcpIpTos(com.oplus.ocs.icdf.e eVar) {
        Log.println(4, "ICDF.OafCommonChannelTransport", "setTcpIpTos " + eVar.toString() + ", peerAgent " + getPeerAgent().getAgentId());
        this.o = eVar;
        com.oplus.ocs.icdf.commonchannel.c cVar = this.i;
        if (cVar != null) {
            cVar.setTcpIpTos(eVar);
        }
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void setTcpNoDelay(boolean z) {
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("setTcpNoDelay ", ", peerAgent ", z);
        sbM.append(getPeerAgent().getAgentId());
        Log.println(4, "ICDF.OafCommonChannelTransport", sbM.toString());
        this.m = z;
        com.oplus.ocs.icdf.commonchannel.c cVar = this.i;
        if (cVar != null) {
            cVar.setTcpNoDelay(z);
        }
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public int sendStream(FileDescriptor fileDescriptor) {
        int iA = this.a.a(((com.oplus.ocs.icdf.model.a) getPeerAgent()).a(), fileDescriptor);
        BaseAgent$$ExternalSyntheticOutline0.m(iA, 3, "streamTransaction id = ", "ICDF.OafCommonChannelTransport");
        return iA;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class c implements f {
        final /* synthetic */ com.oplus.ocs.icdf.model.a a;

        public c(com.oplus.ocs.icdf.model.a aVar) {
            this.a = aVar;
        }

        @Override // com.oplus.ocs.icdf.commonchannel.oaf.i.f
        public void a(String str, long j, int i) {
            i.this.k.put(Integer.valueOf(i), Long.valueOf(j));
            i.this.e.onRequest(this.a, i);
        }

        @Override // com.oplus.ocs.icdf.commonchannel.oaf.i.f
        public void onTransportCanceled(int i, int i2) {
            i.this.e.onTransportCanceled(i, i2);
        }

        @Override // com.oplus.ocs.icdf.commonchannel.oaf.i.f
        public void onTransportCompleted(int i, int i2) {
            i.this.e.onTransportCompleted(i, i2);
        }

        @Override // com.oplus.ocs.icdf.commonchannel.oaf.i.f
        public void a(InputStream inputStream) {
            if (i.this.e != null) {
                i.this.e.onStreamReceived(inputStream);
            }
        }
    }

    @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel
    public void sendBytes(byte[] bArr, boolean z) throws Throwable {
        com.oplus.ocs.icdf.commonchannel.c cVar = this.i;
        if (cVar != null) {
            cVar.sendBytes(bArr, z);
            return;
        }
        OAFConnectionSocket oAFConnectionSocket = this.c;
        if (oAFConnectionSocket != null) {
            int length = bArr.length;
            try {
                if (z) {
                    oAFConnectionSocket.secureSend(this.h, bArr);
                    return;
                } else {
                    oAFConnectionSocket.send(this.h, bArr);
                    return;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                return;
            }
        }
        Log.println(5, "ICDF.OafCommonChannelTransport", "send Bytes failed. ");
    }

    public void a(d dVar) {
        Log.println(4, "ICDF.OafCommonChannelTransport", "setBytesListenerFrwk " + dVar);
        this.g = dVar;
    }

    public synchronized void a(com.oplus.ocs.icdf.commonchannel.c cVar) {
        Log.println(4, "ICDF.OafCommonChannelTransport", "setPreferedChannel " + cVar);
        if (cVar == null) {
            this.i = null;
            return;
        }
        if (this.l) {
            cVar.close();
            return;
        }
        this.i = cVar;
        cVar.setTcpIpTos(this.o);
        this.i.setP2pPowerSave(this.n);
        if (this.m) {
            this.i.setTcpNoDelay(true);
        }
        CommonChannel.BytesListener bytesListener = this.f;
        if (bytesListener != null) {
            this.i.setBytesListener(bytesListener);
        }
    }

    public void a(byte[] bArr, boolean z) throws Throwable {
        OAFConnectionSocket oAFConnectionSocket = this.c;
        if (oAFConnectionSocket != null) {
            int i = this.h;
            try {
                if (z) {
                    oAFConnectionSocket.secureSend(i, bArr);
                    return;
                } else {
                    oAFConnectionSocket.send(i, bArr);
                    return;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                return;
            }
        }
        Log.println(6, "ICDF.OafCommonChannelTransport", "send Bytes through OAF failed. ");
    }

    @Override // com.oplus.ocs.icdf.commonchannel.c
    public void a(byte[] bArr) {
        com.oplus.ocs.icdf.commonchannel.c cVar = this.i;
        if (cVar == null) {
            Log.println(6, "ICDF.OafCommonChannelTransport", "efficientSendBytes failed.");
        } else {
            cVar.a(bArr);
        }
    }
}
