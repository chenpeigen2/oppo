package com.android.systemui.qs;

import android.content.Context;
import android.view.ViewGroup;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.policy.FlashlightController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusFlashLightControllerEx {
    private final ActivityStarter activityStarter;
    private final Context context;
    private FlashlightController flashLightContrller;

    public OplusFlashLightControllerEx(Context context, ActivityStarter activityStarter) {
        this.context = context;
        this.activityStarter = activityStarter;
    }

    public void collectQsFlashlightStatusEvent(int i, boolean z) {
    }

    public int getColorTemperatureColor() {
        return 0;
    }

    public final FlashlightController getFlashLightContrller() {
        return this.flashLightContrller;
    }

    public boolean getNightLightOpened() {
        return false;
    }

    public void onFlashlightLevelChanged(int i) {
    }

    public void onSecondaryViewDismissed() {
    }

    public void onSecondaryViewShowed(ViewGroup viewGroup) {
    }

    public final void setFlashLightContrller(FlashlightController flashlightController) {
        this.flashLightContrller = flashlightController;
    }

    public void setFlashLightEnabled(boolean z) {
    }

    public void setFlashLightLevel(int i) {
    }
}
