package com.oplus.systemui.keyguard.anim;

import android.view.Choreographer;
import com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPanelKeyguardAnimControllerImpl$playPanelSceneAnim$1 implements Choreographer.FrameCallback {
    public /* synthetic */ OplusPanelKeyguardAnimControllerImpl.PanelSceneAnim $sceneAnim;
    public /* synthetic */ long $token;
    public /* synthetic */ OplusPanelKeyguardAnimControllerImpl this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        long j2 = this.$token;
        OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = this.this$0;
        if (j2 != oplusPanelKeyguardAnimControllerImpl.panelAnimDeferredStartToken) {
            return;
        }
        oplusPanelKeyguardAnimControllerImpl.startPanelFractionAnimatorInternal(this.$sceneAnim, true);
    }
}
