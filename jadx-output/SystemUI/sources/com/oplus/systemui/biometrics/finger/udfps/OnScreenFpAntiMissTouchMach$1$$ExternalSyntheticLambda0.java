package com.oplus.systemui.biometrics.finger.udfps;

import android.app.OplusActivityTaskManager;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.systemui.aod.display.OplusWakeUpController;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpAntiMissTouchMach;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OnScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ OnScreenFpAntiMissTouchMach.AnonymousClass1 f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        OnScreenFpAntiMissTouchMach.AnonymousClass1 anonymousClass1 = this.f$0;
        boolean z = this.f$1;
        OnScreenFpAntiMissTouchMach onScreenFpAntiMissTouchMach = anonymousClass1.this$0;
        OnScreenFpControl onScreenFpControl = onScreenFpAntiMissTouchMach.mFpControl;
        if (z) {
            try {
                OplusActivityTaskManager.getInstance().writeNodeFileByDevice(0, 199, "1");
            } catch (RemoteException e) {
                Log.d("OnScreenFpAntiMistouchMech", "writeNodeFileByDevice error" + e.getMessage());
            }
            onScreenFpControl.notifyCancelFpAuth(true, "proximityNear");
            return;
        }
        try {
            OplusActivityTaskManager.getInstance().writeNodeFileByDevice(0, 199, "0");
        } catch (RemoteException e2) {
            Log.d("OnScreenFpAntiMistouchMech", "writeNodeFileByDevice error" + e2.getMessage());
        }
        long proximityNearWhileTiltTime = OplusWakeUpController.Companion.getInstance(onScreenFpAntiMissTouchMach.mContext).getProximityNearWhileTiltTime();
        onScreenFpControl.notifyStartFpAuth(proximityNearWhileTiltTime > 0 && System.currentTimeMillis() - proximityNearWhileTiltTime <= 50);
    }
}
