package com.oplus.systemui.biometrics.finger;

import android.hardware.fingerprint.OplusFingerprintManager;
import android.util.Log;
import com.oplus.systemui.biometrics.finger.FingerPrintTimeStat;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FingerPrintTimeStat$sendFpTime$1 implements Runnable {
    public /* synthetic */ FingerPrintTimeStat.TimeStatData $timeStatData;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int stage4CostTime = (int) this.$timeStatData.getStage4CostTime();
            int stage5CostTime = (int) this.$timeStatData.getStage5CostTime();
            int stage6CostTime = (int) this.$timeStatData.getStage6CostTime();
            byte[] bArr = {(byte) (stage4CostTime >>> 24), (byte) (stage4CostTime >>> 16), (byte) (stage4CostTime >>> 8), (byte) stage4CostTime, (byte) (stage5CostTime >>> 24), (byte) (stage5CostTime >>> 16), (byte) (stage5CostTime >>> 8), (byte) stage5CostTime, (byte) (stage6CostTime >>> 24), (byte) (stage6CostTime >>> 16), (byte) (stage6CostTime >>> 8), (byte) stage6CostTime};
            OplusFingerprintManager oplusFingerprintManager = FingerPrintTimeStat.oplusFingerprintManager;
            if (oplusFingerprintManager != null) {
                oplusFingerprintManager.sendFingerprintCmd(-1, 1024, bArr);
            }
        } catch (Exception e) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FingerPrintTimeStat-->".concat("OplusFrameworkStatsLog Exception :" + e));
            }
        } catch (NoSuchMethodError unused) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FingerPrintTimeStat-->OplusFrameworkStatsLog NoSuchMethodError OPLUS_FINGERPRINT_UNLOCK_REPORTED");
            }
        }
    }
}
