package com.oplus.ocs.icdf.model;

import com.oplus.ocs.icdf.BaseAgent;
import com.oplus.ocs.icdf.BaseJobAgent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class a extends PeerAgent {
    private com.heytap.accessory.bean.PeerAgent a;

    public a(BaseAgent baseAgent, com.heytap.accessory.bean.PeerAgent peerAgent, int i) {
        setAppName(peerAgent.getAppName());
        setAppOrn(peerAgent.getAppHash());
        setServiceUrn(peerAgent.getAgentId());
        setServiceType(peerAgent.getAgentId());
        setPeerAccessory(new PeerAccessory(peerAgent.getAccessory()));
        a(peerAgent);
    }

    public void a(com.heytap.accessory.bean.PeerAgent peerAgent) {
        this.a = peerAgent;
    }

    @Override // com.oplus.ocs.icdf.model.PeerAgent
    public String getAgentId() {
        return this.a.getAgentId();
    }

    public com.heytap.accessory.bean.PeerAgent a() {
        return this.a;
    }

    public a(BaseJobAgent baseJobAgent, com.heytap.accessory.bean.PeerAgent peerAgent, int i) {
        setAppName(peerAgent.getAppName());
        setAppOrn(peerAgent.getAppHash());
        setServiceUrn(peerAgent.getAgentId());
        setServiceType(peerAgent.getAgentId());
        setPeerAccessory(new PeerAccessory(peerAgent.getAccessory()));
        a(peerAgent);
    }
}
