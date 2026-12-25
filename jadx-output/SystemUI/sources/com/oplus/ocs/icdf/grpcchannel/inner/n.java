package com.oplus.ocs.icdf.grpcchannel.inner;

import com.oplus.ocs.icdf.model.PeerAgent;
import java.net.SocketAddress;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class n extends SocketAddress {
    private final PeerAgent a;

    public n(PeerAgent peerAgent) {
        peerAgent.getClass();
        this.a = peerAgent;
    }

    public boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.a.equals(((n) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }
}
