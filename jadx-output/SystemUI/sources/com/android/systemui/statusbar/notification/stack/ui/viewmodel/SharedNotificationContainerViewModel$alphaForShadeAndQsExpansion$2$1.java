package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class SharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1 extends SuspendLambda implements Function5 {
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    private /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        float fFloatValue = ((Number) obj2).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        SharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1 sharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1 = new SharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1(5, (Continuation) obj5);
        sharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1.L$0 = (FlowCollector) obj;
        sharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1.F$0 = fFloatValue;
        sharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1.F$1 = fFloatValue2;
        sharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1.Z$0 = zBooleanValue;
        return sharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        if (r0.emit(r9, r8) == r4) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        if (r0.emit(r9, r8) == r4) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0065, code lost:
    
        return r4;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            float r1 = r8.F$0
            float r2 = r8.F$1
            boolean r3 = r8.Z$0
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r8.label
            r6 = 2
            r7 = 1
            if (r5 == 0) goto L24
            if (r5 == r7) goto L20
            if (r5 != r6) goto L19
            goto L20
        L19:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L20:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L66
        L24:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = 0
            int r5 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r5 > 0) goto L30
            int r5 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r5 <= 0) goto L66
        L30:
            if (r3 == 0) goto L4b
            java.lang.Float r9 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r9)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r8.L$0 = r5
            r8.F$0 = r1
            r8.F$1 = r2
            r8.Z$0 = r3
            r8.label = r7
            java.lang.Object r8 = r0.emit(r9, r8)
            if (r8 != r4) goto L66
            goto L65
        L4b:
            r9 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r9 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r9)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r8.L$0 = r5
            r8.F$0 = r1
            r8.F$1 = r2
            r8.Z$0 = r3
            r8.label = r6
            java.lang.Object r8 = r0.emit(r9, r8)
            if (r8 != r4) goto L66
        L65:
            return r4
        L66:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
