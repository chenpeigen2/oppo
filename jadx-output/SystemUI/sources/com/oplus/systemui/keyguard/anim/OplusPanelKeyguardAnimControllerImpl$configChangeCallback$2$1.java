package com.oplus.systemui.keyguard.anim;

import android.content.res.Configuration;
import android.view.Choreographer;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPanelKeyguardAnimControllerImpl$configChangeCallback$2$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ OplusPanelKeyguardAnimControllerImpl this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = this.this$0;
        if (configuration == null) {
            return;
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLargeScreenFolding() && oplusPanelKeyguardAnimControllerImpl.curUiState == OplusPanelKeyguardAnimControllerImpl.PanelUiState.PANORAMIC_AOD) {
            Choreographer choreographer = Choreographer.getInstance();
            OplusPanelKeyguardAnimControllerImpl$configChangeCallback$2$1$onConfigChanged$1 oplusPanelKeyguardAnimControllerImpl$configChangeCallback$2$1$onConfigChanged$1 = new OplusPanelKeyguardAnimControllerImpl$configChangeCallback$2$1$onConfigChanged$1();
            oplusPanelKeyguardAnimControllerImpl$configChangeCallback$2$1$onConfigChanged$1.this$0 = oplusPanelKeyguardAnimControllerImpl;
            VarHandle.storeStoreFence();
            choreographer.postFrameCallback(oplusPanelKeyguardAnimControllerImpl$configChangeCallback$2$1$onConfigChanged$1);
        }
    }
}
