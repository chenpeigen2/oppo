package com.oplus.ocs.icdf;

import android.content.Context;
import android.util.Log;
import com.heytap.accessory.BaseJobAgent;
import com.heytap.accessory.BaseSocket;
import com.heytap.accessory.bean.PeerAgent;
import com.heytap.accessory.bean.ServiceProfile;
import com.oplus.ocs.icdf.commonchannel.oaf.inner.OAFConnectionSocket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OafBaseJobAgentAdapter extends com.heytap.accessory.BaseJobAgent {
    private static final String TAG = "ICDF.OafBaseJobAgentAdapter";
    private d mClientAdapterListener;
    private HashSet<String> mClientMap;
    private int mOafAgentRole;
    private d mServerAdapterListener;
    private final OAFConnectionSocket.b serviceConnListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a implements BaseJobAgent.RequestAgentCallback {
        final /* synthetic */ RequestJobAgentCallback a;

        public a(RequestJobAgentCallback requestJobAgentCallback) {
            this.a = requestJobAgentCallback;
        }

        @Override // com.heytap.accessory.BaseJobAgent.RequestAgentCallback
        public void onAgentAvailable(com.heytap.accessory.BaseJobAgent baseJobAgent) {
            this.a.onJobAgentAvailable((BaseJobAgent) baseJobAgent);
        }

        @Override // com.heytap.accessory.BaseJobAgent.RequestAgentCallback
        public void onError(int i, String str) {
            this.a.onError(str);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class b implements OAFConnectionSocket.b {
        public b() {
        }

        @Override // com.oplus.ocs.icdf.commonchannel.oaf.inner.OAFConnectionSocket.b
        public void a(PeerAgent peerAgent, int i) {
            OafBaseJobAgentAdapter oafBaseJobAgentAdapter = OafBaseJobAgentAdapter.this;
            oafBaseJobAgentAdapter.onOafConnectionLost(new com.oplus.ocs.icdf.model.a((BaseJobAgent) oafBaseJobAgentAdapter, peerAgent, -1), i);
        }
    }

    public OafBaseJobAgentAdapter(Context context) {
        super("icdfchannel", context, OAFConnectionSocket.class);
        this.mOafAgentRole = -1;
        this.mClientMap = new HashSet<>();
        this.serviceConnListener = new b();
    }

    public static void getInstance(Context context, String str, RequestJobAgentCallback requestJobAgentCallback) {
        if (context != null && str != null && requestJobAgentCallback != null) {
            Log.println(4, TAG, "get jobAgent instance, implClass ".concat(str));
            com.heytap.accessory.BaseJobAgent.requestAgent(context, str, new a(requestJobAgentCallback));
        } else {
            Log.println(6, TAG, "get jobAgent instance failed, invalid args");
            if (requestJobAgentCallback != null) {
                requestJobAgentCallback.onError("invalid args");
            }
        }
    }

    private void serviceConnectionResponseHandler(PeerAgent peerAgent, BaseSocket baseSocket, int i) {
        if (!this.mClientMap.contains(peerAgent.getAgentId())) {
            if (this.mServerAdapterListener == null) {
                Log.println(6, TAG, "serverAdapterListener is null");
                return;
            }
            com.oplus.ocs.icdf.model.a aVar = new com.oplus.ocs.icdf.model.a((BaseJobAgent) this, peerAgent, 1);
            this.mServerAdapterListener.a(aVar, baseSocket, i);
            onOafConnectionResponse(aVar, i);
            return;
        }
        d dVar = this.mClientAdapterListener;
        if (dVar != null) {
            dVar.a(new com.oplus.ocs.icdf.model.a((BaseJobAgent) this, peerAgent, 0), baseSocket, i);
        } else {
            Log.println(6, TAG, "clientAdapterListener is null");
        }
        if (i != 10009) {
            this.mClientMap.remove(peerAgent.getAgentId());
        }
    }

    public final void acceptConnection(com.oplus.ocs.icdf.model.a aVar) {
        acceptServiceConnectionRequest(aVar.a());
    }

    public final void connectOafPeerAgent(com.oplus.ocs.icdf.model.a aVar) {
        PeerAgent peerAgentA = aVar.a();
        requestServiceConnection(peerAgentA);
        this.mClientMap.add(peerAgentA.getAgentId());
    }

    public void destroy() {
        Log.println(4, TAG, "destroy, " + getServiceProfile().getName());
        releaseAgent();
    }

    public final void findOafPeerAgents() {
        findPeerAgents();
    }

    public final int getAgentRole() {
        int i = this.mOafAgentRole;
        if (i != -1) {
            return i;
        }
        ServiceProfile serviceProfile = getServiceProfile();
        if (serviceProfile != null) {
            this.mOafAgentRole = serviceProfile.getRole();
        }
        return this.mOafAgentRole;
    }

    @Override // com.heytap.accessory.BaseJobAgent
    public void onFindPeerAgentsResponse(PeerAgent[] peerAgentArr, int i) {
        ArrayList arrayList = new ArrayList();
        if (peerAgentArr != null) {
            for (PeerAgent peerAgent : peerAgentArr) {
                arrayList.add(new com.oplus.ocs.icdf.model.a((BaseJobAgent) this, peerAgent, 0));
            }
        }
        onOafFindResponse(i, arrayList);
    }

    public void onOafConnectionLost(com.oplus.ocs.icdf.model.PeerAgent peerAgent, int i) {
        Log.println(6, TAG, "invalid implementation of OafBaseJobAgentAdapter.onOafConnectionLost, it should be override!");
    }

    public void onOafConnectionRequest(com.oplus.ocs.icdf.model.PeerAgent peerAgent) {
        Log.println(6, TAG, "invalid implementation of OafBaseJobAgentAdapter.onOafConnectionRequest, it should be override!");
    }

    public void onOafConnectionResponse(com.oplus.ocs.icdf.model.PeerAgent peerAgent, int i) {
        Log.println(6, TAG, "invalid implementation of OafBaseJobAgentAdapter.onOafConnectionResponse, it should be override!");
    }

    public void onOafFindResponse(int i, List<com.oplus.ocs.icdf.model.PeerAgent> list) {
        Log.println(6, TAG, "invalid implementation of OafBaseJobAgentAdapter.onOafFindResponse, it should be override!");
    }

    @Override // com.heytap.accessory.BaseJobAgent
    public final void onServiceConnectionRequested(PeerAgent peerAgent) {
        Log.println(4, TAG, "onServiceConnectionRequested, peerAgent " + peerAgent.getAgentId());
        onOafConnectionRequest(new com.oplus.ocs.icdf.model.a((BaseJobAgent) this, peerAgent, 1));
    }

    @Override // com.heytap.accessory.BaseJobAgent
    public void onServiceConnectionResponse(PeerAgent peerAgent, BaseSocket baseSocket, int i) {
        Log.println(3, TAG, "onServiceConnectionResponse, peerAgent " + peerAgent.getAgentId() + ", result " + i);
        if (i == 10005) {
            serviceConnectionResponseHandler(peerAgent, null, i);
            return;
        }
        if (baseSocket == null || i != 0) {
            serviceConnectionResponseHandler(peerAgent, null, i);
            return;
        }
        if (baseSocket instanceof OAFConnectionSocket) {
            ((OAFConnectionSocket) baseSocket).a(this.serviceConnListener);
        }
        serviceConnectionResponseHandler(peerAgent, baseSocket, i);
    }

    public final void rejectConnection(com.oplus.ocs.icdf.model.a aVar) {
        rejectServiceConnectionRequest(aVar.a());
    }

    public final void setClientAdapterListener(d dVar) {
        this.mClientAdapterListener = dVar;
    }

    public final void setServerAdapterListener(d dVar) {
        this.mServerAdapterListener = dVar;
    }
}
