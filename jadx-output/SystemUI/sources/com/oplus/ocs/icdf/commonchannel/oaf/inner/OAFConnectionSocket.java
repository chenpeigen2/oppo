package com.oplus.ocs.icdf.commonchannel.oaf.inner;

import android.util.Log;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import com.heytap.accessory.BaseSocket;
import com.heytap.accessory.bean.PeerAgent;
import com.oplus.ocs.icdf.commonchannel.oaf.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OAFConnectionSocket extends BaseSocket {
    private final List<b> a;
    private final Object b;
    private i.e c;
    private ScheduledFuture<?> d;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OAFConnectionSocket.this.close();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface b {
        void a(PeerAgent peerAgent, int i);
    }

    public OAFConnectionSocket() {
        super(OAFConnectionSocket.class.getName());
        this.a = new ArrayList();
        this.b = new Object();
    }

    public void a(int i) {
        if (!isConnected()) {
            Log.println(3, "ICDF.OAFConnectionSocket", "oaf socket already closed");
            return;
        }
        synchronized (this.b) {
            Log.println(3, "ICDF.OAFConnectionSocket", "close oaf socket after " + i + "ms");
            this.d = ((ScheduledThreadPoolExecutor) com.oplus.ocs.icdf.utils.a.a).schedule(new a(), (long) i, TimeUnit.MILLISECONDS);
        }
    }

    @Override // com.heytap.accessory.BaseSocket
    public void onError(int i, String str, int i2) {
        Log.println(6, "ICDF.OAFConnectionSocket", "connection " + getConnectionId() + " error: " + i2);
    }

    @Override // com.heytap.accessory.BaseSocket
    public void onReceive(long j, int i, byte[] bArr) {
        i.e eVar = this.c;
        if (eVar != null) {
            eVar.a(bArr);
        }
    }

    @Override // com.heytap.accessory.BaseSocket
    public void onServiceConnectionLost(long j, int i) {
        Log.println(5, "ICDF.OAFConnectionSocket", "connection " + j + " losted, reason " + i);
        synchronized (this.b) {
            try {
                ScheduledFuture<?> scheduledFuture = this.d;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    this.d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator<b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(getConnectedPeerAgent(), i);
        }
        Log.println(3, "ICDF.OAFConnectionSocket", PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(j, "connection ", " losted, notification finished"));
    }

    public void a(i.e eVar) {
        this.c = eVar;
    }

    public void a(b bVar) {
        if (bVar == null) {
            Log.println(6, "ICDF.OAFConnectionSocket", "setConnectionEventCb failed listener is null");
        } else {
            this.a.add(bVar);
        }
    }
}
