package androidx.window.area;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WindowAreaCapability {
    private final Operation operation;
    private final Status status;

    public WindowAreaCapability(Operation operation, Status status) {
        this.operation = operation;
        this.status = status;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof WindowAreaCapability)) {
            return false;
        }
        WindowAreaCapability windowAreaCapability = (WindowAreaCapability) obj;
        return Intrinsics.areEqual(this.operation, windowAreaCapability.operation) && Intrinsics.areEqual(this.status, windowAreaCapability.status);
    }

    public final Operation getOperation() {
        return this.operation;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final int hashCode() {
        return (this.operation.rawValue * 31) + this.status.rawValue;
    }

    public String toString() {
        return "WindowAreaCapability [Operation: " + this.operation + ": Status: " + this.status + ']';
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Operation {
        public final int rawValue;
        public static final Companion Companion = new Companion(0);
        public static final Operation OPERATION_TRANSFER_TO_AREA = new Operation(0);
        public static final Operation OPERATION_PRESENT_ON_AREA = new Operation(1);

        public Operation(int i) {
            this.rawValue = i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && obj.getClass() == Operation.class && this.rawValue == ((Operation) obj).rawValue;
        }

        public final int hashCode() {
            return this.rawValue;
        }

        public String toString() {
            return equals(OPERATION_TRANSFER_TO_AREA) ? "TRANSFER" : equals(OPERATION_PRESENT_ON_AREA) ? "PRESENT" : "UNKNOWN";
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public /* synthetic */ Companion(int i) {
                this();
            }

            private Companion() {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Status {
        public final int rawValue;
        public static final Companion Companion = new Companion(0);
        private static final Status WINDOW_AREA_STATUS_UNKNOWN = new Status(0);
        public static final Status WINDOW_AREA_STATUS_UNSUPPORTED = new Status(1);
        public static final Status WINDOW_AREA_STATUS_UNAVAILABLE = new Status(2);
        public static final Status WINDOW_AREA_STATUS_AVAILABLE = new Status(3);
        public static final Status WINDOW_AREA_STATUS_ACTIVE = new Status(4);

        public Status(int i) {
            this.rawValue = i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof Status)) {
                return this.rawValue == ((Status) obj).rawValue;
            }
            return false;
        }

        public final int hashCode() {
            return this.rawValue;
        }

        public String toString() {
            return equals(WINDOW_AREA_STATUS_UNSUPPORTED) ? "UNSUPPORTED" : equals(WINDOW_AREA_STATUS_UNAVAILABLE) ? "UNAVAILABLE" : equals(WINDOW_AREA_STATUS_AVAILABLE) ? "AVAILABLE" : equals(WINDOW_AREA_STATUS_ACTIVE) ? "ACTIVE" : "UNKNOWN";
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public /* synthetic */ Companion(int i) {
                this();
            }

            public final Status getWINDOW_AREA_STATUS_UNKNOWN$window() {
                return Status.WINDOW_AREA_STATUS_UNKNOWN;
            }

            private Companion() {
            }
        }
    }
}
