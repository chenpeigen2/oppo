package com.oplus.systemui.subdisplay.aod.fullscreen;

import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.off.battery.BatteryStatus;
import com.oplus.systemui.aod.sensor.AodSensorManager;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodSubFullscreenPolicy$hideAod$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AodSubFullscreenPolicy this$0;

    public /* synthetic */ AodSubFullscreenPolicy$hideAod$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Consumer consumer;
        switch (this.$r8$classId) {
            case 0:
                Consumer consumer2 = this.this$0.mUpdateCallback;
                if (consumer2 != null) {
                    consumer2.accept(2);
                    break;
                }
                break;
            case 1:
                AodSubFullscreenPolicy aodSubFullscreenPolicy = this.this$0;
                aodSubFullscreenPolicy.mBatteryStatus = new BatteryStatus(aodSubFullscreenPolicy.getMContext());
                boolean zAccess$checkShowAod = AodSubFullscreenPolicy.access$checkShowAod(this.this$0);
                AodSubFullscreenPolicy aodSubFullscreenPolicy2 = this.this$0;
                if (!zAccess$checkShowAod) {
                    Consumer consumer3 = aodSubFullscreenPolicy2.mUpdateCallback;
                    if (consumer3 != null) {
                        consumer3.accept(5);
                        break;
                    }
                } else {
                    AodSubFullscreenPolicy.access$showAod(aodSubFullscreenPolicy2);
                    AodSubFullscreenPolicy.access$registerHideBroadcast(this.this$0);
                    OplusOSAodManager.getInstance().mAodDisplayStateChange = this.this$0.mAodDisplayStateListener;
                    AodSensorManager.getInstance(this.this$0.getMContext()).registerSensor();
                    AodSubFullscreenPolicy.access$registerTimeUpdateBroadcast(this.this$0);
                    break;
                }
                break;
            case 2:
                AodSubFullscreenPolicy.access$resetAod(this.this$0);
                AodSubFullscreenPolicy.access$unRegisterHideBroadcast(this.this$0);
                OplusOSAodManager.getInstance().mAodDisplayStateChange = null;
                AodSensorManager.getInstance(this.this$0.getMContext()).unRegisterSensor();
                AodSensorManager.getInstance(this.this$0.getMContext()).clear();
                AodSubFullscreenPolicy.access$unRegisterTimeUpdateBroadcast(this.this$0);
                this.this$0.mBatteryStatus = null;
                break;
            case 3:
                Consumer consumer4 = this.this$0.mUpdateCallback;
                if (consumer4 != null) {
                    consumer4.accept(3);
                    break;
                }
                break;
            default:
                if (!AodData.getInstance(this.this$0.getMContext()).mAodIsInShow && (consumer = this.this$0.mUpdateCallback) != null) {
                    consumer.accept(1);
                    break;
                }
                break;
        }
    }
}
