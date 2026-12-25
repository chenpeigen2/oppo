package com.android.systemui.kairos.internal;

import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModelKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MuxLifecycleState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Active implements MuxLifecycleState {
        private final MuxNode node;

        public Active(MuxNode muxNode) {
            this.node = muxNode;
        }

        public final MuxNode getNode() {
            return this.node;
        }

        public String toString() {
            return "Active(node=" + this.node + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Dead implements MuxLifecycleState {
        public static final Dead INSTANCE = new Dead();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Dead);
        }

        public final int hashCode() {
            return 1269218528;
        }

        public String toString() {
            return "Dead";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Inactive implements MuxLifecycleState {
        private final MuxActivator spec;

        public Inactive(MuxActivator muxActivator) {
            this.spec = muxActivator;
        }

        public final MuxActivator getSpec() {
            return this.spec;
        }

        public String toString() {
            return WifiNetworkModelKt.TYPE_INACTIVE;
        }
    }
}
