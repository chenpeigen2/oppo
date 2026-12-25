package com.android.systemui.window.ui;

import android.view.Choreographer;
import com.android.app.tracing.coroutines.TrackTracer;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DefaultBlurChoreographer$newFrameCallback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ DefaultBlurChoreographer this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        DefaultBlurChoreographer defaultBlurChoreographer = this.this$0;
        defaultBlurChoreographer.wasUpdateScheduledForThisFrame = false;
        defaultBlurChoreographer.blurUtils.applyBlur(this.this$0.rootView.getViewRootImpl(), (int) this.this$0.lastScheduledBlurEffect.getRadius(), false, this.this$0.lastScheduledBlurEffect.getScale());
        TrackTracer.Companion.instantForGroup(this.this$0.traceTag, "appliedBlurRadius", (int) this.this$0.lastScheduledBlurEffect.getRadius());
        Function1 function1 = this.this$0.blurAppliedListener;
        if (function1 != null) {
            function1.invoke(this.this$0.lastScheduledBlurEffect);
        }
    }
}
