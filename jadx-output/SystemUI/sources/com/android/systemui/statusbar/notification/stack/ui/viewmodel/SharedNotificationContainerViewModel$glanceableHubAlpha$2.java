package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class SharedNotificationContainerViewModel$glanceableHubAlpha$2 extends SuspendLambda implements Function6 {
    /* synthetic */ float F$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;

    public SharedNotificationContainerViewModel$glanceableHubAlpha$2(Continuation continuation) {
        super(6, continuation);
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        float fFloatValue = ((Number) obj5).floatValue();
        SharedNotificationContainerViewModel$glanceableHubAlpha$2 sharedNotificationContainerViewModel$glanceableHubAlpha$2 = new SharedNotificationContainerViewModel$glanceableHubAlpha$2((Continuation) obj6);
        sharedNotificationContainerViewModel$glanceableHubAlpha$2.L$0 = (FlowCollector) obj;
        sharedNotificationContainerViewModel$glanceableHubAlpha$2.Z$0 = zBooleanValue;
        sharedNotificationContainerViewModel$glanceableHubAlpha$2.Z$1 = zBooleanValue2;
        sharedNotificationContainerViewModel$glanceableHubAlpha$2.Z$2 = zBooleanValue3;
        sharedNotificationContainerViewModel$glanceableHubAlpha$2.F$0 = fFloatValue;
        return sharedNotificationContainerViewModel$glanceableHubAlpha$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r0.emit(r11, r10) == r5) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
    
        if (r0.emit(r11, r10) == r5) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0085, code lost:
    
        if (r0.emit(r11, r10) == r5) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0087, code lost:
    
        return r5;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            boolean r1 = r10.Z$0
            boolean r2 = r10.Z$1
            boolean r3 = r10.Z$2
            float r4 = r10.F$0
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r6 = r10.label
            r7 = 3
            r8 = 2
            r9 = 1
            if (r6 == 0) goto L29
            if (r6 == r9) goto L25
            if (r6 == r8) goto L25
            if (r6 != r7) goto L1e
            goto L25
        L1e:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            r10 = 0
            return r10
        L25:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L88
        L29:
            kotlin.ResultKt.throwOnFailure(r11)
            if (r1 != 0) goto L30
            if (r3 == 0) goto L4e
        L30:
            if (r2 != 0) goto L4e
            r11 = 0
            java.lang.Float r11 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r11)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r10.L$0 = r6
            r10.Z$0 = r1
            r10.Z$1 = r2
            r10.Z$2 = r3
            r10.F$0 = r4
            r10.label = r9
            java.lang.Object r10 = r0.emit(r11, r10)
            if (r10 != r5) goto L88
            goto L87
        L4e:
            if (r1 == 0) goto L6b
            java.lang.Float r11 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r4)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r10.L$0 = r6
            r10.Z$0 = r1
            r10.Z$1 = r2
            r10.Z$2 = r3
            r10.F$0 = r4
            r10.label = r8
            java.lang.Object r10 = r0.emit(r11, r10)
            if (r10 != r5) goto L88
            goto L87
        L6b:
            r11 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r11 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r11)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r10.L$0 = r6
            r10.Z$0 = r1
            r10.Z$1 = r2
            r10.Z$2 = r3
            r10.F$0 = r4
            r10.label = r7
            java.lang.Object r10 = r0.emit(r11, r10)
            if (r10 != r5) goto L88
        L87:
            return r5
        L88:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$glanceableHubAlpha$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
