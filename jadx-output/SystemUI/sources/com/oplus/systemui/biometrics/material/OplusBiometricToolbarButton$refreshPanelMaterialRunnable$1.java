package com.oplus.systemui.biometrics.material;

import android.content.Context;
import com.coui.appcompat.toolbar.ToolbarMaterialEffectDelegate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBiometricToolbarButton$refreshPanelMaterialRunnable$1 implements Runnable {
    public /* synthetic */ Context $context;
    public /* synthetic */ OplusBiometricToolbarButton this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusBiometricToolbarButton oplusBiometricToolbarButton = this.this$0;
        oplusBiometricToolbarButton.refreshPanelWorkPending = false;
        if (oplusBiometricToolbarButton.toolbarEffectDelegate == null || this.this$0.getWidth() <= 0 || this.this$0.getHeight() <= 0) {
            return;
        }
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = this.this$0.toolbarEffectDelegate;
        if (toolbarMaterialEffectDelegate != null) {
            toolbarMaterialEffectDelegate.refreshRipple(this.$context);
        }
        this.this$0.invalidate();
    }
}
