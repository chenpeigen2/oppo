package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.Animatable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PatternBouncerKt$showFailureAnimation$2$1$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $dotScaleAnimatable;
    final /* synthetic */ int $rowIndex;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PatternBouncerKt$showFailureAnimation$2$1$1$1$1(Animatable animatable, int i, Continuation continuation) {
        super(2, continuation);
        this.$dotScaleAnimatable = animatable;
        this.$rowIndex = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PatternBouncerKt$showFailureAnimation$2$1$1$1$1(this.$dotScaleAnimatable, this.$rowIndex, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PatternBouncerKt$showFailureAnimation$2$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0066, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, null, null, r9, 12) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L1e
            if (r1 == r2) goto L19
            if (r1 != r3) goto L12
            kotlin.ResultKt.throwOnFailure(r12)
            goto L69
        L12:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L19:
            kotlin.ResultKt.throwOnFailure(r12)
            r9 = r11
            goto L47
        L1e:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.animation.core.Animatable r4 = r11.$dotScaleAnimatable
            r12 = 1061158912(0x3f400000, float:0.75)
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r12)
            int r12 = r11.$rowIndex
            int r12 = r12 * 33
            com.android.compose.animation.Easings r1 = com.android.compose.animation.Easings.INSTANCE
            androidx.compose.animation.core.Easing r1 = r1.getLinear()
            r6 = 50
            androidx.compose.animation.core.TweenSpec r6 = androidx.compose.animation.core.AnimationSpecKt.tween(r6, r12, r1)
            r11.label = r2
            r7 = 0
            r8 = 0
            r10 = 12
            r9 = r11
            java.lang.Object r11 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L47
            goto L68
        L47:
            androidx.compose.animation.core.Animatable r4 = r9.$dotScaleAnimatable
            r11 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r11)
            com.android.compose.animation.Easings r11 = com.android.compose.animation.Easings.INSTANCE
            androidx.compose.animation.core.Easing r11 = r11.getStandard()
            r12 = 617(0x269, float:8.65E-43)
            r1 = 0
            androidx.compose.animation.core.TweenSpec r6 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r12, r1, r11, r3)
            r9.label = r3
            r7 = 0
            r8 = 0
            r10 = 12
            java.lang.Object r11 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L69
        L68:
            return r0
        L69:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PatternBouncerKt$showFailureAnimation$2$1$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
