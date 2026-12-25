package com.android.keyguard;

import android.hardware.fingerprint.FingerprintManager;
import android.telephony.SubscriptionInfo;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.settingslib.fuelgauge.BatteryStatus;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.util.Assert;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$$ExternalSyntheticLambda32 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ KeyguardUpdateMonitor$$ExternalSyntheticLambda32(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) this.f$0;
                BatteryStatus batteryStatus = (BatteryStatus) this.f$1;
                if (keyguardUpdateMonitor.mBatteryStatus == null) {
                    keyguardUpdateMonitor.handleBatteryUpdate(batteryStatus);
                    return;
                }
                return;
            case 1:
                KeyguardUpdateMonitor keyguardUpdateMonitor2 = (KeyguardUpdateMonitor) this.f$0;
                WeatherData weatherData = (WeatherData) this.f$1;
                int i = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                Assert.isMainThread();
                for (int i2 = 0; i2 < keyguardUpdateMonitor2.mCallbacks.size(); i2++) {
                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor2.mCallbacks.get(i2)).get();
                    if (keyguardUpdateMonitorCallback != null) {
                        keyguardUpdateMonitorCallback.onWeatherDataChanged(weatherData);
                    }
                }
                return;
            case 2:
                KeyguardUpdateMonitor keyguardUpdateMonitor3 = (KeyguardUpdateMonitor) this.f$0;
                List list = (List) this.f$1;
                int i3 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                if (list.isEmpty()) {
                    keyguardUpdateMonitor3.mSimLogger.v("onSubscriptionInfoChanged: list is null");
                } else {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        keyguardUpdateMonitor3.mSimLogger.logSubInfo((SubscriptionInfo) it.next());
                    }
                }
                ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < list.size(); i4++) {
                    SubscriptionInfo subscriptionInfo = (SubscriptionInfo) list.get(i4);
                    hashSet.add(Integer.valueOf(subscriptionInfo.getSubscriptionId()));
                    if (keyguardUpdateMonitor3.refreshSimState(subscriptionInfo.getSubscriptionId(), subscriptionInfo.getSimSlotIndex())) {
                        arrayList.add(subscriptionInfo);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                synchronized (keyguardUpdateMonitor3.mSimDataLockObject) {
                    try {
                        Iterator it2 = keyguardUpdateMonitor3.mSimDatasBySlotId.entrySet().iterator();
                        while (it2.hasNext()) {
                            KeyguardUpdateMonitor.SimData simData = (KeyguardUpdateMonitor.SimData) ((Map.Entry) it2.next()).getValue();
                            if (!hashSet.contains(Integer.valueOf(simData.subId))) {
                                keyguardUpdateMonitor3.mSimLogger.logInvalidSubId(simData.subId, simData.slotId);
                                it2.remove();
                                arrayList2.add(new KeyguardUpdateMonitor.SimData(simData.simState, simData.slotId, simData.subId));
                            }
                        }
                        for (int i5 = 0; i5 < arrayList.size(); i5++) {
                            KeyguardUpdateMonitor.SimData simData2 = (KeyguardUpdateMonitor.SimData) keyguardUpdateMonitor3.mSimDatasBySlotId.get(Integer.valueOf(((SubscriptionInfo) arrayList.get(i5)).getSimSlotIndex()));
                            if (simData2 == null) {
                                Log.w("KeyguardUpdateMonitor", "Null SimData for subscription: " + keyguardUpdateMonitor3.getEx().subscriptionInfoToString((SubscriptionInfo) arrayList.get(i5)));
                            } else {
                                arrayList2.add(new KeyguardUpdateMonitor.SimData(simData2.simState, simData2.slotId, simData2.subId));
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int size = arrayList2.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    KeyguardUpdateMonitor.SimData simData3 = (KeyguardUpdateMonitor.SimData) obj;
                    for (int i7 = 0; i7 < keyguardUpdateMonitor3.mCallbacks.size(); i7++) {
                        KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback2 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor3.mCallbacks.get(i7)).get();
                        if (keyguardUpdateMonitorCallback2 != null) {
                            keyguardUpdateMonitorCallback2.onSimStateChanged(simData3.subId, simData3.slotId, simData3.simState);
                        }
                    }
                }
                keyguardUpdateMonitor3.callbacksRefreshCarrierInfo();
                return;
            default:
                ((KeyguardUpdateMonitor.SafeFingerprintAuthCallback) this.f$0).mDelegate.onAuthenticationSucceeded((FingerprintManager.AuthenticationResult) this.f$1);
                return;
        }
    }
}
