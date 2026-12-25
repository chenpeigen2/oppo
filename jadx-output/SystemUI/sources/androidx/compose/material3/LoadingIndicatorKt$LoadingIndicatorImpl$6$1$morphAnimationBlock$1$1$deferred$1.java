package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.graphics.shapes.Morph;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class LoadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1$deferred$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableIntState $currentMorphIndex$delegate;
    final /* synthetic */ SpringSpec $morphAnimationSpec;
    final /* synthetic */ Animatable $morphProgress;
    final /* synthetic */ MutableFloatState $morphRotationTargetAngle$delegate;
    final /* synthetic */ List<Morph> $morphSequence;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1$deferred$1(Animatable animatable, SpringSpec springSpec, List list, MutableIntState mutableIntState, MutableFloatState mutableFloatState, Continuation continuation) {
        super(2, continuation);
        this.$morphProgress = animatable;
        this.$morphAnimationSpec = springSpec;
        this.$morphSequence = list;
        this.$currentMorphIndex$delegate = mutableIntState;
        this.$morphRotationTargetAngle$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LoadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1$deferred$1(this.$morphProgress, this.$morphAnimationSpec, this.$morphSequence, this.$currentMorphIndex$delegate, this.$morphRotationTargetAngle$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1$deferred$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0064, code lost:
    
        if (r11.snapTo(r12, r9) == r0) goto L17;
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
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r12)
            r9 = r11
            goto L67
        L13:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L1a:
            kotlin.ResultKt.throwOnFailure(r12)
            r9 = r11
            goto L3a
        L1f:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.animation.core.Animatable r4 = r11.$morphProgress
            r12 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r12)
            androidx.compose.animation.core.SpringSpec r6 = r11.$morphAnimationSpec
            r11.label = r3
            r7 = 0
            r8 = 0
            r10 = 12
            r9 = r11
            java.lang.Object r12 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L3a
            goto L66
        L3a:
            androidx.compose.animation.core.AnimationResult r12 = (androidx.compose.animation.core.AnimationResult) r12
            androidx.compose.animation.core.AnimationEndReason r11 = r12.getEndReason()
            androidx.compose.animation.core.AnimationEndReason r12 = androidx.compose.animation.core.AnimationEndReason.Finished
            if (r11 != r12) goto L78
            androidx.compose.runtime.MutableIntState r11 = r9.$currentMorphIndex$delegate
            androidx.compose.runtime.SnapshotMutableIntStateImpl r11 = (androidx.compose.runtime.SnapshotMutableIntStateImpl) r11
            int r12 = r11.getIntValue()
            int r12 = r12 + r3
            java.util.List<androidx.graphics.shapes.Morph> r1 = r9.$morphSequence
            int r1 = r1.size()
            int r12 = r12 % r1
            r11.setIntValue(r12)
            androidx.compose.animation.core.Animatable r11 = r9.$morphProgress
            r12 = 0
            java.lang.Float r12 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r12)
            r9.label = r2
            java.lang.Object r11 = r11.snapTo(r12, r9)
            if (r11 != r0) goto L67
        L66:
            return r0
        L67:
            androidx.compose.runtime.MutableFloatState r11 = r9.$morphRotationTargetAngle$delegate
            androidx.compose.runtime.SnapshotMutableFloatStateImpl r11 = (androidx.compose.runtime.SnapshotMutableFloatStateImpl) r11
            float r12 = r11.getFloatValue()
            r0 = 1119092736(0x42b40000, float:90.0)
            float r12 = r12 + r0
            r0 = 1135869952(0x43b40000, float:360.0)
            float r12 = r12 % r0
            r11.setFloatValue(r12)
        L78:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.LoadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1$deferred$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
