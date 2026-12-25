package com.oplus.systemui.biometrics.finger;

import android.os.SystemProperties;
import android.util.Log;
import android.util.StatsEvent;
import android.util.StatsLog;
import com.oplus.systemui.biometrics.finger.FingerPrintTimeStat;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FingerPrintTimeStat$statsLogWrite$1 implements Runnable {
    public /* synthetic */ FingerPrintTimeStat.TimeStatData $timeStatData;
    public /* synthetic */ FingerPrintTimeStat this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if ((this.$timeStatData.getRepotType() == 2 && SystemProperties.getBoolean("persist.sys.janktracker.enable", false)) || (this.$timeStatData.getRepotType() == 1 && SystemProperties.getBoolean("persist.sys.strictmode.LocalPerfMonitor", false))) {
            try {
                StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
                builderNewBuilder.setAtomId(this.$timeStatData.getLogType());
                builderNewBuilder.writeLong(this.$timeStatData.getLogTime());
                builderNewBuilder.writeInt(this.$timeStatData.getRepotType());
                builderNewBuilder.writeString(this.$timeStatData.getPackageName());
                builderNewBuilder.writeInt(this.$timeStatData.getUnlockType());
                builderNewBuilder.writeLong(this.$timeStatData.getTouchDownTime());
                builderNewBuilder.writeLong(this.$timeStatData.getScreenTurningOnTime());
                builderNewBuilder.writeLong(this.$timeStatData.getScreenTurnedOnTime());
                builderNewBuilder.writeLong(this.$timeStatData.getAcquiredImageTime());
                builderNewBuilder.writeLong(this.$timeStatData.getAuthenticatedTime());
                builderNewBuilder.writeLong(this.$timeStatData.getKeyguardDoneTime());
                builderNewBuilder.writeLong(this.$timeStatData.getSystemUIKeyguardGoingAwayTime());
                builderNewBuilder.writeLong(this.$timeStatData.getStartKeyguardExitAnimationTime());
                builderNewBuilder.writeLong(this.$timeStatData.getEndKeyguardExitAnimationTime());
                builderNewBuilder.writeLong(this.$timeStatData.getKeyguardGoneTime());
                builderNewBuilder.writeLong(this.$timeStatData.getKeyguardViewInvisibleTime());
                builderNewBuilder.writeLong(this.$timeStatData.getKeyguardLayerHideTime());
                builderNewBuilder.writeLong(this.$timeStatData.getFinishedTime());
                builderNewBuilder.writeLong(this.$timeStatData.getStage1CostTime());
                builderNewBuilder.writeLong(this.$timeStatData.getStage2CostTime());
                builderNewBuilder.writeLong(this.$timeStatData.getStage3CostTime());
                builderNewBuilder.writeLong(this.$timeStatData.getTotalCostTime());
                builderNewBuilder.writeLong(this.$timeStatData.getStage4CostTime());
                builderNewBuilder.writeLong(this.$timeStatData.getStage5CostTime());
                builderNewBuilder.writeLong(this.$timeStatData.getStage6CostTime());
                builderNewBuilder.usePooledBuffer();
                StatsLog.write(builderNewBuilder.build());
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
}
