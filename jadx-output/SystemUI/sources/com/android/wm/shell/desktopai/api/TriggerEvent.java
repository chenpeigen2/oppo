package com.android.wm.shell.desktopai.api;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TriggerEvent {
    private final String id;
    private final Map<String, Object> payload;
    private final TriggerEventType type;

    public /* synthetic */ TriggerEvent(TriggerEventType triggerEventType, String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(triggerEventType, str, (i & 4) != 0 ? MapsKt__MapsKt.emptyMap() : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TriggerEvent copy$default(TriggerEvent triggerEvent, TriggerEventType triggerEventType, String str, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            triggerEventType = triggerEvent.type;
        }
        if ((i & 2) != 0) {
            str = triggerEvent.id;
        }
        if ((i & 4) != 0) {
            map = triggerEvent.payload;
        }
        return triggerEvent.copy(triggerEventType, str, map);
    }

    public final TriggerEventType component1() {
        return this.type;
    }

    public final String component2() {
        return this.id;
    }

    public final Map<String, Object> component3() {
        return this.payload;
    }

    public final TriggerEvent copy(TriggerEventType triggerEventType, String str, Map<String, ? extends Object> map) {
        return new TriggerEvent(triggerEventType, str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TriggerEvent)) {
            return false;
        }
        TriggerEvent triggerEvent = (TriggerEvent) obj;
        return this.type == triggerEvent.type && Intrinsics.areEqual(this.id, triggerEvent.id) && Intrinsics.areEqual(this.payload, triggerEvent.payload);
    }

    public final String getId() {
        return this.id;
    }

    public final Map<String, Object> getPayload() {
        return this.payload;
    }

    public final TriggerEventType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.payload.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.id);
    }

    public String toString() {
        return "TriggerEvent(type=" + this.type + ", id=" + this.id + ", payload=" + this.payload + ")";
    }

    public TriggerEvent(TriggerEventType triggerEventType, String str, Map<String, ? extends Object> map) {
        this.type = triggerEventType;
        this.id = str;
        this.payload = map;
    }
}
