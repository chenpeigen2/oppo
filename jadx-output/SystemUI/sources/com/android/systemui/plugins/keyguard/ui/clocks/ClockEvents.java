package com.android.systemui.plugins.keyguard.ui.clocks;

import android.icu.util.TimeZone;
import com.android.systemui.plugins.annotations.ProtectedInterface;
import com.android.systemui.plugins.keyguard.data.model.AlarmData;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.plugins.keyguard.data.model.ZenData;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProtectedInterface(exTypes = {})
/* loaded from: classes3.dex */
public interface ClockEvents {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static void onBatteryLevelChanged(ClockEvents clockEvents, int i) {
            ClockEvents.super.onBatteryLevelChanged(i);
        }

        @Deprecated
        public static void onColorChange(ClockEvents clockEvents) {
            ClockEvents.super.onColorChange();
        }

        @Deprecated
        public static void onFinishedGoingToSleep(ClockEvents clockEvents) {
            ClockEvents.super.onFinishedGoingToSleep();
        }

        @Deprecated
        public static void onFinishedWakingUp(ClockEvents clockEvents) {
            ClockEvents.super.onFinishedWakingUp();
        }

        @Deprecated
        public static void onOSThemeChanged(ClockEvents clockEvents) {
            ClockEvents.super.onOSThemeChanged();
        }

        @Deprecated
        public static void onScreenTurnedOn(ClockEvents clockEvents) {
            ClockEvents.super.onScreenTurnedOn();
        }

        @Deprecated
        public static void onStartedGoingToSleep(ClockEvents clockEvents) {
            ClockEvents.super.onStartedGoingToSleep();
        }

        @Deprecated
        public static void onUserSwitchComplete(ClockEvents clockEvents, int i) {
            ClockEvents.super.onUserSwitchComplete(i);
        }

        @Deprecated
        public static void onUserSwitching(ClockEvents clockEvents, int i) {
            ClockEvents.super.onUserSwitching(i);
        }
    }

    void onAlarmDataChanged(AlarmData alarmData);

    default void onBatteryLevelChanged(int i) {
    }

    default void onColorChange() {
    }

    default void onFinishedGoingToSleep() {
    }

    default void onFinishedWakingUp() {
    }

    void onLocaleChanged(Locale locale);

    default void onOSThemeChanged() {
    }

    default void onScreenTurnedOn() {
    }

    default void onStartedGoingToSleep() {
    }

    void onTimeFormatChanged(TimeFormatKind timeFormatKind);

    void onTimeZoneChanged(TimeZone timeZone);

    default void onUserSwitchComplete(int i) {
    }

    default void onUserSwitching(int i) {
    }

    void onWeatherDataChanged(WeatherData weatherData);

    void onZenDataChanged(ZenData zenData);
}
