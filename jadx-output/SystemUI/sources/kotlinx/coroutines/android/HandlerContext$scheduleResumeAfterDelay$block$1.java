package kotlinx.coroutines.android;

import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class HandlerContext$scheduleResumeAfterDelay$block$1 implements Runnable {
    public /* synthetic */ CancellableContinuation $continuation;
    public /* synthetic */ HandlerContext this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.$continuation.resumeUndispatched(this.this$0, Unit.INSTANCE);
    }
}
