package com.android.systemui.keyguard.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class KeyguardInteractor$keyguardTranslationY$1$3 extends SuspendLambda implements Function4 {
    final /* synthetic */ int $translationDistance;
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    int I$0;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardInteractor$keyguardTranslationY$1$3(int i, Continuation continuation) {
        super(4, continuation);
        this.$translationDistance = i;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        float fFloatValue = ((Number) obj2).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        KeyguardInteractor$keyguardTranslationY$1$3 keyguardInteractor$keyguardTranslationY$1$3 = new KeyguardInteractor$keyguardTranslationY$1$3(this.$translationDistance, (Continuation) obj4);
        keyguardInteractor$keyguardTranslationY$1$3.L$0 = (FlowCollector) obj;
        keyguardInteractor$keyguardTranslationY$1$3.F$0 = fFloatValue;
        keyguardInteractor$keyguardTranslationY$1$3.F$1 = fFloatValue2;
        return keyguardInteractor$keyguardTranslationY$1$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        if (r0.emit(r10, r9) == r3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (r0.emit(r10, r9) == r3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        return r3;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            float r1 = r9.F$0
            float r2 = r9.F$1
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r9.label
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L22
            if (r4 == r6) goto L1e
            if (r4 != r5) goto L17
            goto L1e
        L17:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            r9 = 0
            return r9
        L1e:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7a
        L22:
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = 0
            int r4 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            r7 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            if (r4 != 0) goto L2e
            goto L32
        L2e:
            int r4 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r4 != 0) goto L34
        L32:
            r4 = r6
            goto L35
        L34:
            r4 = r7
        L35:
            int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r8 != 0) goto L3a
            goto L40
        L3a:
            int r8 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r8 != 0) goto L59
            if (r4 == 0) goto L59
        L40:
            java.lang.Float r10 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r10)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r9.L$0 = r5
            r9.F$0 = r1
            r9.F$1 = r2
            r9.I$0 = r4
            r9.label = r6
            java.lang.Object r9 = r0.emit(r10, r9)
            if (r9 != r3) goto L7a
            goto L79
        L59:
            if (r4 != 0) goto L7a
            int r10 = r9.$translationDistance
            float r10 = android.util.MathUtils.lerp(r10, r7, r1)
            java.lang.Float r10 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r10)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r9.L$0 = r6
            r9.F$0 = r1
            r9.F$1 = r2
            r9.I$0 = r4
            r9.label = r5
            java.lang.Object r9 = r0.emit(r10, r9)
            if (r9 != r3) goto L7a
        L79:
            return r3
        L7a:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$keyguardTranslationY$1$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
