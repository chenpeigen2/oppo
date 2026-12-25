package androidx.compose.ui.platform;

import android.view.Choreographer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AndroidUiFrameClock$withFrameNanos$2$callback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ CancellableContinuationImpl $co;
    public /* synthetic */ Function1 $onFrame;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object objM10817constructorimpl;
        CancellableContinuationImpl cancellableContinuationImpl = this.$co;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(this.$onFrame.invoke(Long.valueOf(j)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        cancellableContinuationImpl.resumeWith(objM10817constructorimpl);
    }
}
