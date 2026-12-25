package com.android.systemui.lottie;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieListener;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancelledContinuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LottieTaskExtKt$await$2$resultListener$1 implements LottieListener {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public final /* synthetic */ int $r8$classId;

    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                LottieComposition lottieComposition = (LottieComposition) obj;
                CancellableContinuationImpl cancellableContinuationImpl = this.$continuation;
                if (!(cancellableContinuationImpl.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() instanceof CancelledContinuation) && !cancellableContinuationImpl.isCompleted()) {
                    cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(lottieComposition));
                    break;
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                CancellableContinuationImpl cancellableContinuationImpl2 = this.$continuation;
                if (!(cancellableContinuationImpl2.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() instanceof CancelledContinuation) && !cancellableContinuationImpl2.isCompleted()) {
                    th.getClass();
                    cancellableContinuationImpl2.resumeWith(Result.m10817constructorimpl(ResultKt.createFailure(th)));
                    break;
                }
                break;
        }
    }
}
