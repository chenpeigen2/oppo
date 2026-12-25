package com.airbnb.lottie.compose;

import com.airbnb.lottie.LottieListener;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RememberLottieCompositionKt$await$2$1 implements LottieListener {
    public /* synthetic */ CancellableContinuationImpl $cont;
    public final /* synthetic */ int $r8$classId;

    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                CancellableContinuationImpl cancellableContinuationImpl = this.$cont;
                if (!cancellableContinuationImpl.isCompleted()) {
                    cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(obj));
                    break;
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                CancellableContinuationImpl cancellableContinuationImpl2 = this.$cont;
                if (!cancellableContinuationImpl2.isCompleted()) {
                    th.getClass();
                    cancellableContinuationImpl2.resumeWith(Result.m10817constructorimpl(ResultKt.createFailure(th)));
                    break;
                }
                break;
        }
    }
}
