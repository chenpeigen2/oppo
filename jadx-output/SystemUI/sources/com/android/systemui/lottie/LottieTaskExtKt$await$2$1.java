package com.android.systemui.lottie;

import com.airbnb.lottie.LottieTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LottieTaskExtKt$await$2$1 implements Function1 {
    public /* synthetic */ LottieTaskExtKt$await$2$resultListener$1 $failureListener;
    public /* synthetic */ LottieTaskExtKt$await$2$resultListener$1 $resultListener;
    public /* synthetic */ LottieTask $this_await;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LottieTask lottieTask = this.$this_await;
        LottieTaskExtKt$await$2$resultListener$1 lottieTaskExtKt$await$2$resultListener$1 = this.$resultListener;
        synchronized (lottieTask) {
            lottieTask.successListeners.remove(lottieTaskExtKt$await$2$resultListener$1);
        }
        LottieTaskExtKt$await$2$resultListener$1 lottieTaskExtKt$await$2$resultListener$12 = this.$failureListener;
        synchronized (lottieTask) {
            lottieTask.failureListeners.remove(lottieTaskExtKt$await$2$resultListener$12);
        }
        return Unit.INSTANCE;
    }
}
