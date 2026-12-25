package com.oplus.ocs.icdf.commonchannel.oaf;

import android.content.Context;
import android.util.Log;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.heytap.accessory.BaseSocket;
import com.oplus.ndsf.pocsecuritylib.PocSecurity;
import com.oplus.ocs.icdf.OafBaseAgentAdapter;
import com.oplus.ocs.icdf.OafBaseJobAgentAdapter;
import com.oplus.ocs.icdf.a;
import com.oplus.ocs.icdf.commonchannel.CommonChannel;
import com.oplus.ocs.icdf.commonchannel.oaf.inner.OAFConnectionSocket;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;
import java.io.IOException;
import java.net.Socket;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class a implements com.oplus.ocs.icdf.d {
    private final OafBaseAgentAdapter a;
    private final OafBaseJobAgentAdapter b;
    private final int c;
    private final Context d;
    private final Map<String, CommonChannel> e = new ConcurrentHashMap();
    private final Map<String, CommonChannel> f = new ConcurrentHashMap();
    private final Map<String, c> g = new ConcurrentHashMap();
    private final Map<String, a.InterfaceC0661a> h = new ConcurrentHashMap();
    private final Map<String, Boolean> i = new ConcurrentHashMap();
    private final Map<String, Boolean> j = new ConcurrentHashMap();
    private com.oplus.ocs.icdf.commonchannel.oaf.inner.a k = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.ocs.icdf.commonchannel.oaf.a$a, reason: collision with other inner class name */
    class RunnableC0663a implements Runnable {
        final /* synthetic */ a.InterfaceC0661a a;

        public RunnableC0663a(a aVar, a.InterfaceC0661a interfaceC0661a) {
            this.a = interfaceC0661a;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class b implements BiConsumer<String, CommonChannel> {
        public b(a aVar) {
        }

        @Override // java.util.function.BiConsumer
        public void accept(String str, CommonChannel commonChannel) {
            commonChannel.close();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class c {
        private final a.b a;
        private final int b;

        public c(a aVar, a.b bVar, int i, int i2) {
            this.a = bVar;
            this.b = i;
        }

        public a.b a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }
    }

    public a(Context context, OafBaseAgentAdapter oafBaseAgentAdapter, int i) {
        this.d = context;
        this.a = oafBaseAgentAdapter;
        this.c = i;
        oafBaseAgentAdapter.setClientAdapterListener(this);
        this.b = null;
    }

    @Override // com.oplus.ocs.icdf.d
    public void a(com.oplus.ocs.icdf.model.a aVar, BaseSocket baseSocket, int i) throws Throwable {
        String agentId = aVar.a().getAgentId();
        Log.println(4, "ICDF.OafCommonChannelClientAdapter", KeyguardLogger$$ExternalSyntheticOutline0.m("onConnectionResponse result ", i, ", peerAgent ", agentId));
        c cVar = this.g.get(agentId);
        if (cVar == null) {
            Log.println(6, "ICDF.OafCommonChannelClientAdapter", "No createChannelRequestInfo found!");
            return;
        }
        if (!(baseSocket instanceof OAFConnectionSocket)) {
            cVar.a().a(i, null);
            if (i != 10009) {
                this.g.remove(agentId);
                return;
            }
            return;
        }
        OAFConnectionSocket oAFConnectionSocket = (OAFConnectionSocket) baseSocket;
        if (this.k == null) {
            OafBaseAgentAdapter oafBaseAgentAdapter = this.a;
            if (oafBaseAgentAdapter != null) {
                this.k = new com.oplus.ocs.icdf.commonchannel.oaf.inner.a(oafBaseAgentAdapter);
            } else {
                this.k = new com.oplus.ocs.icdf.commonchannel.oaf.inner.a(this.b);
            }
        }
        i iVar = new i(aVar, oAFConnectionSocket, this.k, this.c, this);
        if (cVar.b() == 0) {
            a(aVar, 0, iVar);
            return;
        }
        int transportType = aVar.a().getAccessory().getTransportType();
        if (transportType != 1 && transportType != 8) {
            a(aVar, 2, iVar);
            return;
        }
        String deviceIpAddress = aVar.getPeerAccessory().getDeviceIpAddress();
        String agentId2 = aVar.a().getAgentId();
        Log.println(4, "ICDF.OafCommonChannelClientAdapter", "try to create NettyChannel, peerAgent " + agentId2);
        PocSecurity pocSecurity = new PocSecurity();
        byte[] bArrGenKeySpec = pocSecurity.genKeySpec();
        if (bArrGenKeySpec == null) {
            a(aVar, 2, iVar);
            return;
        }
        iVar.a(com.oplus.ocs.icdf.commonchannel.d.a(0, com.oplus.ocs.icdf.utils.a.a(deviceIpAddress), bArrGenKeySpec), true);
        this.i.put(agentId2, Boolean.TRUE);
        iVar.a(new com.oplus.ocs.icdf.commonchannel.oaf.c(this, agentId2, ((ScheduledThreadPoolExecutor) com.oplus.ocs.icdf.utils.a.a).schedule(new com.oplus.ocs.icdf.commonchannel.oaf.b(this, agentId2, iVar, aVar), 3000L, TimeUnit.MILLISECONDS), aVar, deviceIpAddress, iVar, pocSecurity, oAFConnectionSocket));
    }

    public a(Context context, OafBaseJobAgentAdapter oafBaseJobAgentAdapter, int i) {
        this.d = context;
        this.b = oafBaseJobAgentAdapter;
        this.c = i;
        oafBaseJobAgentAdapter.setClientAdapterListener(this);
        this.a = null;
    }

    public static com.oplus.ocs.icdf.commonchannel.netty.a a(a aVar, com.oplus.ocs.icdf.model.a aVar2, String str, int i) {
        aVar.getClass();
        String agentId = aVar2.getAgentId();
        if (i <= 0) {
            return null;
        }
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("createNettyChannel response ", agentId, ", server address ");
        sbM.append(com.oplus.ocs.icdf.utils.b.a(str));
        sbM.append(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        sbM.append(i);
        Log.println(4, "ICDF.OafCommonChannelClientAdapter", sbM.toString());
        com.oplus.ocs.icdf.commonchannel.netty.d dVar = new com.oplus.ocs.icdf.commonchannel.netty.d(new Socket());
        try {
            dVar.a(str, i);
            return new com.oplus.ocs.icdf.commonchannel.netty.a(aVar.d, aVar2, dVar);
        } catch (IOException unused) {
            Log.println(6, "ICDF.OafCommonChannelClientAdapter", "connect server failed " + agentId);
            return null;
        }
    }

    public void a(com.oplus.ocs.icdf.model.a aVar, int i, int i2, a.b bVar) {
        String agentId = aVar.a().getAgentId();
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "createChannel request ", agentId, ", protocol ", ", channelType ");
        sbM4621m.append(i2);
        Log.println(4, "ICDF.OafCommonChannelClientAdapter", sbM4621m.toString());
        CommonChannel commonChannel = this.e.get(agentId);
        if (commonChannel != null && !commonChannel.isClosed()) {
            Log.println(4, "ICDF.OafCommonChannelClientAdapter", "channel already exist " + agentId);
            bVar.a(10005, null);
            return;
        }
        if (this.g.containsKey(agentId)) {
            Log.println(4, "ICDF.OafCommonChannelClientAdapter", "connection request too frequently " + agentId);
            bVar.a(10009, null);
            return;
        }
        this.g.put(agentId, new c(this, bVar, i, i2));
        OafBaseAgentAdapter oafBaseAgentAdapter = this.a;
        if (oafBaseAgentAdapter != null) {
            oafBaseAgentAdapter.connectOafPeerAgent(aVar);
        } else {
            this.b.connectOafPeerAgent(aVar);
        }
    }

    public void a(com.oplus.ocs.icdf.model.a aVar, int i, a.b bVar) throws Throwable {
        String agentId = aVar.a().getAgentId();
        int transportType = aVar.a().getAccessory().getTransportType();
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "createExtraChannel request ", agentId, ", protocol ", ", transport type ");
        sbM4621m.append(transportType);
        Log.println(4, "ICDF.OafCommonChannelClientAdapter", sbM4621m.toString());
        CommonChannel commonChannel = this.f.get(agentId);
        if (commonChannel != null) {
            Log.println(5, "ICDF.OafCommonChannelClientAdapter", "createExtraChannel failed, extraChannel already exist");
            bVar.a(10005, commonChannel);
            return;
        }
        if (transportType != 1 && transportType != 8) {
            Log.println(6, "ICDF.OafCommonChannelClientAdapter", "createExtraChannel failed, transport type not supported");
            bVar.a(1, null);
            return;
        }
        if (i != 1) {
            Log.println(6, "ICDF.OafCommonChannelClientAdapter", "createExtraChannel failed, protocol not supported");
            bVar.a(1, null);
            return;
        }
        if (!this.e.containsKey(agentId)) {
            Log.println(6, "ICDF.OafCommonChannelClientAdapter", "createExtraChannel failed, cannot create extra channel without basic connection");
            bVar.a(1, null);
            return;
        }
        if (this.j.containsKey(agentId)) {
            Log.println(5, "ICDF.OafCommonChannelClientAdapter", "createExtraChannel failed, request too frequently");
            bVar.a(10009, null);
            return;
        }
        this.j.put(agentId, Boolean.TRUE);
        String deviceIpAddress = aVar.getPeerAccessory().getDeviceIpAddress();
        i iVar = (i) this.e.get(agentId);
        String agentId2 = aVar.a().getAgentId();
        Log.println(4, "ICDF.OafCommonChannelClientAdapter", "try to create ExtraNettyChannel, peerAgent " + agentId2);
        PocSecurity pocSecurity = new PocSecurity();
        byte[] bArrGenKeySpec = pocSecurity.genKeySpec();
        if (bArrGenKeySpec == null) {
            bVar.a(1, null);
            return;
        }
        iVar.a(com.oplus.ocs.icdf.commonchannel.d.a(1, com.oplus.ocs.icdf.utils.a.a(deviceIpAddress), bArrGenKeySpec), true);
        iVar.a(new e(this, agentId2, ((ScheduledThreadPoolExecutor) com.oplus.ocs.icdf.utils.a.a).schedule(new d(this, agentId2, iVar, bVar), 3000L, TimeUnit.MILLISECONDS), aVar, deviceIpAddress, iVar, bVar, pocSecurity));
    }

    @Override // com.oplus.ocs.icdf.d
    public void a(com.oplus.ocs.icdf.model.a aVar) {
        String agentId = aVar.a().getAgentId();
        Log.println(4, "ICDF.OafCommonChannelClientAdapter", "destroy CommonChannel, peerAgentId " + agentId);
        this.e.remove(agentId);
        CommonChannel commonChannel = this.f.get(agentId);
        if (commonChannel != null) {
            commonChannel.close();
            this.f.remove(agentId);
        }
        a.InterfaceC0661a interfaceC0661a = this.h.get(agentId);
        if (interfaceC0661a != null) {
            ((ScheduledThreadPoolExecutor) com.oplus.ocs.icdf.utils.a.a).execute(new RunnableC0663a(this, interfaceC0661a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.oplus.ocs.icdf.model.a aVar, int i, CommonChannel commonChannel) {
        String agentId = aVar.a().getAgentId();
        c cVar = this.g.get(agentId);
        if (commonChannel.isClosed()) {
            cVar.a().a(1, null);
        } else {
            this.e.put(agentId, commonChannel);
            a.b bVarA = cVar.a();
            if (bVarA instanceof a.InterfaceC0661a) {
                this.h.put(agentId, (a.InterfaceC0661a) bVarA);
            }
            bVarA.a(i, commonChannel);
        }
        this.g.remove(agentId);
    }

    public void a() {
        Log.println(4, "ICDF.OafCommonChannelClientAdapter", KeyBaseController.VALUE_START_RESULT_CLOSE);
        com.oplus.ocs.icdf.commonchannel.oaf.inner.a aVar = this.k;
        if (aVar != null) {
            aVar.b();
            this.k = null;
        }
        this.f.forEach(new b(this));
        this.f.clear();
    }
}
