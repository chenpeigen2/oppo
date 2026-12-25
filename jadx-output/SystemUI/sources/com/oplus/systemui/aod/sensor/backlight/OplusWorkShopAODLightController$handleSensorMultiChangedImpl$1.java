package com.oplus.systemui.aod.sensor.backlight;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusWorkShopAODLightController$handleSensorMultiChangedImpl$1 implements Runnable {
    public /* synthetic */ int $brightness;

    @Override // java.lang.Runnable
    public final void run() {
        LogUtil.i$default(LogUtil.TAG_AOD, OplusAODLightController.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(this.$brightness, "handleSensorMultiChangedImpl, brightness="), null, 8);
        OplusOSAodManager.getInstance().setAODLightMode(this.$brightness);
    }
}
