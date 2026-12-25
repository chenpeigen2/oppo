package com.android.personalcontext.ace.visualizer.templates.call;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CallVisualizerRow {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FullLength extends CallVisualizerRow {
        private final CallVisualizerFullLengthRow value;

        public FullLength(CallVisualizerFullLengthRow callVisualizerFullLengthRow) {
            this.value = callVisualizerFullLengthRow;
        }

        public final CallVisualizerFullLengthRow component1() {
            return this.value;
        }

        public final FullLength copy(CallVisualizerFullLengthRow callVisualizerFullLengthRow) {
            return new FullLength(callVisualizerFullLengthRow);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FullLength) && Intrinsics.areEqual(this.value, ((FullLength) obj).value);
        }

        public final CallVisualizerFullLengthRow getValue() {
            return this.value;
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "FullLength(value=" + this.value + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HalfHalfSplit extends CallVisualizerRow {
        private final CallVisualizerTwoItemRow value;

        public HalfHalfSplit(CallVisualizerTwoItemRow callVisualizerTwoItemRow) {
            this.value = callVisualizerTwoItemRow;
        }

        public final CallVisualizerTwoItemRow component1() {
            return this.value;
        }

        public final HalfHalfSplit copy(CallVisualizerTwoItemRow callVisualizerTwoItemRow) {
            return new HalfHalfSplit(callVisualizerTwoItemRow);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof HalfHalfSplit) && Intrinsics.areEqual(this.value, ((HalfHalfSplit) obj).value);
        }

        public final CallVisualizerTwoItemRow getValue() {
            return this.value;
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "HalfHalfSplit(value=" + this.value + ")";
        }
    }
}
