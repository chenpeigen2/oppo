package com.android.mechanics.haptics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BreakpointHaptics {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GenericThreshold extends BreakpointHaptics {
        public static final GenericThreshold INSTANCE = new GenericThreshold();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof GenericThreshold);
        }

        public final int hashCode() {
            return 374190164;
        }

        public String toString() {
            return "GenericThreshold";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class None extends BreakpointHaptics {
        public static final None INSTANCE = new None();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof None);
        }

        public final int hashCode() {
            return 601637688;
        }

        public String toString() {
            return "None";
        }
    }
}
