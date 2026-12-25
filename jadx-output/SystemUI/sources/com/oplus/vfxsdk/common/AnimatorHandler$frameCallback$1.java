package com.oplus.vfxsdk.common;

import android.view.Choreographer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AnimatorHandler$frameCallback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ AnimatorHandler this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        AnimatorHandler animatorHandler = this.this$0;
        animatorHandler.onDrawFrame(jCurrentTimeMillis - animatorHandler.lastTime);
        if (this.this$0.playing) {
            Choreographer.getInstance().postFrameCallback(this);
        }
    }
}
