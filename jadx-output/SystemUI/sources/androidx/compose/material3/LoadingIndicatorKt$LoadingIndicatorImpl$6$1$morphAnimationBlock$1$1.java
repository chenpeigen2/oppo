package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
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
final class LoadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableIntState $currentMorphIndex$delegate;
    final /* synthetic */ Animatable $morphProgress;
    final /* synthetic */ MutableFloatState $morphRotationTargetAngle$delegate;
    final /* synthetic */ List<Morph> $morphSequence;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1(Animatable animatable, List list, MutableIntState mutableIntState, MutableFloatState mutableFloatState, Continuation continuation) {
        super(2, continuation);
        this.$morphProgress = animatable;
        this.$morphSequence = list;
        this.$currentMorphIndex$delegate = mutableIntState;
        this.$morphRotationTargetAngle$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LoadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1 loadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1 = new LoadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1(this.$morphProgress, this.$morphSequence, this.$currentMorphIndex$delegate, this.$morphRotationTargetAngle$delegate, continuation);
        loadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1.L$0 = obj;
        return loadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0081 -> B:11:0x004d). Please report as a decompilation issue!!! */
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
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L35
            if (r1 == r4) goto L24
            if (r1 != r3) goto L1d
            java.lang.Object r1 = r12.L$1
            androidx.compose.animation.core.SpringSpec r1 = (androidx.compose.animation.core.SpringSpec) r1
            java.lang.Object r5 = r12.L$0
            kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
            kotlin.ResultKt.throwOnFailure(r13)
            r7 = r1
            r13 = r5
            goto L4d
        L1d:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            r12 = 0
            return r12
        L24:
            java.lang.Object r1 = r12.L$2
            kotlinx.coroutines.Deferred r1 = (kotlinx.coroutines.Deferred) r1
            java.lang.Object r5 = r12.L$1
            androidx.compose.animation.core.SpringSpec r5 = (androidx.compose.animation.core.SpringSpec) r5
            java.lang.Object r6 = r12.L$0
            kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
            kotlin.ResultKt.throwOnFailure(r13)
            r13 = r6
            goto L72
        L35:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.L$0
            kotlinx.coroutines.CoroutineScope r13 = (kotlinx.coroutines.CoroutineScope) r13
            r1 = 1036831949(0x3dcccccd, float:0.1)
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
            r5 = 1058642330(0x3f19999a, float:0.6)
            r6 = 1128792064(0x43480000, float:200.0)
            androidx.compose.animation.core.SpringSpec r1 = androidx.compose.animation.core.AnimationSpecKt.spring(r5, r6, r1)
            r7 = r1
        L4d:
            androidx.compose.material3.LoadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1$deferred$1 r5 = new androidx.compose.material3.LoadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1$deferred$1
            androidx.compose.animation.core.Animatable r6 = r12.$morphProgress
            java.util.List<androidx.graphics.shapes.Morph> r8 = r12.$morphSequence
            androidx.compose.runtime.MutableIntState r9 = r12.$currentMorphIndex$delegate
            androidx.compose.runtime.MutableFloatState r10 = r12.$morphRotationTargetAngle$delegate
            r11 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r1 = 3
            kotlinx.coroutines.Deferred r1 = kotlinx.coroutines.BuildersKt.async$default(r13, r2, r1, r5)
            r12.L$0 = r13
            r12.L$1 = r7
            r12.L$2 = r1
            r12.label = r4
            r5 = 650(0x28a, double:3.21E-321)
            java.lang.Object r5 = kotlinx.coroutines.DelayKt.delay(r5, r12)
            if (r5 != r0) goto L71
            goto L80
        L71:
            r5 = r7
        L72:
            r12.L$0 = r13
            r12.L$1 = r5
            r12.L$2 = r2
            r12.label = r3
            java.lang.Object r1 = r1.await(r12)
            if (r1 != r0) goto L81
        L80:
            return r0
        L81:
            r7 = r5
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.LoadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
