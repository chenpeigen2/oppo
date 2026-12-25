package com.android.systemui.plugins.keyguard.ui.clocks;

import android.icu.util.TimeZone;
import android.util.Log;
import com.android.systemui.plugins.PluginWrapper;
import com.android.systemui.plugins.ProtectedPluginListener;
import com.android.systemui.plugins.keyguard.data.model.AlarmData;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.plugins.keyguard.data.model.ZenData;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ClockEventsProtector implements ClockEvents, PluginWrapper<ClockEvents> {
    private static final String CLASS = "ClockEvents";
    private static final String TAG = "ClockEventsProtector";
    private boolean mHasError = false;
    private ClockEvents mInstance;
    private ProtectedPluginListener mListener;

    private ClockEventsProtector(ClockEvents clockEvents, ProtectedPluginListener protectedPluginListener) {
        this.mInstance = clockEvents;
        this.mListener = protectedPluginListener;
    }

    public static ClockEventsProtector protect(ClockEvents clockEvents, ProtectedPluginListener protectedPluginListener) {
        return clockEvents instanceof ClockEventsProtector ? (ClockEventsProtector) clockEvents : new ClockEventsProtector(clockEvents, protectedPluginListener);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onAlarmDataChanged(AlarmData alarmData) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.onAlarmDataChanged(alarmData);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: onAlarmDataChanged", e);
            this.mHasError = this.mListener.onFail(CLASS, "onAlarmDataChanged", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: onAlarmDataChanged", e2);
            this.mHasError = this.mListener.onFail(CLASS, "onAlarmDataChanged", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onBatteryLevelChanged(int i) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.onBatteryLevelChanged(i);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: onBatteryLevelChanged", e);
            this.mHasError = this.mListener.onFail(CLASS, "onBatteryLevelChanged", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: onBatteryLevelChanged", e2);
            this.mHasError = this.mListener.onFail(CLASS, "onBatteryLevelChanged", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onColorChange() {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.onColorChange();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: onColorChange", e);
            this.mHasError = this.mListener.onFail(CLASS, "onColorChange", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: onColorChange", e2);
            this.mHasError = this.mListener.onFail(CLASS, "onColorChange", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onFinishedGoingToSleep() {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.onFinishedGoingToSleep();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: onFinishedGoingToSleep", e);
            this.mHasError = this.mListener.onFail(CLASS, "onFinishedGoingToSleep", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: onFinishedGoingToSleep", e2);
            this.mHasError = this.mListener.onFail(CLASS, "onFinishedGoingToSleep", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onFinishedWakingUp() {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.onFinishedWakingUp();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: onFinishedWakingUp", e);
            this.mHasError = this.mListener.onFail(CLASS, "onFinishedWakingUp", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: onFinishedWakingUp", e2);
            this.mHasError = this.mListener.onFail(CLASS, "onFinishedWakingUp", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onLocaleChanged(Locale locale) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.onLocaleChanged(locale);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: onLocaleChanged", e);
            this.mHasError = this.mListener.onFail(CLASS, "onLocaleChanged", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: onLocaleChanged", e2);
            this.mHasError = this.mListener.onFail(CLASS, "onLocaleChanged", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onOSThemeChanged() {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.onOSThemeChanged();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: onOSThemeChanged", e);
            this.mHasError = this.mListener.onFail(CLASS, "onOSThemeChanged", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: onOSThemeChanged", e2);
            this.mHasError = this.mListener.onFail(CLASS, "onOSThemeChanged", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onScreenTurnedOn() {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.onScreenTurnedOn();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: onScreenTurnedOn", e);
            this.mHasError = this.mListener.onFail(CLASS, "onScreenTurnedOn", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: onScreenTurnedOn", e2);
            this.mHasError = this.mListener.onFail(CLASS, "onScreenTurnedOn", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onStartedGoingToSleep() {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.onStartedGoingToSleep();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: onStartedGoingToSleep", e);
            this.mHasError = this.mListener.onFail(CLASS, "onStartedGoingToSleep", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: onStartedGoingToSleep", e2);
            this.mHasError = this.mListener.onFail(CLASS, "onStartedGoingToSleep", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onTimeFormatChanged(TimeFormatKind timeFormatKind) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.onTimeFormatChanged(timeFormatKind);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: onTimeFormatChanged", e);
            this.mHasError = this.mListener.onFail(CLASS, "onTimeFormatChanged", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: onTimeFormatChanged", e2);
            this.mHasError = this.mListener.onFail(CLASS, "onTimeFormatChanged", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onTimeZoneChanged(TimeZone timeZone) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.onTimeZoneChanged(timeZone);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: onTimeZoneChanged", e);
            this.mHasError = this.mListener.onFail(CLASS, "onTimeZoneChanged", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: onTimeZoneChanged", e2);
            this.mHasError = this.mListener.onFail(CLASS, "onTimeZoneChanged", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onUserSwitchComplete(int i) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.onUserSwitchComplete(i);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: onUserSwitchComplete", e);
            this.mHasError = this.mListener.onFail(CLASS, "onUserSwitchComplete", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: onUserSwitchComplete", e2);
            this.mHasError = this.mListener.onFail(CLASS, "onUserSwitchComplete", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onUserSwitching(int i) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.onUserSwitching(i);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: onUserSwitching", e);
            this.mHasError = this.mListener.onFail(CLASS, "onUserSwitching", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: onUserSwitching", e2);
            this.mHasError = this.mListener.onFail(CLASS, "onUserSwitching", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onWeatherDataChanged(WeatherData weatherData) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.onWeatherDataChanged(weatherData);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: onWeatherDataChanged", e);
            this.mHasError = this.mListener.onFail(CLASS, "onWeatherDataChanged", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: onWeatherDataChanged", e2);
            this.mHasError = this.mListener.onFail(CLASS, "onWeatherDataChanged", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
    public void onZenDataChanged(ZenData zenData) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.onZenDataChanged(zenData);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: onZenDataChanged", e);
            this.mHasError = this.mListener.onFail(CLASS, "onZenDataChanged", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: onZenDataChanged", e2);
            this.mHasError = this.mListener.onFail(CLASS, "onZenDataChanged", e2);
        }
    }

    public String toString() {
        return String.format("ClockEventsProtector[%s]@%h", this.mInstance, Integer.valueOf(hashCode()));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.android.systemui.plugins.PluginWrapper
    public ClockEvents getPlugin() {
        return this.mInstance;
    }
}
