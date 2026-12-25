package androidx.compose.material3;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class MinimumInteractiveBalancedPaddingNode$updateAnimation$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ MinimumInteractiveBalancedPaddingNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MinimumInteractiveBalancedPaddingNode$updateAnimation$1(MinimumInteractiveBalancedPaddingNode minimumInteractiveBalancedPaddingNode, Continuation continuation) {
        super(2, continuation);
        this.this$0 = minimumInteractiveBalancedPaddingNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MinimumInteractiveBalancedPaddingNode$updateAnimation$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MinimumInteractiveBalancedPaddingNode$updateAnimation$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r12 == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (r12 == r0) goto L20;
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
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r12)
            goto L73
        L12:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L19:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L50
        L1d:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.material3.MinimumInteractiveBalancedPaddingNode r12 = r11.this$0
            boolean r12 = r12.getHasVisibleLeadingContent()
            if (r12 != 0) goto L53
            androidx.compose.material3.MinimumInteractiveBalancedPaddingNode r12 = r11.this$0
            boolean r12 = r12.getHasVisibleTrailingContent()
            if (r12 != 0) goto L53
            androidx.compose.material3.MinimumInteractiveBalancedPaddingNode r12 = r11.this$0
            androidx.compose.animation.core.Animatable r4 = androidx.compose.material3.MinimumInteractiveBalancedPaddingNode.access$getPaddingAnimation$p(r12)
            r12 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r12)
            androidx.compose.material3.MinimumInteractiveBalancedPaddingNode r12 = r11.this$0
            androidx.compose.animation.core.AnimationSpec r6 = r12.getAnimationSpec()
            r11.label = r3
            r7 = 0
            r8 = 0
            r10 = 12
            r9 = r11
            java.lang.Object r12 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L50
            goto L72
        L50:
            androidx.compose.animation.core.AnimationResult r12 = (androidx.compose.animation.core.AnimationResult) r12
            goto L75
        L53:
            r6 = r11
            androidx.compose.material3.MinimumInteractiveBalancedPaddingNode r11 = r6.this$0
            androidx.compose.animation.core.Animatable r1 = androidx.compose.material3.MinimumInteractiveBalancedPaddingNode.access$getPaddingAnimation$p(r11)
            r11 = 0
            java.lang.Float r11 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r11)
            androidx.compose.material3.MinimumInteractiveBalancedPaddingNode r12 = r6.this$0
            androidx.compose.animation.core.AnimationSpec r3 = r12.getAnimationSpec()
            r6.label = r2
            r4 = 0
            r5 = 0
            r7 = 12
            r2 = r11
            java.lang.Object r12 = androidx.compose.animation.core.Animatable.animateTo$default(r1, r2, r3, r4, r5, r6, r7)
            if (r12 != r0) goto L73
        L72:
            return r0
        L73:
            androidx.compose.animation.core.AnimationResult r12 = (androidx.compose.animation.core.AnimationResult) r12
        L75:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.MinimumInteractiveBalancedPaddingNode$updateAnimation$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
