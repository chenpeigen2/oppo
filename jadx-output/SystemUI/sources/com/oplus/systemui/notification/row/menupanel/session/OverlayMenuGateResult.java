package com.oplus.systemui.notification.row.menupanel.session;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OverlayMenuGateResult {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Allow extends OverlayMenuGateResult {
        public static final Allow INSTANCE = new Allow();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Allow);
        }

        public final int hashCode() {
            return -1290655629;
        }

        public String toString() {
            return "Allow";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Deny extends OverlayMenuGateResult {
        private final String reason;

        public Deny(String str) {
            this.reason = str;
        }

        public final String getReason() {
            return this.reason;
        }
    }
}
