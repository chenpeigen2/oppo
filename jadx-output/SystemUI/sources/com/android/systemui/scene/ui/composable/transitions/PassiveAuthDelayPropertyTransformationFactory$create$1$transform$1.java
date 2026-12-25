package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.Animatable;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;
import com.android.systemui.scene.ui.composable.transitions.PassiveAuthDelayPropertyTransformationFactory;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PassiveAuthDelayPropertyTransformationFactory$create$1$transform$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef<Animatable> $animatable;
    final /* synthetic */ PropertyTransformationScope $this_transform;
    int label;
    final /* synthetic */ PassiveAuthDelayPropertyTransformationFactory this$0;
    final /* synthetic */ PassiveAuthDelayPropertyTransformationFactory.AnonymousClass1 this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PassiveAuthDelayPropertyTransformationFactory$create$1$transform$1(PassiveAuthDelayPropertyTransformationFactory passiveAuthDelayPropertyTransformationFactory, Ref$ObjectRef ref$ObjectRef, PropertyTransformationScope propertyTransformationScope, PassiveAuthDelayPropertyTransformationFactory.AnonymousClass1 anonymousClass1, Continuation continuation) {
        super(2, continuation);
        this.this$0 = passiveAuthDelayPropertyTransformationFactory;
        this.$animatable = ref$ObjectRef;
        this.$this_transform = propertyTransformationScope;
        this.this$1 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PassiveAuthDelayPropertyTransformationFactory$create$1$transform$1(this.this$0, this.$animatable, this.$this_transform, this.this$1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PassiveAuthDelayPropertyTransformationFactory$create$1$transform$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0096, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r5, r6, r7, null, null, r12, 12) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 0
            java.lang.String r3 = "ToBouncerTransition"
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L20
            if (r1 == r5) goto L1c
            if (r1 != r4) goto L16
            kotlin.ResultKt.throwOnFailure(r13)
            goto L99
        L16:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            return r2
        L1c:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L4e
        L20:
            kotlin.ResultKt.throwOnFailure(r13)
            com.android.systemui.scene.ui.composable.transitions.PassiveAuthDelayPropertyTransformationFactory$create$1 r13 = r12.this$1
            boolean r1 = com.android.systemui.scene.ui.composable.transitions.ToBouncerTransitionKt.access$getCanLog()
            if (r1 == 0) goto L41
            com.android.compose.animation.scene.transformation.PropertyTransformation$Property r13 = r13.getProperty()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r6 = "starting passive auth delay for "
            r1.<init>(r6)
            r1.append(r13)
            java.lang.String r13 = r1.toString()
            android.util.Log.d(r3, r13)
        L41:
            com.android.systemui.scene.ui.composable.transitions.PassiveAuthDelayPropertyTransformationFactory r13 = r12.this$0
            long r6 = r13.delay
            r12.label = r5
            java.lang.Object r13 = kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r6, r12)
            if (r13 != r0) goto L4e
            goto L98
        L4e:
            com.android.systemui.scene.ui.composable.transitions.PassiveAuthDelayPropertyTransformationFactory$create$1 r13 = r12.this$1
            boolean r1 = com.android.systemui.scene.ui.composable.transitions.ToBouncerTransitionKt.access$getCanLog()
            if (r1 == 0) goto L70
            com.android.compose.animation.scene.transformation.PropertyTransformation$Property r13 = r13.getProperty()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "passive auth delay ended, animating in "
            r1.<init>(r5)
            r1.append(r13)
            java.lang.String r13 = " bouncer contents"
            r1.append(r13)
            java.lang.String r13 = r1.toString()
            android.util.Log.d(r3, r13)
        L70:
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.animation.core.Animatable> r13 = r12.$animatable
            T r13 = r13.element
            r5 = r13
            androidx.compose.animation.core.Animatable r5 = (androidx.compose.animation.core.Animatable) r5
            com.android.systemui.scene.ui.composable.transitions.PassiveAuthDelayPropertyTransformationFactory r13 = r12.this$0
            kotlin.jvm.functions.Function1 r13 = com.android.systemui.scene.ui.composable.transitions.PassiveAuthDelayPropertyTransformationFactory.access$getTargetValue$p(r13)
            com.android.compose.animation.scene.transformation.PropertyTransformationScope r1 = r12.$this_transform
            java.lang.Object r6 = r13.invoke(r1)
            r13 = 0
            r1 = 6
            r3 = 250(0xfa, float:3.5E-43)
            androidx.compose.animation.core.TweenSpec r7 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r3, r13, r2, r1)
            r12.label = r4
            r8 = 0
            r9 = 0
            r11 = 12
            r10 = r12
            java.lang.Object r12 = androidx.compose.animation.core.Animatable.animateTo$default(r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r0) goto L99
        L98:
            return r0
        L99:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.ui.composable.transitions.PassiveAuthDelayPropertyTransformationFactory$create$1$transform$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
