package com.coui.animatekit.core.handler;

import android.view.Choreographer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ChoreographerFrameScheduler$$ExternalSyntheticLambda0 implements Choreographer.FrameCallback {
    public /* synthetic */ FrameSchedulerCallback f$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        ((AnimationHandler) this.f$0).onFrame(j);
    }
}
