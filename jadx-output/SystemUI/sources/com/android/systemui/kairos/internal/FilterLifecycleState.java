package com.android.systemui.kairos.internal;

import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModelKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface FilterLifecycleState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Active implements FilterLifecycleState {
        private final FilterNode node;

        public Active(FilterNode filterNode) {
            this.node = filterNode;
        }

        public final FilterNode getNode() {
            return this.node;
        }

        public String toString() {
            return "Active(node=" + this.node + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Dead implements FilterLifecycleState {
        public static final Dead INSTANCE = new Dead();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Dead);
        }

        public final int hashCode() {
            return -89240050;
        }

        public String toString() {
            return "Dead";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Inactive implements FilterLifecycleState {
        private final FilterActivator spec;

        public Inactive(FilterActivator filterActivator) {
            this.spec = filterActivator;
        }

        public final FilterActivator getSpec() {
            return this.spec;
        }

        public String toString() {
            return WifiNetworkModelKt.TYPE_INACTIVE;
        }
    }
}
