package com.android.wm.shell.desktopai.api.config;

import com.android.wm.shell.desktopai.api.TriggerEvent;
import com.android.wm.shell.desktopai.api.TriggerEventType;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class TriggerStrategy {
    public /* synthetic */ TriggerStrategy(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract boolean matches(TriggerEvent triggerEvent);

    private TriggerStrategy() {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SystemEvent extends TriggerStrategy {
        private final String eventId;
        private final Map<String, Object> filters;

        public /* synthetic */ SystemEvent(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? MapsKt__MapsKt.emptyMap() : map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SystemEvent copy$default(SystemEvent systemEvent, String str, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = systemEvent.eventId;
            }
            if ((i & 2) != 0) {
                map = systemEvent.filters;
            }
            return systemEvent.copy(str, map);
        }

        public final String component1() {
            return this.eventId;
        }

        public final Map<String, Object> component2() {
            return this.filters;
        }

        public final SystemEvent copy(String str, Map<String, ? extends Object> map) {
            return new SystemEvent(str, map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SystemEvent)) {
                return false;
            }
            SystemEvent systemEvent = (SystemEvent) obj;
            return Intrinsics.areEqual(this.eventId, systemEvent.eventId) && Intrinsics.areEqual(this.filters, systemEvent.filters);
        }

        public final String getEventId() {
            return this.eventId;
        }

        public final Map<String, Object> getFilters() {
            return this.filters;
        }

        public int hashCode() {
            return this.filters.hashCode() + (this.eventId.hashCode() * 31);
        }

        @Override // com.android.wm.shell.desktopai.api.config.TriggerStrategy
        public boolean matches(TriggerEvent triggerEvent) {
            if (triggerEvent.getType() != TriggerEventType.SYSTEM || !Intrinsics.areEqual(triggerEvent.getId(), this.eventId)) {
                return false;
            }
            Map<String, Object> map = this.filters;
            if (map.isEmpty()) {
                return true;
            }
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                if (!Intrinsics.areEqual(triggerEvent.getPayload().get(key), entry.getValue())) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return "SystemEvent(eventId=" + this.eventId + ", filters=" + this.filters + ")";
        }

        public SystemEvent(String str, Map<String, ? extends Object> map) {
            super(null);
            this.eventId = str;
            this.filters = map;
        }
    }
}
