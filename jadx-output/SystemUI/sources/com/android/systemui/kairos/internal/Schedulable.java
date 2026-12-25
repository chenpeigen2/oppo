package com.android.systemui.kairos.internal;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface Schedulable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class M implements Schedulable {
        private final MuxDeferredNode muxMover;

        public M(MuxDeferredNode muxDeferredNode) {
            this.muxMover = muxDeferredNode;
        }

        public final MuxDeferredNode component1() {
            return this.muxMover;
        }

        public final M copy(MuxDeferredNode muxDeferredNode) {
            return new M(muxDeferredNode);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof M) && Intrinsics.areEqual(this.muxMover, ((M) obj).muxMover);
        }

        public final MuxDeferredNode getMuxMover() {
            return this.muxMover;
        }

        public final int hashCode() {
            return this.muxMover.hashCode();
        }

        public String toString() {
            return "M(muxMover=" + this.muxMover + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class N implements Schedulable {
        private final SchedulableNode node;

        public N(SchedulableNode schedulableNode) {
            this.node = schedulableNode;
        }

        public final SchedulableNode component1() {
            return this.node;
        }

        public final N copy(SchedulableNode schedulableNode) {
            return new N(schedulableNode);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof N) && Intrinsics.areEqual(this.node, ((N) obj).node);
        }

        public final SchedulableNode getNode() {
            return this.node;
        }

        public final int hashCode() {
            return this.node.hashCode();
        }

        public String toString() {
            return "N(node=" + this.node + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class O implements Schedulable {
        private final Output output;

        public O(Output output) {
            this.output = output;
        }

        public final Output component1() {
            return this.output;
        }

        public final O copy(Output output) {
            return new O(output);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof O) && Intrinsics.areEqual(this.output, ((O) obj).output);
        }

        public final Output getOutput() {
            return this.output;
        }

        public final int hashCode() {
            return this.output.hashCode();
        }

        public String toString() {
            return "O(output=" + this.output + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class S implements Schedulable {
        private final StateSource state;

        public S(StateSource stateSource) {
            this.state = stateSource;
        }

        public final StateSource component1() {
            return this.state;
        }

        public final S copy(StateSource stateSource) {
            return new S(stateSource);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof S) && Intrinsics.areEqual(this.state, ((S) obj).state);
        }

        public final StateSource getState() {
            return this.state;
        }

        public final int hashCode() {
            return this.state.hashCode();
        }

        public String toString() {
            return "S(state=" + this.state + ")";
        }
    }
}
