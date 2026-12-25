package com.android.keyguard;

import android.os.BatteryManager;
import android.os.Trace;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.settingslib.fuelgauge.BatteryStatus;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardUpdateMonitor f$0;

    public /* synthetic */ KeyguardUpdateMonitor$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int intProperty;
        int i = this.$r8$classId;
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.f$0;
        switch (i) {
            case 0:
                int i2 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                keyguardUpdateMonitor.updateFingerprintListeningState(2);
                break;
            case 1:
                int i3 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                KgdLogUtil.i("KeyguardUpdateMonitor", "Fp cancellation not received, transitioning to STOPPED");
                keyguardUpdateMonitor.mLogger.e("Fp cancellation not received, transitioning to STOPPED");
                boolean z = keyguardUpdateMonitor.mFingerprintRunningState == 3;
                keyguardUpdateMonitor.mFingerprintRunningState = 0;
                keyguardUpdateMonitor.mFingerprintDetectRunning = false;
                if (!z) {
                    keyguardUpdateMonitor.updateFingerprintListeningState(1);
                    break;
                } else {
                    keyguardUpdateMonitor.updateFingerprintListeningState(2);
                    break;
                }
            case 2:
                int i4 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                keyguardUpdateMonitor.updateFingerprintListeningState(2);
                break;
            case 3:
                keyguardUpdateMonitor.mLogger.d("Retrying fingerprint listening after power pressed error.");
                keyguardUpdateMonitor.updateFingerprintListeningState(0);
                break;
            case 4:
                BatteryManager batteryManager = (BatteryManager) keyguardUpdateMonitor.mContext.getSystemService(BatteryManager.class);
                if (batteryManager == null || (intProperty = batteryManager.getIntProperty(4)) < 0 || intProperty > 100) {
                    intProperty = -1;
                }
                BatteryStatus batteryStatus = new BatteryStatus();
                batteryStatus.status = 1;
                batteryStatus.level = intProperty;
                batteryStatus.plugged = 0;
                batteryStatus.chargingStatus = 1;
                batteryStatus.maxChargingWattage = 0;
                batteryStatus.present = true;
                batteryStatus.incompatibleCharger = Optional.empty();
                batteryStatus.health = 1;
                VarHandle.storeStoreFence();
                Executor executor = keyguardUpdateMonitor.mMainExecutor;
                KeyguardUpdateMonitor$$ExternalSyntheticLambda32 keyguardUpdateMonitor$$ExternalSyntheticLambda32 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda32(0);
                keyguardUpdateMonitor$$ExternalSyntheticLambda32.f$0 = keyguardUpdateMonitor;
                keyguardUpdateMonitor$$ExternalSyntheticLambda32.f$1 = batteryStatus;
                VarHandle.storeStoreFence();
                executor.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda32);
                break;
            case 5:
                int i5 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                int defaultSubscriptionId = SubscriptionManager.getDefaultSubscriptionId();
                ServiceState serviceStateForSubscriber = keyguardUpdateMonitor.mTelephonyManager.getServiceStateForSubscriber(defaultSubscriptionId);
                KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
                anonymousClass13.sendMessage(anonymousClass13.obtainMessage(330, defaultSubscriptionId, 0, serviceStateForSubscriber));
                break;
            case 6:
                int i6 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                keyguardUpdateMonitor.getSubscriptionInfo(true);
                break;
            case 7:
                int i7 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                keyguardUpdateMonitor.getClass();
                Trace.beginSection("#startBiometricWatchdog");
                if (keyguardUpdateMonitor.mFpm != null) {
                    keyguardUpdateMonitor.mLogger.scheduleWatchdog("fingerprint");
                    keyguardUpdateMonitor.mFpm.scheduleWatchdog();
                }
                Trace.endSection();
                break;
            default:
                int i8 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                List<SubscriptionInfo> subscriptionInfo = keyguardUpdateMonitor.getSubscriptionInfo(true);
                Executor executor2 = keyguardUpdateMonitor.mMainExecutor;
                KeyguardUpdateMonitor$$ExternalSyntheticLambda32 keyguardUpdateMonitor$$ExternalSyntheticLambda322 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda32(2);
                keyguardUpdateMonitor$$ExternalSyntheticLambda322.f$0 = keyguardUpdateMonitor;
                keyguardUpdateMonitor$$ExternalSyntheticLambda322.f$1 = subscriptionInfo;
                VarHandle.storeStoreFence();
                executor2.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda322);
                break;
        }
    }
}
