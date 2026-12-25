package com.oplus.ocs.icdf.commonchannel.oaf.inner;

import android.util.ArrayMap;
import android.util.Log;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.heytap.accessory.BaseAgent;
import com.heytap.accessory.BaseJobAgent;
import com.heytap.accessory.bean.PeerAgent;
import com.heytap.accessory.bean.SdkUnsupportedException;
import com.heytap.accessory.stream.StreamTransfer;
import com.oplus.ocs.icdf.BaseAgent$$ExternalSyntheticOutline0;
import com.oplus.ocs.icdf.commonchannel.oaf.i;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;
import java.io.FileDescriptor;
import java.io.InputStream;
import java.util.Map;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class a {
    private StreamTransfer a;
    private final Map<Integer, String> b = new ArrayMap();
    private final Map<String, i.f> c = new ArrayMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.ocs.icdf.commonchannel.oaf.inner.a$a, reason: collision with other inner class name */
    class C0664a implements StreamTransfer.EventListener {
        public C0664a() {
        }

        @Override // com.heytap.accessory.stream.StreamTransfer.EventListener
        public void onCancelAllCompleted(int i, int i2) {
            Log.println(3, "ICDF.OAFStreamSocket", TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "onCancelAllCompleted, transId: ", ", errCode: "));
            i.f fVarA = a.this.a(i);
            if (fVarA != null) {
                fVarA.onTransportCanceled(i, i2);
            } else if (i2 == 0) {
                BaseAgent$$ExternalSyntheticOutline0.m(i, 4, "onCancelAllCompleted, transId: ", "ICDF.OAFStreamSocket");
            } else {
                Log.println(6, "ICDF.OAFStreamSocket", TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "stream trans cancel all error, transId: ", ", err: "));
            }
            a.this.b(i);
        }

        @Override // com.heytap.accessory.stream.StreamTransfer.EventListener
        public void onStreamReceived(long j, int i, InputStream inputStream) {
            BaseAgent$$ExternalSyntheticOutline0.m(i, 4, "onStreamReceived, transId: ", "ICDF.OAFStreamSocket");
            i.f fVarA = a.this.a(i);
            if (fVarA != null) {
                fVarA.a(inputStream);
            }
        }

        @Override // com.heytap.accessory.stream.StreamTransfer.EventListener
        public void onTransferCompleted(long j, int i, int i2) {
            Log.println(4, "ICDF.OAFStreamSocket", TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "onTransferCompleted, transaction id: ", ", err: "));
            i.f fVarA = a.this.a(i);
            if (fVarA != null) {
                fVarA.onTransportCompleted(i, i2);
            }
            a.this.b(i);
        }

        @Override // com.heytap.accessory.stream.StreamTransfer.EventListener
        public void onTransferRequested(long j, int i, int i2) {
            String string = Integer.toString(i);
            Log.println(4, "ICDF.OAFStreamSocket", KeyguardLogger$$ExternalSyntheticOutline0.m("onTransferRequested, peerAgent: ", string, ", transId: ", i2));
            a.this.a(i2, string);
            i.f fVarA = a.this.a(string);
            if (fVarA != null) {
                fVarA.a(Integer.toString(i), j, i2);
            }
        }
    }

    public a(BaseAgent baseAgent) {
        C0664a c0664a = new C0664a();
        com.oplus.ocs.icdf.utils.logging.a.c("ICDF.OAFStreamSocket", "OAFStreamSocket, localAgent: " + baseAgent.getServiceProfileName() + " - " + baseAgent.getServiceProfileId());
        try {
            this.a = new StreamTransfer(baseAgent, c0664a);
        } catch (SdkUnsupportedException e) {
            com.oplus.ocs.icdf.utils.logging.a.b("ICDF.OAFStreamSocket", "new oaf streamTransfer exception: " + e);
            Path$$ExternalSyntheticBUOutline0.m("new StreamTransfer failed");
            throw null;
        }
    }

    public i.f a(int i) {
        synchronized (this.c) {
            try {
                String str = this.b.get(Integer.valueOf(i));
                if (str == null) {
                    return null;
                }
                return this.c.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(String str) {
        if (str == null) {
            Log.println(6, "ICDF.OAFStreamSocket", "stop, invalid args");
            return;
        }
        Log.println(4, "ICDF.OAFStreamSocket", "stop, peerAgentId ".concat(str));
        synchronized (this.c) {
            this.c.remove(str);
        }
    }

    public void c(long j, int i) {
        this.a.reject(j, i);
    }

    public i.f a(String str) {
        i.f fVar;
        synchronized (this.c) {
            fVar = this.c.get(str);
        }
        return fVar;
    }

    public void a(int i, String str) {
        synchronized (this.c) {
            this.b.put(Integer.valueOf(i), str);
        }
    }

    public void b() {
        if (this.a != null) {
            Log.println(4, "ICDF.OAFStreamSocket", KeyBaseController.VALUE_START_RESULT_CLOSE);
            this.a.close();
            this.a = null;
        }
    }

    public void a(String str, i.f fVar) {
        synchronized (this.c) {
            this.c.put(str, fVar);
        }
    }

    public int a(PeerAgent peerAgent, InputStream inputStream) {
        int iSend = this.a.send(peerAgent, inputStream, 64888);
        String agentId = peerAgent.getAgentId();
        synchronized (this.c) {
            this.b.put(Integer.valueOf(iSend), agentId);
        }
        return iSend;
    }

    public void b(int i) {
        synchronized (this.c) {
            this.b.remove(Integer.valueOf(i));
        }
    }

    public void b(long j, int i) {
        this.a.receive(j, i);
    }

    public int a(PeerAgent peerAgent, FileDescriptor fileDescriptor) {
        return this.a.send(peerAgent, fileDescriptor, 64888);
    }

    public void a(long j, int i) throws JSONException {
        this.a.cancel(j, i);
    }

    public void a() {
        this.a.cancelAll();
    }

    public a(BaseJobAgent baseJobAgent) {
        C0664a c0664a = new C0664a();
        com.oplus.ocs.icdf.utils.logging.a.c("ICDF.OAFStreamSocket", "OAFStreamSocket, localAgent: " + baseJobAgent.getServiceProfileName() + " - " + baseJobAgent.getServiceProfileId());
        try {
            this.a = new StreamTransfer(baseJobAgent, c0664a);
        } catch (SdkUnsupportedException e) {
            com.oplus.ocs.icdf.utils.logging.a.b("ICDF.OAFStreamSocket", "new oaf streamTransfer exception: " + e);
            Path$$ExternalSyntheticBUOutline0.m("new StreamTransfer failed");
            throw null;
        }
    }
}
