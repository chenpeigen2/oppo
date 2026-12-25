package com.oplus.systemui.flashlight;

import android.util.Log;
import com.oplus.systemui.flashlight.colortemerature.OplusColorTemperatureController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlavorOneFlashLightControllerExImpl$resetRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlavorOneFlashLightControllerExImpl this$0;

    public /* synthetic */ FlavorOneFlashLightControllerExImpl$resetRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "FlavorOneFlashLightControllerExImpl-->reset");
                }
                FlavorOneFlashLightControllerExImpl flavorOneFlashLightControllerExImpl = this.this$0;
                flavorOneFlashLightControllerExImpl.memoryFlashLightLevel = 0;
                OplusColorTemperatureController oplusColorTemperatureController = flavorOneFlashLightControllerExImpl.colorTemperatureController;
                oplusColorTemperatureController.seekBarDragged = false;
                oplusColorTemperatureController.memoryColorTemperature = 10;
                oplusColorTemperatureController.memoryProgress = 11;
                oplusColorTemperatureController.notifyLiteEffectColorTemperature();
                break;
            default:
                this.this$0.colorTemperatureController.refreshSeekBarUi();
                break;
        }
    }
}
