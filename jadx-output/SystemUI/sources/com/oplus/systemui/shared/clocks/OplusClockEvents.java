package com.oplus.systemui.shared.clocks;

import android.icu.util.TimeZone;
import com.android.systemui.plugins.keyguard.data.model.AlarmData;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.plugins.keyguard.data.model.ZenData;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.TimeFormatKind;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusClockEvents implements ClockEvents {
    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onAlarmDataChanged(AlarmData alarmData) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onBatteryLevelChanged(int i) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onFinishedGoingToSleep() {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onLocaleChanged(Locale locale) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onOSThemeChanged() {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onScreenTurnedOn() {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onStartedGoingToSleep() {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onTimeFormatChanged(TimeFormatKind timeFormatKind) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onTimeZoneChanged(TimeZone timeZone) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onUserSwitchComplete(int i) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public final void onUserSwitching(int i) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onWeatherDataChanged(WeatherData weatherData) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onZenDataChanged(ZenData zenData) {
    }
}
