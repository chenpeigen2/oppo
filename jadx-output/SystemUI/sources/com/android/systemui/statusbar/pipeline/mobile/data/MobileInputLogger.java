package com.android.systemui.statusbar.pipeline.mobile.data;

import android.content.Intent;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.satellite.NtnSignalStrength;
import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.mobile.MobileMappings;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MobileInputLogger {
    private final LogBuffer buffer;

    public MobileInputLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logActionCarrierConfigChanged() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(11);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null));
    }

    public final void logCarrierConfigChanged(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(15);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
            logMessageObtain.setInt1(i);
            logBuffer.commit(logMessageObtain);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "onCarrierConfigChanged subId:", "MobileInputLog-->", "SystemUi--Statusbar");
        }
    }

    public final void logDefaultDataSubRatConfig(MobileMappings.Config config) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(21);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
        logMessageObtain.setStr1(config.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logDefaultMobileIconGroup(SignalIcon$MobileIconGroup signalIcon$MobileIconGroup) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
        logMessageObtain.setStr1(signalIcon$MobileIconGroup.name);
        logBuffer.commit(logMessageObtain);
    }

    public final void logDefaultMobileIconMapping(Map<String, ? extends SignalIcon$MobileIconGroup> map) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(22);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
        logMessageObtain.setStr1(map.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logFetchedSubscriptions(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda4 mobileInputLogger$$ExternalSyntheticLambda4 = new MobileInputLogger$$ExternalSyntheticLambda4(0);
        mobileInputLogger$$ExternalSyntheticLambda4.f$0 = str;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda4, null));
    }

    public final void logImsConnectorReadyCallback(int i, int i2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(10);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logImsConnectorUnavailableCallback(int i, int i2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logMobileConnectionBroadcast(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda4 mobileInputLogger$$ExternalSyntheticLambda4 = new MobileInputLogger$$ExternalSyntheticLambda4(1);
        mobileInputLogger$$ExternalSyntheticLambda4.f$0 = str;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda4, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logNtnSignalStrengthChanged(NtnSignalStrength ntnSignalStrength, int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(19);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
        logMessageObtain.setInt1(ntnSignalStrength.getLevel());
        logMessageObtain.setInt2(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logOnCapabilitiesStatusChanged(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(18);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logOnCarrierNetworkChange(int i, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(8);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
            logMessageObtain.setInt1(i);
            logMessageObtain.setBool1(z);
            logBuffer.commit(logMessageObtain);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", MobileInputLogger$$ExternalSyntheticOutline0.m("onCarrierNetworkChange subId:", i, " active:", "MobileInputLog-->", z));
        }
    }

    public final void logOnCarrierRoamingNtnModeChanged(int i, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logOnDataActivity(int i, int i2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(16);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
        logMessageObtain.setInt1(i2);
        logMessageObtain.setInt2(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logOnDataConnectionStateChanged(int i, int i2, int i3) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(12);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
            logMessageObtain.setInt1(i3);
            logMessageObtain.setInt2(i);
            logMessageObtain.setStr1(String.valueOf(i2));
            logBuffer.commit(logMessageObtain);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(i2, "MobileInputLog-->", "SystemUi--Statusbar", FloatList$$ExternalSyntheticOutline0.m("onDataConnectionStateChanged subId:", i3, i, " dataState:", " networkType:"));
        }
    }

    public final void logOnDataEnabledChanged(int i, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(13);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
            logMessageObtain.setInt1(i);
            logMessageObtain.setBool1(z);
            logBuffer.commit(logMessageObtain);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", MobileInputLogger$$ExternalSyntheticOutline0.m("onDataEnabledChanged subId:", i, " enabled:", "MobileInputLog-->", z));
        }
    }

    public final void logOnDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo, int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(3);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
            logMessageObtain.setInt1(i);
            logMessageObtain.setStr1(telephonyDisplayInfo.toString());
            logMessageObtain.setBool1(telephonyDisplayInfo.isRoaming());
            logBuffer.commit(logMessageObtain);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "MobileInputLog-->".concat("onDisplayInfoChanged subId:" + i + " displayInfo:" + telephonyDisplayInfo));
        }
    }

    public final void logOnIconBlockCallbackChanged(boolean z, List<String> list) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda4 mobileInputLogger$$ExternalSyntheticLambda4 = new MobileInputLogger$$ExternalSyntheticLambda4(2);
        mobileInputLogger$$ExternalSyntheticLambda4.f$0 = list;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda4, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logOnImsRegistrationStatusChanged(int i, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logOnServiceStateChanged(ServiceState serviceState, int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(20);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
            logMessageObtain.setInt1(i);
            logMessageObtain.setBool1(serviceState.isEmergencyOnly());
            logMessageObtain.setBool2(serviceState.getRoaming());
            logMessageObtain.setStr1(serviceState.getOperatorAlphaShort());
            logBuffer.commit(logMessageObtain);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(serviceState.getDataRegState(), "MobileInputLog-->", "SystemUi--Statusbar", FloatList$$ExternalSyntheticOutline0.m("onServiceStateChanged subId:", i, serviceState.getVoiceRegState(), " serviceState voice:", " data:"));
        }
    }

    public final void logOnSignalStrengthsChanged(SignalStrength signalStrength, int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(1);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
            logMessageObtain.setInt1(i);
            logMessageObtain.setStr1(signalStrength.toString());
            logBuffer.commit(logMessageObtain);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "MobileInputLog-->".concat("onSignalStrengthsChanged subId:" + i + " signalStrength:" + signalStrength));
        }
    }

    public final void logOnSimStateChanged() {
        this.buffer.log("MobileInputLog", LogLevel.INFO, "onSimStateChanged", (Throwable) null);
    }

    public final void logOnSubscriptionsChanged() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(17);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            logBuffer.commit(logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null));
        }
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, "MobileInputLog", "onSubscriptionsChanged", null, 8);
    }

    public final void logPrioritizedNetworkAvailable(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(14);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logPrioritizedNetworkLost(int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logServiceProvidersUpdatedBroadcast(Intent intent) {
        int intExtra = intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1);
        boolean booleanExtra = intent.getBooleanExtra("android.telephony.extra.SHOW_SPN", false);
        String stringExtra = intent.getStringExtra("android.telephony.extra.SPN");
        String stringExtra2 = intent.getStringExtra("android.telephony.extra.DATA_SPN");
        boolean booleanExtra2 = intent.getBooleanExtra("android.telephony.extra.SHOW_PLMN", false);
        String stringExtra3 = intent.getStringExtra("android.telephony.extra.PLMN");
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
        logMessageObtain.setInt1(intExtra);
        logMessageObtain.setBool1(booleanExtra);
        logMessageObtain.setStr1(stringExtra);
        logMessageObtain.setStr2(stringExtra2);
        logMessageObtain.setBool2(booleanExtra2);
        logMessageObtain.setStr3(stringExtra3);
        logBuffer.commit(logMessageObtain);
    }

    public final void logServiceProvidersUpdatedBroadcastSkipped(int i, Intent intent) {
        int intExtra = intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1);
        boolean booleanExtra = intent.getBooleanExtra("android.telephony.extra.SHOW_SPN", false);
        String stringExtra = intent.getStringExtra("android.telephony.extra.SPN");
        String stringExtra2 = intent.getStringExtra("android.telephony.extra.DATA_SPN");
        boolean booleanExtra2 = intent.getBooleanExtra("android.telephony.extra.SHOW_PLMN", false);
        String stringExtra3 = intent.getStringExtra("android.telephony.extra.PLMN");
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(23);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(intExtra);
        logMessageObtain.setBool1(booleanExtra);
        logMessageObtain.setStr1(stringExtra);
        logMessageObtain.setStr2(stringExtra2);
        logMessageObtain.setBool2(booleanExtra2);
        logMessageObtain.setStr3(stringExtra3);
        logBuffer.commit(logMessageObtain);
    }

    public final void logTopLevelServiceStateBroadcastEmergencyOnly(int i, ServiceState serviceState) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        MobileInputLogger$$ExternalSyntheticLambda2 mobileInputLogger$$ExternalSyntheticLambda2 = new MobileInputLogger$$ExternalSyntheticLambda2(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", logLevel, mobileInputLogger$$ExternalSyntheticLambda2, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setBool1(serviceState.isEmergencyOnly());
        logBuffer.commit(logMessageObtain);
    }
}
