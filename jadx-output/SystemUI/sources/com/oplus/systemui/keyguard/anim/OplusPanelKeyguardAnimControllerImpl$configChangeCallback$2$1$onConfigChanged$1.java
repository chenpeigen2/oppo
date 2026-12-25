package com.oplus.systemui.keyguard.anim;

import android.view.Choreographer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPanelKeyguardAnimControllerImpl$configChangeCallback$2$1$onConfigChanged$1 implements Choreographer.FrameCallback {
    public /* synthetic */ OplusPanelKeyguardAnimControllerImpl this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.this$0.reSendAllAnimScaleState();
    }
}
