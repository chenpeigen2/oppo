package com.android.systemui.unfold;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class FoldLightRevealOverlayAnimation$init$4$2$2 extends SuspendLambda implements Function3 {
    int label;
    final /* synthetic */ FoldLightRevealOverlayAnimation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldLightRevealOverlayAnimation$init$4$2$2(FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation, Continuation continuation) {
        super(3, continuation);
        this.this$0 = foldLightRevealOverlayAnimation;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new FoldLightRevealOverlayAnimation$init$4$2$2(this.this$0, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
        /*
            r2 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r2.label
            r1 = 0
            if (r0 != 0) goto L3f
            kotlin.ResultKt.throwOnFailure(r3)
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r3 = r2.this$0
            com.android.systemui.unfold.FullscreenLightRevealAnimationController r3 = r3.controller
            if (r3 != 0) goto L12
            r3 = r1
        L12:
            r3.ensureOverlayRemoved()
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r3 = r2.this$0
            kotlinx.coroutines.CompletableDeferred r3 = com.android.systemui.unfold.FoldLightRevealOverlayAnimation.access$getReadyCallback$p(r3)
            if (r3 == 0) goto L31
            r0 = r3
            kotlinx.coroutines.JobSupport r0 = (kotlinx.coroutines.JobSupport) r0
            boolean r0 = r0.isCompleted()
            if (r0 == 0) goto L27
            goto L28
        L27:
            r3 = r1
        L28:
            if (r3 == 0) goto L31
            java.lang.Object r3 = r3.getCompleted()
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            goto L32
        L31:
            r3 = r1
        L32:
            if (r3 == 0) goto L37
            r3.run()
        L37:
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r2 = r2.this$0
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation.access$setReadyCallback$p(r2, r1)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L3f:
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$2$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
