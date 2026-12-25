package com.android.systemui.touchpad.tutorial.ui.composable;

import androidx.compose.animation.core.Animatable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class GestureTutorialScreenKt$TouchpadGesturesHandlingBox$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $easterEggTriggered;
    final /* synthetic */ Function0 $onEasterEggFinished;
    final /* synthetic */ Animatable $rotationAnimation;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureTutorialScreenKt$TouchpadGesturesHandlingBox$1$1(boolean z, Animatable animatable, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.$easterEggTriggered = z;
        this.$rotationAnimation = animatable;
        this.$onEasterEggFinished = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GestureTutorialScreenKt$TouchpadGesturesHandlingBox$1$1(this.$easterEggTriggered, this.$rotationAnimation, this.$onEasterEggFinished, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GestureTutorialScreenKt$TouchpadGesturesHandlingBox$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, r5, null, null, r8, 12) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r11)
            r8 = r10
            goto L5b
        L13:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            r10 = 0
            return r10
        L1a:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L3d
        L1e:
            kotlin.ResultKt.throwOnFailure(r11)
            boolean r11 = r10.$easterEggTriggered
            if (r11 != 0) goto L2d
            androidx.compose.animation.core.Animatable r11 = r10.$rotationAnimation
            boolean r11 = r11.isRunning()
            if (r11 == 0) goto L60
        L2d:
            androidx.compose.animation.core.Animatable r11 = r10.$rotationAnimation
            r1 = 0
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
            r10.label = r3
            java.lang.Object r11 = r11.snapTo(r1, r10)
            if (r11 != r0) goto L3d
            goto L5a
        L3d:
            androidx.compose.animation.core.Animatable r3 = r10.$rotationAnimation
            r11 = 1135869952(0x43b40000, float:360.0)
            java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r11)
            r11 = 0
            r1 = 6
            r5 = 2000(0x7d0, float:2.803E-42)
            r6 = 0
            androidx.compose.animation.core.TweenSpec r5 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r5, r11, r6, r1)
            r10.label = r2
            r7 = 0
            r9 = 12
            r8 = r10
            java.lang.Object r10 = androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, r5, r6, r7, r8, r9)
            if (r10 != r0) goto L5b
        L5a:
            return r0
        L5b:
            kotlin.jvm.functions.Function0 r10 = r8.$onEasterEggFinished
            r10.invoke()
        L60:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.touchpad.tutorial.ui.composable.GestureTutorialScreenKt$TouchpadGesturesHandlingBox$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
