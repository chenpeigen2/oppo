package com.oplus.ocs.icdf.commonchannel.oaf;

import android.content.Context;
import android.util.Log;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.heytap.accessory.BaseSocket;
import com.heytap.accessory.bean.PeerAgent;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.channel.client.data.Action;
import com.oplus.ndsf.pocsecuritylib.PocSecurity;
import com.oplus.ocs.icdf.OafBaseAgentAdapter;
import com.oplus.ocs.icdf.OafBaseJobAgentAdapter;
import com.oplus.ocs.icdf.a;
import com.oplus.ocs.icdf.commonchannel.CommonChannel;
import com.oplus.ocs.icdf.commonchannel.oaf.i;
import com.oplus.ocs.icdf.commonchannel.oaf.inner.OAFConnectionSocket;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class f extends com.oplus.ocs.icdf.commonchannel.b implements com.oplus.ocs.icdf.d {
    private final OafBaseAgentAdapter a;
    private final OafBaseJobAgentAdapter b;
    private final com.oplus.ocs.icdf.commonchannel.netty.c c;
    private final int d;
    private volatile boolean e = false;
    private com.oplus.ocs.icdf.commonchannel.oaf.inner.a f = null;
    private Map<String, a.b> g = new ConcurrentHashMap();
    private Map<String, a.b> h = new ConcurrentHashMap();
    private Map<String, CommonChannel> i = new ConcurrentHashMap();
    private Map<String, CommonChannel> j = new ConcurrentHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a implements BiConsumer<String, CommonChannel> {
        public a(f fVar) {
        }

        @Override // java.util.function.BiConsumer
        public void accept(String str, CommonChannel commonChannel) {
            commonChannel.close();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class b implements BiConsumer<String, CommonChannel> {
        public b(f fVar) {
        }

        @Override // java.util.function.BiConsumer
        public void accept(String str, CommonChannel commonChannel) {
            commonChannel.close();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class c implements OAFConnectionSocket.b {
        final /* synthetic */ com.oplus.ocs.icdf.model.a a;

        public c(com.oplus.ocs.icdf.model.a aVar) {
            this.a = aVar;
        }

        @Override // com.oplus.ocs.icdf.commonchannel.oaf.inner.OAFConnectionSocket.b
        public void a(PeerAgent peerAgent, int i) {
            f.this.c.a(this.a);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class d implements i.d {
        final /* synthetic */ com.oplus.ocs.icdf.model.a a;
        final /* synthetic */ i b;
        final /* synthetic */ BaseSocket c;

        public d(com.oplus.ocs.icdf.model.a aVar, i iVar, BaseSocket baseSocket) {
            this.a = aVar;
            this.b = iVar;
            this.c = baseSocket;
        }

        @Override // com.oplus.ocs.icdf.commonchannel.oaf.i.d
        public boolean onBytesReceived(byte[] bArr) throws Throwable {
            int i = 0;
            if (bArr.length != 78 || ((bArr[0] & FastPairConstants.GO_INTENT_NOT_SET) << 24) + ((bArr[1] & FastPairConstants.GO_INTENT_NOT_SET) << 16) + ((bArr[2] & FastPairConstants.GO_INTENT_NOT_SET) << 8) + (bArr[3] & FastPairConstants.GO_INTENT_NOT_SET) != 1768121446 || ((bArr[4] & FastPairConstants.GO_INTENT_NOT_SET) << 24) + ((bArr[5] & FastPairConstants.GO_INTENT_NOT_SET) << 16) + ((bArr[6] & FastPairConstants.GO_INTENT_NOT_SET) << 8) + (bArr[7] & FastPairConstants.GO_INTENT_NOT_SET) != 10) {
                return false;
            }
            int i2 = bArr[8] & FastPairConstants.GO_INTENT_NOT_SET;
            byte[] bArr2 = new byte[64];
            System.arraycopy(bArr, 10, bArr2, 0, 64);
            int i3 = ((bArr[74] & FastPairConstants.GO_INTENT_NOT_SET) << 24) + ((bArr[75] & FastPairConstants.GO_INTENT_NOT_SET) << 16) + ((bArr[76] & FastPairConstants.GO_INTENT_NOT_SET) << 8) + (bArr[77] & FastPairConstants.GO_INTENT_NOT_SET);
            ScheduledExecutorService scheduledExecutorService = com.oplus.ocs.icdf.utils.a.a;
            StringBuilder sb = new StringBuilder();
            boolean z = false;
            while (i < 4) {
                if (z) {
                    sb.append('.');
                }
                sb.append((i3 >> ((3 - i) * 8)) & 255);
                i++;
                z = true;
            }
            String string = sb.toString();
            f fVar = f.this;
            if (i2 == 1) {
                f.a(fVar, this.a, this.b, bArr2, string);
            } else {
                f.a(fVar, this.a, this.b, (OAFConnectionSocket) this.c, bArr2, string);
            }
            return true;
        }
    }

    public f(Context context, OafBaseAgentAdapter oafBaseAgentAdapter, int i) {
        this.d = i;
        this.a = oafBaseAgentAdapter;
        oafBaseAgentAdapter.setServerAdapterListener(this);
        this.c = new com.oplus.ocs.icdf.commonchannel.netty.c(context);
        this.b = null;
    }

    public static void a(f fVar, com.oplus.ocs.icdf.model.a aVar, i iVar, OAFConnectionSocket oAFConnectionSocket, byte[] bArr, String str) throws Throwable {
        fVar.getClass();
        String agentId = aVar.a().getAgentId();
        int transportType = aVar.a().getAccessory().getTransportType();
        Log.println(4, "ICDF.OafCommonChannelServer", KeyguardLogger$$ExternalSyntheticOutline0.m("createNettyChannel request ", agentId, ", transport type ", transportType));
        if (transportType != 1 && transportType != 8) {
            Log.println(6, "ICDF.OafCommonChannelServer", "Wifi or WiFi-P2P not connected, create NettyChannelServer failed");
            iVar.a(com.oplus.ocs.icdf.commonchannel.d.b(0, 0, null), true);
            return;
        }
        PocSecurity pocSecurity = new PocSecurity();
        byte[] bArrGenKeySpec = pocSecurity.genKeySpec();
        if (bArrGenKeySpec == null) {
            Log.println(6, "ICDF.OafCommonChannelServer", "generate encrypt key failed, create NettyChannelServer failed");
            iVar.a(com.oplus.ocs.icdf.commonchannel.d.b(0, 0, null), true);
            return;
        }
        com.oplus.ocs.icdf.commonchannel.b bVarA = fVar.c.a(aVar, str);
        if (bVarA == null) {
            Log.println(6, "ICDF.OafCommonChannelServer", "start NettyChannelServer failed");
            iVar.a(com.oplus.ocs.icdf.commonchannel.d.b(0, 0, null), true);
            return;
        }
        int iA = com.oplus.ocs.icdf.utils.a.a(str);
        int iA2 = bVarA.a();
        Log.println(4, "ICDF.OafCommonChannelServer", "NettyChannelServer , " + com.oplus.ocs.icdf.utils.b.a(str) + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + iA2);
        iVar.a(com.oplus.ocs.icdf.commonchannel.d.b(iA, iA2, bArrGenKeySpec), true);
        bVarA.a(aVar, new g(fVar, agentId, pocSecurity, bArr, iVar, oAFConnectionSocket));
    }

    public void b() {
        synchronized (this) {
            try {
                if (this.e) {
                    return;
                }
                this.e = true;
                Log.println(4, "ICDF.OafCommonChannelServer", KeyBaseController.VALUE_START_RESULT_CLOSE);
                this.i.forEach(new a(this));
                this.i.clear();
                this.j.forEach(new b(this));
                this.j.clear();
                this.c.a();
                com.oplus.ocs.icdf.commonchannel.oaf.inner.a aVar = this.f;
                if (aVar != null) {
                    aVar.b();
                    this.f = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized boolean c() {
        Log.println(4, "ICDF.OafCommonChannelServer", Action.LIFE_CIRCLE_VALUE_START);
        this.e = false;
        return true;
    }

    public f(Context context, OafBaseJobAgentAdapter oafBaseJobAgentAdapter, int i) {
        this.d = i;
        this.b = oafBaseJobAgentAdapter;
        oafBaseJobAgentAdapter.setServerAdapterListener(this);
        this.c = new com.oplus.ocs.icdf.commonchannel.netty.c(context);
        this.a = null;
    }

    @Override // com.oplus.ocs.icdf.commonchannel.b
    public void b(com.oplus.ocs.icdf.model.PeerAgent peerAgent, a.b bVar) {
        this.h.put(((com.oplus.ocs.icdf.model.a) peerAgent).a().getAgentId(), bVar);
    }

    public static void a(f fVar, com.oplus.ocs.icdf.model.a aVar, i iVar, byte[] bArr, String str) throws Throwable {
        fVar.getClass();
        String agentId = aVar.a().getAgentId();
        int transportType = aVar.a().getAccessory().getTransportType();
        Log.println(4, "ICDF.OafCommonChannelServer", KeyguardLogger$$ExternalSyntheticOutline0.m("createExtraNettyChannel request ", agentId, ", transport type ", transportType));
        if (transportType != 1 && transportType != 8) {
            Log.println(6, "ICDF.OafCommonChannelServer", "Wifi or WiFi-P2P not connected, create NettyChannelServer failed");
            iVar.a(com.oplus.ocs.icdf.commonchannel.d.b(0, 0, null), true);
            return;
        }
        PocSecurity pocSecurity = new PocSecurity();
        byte[] bArrGenKeySpec = pocSecurity.genKeySpec();
        if (bArrGenKeySpec == null) {
            Log.println(6, "ICDF.OafCommonChannelServer", "generate encrypt key failed, create NettyChannelServer failed");
            iVar.a(com.oplus.ocs.icdf.commonchannel.d.b(0, 0, null), true);
            return;
        }
        com.oplus.ocs.icdf.commonchannel.b bVarA = fVar.c.a(aVar, str);
        if (bVarA == null) {
            Log.println(6, "ICDF.OafCommonChannelServer", "start NettyChannelServer failed");
            iVar.a(com.oplus.ocs.icdf.commonchannel.d.b(0, 0, null), true);
            return;
        }
        int iA = com.oplus.ocs.icdf.utils.a.a(str);
        int iA2 = bVarA.a();
        Log.println(4, "ICDF.OafCommonChannelServer", "NettyChannelServer , " + com.oplus.ocs.icdf.utils.b.a(str) + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + iA2);
        iVar.a(com.oplus.ocs.icdf.commonchannel.d.b(iA, iA2, bArrGenKeySpec), true);
        bVarA.a(aVar, new h(fVar, agentId, pocSecurity, bArr));
    }

    @Override // com.oplus.ocs.icdf.commonchannel.b
    public void a(com.oplus.ocs.icdf.model.PeerAgent peerAgent, a.b bVar) {
        String agentId = ((com.oplus.ocs.icdf.model.a) peerAgent).a().getAgentId();
        Log.println(4, "ICDF.OafCommonChannelServer", "accept " + agentId);
        CommonChannel commonChannel = this.i.get(agentId);
        if (commonChannel != null) {
            Log.println(4, "ICDF.OafCommonChannelServer", "channel already exist " + agentId);
            bVar.a(0, commonChannel);
            return;
        }
        this.g.put(agentId, bVar);
    }

    @Override // com.oplus.ocs.icdf.d
    public void a(com.oplus.ocs.icdf.model.a aVar) {
        String agentId = aVar.a().getAgentId();
        synchronized (this) {
            try {
                if (this.e) {
                    return;
                }
                Log.println(4, "ICDF.OafCommonChannelServer", "destroy Common Channel peerAgent " + agentId);
                CommonChannel commonChannel = this.i.get(agentId);
                if (commonChannel != null) {
                    commonChannel.close();
                    this.i.remove(agentId);
                }
                CommonChannel commonChannel2 = this.j.get(agentId);
                if (commonChannel2 != null) {
                    commonChannel2.close();
                    this.j.remove(agentId);
                }
                this.h.remove(agentId);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.ocs.icdf.d
    public void a(com.oplus.ocs.icdf.model.a aVar, BaseSocket baseSocket, int i) {
        String agentId = aVar.a().getAgentId();
        Log.println(4, "ICDF.OafCommonChannelServer", KeyguardLogger$$ExternalSyntheticOutline0.m("onConnectionResponse, peerAgent ", agentId, ", result ", i));
        a.b bVarRemove = this.g.remove(agentId);
        if (bVarRemove == null) {
            Log.println(6, "ICDF.OafCommonChannelServer", "No createChannelRequest found, peerAgent " + agentId);
        } else {
            if (baseSocket instanceof OAFConnectionSocket) {
                OAFConnectionSocket oAFConnectionSocket = (OAFConnectionSocket) baseSocket;
                oAFConnectionSocket.a(new c(aVar));
                if (this.f == null) {
                    OafBaseAgentAdapter oafBaseAgentAdapter = this.a;
                    if (oafBaseAgentAdapter != null) {
                        this.f = new com.oplus.ocs.icdf.commonchannel.oaf.inner.a(oafBaseAgentAdapter);
                    } else {
                        this.f = new com.oplus.ocs.icdf.commonchannel.oaf.inner.a(this.b);
                    }
                }
                i iVar = new i(aVar, oAFConnectionSocket, this.f, this.d, this);
                this.i.put(agentId, iVar);
                bVarRemove.a(0, iVar);
                iVar.a(new d(aVar, iVar, baseSocket));
                return;
            }
            bVarRemove.a(i, null);
        }
    }
}
