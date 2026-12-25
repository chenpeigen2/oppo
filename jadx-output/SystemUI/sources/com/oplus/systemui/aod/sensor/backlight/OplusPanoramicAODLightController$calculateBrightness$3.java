package com.oplus.systemui.aod.sensor.backlight;

import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPanoramicAODLightController$calculateBrightness$3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusPanoramicAODLightController this$0;

    public /* synthetic */ OplusPanoramicAODLightController$calculateBrightness$3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPanoramicAodStatController().onBrightnessLevelChanged(this.this$0.dozeBrightnessLuxRank);
                break;
            case 1:
                OplusPanoramicAODLightController.Companion.setCurScreenBrightness(this.this$0.getScreenBrightnessLevelAutomatic());
                break;
            default:
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPanoramicAodStatController().onBrightnessLevelChanged(this.this$0.dozeBrightnessLuxRank);
                break;
        }
    }
}
