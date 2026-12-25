package com.android.systemui.display.data.repository;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DeviceStateRepository {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DeviceState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DeviceState[] $VALUES;
        public static final DeviceState CONCURRENT_DISPLAY;
        public static final DeviceState FOLDED;
        public static final DeviceState HALF_FOLDED;
        public static final DeviceState REAR_DISPLAY;
        public static final DeviceState REAR_DISPLAY_OUTER_DEFAULT;
        public static final DeviceState UNFOLDED;
        public static final DeviceState UNKNOWN;

        static {
            DeviceState deviceState = new DeviceState("FOLDED", 0);
            FOLDED = deviceState;
            DeviceState deviceState2 = new DeviceState("HALF_FOLDED", 1);
            HALF_FOLDED = deviceState2;
            DeviceState deviceState3 = new DeviceState("UNFOLDED", 2);
            UNFOLDED = deviceState3;
            DeviceState deviceState4 = new DeviceState("REAR_DISPLAY", 3);
            REAR_DISPLAY = deviceState4;
            DeviceState deviceState5 = new DeviceState("REAR_DISPLAY_OUTER_DEFAULT", 4);
            REAR_DISPLAY_OUTER_DEFAULT = deviceState5;
            DeviceState deviceState6 = new DeviceState("CONCURRENT_DISPLAY", 5);
            CONCURRENT_DISPLAY = deviceState6;
            DeviceState deviceState7 = new DeviceState("UNKNOWN", 6);
            UNKNOWN = deviceState7;
            DeviceState[] deviceStateArr = {deviceState, deviceState2, deviceState3, deviceState4, deviceState5, deviceState6, deviceState7};
            $VALUES = deviceStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(deviceStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static DeviceState valueOf(String str) {
            return (DeviceState) Enum.valueOf(DeviceState.class, str);
        }

        public static DeviceState[] values() {
            return (DeviceState[]) $VALUES.clone();
        }
    }

    StateFlow getState();
}
