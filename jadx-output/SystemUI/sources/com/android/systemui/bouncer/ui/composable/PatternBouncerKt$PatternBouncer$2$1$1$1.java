package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.Animatable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PatternBouncerKt$PatternBouncer$2$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $animatable;
    final /* synthetic */ boolean $isSelected;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PatternBouncerKt$PatternBouncer$2$1$1$1(Animatable animatable, Continuation continuation, boolean z) {
        super(2, continuation);
        this.$isSelected = z;
        this.$animatable = animatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PatternBouncerKt$PatternBouncer$2$1$1$1(this.$animatable, continuation, this.$isSelected);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PatternBouncerKt$PatternBouncer$2$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        if (r12 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0067, code lost:
    
        if (r12 == r0) goto L18;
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
            if (r1 == 0) goto L1d
            if (r1 == r2) goto L19
            if (r1 != r3) goto L12
            kotlin.ResultKt.throwOnFailure(r12)
            goto L6a
        L12:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L19:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L47
        L1d:
            kotlin.ResultKt.throwOnFailure(r12)
            boolean r12 = r11.$isSelected
            androidx.compose.animation.core.Animatable r4 = r11.$animatable
            r1 = 0
            if (r12 == 0) goto L4a
            r12 = 1069547520(0x3fc00000, float:1.5)
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r12)
            com.android.compose.animation.Easings r12 = com.android.compose.animation.Easings.INSTANCE
            androidx.compose.animation.core.Easing r12 = r12.getStandardAccelerate()
            r6 = 83
            androidx.compose.animation.core.TweenSpec r6 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r6, r1, r12, r3)
            r11.label = r2
            r7 = 0
            r8 = 0
            r10 = 12
            r9 = r11
            java.lang.Object r12 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L47
            goto L69
        L47:
            androidx.compose.animation.core.AnimationResult r12 = (androidx.compose.animation.core.AnimationResult) r12
            goto L6c
        L4a:
            r9 = r11
            r11 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r11)
            com.android.compose.animation.Easings r11 = com.android.compose.animation.Easings.INSTANCE
            androidx.compose.animation.core.Easing r11 = r11.getStandardDecelerate()
            r12 = 750(0x2ee, float:1.051E-42)
            androidx.compose.animation.core.TweenSpec r6 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r12, r1, r11, r3)
            r9.label = r3
            r7 = 0
            r8 = 0
            r10 = 12
            java.lang.Object r12 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L6a
        L69:
            return r0
        L6a:
            androidx.compose.animation.core.AnimationResult r12 = (androidx.compose.animation.core.AnimationResult) r12
        L6c:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PatternBouncerKt$PatternBouncer$2$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
