package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.State;
import com.android.systemui.bouncer.ui.viewmodel.PatternDotViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PatternBouncerKt$PatternBouncer$2$1$2$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ State $currentDot$delegate;
    final /* synthetic */ PatternDotViewModel $dot;
    final /* synthetic */ Animatable $line;
    final /* synthetic */ int $lineFadeOutAnimationDelayMs;
    final /* synthetic */ int $lineFadeOutAnimationDurationMs;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PatternBouncerKt$PatternBouncer$2$1$2$1$1(PatternDotViewModel patternDotViewModel, Animatable animatable, int i, int i2, State state, Continuation continuation) {
        super(2, continuation);
        this.$dot = patternDotViewModel;
        this.$line = animatable;
        this.$lineFadeOutAnimationDurationMs = i;
        this.$lineFadeOutAnimationDelayMs = i2;
        this.$currentDot$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PatternBouncerKt$PatternBouncer$2$1$2$1$1(this.$dot, this.$line, this.$lineFadeOutAnimationDurationMs, this.$lineFadeOutAnimationDelayMs, this.$currentDot$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PatternBouncerKt$PatternBouncer$2$1$2$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        if (r4.snapTo(r12, r11) == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, null, null, r11, 12) == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        return r0;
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto Le
            if (r1 != r2) goto L12
        Le:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L5a
        L12:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L19:
            kotlin.ResultKt.throwOnFailure(r12)
            com.android.systemui.bouncer.ui.viewmodel.PatternDotViewModel r12 = r11.$dot
            androidx.compose.runtime.State r1 = r11.$currentDot$delegate
            java.lang.Object r1 = r1.getValue()
            com.android.systemui.bouncer.ui.viewmodel.PatternDotViewModel r1 = (com.android.systemui.bouncer.ui.viewmodel.PatternDotViewModel) r1
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r1)
            androidx.compose.animation.core.Animatable r4 = r11.$line
            if (r12 == 0) goto L3d
            r12 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r12 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r12)
            r11.label = r3
            java.lang.Object r11 = r4.snapTo(r12, r11)
            if (r11 != r0) goto L5a
            goto L59
        L3d:
            r12 = 0
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r12)
            int r12 = r11.$lineFadeOutAnimationDurationMs
            int r1 = r11.$lineFadeOutAnimationDelayMs
            r3 = 4
            r6 = 0
            androidx.compose.animation.core.TweenSpec r6 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r12, r1, r6, r3)
            r11.label = r2
            r7 = 0
            r8 = 0
            r10 = 12
            r9 = r11
            java.lang.Object r11 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L5a
        L59:
            return r0
        L5a:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PatternBouncerKt$PatternBouncer$2$1$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
