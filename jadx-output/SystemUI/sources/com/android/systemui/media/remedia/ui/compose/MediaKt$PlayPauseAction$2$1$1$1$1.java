package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.core.Animatable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MediaKt$PlayPauseAction$2$1$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $scaleAnimatable;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaKt$PlayPauseAction$2$1$1$1$1(Animatable animatable, Continuation continuation) {
        super(2, continuation);
        this.$scaleAnimatable = animatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaKt$PlayPauseAction$2$1$1$1$1(this.$scaleAnimatable, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaKt$PlayPauseAction$2$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r0, r1, r2, null, null, r13, 12) == r7) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r8 = 6
            r9 = 0
            r10 = 250(0xfa, float:3.5E-43)
            r11 = 2
            r1 = 1
            r12 = 0
            if (r0 == 0) goto L22
            if (r0 == r1) goto L1e
            if (r0 != r11) goto L17
            kotlin.ResultKt.throwOnFailure(r14)
            goto L5b
        L17:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            r0 = 0
            return r0
        L1e:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L41
        L22:
            kotlin.ResultKt.throwOnFailure(r14)
            androidx.compose.animation.core.Animatable r0 = r13.$scaleAnimatable
            r2 = 1066401792(0x3f900000, float:1.125)
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
            r3 = r2
            androidx.compose.animation.core.TweenSpec r2 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r10, r9, r12, r8)
            r13.label = r1
            r1 = r3
            r3 = 0
            r4 = 0
            r6 = 12
            r5 = r13
            java.lang.Object r0 = androidx.compose.animation.core.Animatable.animateTo$default(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r7) goto L41
            goto L5a
        L41:
            androidx.compose.animation.core.Animatable r0 = r13.$scaleAnimatable
            r1 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
            androidx.compose.animation.core.TweenSpec r2 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r10, r9, r12, r8)
            r13.label = r11
            r3 = 0
            r4 = 0
            r6 = 12
            r5 = r13
            java.lang.Object r0 = androidx.compose.animation.core.Animatable.animateTo$default(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r7) goto L5b
        L5a:
            return r7
        L5b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt$PlayPauseAction$2$1$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
