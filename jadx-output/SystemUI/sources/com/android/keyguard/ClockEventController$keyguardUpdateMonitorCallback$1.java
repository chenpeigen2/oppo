package com.android.keyguard;

import com.android.keyguard.ClockEventController;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents;
import java.util.TimeZone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockEventController$keyguardUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ ClockEventController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        ClockEventController clockEventController = this.this$0;
        clockEventController.isKeyguardVisible = z;
        if (z) {
            refreshTime();
        }
        ClockEventController.TimeListener smallTimeListener = clockEventController.getSmallTimeListener();
        if (smallTimeListener != null) {
            smallTimeListener.update(clockEventController.getShouldTimeListenerRun());
        }
        ClockEventController.TimeListener largeTimeListener = clockEventController.getLargeTimeListener();
        if (largeTimeListener != null) {
            largeTimeListener.update(clockEventController.getShouldTimeListenerRun());
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onOSThemeChanged() {
        ClockEvents events;
        ClockController clock = this.this$0.getClock();
        if (clock == null || (events = clock.getEvents()) == null) {
            return;
        }
        events.onOSThemeChanged();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeChanged() {
        refreshTime();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeFormatChanged() {
        ClockEventController clockEventController = this.this$0;
        ClockController clock = clockEventController.getClock();
        if (clock != null) {
            clock.getEvents().onTimeFormatChanged(clockEventController.getTimeFormatKind(null));
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeZoneChanged(TimeZone timeZone) {
        ClockController clock = this.this$0.getClock();
        if (clock != null) {
            clock.getEvents().onTimeZoneChanged(android.icu.util.TimeZone.getTimeZone(timeZone.getID()));
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        ClockEvents events;
        ClockEventController clockEventController = this.this$0;
        ClockController clock = clockEventController.getClock();
        if (clock != null && (events = clock.getEvents()) != null) {
            events.onUserSwitchComplete(i);
        }
        ClockController clock2 = clockEventController.getClock();
        if (clock2 != null) {
            clock2.getEvents().onTimeFormatChanged(clockEventController.getTimeFormatKind(Integer.valueOf(i)));
        }
        clockEventController.zenModeCallback.onNextAlarmChanged();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        ClockEvents events;
        ClockController clock = this.this$0.getClock();
        if (clock == null || (events = clock.getEvents()) == null) {
            return;
        }
        events.onUserSwitching(i);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onWeatherDataChanged(WeatherData weatherData) {
        ClockEventController clockEventController = this.this$0;
        clockEventController.weatherData = weatherData;
        ClockController clock = clockEventController.getClock();
        if (clock != null) {
            clock.getEvents().onWeatherDataChanged(weatherData);
        }
    }

    public final void refreshTime() {
        ClockFaceController largeClock;
        ClockFaceEvents events;
        ClockFaceController smallClock;
        ClockFaceEvents events2;
        ClockEventController clockEventController = this.this$0;
        ClockController clock = clockEventController.getClock();
        if (clock != null && (smallClock = clock.getSmallClock()) != null && (events2 = smallClock.getEvents()) != null) {
            events2.onTimeTick();
        }
        ClockController clock2 = clockEventController.getClock();
        if (clock2 == null || (largeClock = clock2.getLargeClock()) == null || (events = largeClock.getEvents()) == null) {
            return;
        }
        events.onTimeTick();
    }
}
