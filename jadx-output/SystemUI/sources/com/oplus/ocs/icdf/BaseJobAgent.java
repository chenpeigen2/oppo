package com.oplus.ocs.icdf;

import android.content.Context;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.oplus.ocs.icdf.a;
import com.oplus.ocs.icdf.commonchannel.CommonChannel;
import com.oplus.ocs.icdf.grpcchannel.inner.p;
import com.oplus.ocs.icdf.model.PeerAgent;
import io.grpc.BindableService;
import io.grpc.Channel;
import io.grpc.Server;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class BaseJobAgent extends OafBaseJobAgentAdapter {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "ICDF.BaseJobAgent";
    private com.oplus.ocs.icdf.a mChannelManager;
    private int mDefaultChannelType;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a implements a.e {
        final /* synthetic */ PeerAgent a;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.ocs.icdf.BaseJobAgent$a$a, reason: collision with other inner class name */
        class C0660a implements a.b {
            final /* synthetic */ com.oplus.ocs.icdf.grpcchannel.b a;

            public C0660a(a aVar, com.oplus.ocs.icdf.grpcchannel.b bVar) {
                this.a = bVar;
            }

            @Override // com.oplus.ocs.icdf.a.b
            public void a(int i, CommonChannel commonChannel) {
                if (commonChannel != null) {
                    Log.println(3, BaseJobAgent.TAG, "notify rpc server, create gRPCServerTransport and start it");
                    this.a.a(commonChannel);
                }
            }
        }

        public a(PeerAgent peerAgent) {
            this.a = peerAgent;
        }

        @Override // com.oplus.ocs.icdf.a.e
        public void a(int i, Server server, com.oplus.ocs.icdf.grpcchannel.b bVar) {
            BaseJobAgent baseJobAgent = BaseJobAgent.this;
            if (server != null) {
                baseJobAgent.createCommonServerChannel(this.a, new C0660a(this, bVar));
            } else {
                baseJobAgent.rejectConnection(this.a);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class b implements a.b {
        final /* synthetic */ PeerAgent a;

        public b(PeerAgent peerAgent) {
            this.a = peerAgent;
        }

        @Override // com.oplus.ocs.icdf.a.b
        public void a(int i, CommonChannel commonChannel) {
            BaseJobAgent.this.onCreateCommonChannelResponse(com.oplus.ocs.icdf.b.a(i), this.a, commonChannel);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class c implements a.c {
        final /* synthetic */ PeerAgent a;
        final /* synthetic */ a.b b;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class a implements a.b {
            public a() {
            }

            @Override // com.oplus.ocs.icdf.a.b
            public void a(int i, CommonChannel commonChannel) {
                BaseJobAgent.this.onCreateExtraCommonChannelResponse(com.oplus.ocs.icdf.b.a(i), c.this.a, commonChannel);
            }
        }

        public c(PeerAgent peerAgent, a.b bVar) {
            this.a = peerAgent;
            this.b = bVar;
        }

        @Override // com.oplus.ocs.icdf.a.c
        public void a(int i, com.oplus.ocs.icdf.commonchannel.b bVar) {
            if (bVar == null) {
                BaseJobAgent.this.rejectConnection(this.a);
                BaseJobAgent.this.onCreateCommonChannelResponse(com.oplus.ocs.icdf.b.a(0), this.a, null);
            } else {
                bVar.a(this.a, this.b);
                bVar.b(this.a, new a());
                BaseJobAgent.this.acceptConnection((com.oplus.ocs.icdf.model.a) this.a);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class f implements a.b {
        final /* synthetic */ PeerAgent a;

        public f(PeerAgent peerAgent) {
            this.a = peerAgent;
        }

        @Override // com.oplus.ocs.icdf.a.b
        public void a(int i, CommonChannel commonChannel) {
            BaseJobAgent.this.onCreateExtraCommonChannelResponse(com.oplus.ocs.icdf.b.a(i), this.a, commonChannel);
        }
    }

    public BaseJobAgent(Context context, int i) {
        super(context);
        this.mDefaultChannelType = 3;
        this.mChannelManager = null;
        com.oplus.ocs.icdf.utils.logging.a.c(TAG, "ICDF SDK 2.2.4, commitId , releaseTime 202505272006");
        this.mDefaultChannelType = i;
        this.mChannelManager = new com.oplus.ocs.icdf.a(getApplicationContext(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createCommonServerChannel(PeerAgent peerAgent, a.b bVar) {
        this.mChannelManager.a(peerAgent, new c(peerAgent, bVar));
    }

    private int getChannelType(PeerAgent peerAgent) {
        return this.mDefaultChannelType;
    }

    private BindableService getGrpcServiceObject() {
        String strOnReadGrpcServiceClassName = onReadGrpcServiceClassName();
        Log.println(3, TAG, "getGrpcServiceObject, serviceImplClass: " + strOnReadGrpcServiceClassName);
        if (strOnReadGrpcServiceClassName == null || strOnReadGrpcServiceClassName.equals("")) {
            return onReadGrpcServiceObject();
        }
        try {
            Class[] clsArr = new Class[0];
            return (BindableService) Class.forName(strOnReadGrpcServiceClassName).getDeclaredConstructor(null).newInstance(null);
        } catch (Exception e2) {
            Log.println(6, TAG, "getGrpcServiceObject failed, " + e2);
            return null;
        }
    }

    public static void getInstance(Context context, String str, RequestJobAgentCallback requestJobAgentCallback) {
        OafBaseJobAgentAdapter.getInstance(context, str, requestJobAgentCallback);
    }

    public void allowConnection(PeerAgent peerAgent) {
        Log.println(4, TAG, "allow Connection " + peerAgent.getAgentId());
        int channelType = getChannelType(peerAgent);
        if (channelType != 1 && channelType != 2) {
            if (channelType == 3) {
                createCommonServerChannel(peerAgent, new b(peerAgent));
                return;
            }
            BaseAgent$$ExternalSyntheticOutline0.m(channelType, 6, "not support customize channel: ", TAG);
            rejectConnection(peerAgent);
            onCreateCommonChannelResponse(com.oplus.ocs.icdf.b.a(0), peerAgent, null);
            return;
        }
        BindableService grpcServiceObject = getGrpcServiceObject();
        if (grpcServiceObject != null) {
            this.mChannelManager.a(grpcServiceObject, new a(peerAgent));
            return;
        }
        Log.println(6, TAG, "reject connection request from peerAgent " + peerAgent.getAgentId());
        rejectConnection(peerAgent);
    }

    public void configRpcMethod(String str, int i, int i2, boolean z) {
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "config rpc method: ", str, ",type ", ",channel ");
        sbM4621m.append(i2);
        sbM4621m.append(",encrypt ");
        sbM4621m.append(z);
        Log.println(4, TAG, sbM4621m.toString());
        if (str == null || !(i == 1 || i == 2)) {
            Log.println(6, TAG, "config rpc method failed, invalid args");
            return;
        }
        if (i == 1) {
            int serviceChannelSize = getServiceChannelSize();
            for (int i3 = 0; i3 < serviceChannelSize; i3++) {
                if (getServiceChannelId(i3) != i2) {
                }
            }
            Log.println(6, TAG, "config rpc method failed, unknown channelId");
            return;
        }
        this.mChannelManager.a(str, new p(str, i, i2, false, z));
    }

    public void createCommonChannel(PeerAgent peerAgent, int i) {
        if (getAgentRole() == 1) {
            this.mChannelManager.a(peerAgent, i, new d(peerAgent));
        } else {
            Log.println(6, TAG, "can not create CommonChannel from provider");
            onCreateCommonChannelResponse(com.oplus.ocs.icdf.b.d, peerAgent, null);
        }
    }

    public void createExtraCommonChannel(PeerAgent peerAgent, int i) {
        if (getAgentRole() == 1) {
            this.mChannelManager.b(peerAgent, i, new f(peerAgent));
        } else {
            Log.println(6, TAG, "can not create ExtraCommonChannel from provider");
            onCreateExtraCommonChannelResponse(com.oplus.ocs.icdf.b.d, peerAgent, null);
        }
    }

    public void createGrpcChannel(PeerAgent peerAgent, int i) {
        if (getAgentRole() == 1) {
            this.mChannelManager.a(peerAgent, i, new e(peerAgent));
        } else {
            Log.println(6, TAG, "can not create GrpcChannel from provider");
            onCreateGrpcChannelResponse(com.oplus.ocs.icdf.b.d, peerAgent, null);
        }
    }

    @Override // com.oplus.ocs.icdf.OafBaseJobAgentAdapter
    public void destroy() {
        this.mChannelManager.a();
        Log.println(4, TAG, "destroy finished");
        super.destroy();
    }

    public void destroyGrpcChannel(PeerAgent peerAgent) {
        this.mChannelManager.a(peerAgent);
    }

    public synchronized void findPeerAgent() {
        findOafPeerAgents();
    }

    public void onConnectionRequest(PeerAgent peerAgent) {
        Log.println(3, TAG, "invalid implementation of BaseJobAgent.onConnectionRequest, it should be override!");
    }

    public void onConnectionResponse(PeerAgent peerAgent, com.oplus.ocs.icdf.b bVar) {
        Log.println(3, TAG, "invalid implementation of BaseJobAgent.onConnectionResponse, it should be override!");
    }

    public void onCreateCommonChannelResponse(com.oplus.ocs.icdf.b bVar, PeerAgent peerAgent, CommonChannel commonChannel) {
        Log.println(3, TAG, "invalid implementation of BaseJobAgent.onCreateCommonChannelResponse, it should be override!");
    }

    public void onCreateExtraCommonChannelResponse(com.oplus.ocs.icdf.b bVar, PeerAgent peerAgent, CommonChannel commonChannel) {
        Log.println(3, TAG, "invalid implementation of BaseJobAgent.onCreateExtraCommonChannelResponse, it should be override!");
    }

    public void onCreateGrpcChannelResponse(com.oplus.ocs.icdf.b bVar, PeerAgent peerAgent, Channel channel) {
        Log.println(3, TAG, "invalid implementation of BaseJobAgent.onCreateGrpcChannelResponse, it should be override!");
    }

    public void onFindPeerAgentResponse(com.oplus.ocs.icdf.c cVar, PeerAgent[] peerAgentArr) {
        Log.println(3, TAG, "invalid implementation of BaseJobAgent.onFindPeerAgentResponse, it should be override!");
    }

    @Override // com.oplus.ocs.icdf.OafBaseJobAgentAdapter
    public final void onOafConnectionLost(PeerAgent peerAgent, int i) {
        if (getAgentRole() == 0) {
            onPeerAgentDown(peerAgent, i);
        }
    }

    @Override // com.oplus.ocs.icdf.OafBaseJobAgentAdapter
    public final void onOafConnectionRequest(PeerAgent peerAgent) {
        onConnectionRequest(peerAgent);
    }

    @Override // com.oplus.ocs.icdf.OafBaseJobAgentAdapter
    public final void onOafConnectionResponse(PeerAgent peerAgent, int i) {
        onConnectionResponse(peerAgent, com.oplus.ocs.icdf.b.a(i));
    }

    @Override // com.oplus.ocs.icdf.OafBaseJobAgentAdapter
    public final void onOafFindResponse(int i, List<PeerAgent> list) {
        if (i == 10003) {
            Log.println(5, TAG, "find peerAgent too frequently");
        } else {
            onFindPeerAgentResponse(com.oplus.ocs.icdf.c.a(i), list != null ? (PeerAgent[]) list.toArray(new PeerAgent[0]) : null);
        }
    }

    public void onPeerAgentDown(PeerAgent peerAgent, int i) {
        Log.println(3, TAG, "invalid implementation of BaseJobAgent.onPeerAgentDown, it should be override");
    }

    public String onReadGrpcServiceClassName() {
        Log.println(3, TAG, "invalid implementation of BaseJobAgent.onReadGrpcServiceClassName, it should be override!");
        return "";
    }

    public BindableService onReadGrpcServiceObject() {
        Log.println(3, TAG, "invalid implementation of BaseJobAgent.onReadGrpcServiceObjects, it should be override!");
        return null;
    }

    public void rejectConnection(PeerAgent peerAgent) {
        rejectConnection((com.oplus.ocs.icdf.model.a) peerAgent);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class d implements a.b, a.InterfaceC0661a {
        final /* synthetic */ PeerAgent a;

        public d(PeerAgent peerAgent) {
            this.a = peerAgent;
        }

        @Override // com.oplus.ocs.icdf.a.b
        public void a(int i, CommonChannel commonChannel) {
            BaseJobAgent.this.onCreateCommonChannelResponse(com.oplus.ocs.icdf.b.a(i), this.a, commonChannel);
        }

        @Override // com.oplus.ocs.icdf.a.InterfaceC0661a
        public void a() {
            BaseJobAgent.this.onPeerAgentDown(this.a, 0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class e implements a.d {
        final /* synthetic */ PeerAgent a;

        public e(PeerAgent peerAgent) {
            this.a = peerAgent;
        }

        @Override // com.oplus.ocs.icdf.a.d
        public void a(int i, Channel channel) {
            BaseJobAgent.this.onCreateGrpcChannelResponse(com.oplus.ocs.icdf.b.a(i), this.a, channel);
        }

        @Override // com.oplus.ocs.icdf.a.InterfaceC0661a
        public void a() {
            BaseJobAgent.this.onPeerAgentDown(this.a, 0);
        }
    }

    public BaseJobAgent(Context context) {
        super(context);
        this.mDefaultChannelType = 3;
        this.mChannelManager = null;
        com.oplus.ocs.icdf.utils.logging.a.c(TAG, "ICDF SDK 2.2.4, commitId , releaseTime 202505272006");
        this.mChannelManager = new com.oplus.ocs.icdf.a(getApplicationContext(), this);
    }
}
