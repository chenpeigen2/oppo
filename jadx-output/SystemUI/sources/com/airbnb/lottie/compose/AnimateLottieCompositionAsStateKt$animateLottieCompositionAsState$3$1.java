package com.airbnb.lottie.compose;

import androidx.compose.runtime.MutableState;
import com.airbnb.lottie.LottieComposition;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ float $actualSpeed;
    final /* synthetic */ LottieAnimatable $animatable;
    final /* synthetic */ LottieCancellationBehavior $cancellationBehavior;
    final /* synthetic */ LottieClipSpec $clipSpec;
    final /* synthetic */ LottieComposition $composition;
    final /* synthetic */ boolean $isPlaying;
    final /* synthetic */ int $iterations;
    final /* synthetic */ boolean $restartOnPlay;
    final /* synthetic */ boolean $reverseOnRepeat;
    final /* synthetic */ boolean $useCompositionFrameRate;
    final /* synthetic */ MutableState $wasPlaying$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1(boolean z, boolean z2, LottieAnimatable lottieAnimatable, LottieComposition lottieComposition, int i, boolean z3, float f, LottieClipSpec lottieClipSpec, LottieCancellationBehavior lottieCancellationBehavior, boolean z4, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$isPlaying = z;
        this.$restartOnPlay = z2;
        this.$animatable = lottieAnimatable;
        this.$composition = lottieComposition;
        this.$iterations = i;
        this.$reverseOnRepeat = z3;
        this.$actualSpeed = f;
        this.$clipSpec = lottieClipSpec;
        this.$cancellationBehavior = lottieCancellationBehavior;
        this.$useCompositionFrameRate = z4;
        this.$wasPlaying$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1(this.$isPlaying, this.$restartOnPlay, this.$animatable, this.$composition, this.$iterations, this.$reverseOnRepeat, this.$actualSpeed, this.$clipSpec, this.$cancellationBehavior, this.$useCompositionFrameRate, this.$wasPlaying$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0080, code lost:
    
        if (((com.airbnb.lottie.compose.LottieAnimatableImpl) r0).animate(r2, ((com.airbnb.lottie.compose.LottieAnimatableImpl) r0).getIteration(), r3, r4, r5, r6, r7, false, r9, false, r11, r14) == r13) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r13 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r14.label
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L1e
            if (r0 == r2) goto L1a
            if (r0 != r1) goto L13
            kotlin.ResultKt.throwOnFailure(r15)
            goto L83
        L13:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            r0 = 0
            return r0
        L1a:
            kotlin.ResultKt.throwOnFailure(r15)
            goto L42
        L1e:
            kotlin.ResultKt.throwOnFailure(r15)
            boolean r0 = r14.$isPlaying
            if (r0 == 0) goto L42
            androidx.compose.runtime.MutableState r0 = r14.$wasPlaying$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L42
            boolean r0 = r14.$restartOnPlay
            if (r0 == 0) goto L42
            com.airbnb.lottie.compose.LottieAnimatable r0 = r14.$animatable
            r14.label = r2
            java.lang.Object r0 = com.airbnb.lottie.compose.LottieAnimatableKt.resetToBeginning(r0, r14)
            if (r0 != r13) goto L42
            goto L82
        L42:
            androidx.compose.runtime.MutableState r0 = r14.$wasPlaying$delegate
            boolean r2 = r14.$isPlaying
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            boolean r0 = r14.$isPlaying
            if (r0 != 0) goto L54
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L54:
            com.airbnb.lottie.compose.LottieAnimatable r0 = r14.$animatable
            com.airbnb.lottie.LottieComposition r2 = r14.$composition
            int r3 = r14.$iterations
            boolean r4 = r14.$reverseOnRepeat
            float r5 = r14.$actualSpeed
            com.airbnb.lottie.compose.LottieClipSpec r6 = r14.$clipSpec
            r7 = r0
            com.airbnb.lottie.compose.LottieAnimatableImpl r7 = (com.airbnb.lottie.compose.LottieAnimatableImpl) r7
            float r7 = r7.getProgress()
            com.airbnb.lottie.compose.LottieCancellationBehavior r9 = r14.$cancellationBehavior
            boolean r11 = r14.$useCompositionFrameRate
            r14.label = r1
            r1 = r0
            com.airbnb.lottie.compose.LottieAnimatableImpl r1 = (com.airbnb.lottie.compose.LottieAnimatableImpl) r1
            int r1 = r1.getIteration()
            r10 = 0
            com.airbnb.lottie.compose.LottieAnimatableImpl r0 = (com.airbnb.lottie.compose.LottieAnimatableImpl) r0
            r8 = 0
            r12 = r2
            r2 = r1
            r1 = r12
            r12 = r14
            java.lang.Object r0 = r0.animate(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r0 != r13) goto L83
        L82:
            return r13
        L83:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.compose.AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
