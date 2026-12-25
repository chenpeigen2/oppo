package com.android.systemui.unfold;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class FoldLightRevealOverlayAnimation$init$4$2$1$1$1$1 extends SuspendLambda implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ FoldLightRevealOverlayAnimation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldLightRevealOverlayAnimation$init$4$2$1$1$1$1(FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation, Continuation continuation) {
        super(2, continuation);
        this.this$0 = foldLightRevealOverlayAnimation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FoldLightRevealOverlayAnimation$init$4$2$1$1$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoldLightRevealOverlayAnimation$init$4$2$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r6 == r0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L17
            java.lang.Object r5 = r5.L$0
            java.lang.Runnable r5 = (java.lang.Runnable) r5
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        L17:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r4
        L1d:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3e
        L21:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r6 = r5.this$0
            kotlinx.coroutines.CompletableDeferred r1 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred(r4)
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation.access$setReadyCallback$p(r6, r1)
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r6 = r5.this$0
            kotlinx.coroutines.CompletableDeferred r6 = com.android.systemui.unfold.FoldLightRevealOverlayAnimation.access$getReadyCallback$p(r6)
            if (r6 == 0) goto L41
            r5.label = r3
            java.lang.Object r6 = r6.await(r5)
            if (r6 != r0) goto L3e
            goto L63
        L3e:
            java.lang.Runnable r6 = (java.lang.Runnable) r6
            goto L42
        L41:
            r6 = r4
        L42:
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r1 = r5.this$0
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation.access$setReadyCallback$p(r1, r4)
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r1 = r5.this$0
            com.android.systemui.unfold.FullscreenLightRevealAnimationController r1 = r1.controller
            if (r1 != 0) goto L4e
            goto L4f
        L4e:
            r4 = r1
        L4f:
            r1 = 0
            r4.addOverlay(r1, r6)
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r1 = r5.this$0
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r5.L$0 = r6
            r5.label = r2
            java.lang.Object r5 = com.android.systemui.unfold.FoldLightRevealOverlayAnimation.access$waitForScreenTurnedOn(r1, r5)
            if (r5 != r0) goto L64
        L63:
            return r0
        L64:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$2$1$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
