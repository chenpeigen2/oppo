package com.oplus.systemui.keyguard;

import android.view.SurfaceControl;
import com.oplus.systemui.keyguard.anim.transition.OplusMultiLayerBlurManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardAffordanceHelper$applyLaunchBlur$1 implements Runnable {
    public /* synthetic */ int $blurRadius;
    public /* synthetic */ float $scale;
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceControl quickAffordanceBlurSurfaceControl = this.this$0.getQuickAffordanceBlurSurfaceControl();
        if (quickAffordanceBlurSurfaceControl == null) {
            return;
        }
        OplusMultiLayerBlurManager.INSTANCE.applyBlur(true, quickAffordanceBlurSurfaceControl, Integer.valueOf(this.$blurRadius), Float.valueOf(this.$scale), null);
    }
}
