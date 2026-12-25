package com.android.systemui.kairos.internal;

import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModelKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface DemuxLifecycleState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Active implements DemuxLifecycleState {
        private final DemuxNode node;

        public Active(DemuxNode demuxNode) {
            this.node = demuxNode;
        }

        public final DemuxNode getNode() {
            return this.node;
        }

        public String toString() {
            return "Active(node=" + this.node + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Dead implements DemuxLifecycleState {
        public static final Dead INSTANCE = new Dead();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Dead);
        }

        public final int hashCode() {
            return 560469345;
        }

        public String toString() {
            return "Dead";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Inactive implements DemuxLifecycleState {
        private final DemuxActivator spec;

        public Inactive(DemuxActivator demuxActivator) {
            this.spec = demuxActivator;
        }

        public final DemuxActivator getSpec() {
            return this.spec;
        }

        public String toString() {
            return WifiNetworkModelKt.TYPE_INACTIVE;
        }
    }
}
