package com.oplus.systemui.keyguard;

import android.view.Choreographer;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardViewMediatorExImpl$OplusAnimJankListener$startJankFrameCallback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ OplusKeyguardViewMediatorExImpl.OplusAnimJankListener this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        OplusKeyguardViewMediatorExImpl.OplusAnimJankListener oplusAnimJankListener = this.this$0;
        if (oplusAnimJankListener.cancelled) {
            return;
        }
        int i = oplusAnimJankListener.remainingDelayFrames;
        oplusAnimJankListener.remainingDelayFrames = i - 1;
        if (i > 0) {
            Choreographer.getInstance().postFrameCallback(this);
        } else {
            OplusKeyguardViewMediatorExImpl.OplusAnimJankListener.access$startJankTracking(oplusAnimJankListener);
        }
    }
}
