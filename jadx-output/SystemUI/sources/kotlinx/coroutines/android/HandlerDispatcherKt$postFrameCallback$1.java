package kotlinx.coroutines.android;

import android.view.Choreographer;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HandlerDispatcherKt$postFrameCallback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ CancellableContinuationImpl $cont;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.$cont.resumeUndispatched(Dispatchers.getMain(), Long.valueOf(j));
    }
}
