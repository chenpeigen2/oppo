package com.android.systemui.keyguard.shared.model;

import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.oplus.systemui.seedlingservice.flashlight.FlashlightLiveAlertCard;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Reflection;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockSizeSetting {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClockSizeSetting[] $VALUES;
    public static final Companion Companion;
    public static final ClockSizeSetting DYNAMIC;
    public static final ClockSizeSetting SMALL;
    private static final String TAG;
    private final int settingValue;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ClockSizeSetting fromSettingValue(int i) {
            for (ClockSizeSetting clockSizeSetting : ClockSizeSetting.values()) {
                if (clockSizeSetting.getSettingValue() == i) {
                    return clockSizeSetting;
                }
            }
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Unrecognized clock setting value: ", ClockSizeSetting.TAG);
            return ClockSizeSetting.DYNAMIC;
        }
    }

    static {
        ClockSizeSetting clockSizeSetting = new ClockSizeSetting("DYNAMIC", 0, 1);
        DYNAMIC = clockSizeSetting;
        ClockSizeSetting clockSizeSetting2 = new ClockSizeSetting(FlashlightLiveAlertCard.SIZE_SMALL, 1, 0);
        SMALL = clockSizeSetting2;
        ClockSizeSetting[] clockSizeSettingArr = {clockSizeSetting, clockSizeSetting2};
        $VALUES = clockSizeSettingArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clockSizeSettingArr);
        Companion = new Companion();
        String simpleName = Reflection.getOrCreateKotlinClass(ClockSizeSetting.class).getSimpleName();
        simpleName.getClass();
        TAG = simpleName;
    }

    public ClockSizeSetting(String str, int i, int i2) {
        this.settingValue = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ClockSizeSetting valueOf(String str) {
        return (ClockSizeSetting) Enum.valueOf(ClockSizeSetting.class, str);
    }

    public static ClockSizeSetting[] values() {
        return (ClockSizeSetting[]) $VALUES.clone();
    }

    public final int getSettingValue() {
        return this.settingValue;
    }
}
