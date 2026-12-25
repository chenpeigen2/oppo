package com.android.systemui.statusbar.notification.headsup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NextHunPriority {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HigherPriority extends NextHunPriority {
        public static final HigherPriority INSTANCE = new HigherPriority();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof HigherPriority);
        }

        public final int hashCode() {
            return -1679143034;
        }

        public String toString() {
            return "HigherPriority";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LowerPriority extends NextHunPriority {
        public static final LowerPriority INSTANCE = new LowerPriority();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof LowerPriority);
        }

        public final int hashCode() {
            return -671242638;
        }

        public String toString() {
            return "LowerPriority";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReplaceImmediately extends NextHunPriority {
        private final String message;

        public ReplaceImmediately(String str) {
            this.message = str;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SamePriority extends NextHunPriority {
        public static final SamePriority INSTANCE = new SamePriority();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SamePriority);
        }

        public final int hashCode() {
            return 2135597021;
        }

        public String toString() {
            return "SamePriority";
        }
    }
}
