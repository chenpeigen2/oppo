package com.oplus.systemui.keyguard.clock;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.utils.ThreadUtils;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.clock.ClockSwitchHelper;
import com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import java.util.TimeZone;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClockSwitchHelper$mCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ ClockSwitchHelper this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onOSThemeChanged() {
        KgdLogUtil.i("ClockSwitchHelper", "onOSThemeChanged");
        this.this$0.refreshClockType(true);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSuperPowerSaveChanged(boolean z) {
        KgdLogUtil.i("ClockSwitchHelper", "onSuperPowerSaveChanged");
        this.this$0.refreshClockType(true);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeZoneChanged(TimeZone timeZone) {
        KeyguardVFXController$$ExternalSyntheticOutline0.m("onTimeZoneChanged ", timeZone.getDisplayName(), "ClockSwitchHelper");
        this.this$0.refreshClockType(false);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        KgdLogUtil.i("ClockSwitchHelper", "onUserSwitchComplete: " + i);
        ClockSwitchHelper clockSwitchHelper = this.this$0;
        ClockSwitchHelper.AnonymousClass1 anonymousClass1 = new ClockSwitchHelper.AnonymousClass1(3);
        anonymousClass1.this$0 = clockSwitchHelper;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnBackgroundThread(anonymousClass1);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "onUserSwitching: ", "ClockSwitchHelper");
        Object obj = this.this$0.weatherLock;
        ClockSwitchHelper clockSwitchHelper = this.this$0;
        synchronized (obj) {
            try {
                Pair pair = (Pair) clockSwitchHelper.userWeatherInfoCache.get(Integer.valueOf(i));
                clockSwitchHelper.locatedWeatherInfoCache = pair != null ? (WeatherInfoParseHelper.WeatherInfo) pair.getFirst() : null;
                clockSwitchHelper.residentWeatherInfoCache = pair != null ? (WeatherInfoParseHelper.WeatherInfo) pair.getSecond() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        ClockSwitchHelper clockSwitchHelper2 = this.this$0;
        ClockSwitchHelper.AnonymousClass1 anonymousClass1 = new ClockSwitchHelper.AnonymousClass1(5);
        anonymousClass1.this$0 = clockSwitchHelper2;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnBackgroundThread(anonymousClass1);
    }
}
