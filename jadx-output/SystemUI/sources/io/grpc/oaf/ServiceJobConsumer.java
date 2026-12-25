package io.grpc.oaf;

import android.content.Context;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.util.Log;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.heytap.accessory.BaseJobAgent;
import com.heytap.accessory.bean.PeerAgent;
import com.oplus.ocs.icdf.BaseJobAgent;
import com.oplus.ocs.icdf.RequestJobAgentCallback;
import com.oplus.ocs.icdf.b;
import io.grpc.Channel;
import io.grpc.ManagedChannel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ServiceJobConsumer extends BaseJobAgent {
    public static final int CONNECTION_LOSTED_DEVICE_DETACHED = 10101;
    public static final int CONNECTION_LOSTED_PEER_DISCONNECTED = 10100;
    public static final int CONNECTION_LOSTED_RETRANSMISSION_FAILED = 10102;
    public static final int CONNECTION_LOSTED_UNKNOWN_REASON = 10103;
    public static final int ICDF_CHANNEL_BYTES = 1;
    public static final int ICDF_CHANNEL_STREAM = 2;
    private static final String TAG = "ICDF.ServiceJobConsumer";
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

    public ServiceJobConsumer(Context context, String str, int i) {
        super(context, 1);
        this.mName = str;
        com.oplus.ocs.icdf.utils.logging.a.c(TAG, str + " construct");
    }

    public static void getInstance(Context context, String str, BaseJobAgent.RequestAgentCallback requestAgentCallback) {
        com.oplus.ocs.icdf.BaseJobAgent.getInstance(context, str, new a(requestAgentCallback));
    }

    public final void configMethod(String str, int i, int i2, boolean z) {
        configRpcMethod(str, i, i2, z);
    }

    public final void connectPeerAgent(PeerAgent peerAgent) {
        Log.println(4, TAG, Fragment$5$$ExternalSyntheticOutline0.m(this.mName, " connectPeerAgent ", peerAgent.getAgentId(), new StringBuilder()));
        createGrpcChannel(new com.oplus.ocs.icdf.model.a(this, peerAgent, 0), 0);
    }

    public final void destory() {
        Log.println(4, TAG, this.mName + " destroy");
        super.destroy();
    }

    public final void disconnectPeerAgent(PeerAgent peerAgent) {
        Log.println(4, TAG, this.mName + " disconnect PeerAgent " + peerAgent.getAgentId());
        destroyGrpcChannel(new com.oplus.ocs.icdf.model.a(this, peerAgent, 0));
    }

    public void onConnectionStateChanged(PeerAgent peerAgent, int i, ManagedChannel managedChannel) {
        Log.println(5, TAG, this.mName + " no Implementation for onConnectionStateChanged(PeerAgent peerAgent, int state, ManagedChannel channel)!");
    }

    @Override // com.oplus.ocs.icdf.BaseJobAgent
    public final void onCreateGrpcChannelResponse(b bVar, com.oplus.ocs.icdf.model.PeerAgent peerAgent, Channel channel) {
        Log.println(4, TAG, this.mName + " onCreateGrpcChannelResponse ret: " + bVar.a() + ", peerAgent " + peerAgent.getAgentId());
        onConnectionStateChanged(((com.oplus.ocs.icdf.model.a) peerAgent).a(), bVar.a(), (ManagedChannel) channel);
    }

    @Override // com.heytap.accessory.BaseJobAgent
    public void onError(PeerAgent peerAgent, String str, int i) {
        super.onError(peerAgent, str, i);
    }

    @Override // com.oplus.ocs.icdf.OafBaseJobAgentAdapter, com.heytap.accessory.BaseJobAgent
    public void onFindPeerAgentsResponse(PeerAgent[] peerAgentArr, int i) {
        throw new UnsupportedOperationException(DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), this.mName, " onFindPeerAgentsResponse is not implemented!"));
    }

    @Override // com.oplus.ocs.icdf.BaseJobAgent
    public final void onPeerAgentDown(com.oplus.ocs.icdf.model.PeerAgent peerAgent, int i) {
        Log.println(4, TAG, this.mName + " onPeerAgentDown");
        onConnectionStateChanged(((com.oplus.ocs.icdf.model.a) peerAgent).a(), i + CONNECTION_LOSTED_PEER_DISCONNECTED, null);
    }
}
