package com.oplus.systemui.aod.sensor;

import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.sensor.AodSensorManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AodSensorManager$1$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AodSensorManager.AnonymousClass1 f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ AodSensorManager$1$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                AodSensorManager.AnonymousClass1 anonymousClass1 = this.f$0;
                boolean z = this.f$1;
                AodSensorManager aodSensorManager = anonymousClass1.this$0;
                aodSensorManager.mProximityNear = z;
                AodManager.getInstance(aodSensorManager.mContext).setCurrentNearState(anonymousClass1.this$0.mProximityNear);
                AodManager.getInstance(anonymousClass1.this$0.mContext).setOnNearState(anonymousClass1.this$0.mProximityNear);
                if (LogUtil.getNormalDebug()) {
                    ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_AOD, "AodSensorManager", new StringBuilder("onSensorChanged: mProximityNear "), anonymousClass1.this$0.mProximityNear);
                }
                if (!AodData.getInstance(anonymousClass1.this$0.mContext).mHideFromReset) {
                    AodSensorManager aodSensorManager2 = anonymousClass1.this$0;
                    if (aodSensorManager2.mProximityNear && !AodData.getInstance(aodSensorManager2.mContext).mAodIsInShow) {
                        AodThreadUtil.removeCallbacksInWorkThread(anonymousClass1.this$0.mNotifyAodClockRunnable);
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_AOD, "AodSensorManager", "onSensorChanged: aod is not in show");
                            break;
                        }
                    } else {
                        AodSensorManager aodSensorManager3 = anonymousClass1.this$0;
                        if (!aodSensorManager3.mProximityNear && AodData.getInstance(aodSensorManager3.mContext).mAodIsInShow) {
                            AodThreadUtil.removeCallbacksInWorkThread(anonymousClass1.this$0.mNotifyAodClockRunnable);
                            if (LogUtil.getNormalDebug()) {
                                LogUtil.d(LogUtil.TAG_AOD, "AodSensorManager", "onSensorChanged: aod is already in show");
                                break;
                            }
                        } else if (!AodManager.getInstance(anonymousClass1.this$0.mContext).notNeedWakeAod()) {
                            AodThreadUtil.removeCallbacksInWorkThread(anonymousClass1.this$0.mNotifyAodClockRunnable);
                            AodThreadUtil.runOnWorkThread(anonymousClass1.this$0.mNotifyAodClockRunnable);
                            break;
                        }
                    }
                } else if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "AodSensorManager", "onSensorChanged: return for hide from reset");
                    break;
                }
                break;
            default:
                AodSensorManager.AnonymousClass1 anonymousClass12 = this.f$0;
                boolean z2 = this.f$1;
                AodSensorManager aodSensorManager4 = anonymousClass12.this$0;
                AodSensorManager.m10160$$Nest$mupdateAodUpsideDown(aodSensorManager4, aodSensorManager4.mContext, z2);
                break;
        }
    }
}
