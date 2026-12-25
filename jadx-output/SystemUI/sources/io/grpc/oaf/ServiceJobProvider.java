package io.grpc.oaf;

import android.content.Context;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.util.Log;
import com.heytap.accessory.BaseJobAgent;
import com.heytap.accessory.BaseSocket;
import com.oplus.ocs.icdf.BaseJobAgent;
import com.oplus.ocs.icdf.RequestJobAgentCallback;
import com.oplus.ocs.icdf.model.PeerAgent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ServiceJobProvider extends BaseJobAgent {
    private static final String TAG = "ICDF.ServiceJobProvider";
    private final String mName;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a implements RequestJobAgentCallback {
        final /* synthetic */ BaseJobAgent.RequestAgentCallback a;

        public a(BaseJobAgent.RequestAgentCallback requestAgentCallback) {
            this.a = requestAgentCallback;
        }

        @Override // com.oplus.ocs.icdf.RequestJobAgentCallback
        public void onError(String str) {
            this.a.onError(0, str);
        }

        @Override // com.oplus.ocs.icdf.RequestJobAgentCallback
        public void onJobAgentAvailable(com.oplus.ocs.icdf.BaseJobAgent baseJobAgent) {
            this.a.onAgentAvailable(baseJobAgent);
        }
    }

    public ServiceJobProvider(Context context, String str, int i) {
        super(context, 1);
        this.mName = str;
        com.oplus.ocs.icdf.utils.logging.a.c(TAG, str + " construct");
    }

    public static void getInstance(Context context, String str, BaseJobAgent.RequestAgentCallback requestAgentCallback) {
        com.oplus.ocs.icdf.BaseJobAgent.getInstance(context, str, new a(requestAgentCallback));
    }

    public final void destory() {
        Log.println(4, TAG, this.mName + " destroy");
        super.destroy();
    }

    @Override // com.oplus.ocs.icdf.BaseJobAgent
    public final void onConnectionRequest(PeerAgent peerAgent) {
        Log.println(4, TAG, this.mName + " onConnectionRequest, peerAgent " + peerAgent.getAgentId());
        com.oplus.ocs.icdf.model.a aVar = (com.oplus.ocs.icdf.model.a) peerAgent;
        if (onConnectionRequest(aVar.a())) {
            allowConnection(aVar);
        } else {
            rejectConnection(aVar);
        }
    }

    public abstract boolean onConnectionRequest(com.heytap.accessory.bean.PeerAgent peerAgent);

    public void onConnectionStateChanged(com.heytap.accessory.bean.PeerAgent peerAgent, int i) {
        Log.println(5, TAG, this.mName + " no Implementation for onConnectionStateChanged(PeerAgent peerAgent, int result)!");
    }

    @Override // com.heytap.accessory.BaseJobAgent
    public void onError(com.heytap.accessory.bean.PeerAgent peerAgent, String str, int i) {
        super.onError(peerAgent, str, i);
    }

    @Override // com.oplus.ocs.icdf.BaseJobAgent
    public final void onPeerAgentDown(PeerAgent peerAgent, int i) {
        Log.println(4, TAG, this.mName + " onPeerAgentDown");
        onConnectionStateChanged(((com.oplus.ocs.icdf.model.a) peerAgent).a(), i + ServiceJobConsumer.CONNECTION_LOSTED_PEER_DISCONNECTED);
    }

    @Override // com.oplus.ocs.icdf.BaseJobAgent
    public final String onReadGrpcServiceClassName() {
        return readServiceImpl();
    }

    @Override // com.oplus.ocs.icdf.OafBaseJobAgentAdapter, com.heytap.accessory.BaseJobAgent
    public final void onServiceConnectionResponse(com.heytap.accessory.bean.PeerAgent peerAgent, BaseSocket baseSocket, int i) {
        super.onServiceConnectionResponse(peerAgent, baseSocket, i);
        onConnectionStateChanged(peerAgent, i);
    }

    public String readServiceImpl() {
        throw new UnsupportedOperationException(DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), this.mName, " readServiceImpl is not implemented!"));
    }
}
