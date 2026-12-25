package com.android.systemui.surfaceeffects.compose;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class TurbulenceNoiseNode$startFadingAnimatableJob$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ TurbulenceNoiseNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TurbulenceNoiseNode$startFadingAnimatableJob$1(TurbulenceNoiseNode turbulenceNoiseNode, Continuation continuation) {
        super(2, continuation);
        this.this$0 = turbulenceNoiseNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TurbulenceNoiseNode$startFadingAnimatableJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TurbulenceNoiseNode$startFadingAnimatableJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005f, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r0, r2, r3, null, r6, r11, 4) == r7) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0094, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r0, r1, r3, null, r6, r11, 4) == r7) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r1 = 1
            r2 = 2
            r8 = 0
            if (r0 == 0) goto L1f
            if (r0 == r1) goto L1a
            if (r0 != r2) goto L14
            kotlin.ResultKt.throwOnFailure(r12)
            goto L97
        L14:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            return r8
        L1a:
            kotlin.ResultKt.throwOnFailure(r12)
            goto Lad
        L1f:
            kotlin.ResultKt.throwOnFailure(r12)
            com.android.systemui.surfaceeffects.compose.TurbulenceNoiseNode r0 = r11.this$0
            boolean r3 = r0.isEnabled
            r4 = 1008981770(0x3c23d70a, float:0.01)
            r6 = 6
            r9 = 0
            r10 = 0
            if (r3 == 0) goto L62
            androidx.compose.animation.core.Animatable r0 = androidx.compose.animation.core.AnimatableKt.Animatable(r10, r4)
            r2 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
            com.android.systemui.surfaceeffects.compose.TurbulenceNoiseNode r3 = r11.this$0
            com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseAnimationConfig r3 = r3.getShaderConfig()
            float r3 = r3.getFadeInDuration()
            int r3 = (int) r3
            androidx.compose.animation.core.TweenSpec r3 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r3, r9, r8, r6)
            com.android.systemui.surfaceeffects.compose.TurbulenceNoiseNode r4 = r11.this$0
            com.android.systemui.surfaceeffects.compose.TurbulenceNoiseNode$$ExternalSyntheticLambda0 r6 = new com.android.systemui.surfaceeffects.compose.TurbulenceNoiseNode$$ExternalSyntheticLambda0
            r6.<init>(r1)
            r6.f$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.label = r1
            r1 = r2
            r2 = r3
            r3 = 0
            r4 = r6
            r6 = 4
            r5 = r11
            java.lang.Object r0 = androidx.compose.animation.core.Animatable.animateTo$default(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r7) goto Lad
            goto L96
        L62:
            float r0 = r0.getFadingProgress()
            androidx.compose.animation.core.Animatable r0 = androidx.compose.animation.core.AnimatableKt.Animatable(r0, r4)
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r10)
            com.android.systemui.surfaceeffects.compose.TurbulenceNoiseNode r3 = r11.this$0
            com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseAnimationConfig r3 = r3.getShaderConfig()
            float r3 = r3.getFadeOutDuration()
            int r3 = (int) r3
            androidx.compose.animation.core.TweenSpec r3 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r3, r9, r8, r6)
            com.android.systemui.surfaceeffects.compose.TurbulenceNoiseNode r4 = r11.this$0
            com.android.systemui.surfaceeffects.compose.TurbulenceNoiseNode$$ExternalSyntheticLambda0 r6 = new com.android.systemui.surfaceeffects.compose.TurbulenceNoiseNode$$ExternalSyntheticLambda0
            r6.<init>(r2)
            r6.f$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.label = r2
            r2 = r3
            r3 = 0
            r4 = r6
            r6 = 4
            r5 = r11
            java.lang.Object r0 = androidx.compose.animation.core.Animatable.animateTo$default(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r7) goto L97
        L96:
            return r7
        L97:
            com.android.systemui.surfaceeffects.compose.TurbulenceNoiseNode r0 = r11.this$0
            kotlinx.coroutines.Job r0 = com.android.systemui.surfaceeffects.compose.TurbulenceNoiseNode.access$getProgressAnimatableJob$p(r0)
            if (r0 == 0) goto La4
            kotlinx.coroutines.Job$Key r1 = kotlinx.coroutines.Job.Key
            r0.cancel(r8)
        La4:
            com.android.systemui.surfaceeffects.compose.TurbulenceNoiseNode r0 = r11.this$0
            kotlin.jvm.functions.Function0 r0 = r0.getOnAnimationFinished()
            r0.invoke()
        Lad:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.surfaceeffects.compose.TurbulenceNoiseNode$startFadingAnimatableJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
