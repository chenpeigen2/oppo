package com.oplus.ocs.icdf;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.heytap.accessory.BaseSocket;
import com.heytap.accessory.bean.PeerAgent;
import com.heytap.accessory.bean.ServiceProfile;
import com.oplus.ocs.icdf.commonchannel.oaf.inner.OAFConnectionSocket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OafBaseAgentAdapter extends com.heytap.accessory.BaseAgent {
    private static final String TAG = "ICDF.OafBaseAgentAdapter";
    private d mClientAdapterListener;
    private HashSet<String> mClientMap;
    private boolean mNoticeFlag;
    private int mOafAgentRole;
    private d mServerAdapterListener;
    private final OAFConnectionSocket.b serviceConnListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a implements OAFConnectionSocket.b {
        public a() {
        }

        @Override // com.oplus.ocs.icdf.commonchannel.oaf.inner.OAFConnectionSocket.b
        public void a(PeerAgent peerAgent, int i) {
            OafBaseAgentAdapter oafBaseAgentAdapter = OafBaseAgentAdapter.this;
            oafBaseAgentAdapter.onOafConnectionLost(new com.oplus.ocs.icdf.model.a((BaseAgent) oafBaseAgentAdapter, peerAgent, -1), i);
        }
    }

    public OafBaseAgentAdapter(boolean z) {
        super("icdfchannel", OAFConnectionSocket.class);
        this.mOafAgentRole = -1;
        this.mClientMap = new HashSet<>();
        this.serviceConnListener = new a();
        this.mNoticeFlag = z;
    }

    private void serviceConnectionResponseHandler(PeerAgent peerAgent, BaseSocket baseSocket, int i) {
        if (!this.mClientMap.contains(peerAgent.getAgentId())) {
            if (this.mServerAdapterListener == null) {
                Log.println(6, TAG, "serverAdapterListener is null");
                return;
            }
            com.oplus.ocs.icdf.model.a aVar = new com.oplus.ocs.icdf.model.a((BaseAgent) this, peerAgent, 1);
            this.mServerAdapterListener.a(aVar, baseSocket, i);
            onOafConnectionResponse(aVar, i);
            return;
        }
        d dVar = this.mClientAdapterListener;
        if (dVar != null) {
            dVar.a(new com.oplus.ocs.icdf.model.a((BaseAgent) this, peerAgent, 0), baseSocket, i);
        } else {
            Log.println(6, TAG, "clientAdapterListener is null");
        }
        if (i != 10009) {
            this.mClientMap.remove(peerAgent.getAgentId());
        }
    }

    private void startForeground() {
        if (this.mNoticeFlag) {
            String str = getPackageName() + getClass().getName();
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(new NotificationChannel(str, "icdf_channel", 2));
            startForeground(1, new Notification.Builder(getBaseContext(), str).setContentTitle(TAG).setContentText(TAG).setChannelId(str).build());
        }
    }

    private void stopForeground() {
        if (this.mNoticeFlag) {
            stopForeground(true);
        }
    }

    public void acceptConnection(com.oplus.ocs.icdf.model.a aVar) {
        acceptServiceConnectionRequest(aVar.a());
    }

    public void connectOafPeerAgent(com.oplus.ocs.icdf.model.a aVar) {
        PeerAgent peerAgentA = aVar.a();
        requestServiceConnection(peerAgentA);
        this.mClientMap.add(peerAgentA.getAgentId());
    }

    public void findOafPeerAgents() {
        findPeerAgents();
    }

    public int getAgentRole() {
        int i = this.mOafAgentRole;
        if (i != -1) {
            return i;
        }
        ServiceProfile serviceProfile = getServiceProfile();
        if (serviceProfile != null) {
            this.mOafAgentRole = serviceProfile.getRole();
        }
        Log.println(3, TAG, "getAgentRole " + this.mOafAgentRole);
        return this.mOafAgentRole;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.heytap.accessory.BaseAgent, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.mNoticeFlag = getAgentRole() != 1 && this.mNoticeFlag;
        Log.println(4, TAG, "onCreate, " + getServiceProfile().getName() + ", isForeground " + this.mNoticeFlag);
        startForeground();
    }

    @Override // com.heytap.accessory.BaseAgent, android.app.Service
    public void onDestroy() {
        Log.println(4, TAG, "onDestroy " + getServiceProfile().getName());
        stopForeground();
        super.onDestroy();
    }

    @Override // com.heytap.accessory.BaseAgent
    public final void onFindPeerAgentsResponse(PeerAgent[] peerAgentArr, int i) {
        ArrayList arrayList = new ArrayList();
        if (peerAgentArr != null) {
            for (PeerAgent peerAgent : peerAgentArr) {
                arrayList.add(new com.oplus.ocs.icdf.model.a((BaseAgent) this, peerAgent, 0));
            }
        }
        onOafFindResponse(i, arrayList);
    }

    public void onOafConnectionLost(com.oplus.ocs.icdf.model.PeerAgent peerAgent, int i) {
        Log.println(6, TAG, "invalid implementation of OafBaseAgentAdapter.onOafConnectionLost, it should be override!");
    }

    public void onOafConnectionRequest(com.oplus.ocs.icdf.model.PeerAgent peerAgent) {
        Log.println(6, TAG, "invalid implementation of OafBaseAgentAdapter.onOafConnectionRequest, it should be override!");
    }

    public void onOafConnectionResponse(com.oplus.ocs.icdf.model.PeerAgent peerAgent, int i) {
        Log.println(6, TAG, "invalid implementation of OafBaseAgentAdapter.onOafConnectionResponse, it should be override!");
    }

    public void onOafFindResponse(int i, List<com.oplus.ocs.icdf.model.PeerAgent> list) {
        Log.println(6, TAG, "invalid implementation of OafBaseAgentAdapter.onOafFindResponse, it should be override!");
    }

    @Override // com.heytap.accessory.BaseAgent
    public final void onServiceConnectionRequested(PeerAgent peerAgent) {
        Log.println(4, TAG, "onServiceConnectionRequested, peerAgent " + peerAgent.getAgentId());
        onOafConnectionRequest(new com.oplus.ocs.icdf.model.a((BaseAgent) this, peerAgent, 1));
    }

    @Override // com.heytap.accessory.BaseAgent
    public final void onServiceConnectionResponse(PeerAgent peerAgent, BaseSocket baseSocket, int i) {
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

    @Override // com.heytap.accessory.BaseAgent, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    public void rejectConnection(com.oplus.ocs.icdf.model.a aVar) {
        rejectServiceConnectionRequest(aVar.a());
    }

    public void setClientAdapterListener(d dVar) {
        this.mClientAdapterListener = dVar;
    }

    public void setServerAdapterListener(d dVar) {
        this.mServerAdapterListener = dVar;
    }
}
