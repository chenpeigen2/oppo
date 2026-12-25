package com.android.systemui.common.ui.view;

import android.os.Handler;
import android.os.Trace;
import android.view.Choreographer;
import android.view.View;
import com.android.app.tracing.coroutines.TrackTracer;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ CancellableContinuationImpl $cont;
    public /* synthetic */ View $view;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        TrackTracer trackTracer = ChoreographerUtilsImpl.t;
        if (Trace.isEnabled()) {
            Trace.instantForTrack(trackTracer.getTraceTag(), trackTracer.getTrackName(), "We're in doFrame, waiting for it to end.");
        }
        Handler handler = this.$view.getHandler();
        CancellableContinuationImpl cancellableContinuationImpl = this.$cont;
        ChoreographerUtilsImpl$sam$java_lang_Runnable$0 choreographerUtilsImpl$sam$java_lang_Runnable$0 = new ChoreographerUtilsImpl$sam$java_lang_Runnable$0(1);
        choreographerUtilsImpl$sam$java_lang_Runnable$0.function = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        handler.postAtFrontOfQueue(choreographerUtilsImpl$sam$java_lang_Runnable$0);
    }
}
