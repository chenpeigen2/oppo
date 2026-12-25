package com.oplus.systemui.aod.stealthmode;

import android.content.Context;
import com.oplus.systemui.aod.display.SmoothTransitionController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AodStealthModeManager$loadStealthSecurityMode$1$1 implements Runnable {
    public /* synthetic */ Context $it;

    @Override // java.lang.Runnable
    public final void run() {
        SmoothTransitionController.Companion companion = SmoothTransitionController.Companion;
        companion.getInstance(this.$it).setBackLightFullScreenAOD();
        companion.getInstance(this.$it).setDisplayStateByCurrentAodStyleType();
    }
}
