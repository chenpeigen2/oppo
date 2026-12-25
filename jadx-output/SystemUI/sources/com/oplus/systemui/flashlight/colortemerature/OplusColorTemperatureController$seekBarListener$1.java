package com.oplus.systemui.flashlight.colortemerature;

import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.systemui.flashlight.FlavorOneFlashLightControllerExImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusColorTemperatureController$seekBarListener$1 implements COUISeekBar.OnSeekBarChangeListener {
    public /* synthetic */ OplusColorTemperatureController this$0;

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
        OplusColorTemperatureController oplusColorTemperatureController = this.this$0;
        if (i != oplusColorTemperatureController.memoryProgress || !z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusColorTemperatureController-->", "SystemUi--QuickSettings", FloatList$$ExternalSyntheticOutline0.m("memoryProgress:", oplusColorTemperatureController.memoryProgress, i, "  progress:", " fromUser:"), z);
            }
            oplusColorTemperatureController.memoryColorTemperature = cOUISeekBar.getProgress() <= 10 ? i : i - 1;
            oplusColorTemperatureController.memoryProgress = i;
            ((FlavorOneFlashLightControllerExImpl) oplusColorTemperatureController.callback).onColorTemperatureChanged(oplusColorTemperatureController.memoryColorTemperature << 3, z);
        }
        COUISeekBar colorTemperatureSliderLand = oplusColorTemperatureController.getColorTemperatureSliderLand();
        if (colorTemperatureSliderLand != null && colorTemperatureSliderLand != cOUISeekBar) {
            colorTemperatureSliderLand.setProgress(i);
        }
        oplusColorTemperatureController.notifyLiteEffectColorTemperature();
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusColorTemperatureController-->".concat("onStartTrackingTouch:" + cOUISeekBar));
        }
        this.this$0.seekBarDragged = true;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        OplusColorTemperatureController oplusColorTemperatureController = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusColorTemperatureController-->".concat("onStopTrackingTouch:" + cOUISeekBar));
        }
        oplusColorTemperatureController.memoryColorTemperature = cOUISeekBar.getProgress() <= 10 ? cOUISeekBar.getProgress() : cOUISeekBar.getProgress() - 1;
        oplusColorTemperatureController.memoryProgress = cOUISeekBar.getProgress();
    }
}
