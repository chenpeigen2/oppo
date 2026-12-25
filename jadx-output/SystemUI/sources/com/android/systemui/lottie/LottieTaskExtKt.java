package com.android.systemui.lottie;

import com.airbnb.lottie.LottieTask;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class LottieTaskExtKt {
    public static final Object await(LottieTask lottieTask, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        LottieTaskExtKt$await$2$resultListener$1 lottieTaskExtKt$await$2$resultListener$1 = new LottieTaskExtKt$await$2$resultListener$1(0);
        lottieTaskExtKt$await$2$resultListener$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        LottieTaskExtKt$await$2$resultListener$1 lottieTaskExtKt$await$2$resultListener$12 = new LottieTaskExtKt$await$2$resultListener$1(1);
        lottieTaskExtKt$await$2$resultListener$12.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        lottieTask.addListener(lottieTaskExtKt$await$2$resultListener$1);
        lottieTask.addFailureListener(lottieTaskExtKt$await$2$resultListener$12);
        LottieTaskExtKt$await$2$1 lottieTaskExtKt$await$2$1 = new LottieTaskExtKt$await$2$1();
        lottieTaskExtKt$await$2$1.$this_await = lottieTask;
        lottieTaskExtKt$await$2$1.$resultListener = lottieTaskExtKt$await$2$resultListener$1;
        lottieTaskExtKt$await$2$1.$failureListener = lottieTaskExtKt$await$2$resultListener$12;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(lottieTaskExtKt$await$2$1);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
