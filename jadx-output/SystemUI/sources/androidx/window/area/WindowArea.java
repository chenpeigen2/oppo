package androidx.window.area;

import androidx.window.area.WindowAreaCapability;
import androidx.window.layout.WindowMetrics;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WindowArea {
    private final Map<WindowAreaCapability.Operation, WindowAreaCapability> capabilityMap;
    private final WindowAreaToken token;
    private final Type type;
    private final WindowMetrics windowMetrics;

    public WindowArea(WindowMetrics windowMetrics, Type type, WindowAreaToken windowAreaToken, Map<WindowAreaCapability.Operation, WindowAreaCapability> map) {
        this.windowMetrics = windowMetrics;
        this.type = type;
        this.token = windowAreaToken;
        this.capabilityMap = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowArea)) {
            return false;
        }
        WindowArea windowArea = (WindowArea) obj;
        return Intrinsics.areEqual(this.windowMetrics, windowArea.windowMetrics) && Intrinsics.areEqual(this.token, windowArea.token) && Intrinsics.areEqual(this.type, windowArea.type) && Intrinsics.areEqual(this.capabilityMap.entrySet(), windowArea.capabilityMap.entrySet());
    }

    public final WindowAreaCapability getCapability(WindowAreaCapability.Operation operation) {
        WindowAreaCapability windowAreaCapability = this.capabilityMap.get(operation);
        return windowAreaCapability == null ? new WindowAreaCapability(operation, WindowAreaCapability.Status.WINDOW_AREA_STATUS_UNSUPPORTED) : windowAreaCapability;
    }

    public final Map<WindowAreaCapability.Operation, WindowAreaCapability> getCapabilityMap$window() {
        return this.capabilityMap;
    }

    public final WindowAreaToken getToken() {
        return this.token;
    }

    public final Type getType() {
        return this.type;
    }

    public final WindowMetrics getWindowMetrics() {
        return this.windowMetrics;
    }

    public final int hashCode() {
        return this.capabilityMap.entrySet().hashCode() + ((this.type.hashCode() + ((this.token.hashCode() + (this.windowMetrics.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "WindowAreaInfo{ Metrics: " + this.windowMetrics + ", type: " + this.type + ", Capabilities: " + this.capabilityMap.entrySet() + " }";
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Type {
        public static final Companion Companion = new Companion(0);
        public static final Type TYPE_REAR_FACING = new Type();

        public String toString() {
            return this != TYPE_REAR_FACING ? "UNKNOWN" : "REAR FACING";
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
}
