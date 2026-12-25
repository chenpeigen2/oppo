package com.oplus.systemui.keyguard.gradientmask;

import android.graphics.Bitmap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardGradientMaskController$wallpaperChangeCallback$1$onColorBitmapChanged$2$wallpaperBitmap$1$1 implements Function1 {
    public /* synthetic */ CancellableContinuationImpl $continuation;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.$continuation.resumeWith(Result.m10817constructorimpl((Bitmap) obj));
        return Unit.INSTANCE;
    }
}
