package com.android.compose.animation.scene;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class PredictiveBackHandlerKt$PredictiveBackHandler$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SceneTransitionLayoutImpl $layoutImpl;
    final /* synthetic */ UserActionResult $result;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PredictiveBackHandlerKt$PredictiveBackHandler$1$1(UserActionResult userActionResult, SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Continuation continuation) {
        super(2, continuation);
        this.$result = userActionResult;
        this.$layoutImpl = sceneTransitionLayoutImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PredictiveBackHandlerKt$PredictiveBackHandler$1$1 predictiveBackHandlerKt$PredictiveBackHandler$1$1 = new PredictiveBackHandlerKt$PredictiveBackHandler$1$1(this.$result, this.$layoutImpl, continuation);
        predictiveBackHandlerKt$PredictiveBackHandler$1$1.L$0 = obj;
        return predictiveBackHandlerKt$PredictiveBackHandler$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PredictiveBackHandlerKt$PredictiveBackHandler$1$1) create((Flow) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.first(r1, r22) == r2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ea, code lost:
    
        if (r0 == r2) goto L41;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.PredictiveBackHandlerKt$PredictiveBackHandler$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
