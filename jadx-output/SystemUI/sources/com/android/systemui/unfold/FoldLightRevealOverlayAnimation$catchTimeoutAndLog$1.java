package com.android.systemui.unfold;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.TimeoutCancellationException;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class FoldLightRevealOverlayAnimation$catchTimeoutAndLog$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FoldLightRevealOverlayAnimation$catchTimeoutAndLog$1 foldLightRevealOverlayAnimation$catchTimeoutAndLog$1 = new FoldLightRevealOverlayAnimation$catchTimeoutAndLog$1(3, (Continuation) obj3);
        foldLightRevealOverlayAnimation$catchTimeoutAndLog$1.L$0 = (Throwable) obj2;
        return foldLightRevealOverlayAnimation$catchTimeoutAndLog$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th = (Throwable) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (!(th instanceof TimeoutCancellationException)) {
            throw th;
        }
        Log.e(FoldLightRevealOverlayAnimation.TAG, "Fold light reveal animation timed out");
        return Unit.INSTANCE;
    }
}
