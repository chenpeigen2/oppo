package com.android.systemui.statusbar.policy;

import android.os.Handler;
import com.android.systemui.statusbar.policy.BatteryController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BatteryControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BatteryControllerImpl f$0;

    public /* synthetic */ BatteryControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        int i2 = 0;
        BatteryControllerImpl batteryControllerImpl = this.f$0;
        switch (i) {
            case 0:
                synchronized (batteryControllerImpl.mEstimateLock) {
                    batteryControllerImpl.mEstimate = null;
                    batteryControllerImpl.mEstimates.getClass();
                }
                batteryControllerImpl.mFetchingEstimate = false;
                Handler handler = batteryControllerImpl.mMainHandler;
                BatteryControllerImpl$$ExternalSyntheticLambda0 batteryControllerImpl$$ExternalSyntheticLambda0 = new BatteryControllerImpl$$ExternalSyntheticLambda0(1);
                batteryControllerImpl$$ExternalSyntheticLambda0.f$0 = batteryControllerImpl;
                VarHandle.storeStoreFence();
                handler.post(batteryControllerImpl$$ExternalSyntheticLambda0);
                return;
            default:
                synchronized (batteryControllerImpl.mFetchCallbacks) {
                    try {
                        String strGenerateTimeRemainingString = batteryControllerImpl.generateTimeRemainingString();
                        ArrayList arrayList = batteryControllerImpl.mFetchCallbacks;
                        int size = arrayList.size();
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            ((BatteryController.EstimateFetchCompletion) obj).onBatteryRemainingEstimateRetrieved(strGenerateTimeRemainingString);
                        }
                        batteryControllerImpl.mFetchCallbacks.clear();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
