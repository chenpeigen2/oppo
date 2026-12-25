package com.android.systemui.kairos.internal;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NodeConnection {
    private final PullNode directUpstream;
    private final PushNode schedulerUpstream;

    public NodeConnection(PullNode pullNode, PushNode pushNode) {
        this.directUpstream = pullNode;
        this.schedulerUpstream = pushNode;
    }

    public final PullNode component1() {
        return this.directUpstream;
    }

    public final PushNode component2() {
        return this.schedulerUpstream;
    }

    public final NodeConnection copy(PullNode pullNode, PushNode pushNode) {
        return new NodeConnection(pullNode, pushNode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NodeConnection)) {
            return false;
        }
        NodeConnection nodeConnection = (NodeConnection) obj;
        return Intrinsics.areEqual(this.directUpstream, nodeConnection.directUpstream) && Intrinsics.areEqual(this.schedulerUpstream, nodeConnection.schedulerUpstream);
    }

    public final PullNode getDirectUpstream() {
        return this.directUpstream;
    }

    public final PushNode getSchedulerUpstream() {
        return this.schedulerUpstream;
    }

    public final int hashCode() {
        return this.schedulerUpstream.hashCode() + (this.directUpstream.hashCode() * 31);
    }

    public String toString() {
        return "NodeConnection(directUpstream=" + this.directUpstream + ", schedulerUpstream=" + this.schedulerUpstream + ")";
    }
}
