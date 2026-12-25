package com.android.systemui.statusbar.notification.interruption;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import com.android.internal.logging.UiEventLogger;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface VisualInterruptionSuppressor {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class EventLogData {
        private final String description;
        private final String number;

        public EventLogData(String str, String str2) {
            this.number = str;
            this.description = str2;
        }

        public final String component1() {
            return this.number;
        }

        public final String component2() {
            return this.description;
        }

        public final EventLogData copy(String str, String str2) {
            return new EventLogData(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EventLogData)) {
                return false;
            }
            EventLogData eventLogData = (EventLogData) obj;
            return Intrinsics.areEqual(this.number, eventLogData.number) && Intrinsics.areEqual(this.description, eventLogData.description);
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getNumber() {
            return this.number;
        }

        public final int hashCode() {
            return this.description.hashCode() + (this.number.hashCode() * 31);
        }

        public String toString() {
            return CarZone$$ExternalSyntheticOutline0.m("EventLogData(number=", this.number, ", description=", this.description, ")");
        }
    }

    EventLogData getEventLogData();

    String getReason();

    Set<VisualInterruptionType> getTypes();

    UiEventLogger.UiEventEnum getUiEventId();

    default boolean isSpammy() {
        return false;
    }

    default void start() {
    }
}
