package com.coui.animatekit.core.handler;

import android.view.Choreographer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ChoreographerFrameScheduler implements AnimationFrameScheduler {
    private final Choreographer choreographer;

    public ChoreographerFrameScheduler(Choreographer choreographer) {
        this.choreographer = choreographer;
    }

    @Override // com.coui.animatekit.core.handler.AnimationFrameScheduler
    public void postFrameCallback(FrameSchedulerCallback frameSchedulerCallback) {
        Choreographer choreographer = this.choreographer;
        ChoreographerFrameScheduler$$ExternalSyntheticLambda0 choreographerFrameScheduler$$ExternalSyntheticLambda0 = new ChoreographerFrameScheduler$$ExternalSyntheticLambda0();
        choreographerFrameScheduler$$ExternalSyntheticLambda0.f$0 = frameSchedulerCallback;
        VarHandle.storeStoreFence();
        choreographer.postFrameCallback(choreographerFrameScheduler$$ExternalSyntheticLambda0);
    }
}
