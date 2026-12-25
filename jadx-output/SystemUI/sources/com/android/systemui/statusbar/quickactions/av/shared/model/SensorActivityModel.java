package com.android.systemui.statusbar.quickactions.av.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SensorActivityModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Active extends SensorActivityModel {
        private final Sensors sensors;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Sensors {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ Sensors[] $VALUES;
            public static final Sensors CAMERA;
            public static final Sensors CAMERA_AND_MICROPHONE;
            public static final Sensors MICROPHONE;

            static {
                Sensors sensors = new Sensors("CAMERA", 0);
                CAMERA = sensors;
                Sensors sensors2 = new Sensors("MICROPHONE", 1);
                MICROPHONE = sensors2;
                Sensors sensors3 = new Sensors("CAMERA_AND_MICROPHONE", 2);
                CAMERA_AND_MICROPHONE = sensors3;
                Sensors[] sensorsArr = {sensors, sensors2, sensors3};
                $VALUES = sensorsArr;
                $ENTRIES = EnumEntriesKt.enumEntries(sensorsArr);
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static Sensors valueOf(String str) {
                return (Sensors) Enum.valueOf(Sensors.class, str);
            }

            public static Sensors[] values() {
                return (Sensors[]) $VALUES.clone();
            }
        }

        public Active(Sensors sensors) {
            this.sensors = sensors;
        }

        public final Sensors component1() {
            return this.sensors;
        }

        public final Active copy(Sensors sensors) {
            return new Active(sensors);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Active) && this.sensors == ((Active) obj).sensors;
        }

        public final Sensors getSensors() {
            return this.sensors;
        }

        public final int hashCode() {
            return this.sensors.hashCode();
        }

        public String toString() {
            return "Active(sensors=" + this.sensors + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Inactive extends SensorActivityModel {
        public static final Inactive INSTANCE = new Inactive();
    }
}
