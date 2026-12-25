package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class SharedNotificationContainerViewModel$awaitCollapse$4 extends SuspendLambda implements Function3 {
    final /* synthetic */ Ref$BooleanRef $aodTransitionIsComplete;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedNotificationContainerViewModel$awaitCollapse$4(Ref$BooleanRef ref$BooleanRef, Continuation continuation) {
        super(3, continuation);
        this.$aodTransitionIsComplete = ref$BooleanRef;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SharedNotificationContainerViewModel$awaitCollapse$4 sharedNotificationContainerViewModel$awaitCollapse$4 = new SharedNotificationContainerViewModel$awaitCollapse$4(this.$aodTransitionIsComplete, (Continuation) obj3);
        sharedNotificationContainerViewModel$awaitCollapse$4.L$0 = (FlowCollector) obj;
        sharedNotificationContainerViewModel$awaitCollapse$4.L$1 = (Triple) obj2;
        return sharedNotificationContainerViewModel$awaitCollapse$4.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x006e, code lost:
    
        if (r0.emit(r4, r11) == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
    
        if (r0.emit(r4, r11) == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
    
        if (r0.emit(r5, r11) == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b8, code lost:
    
        return r2;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r11.L$1
            kotlin.Triple r1 = (kotlin.Triple) r1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r11.label
            r4 = 3
            r5 = 2
            r6 = 0
            r7 = 1
            if (r3 == 0) goto L27
            if (r3 == r7) goto L22
            if (r3 == r5) goto L22
            if (r3 != r4) goto L1b
            goto L22
        L1b:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L22:
            kotlin.ResultKt.throwOnFailure(r12)
            goto Lb9
        L27:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r1.component1()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            java.lang.Object r3 = r1.component2()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            java.lang.Object r8 = r1.component3()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            kotlin.jvm.internal.Ref$BooleanRef r9 = r11.$aodTransitionIsComplete
            boolean r10 = r9.element
            if (r10 != 0) goto L71
            if (r3 != 0) goto L71
            r9.element = r7
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r11.L$0 = r5
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r11.L$1 = r1
            r11.Z$0 = r12
            r11.Z$1 = r3
            r11.Z$2 = r8
            r11.label = r7
            java.lang.Object r11 = r0.emit(r4, r11)
            if (r11 != r2) goto Lb9
            goto Lb8
        L71:
            if (r3 == 0) goto L77
            r9.element = r6
        L75:
            r6 = r7
            goto Lb9
        L77:
            if (r12 == 0) goto L98
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r11.L$0 = r7
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r11.L$1 = r1
            r11.Z$0 = r12
            r11.Z$1 = r3
            r11.Z$2 = r8
            r11.label = r5
            java.lang.Object r11 = r0.emit(r4, r11)
            if (r11 != r2) goto Lb9
            goto Lb8
        L98:
            if (r8 == 0) goto L75
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r11.L$0 = r7
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r11.L$1 = r1
            r11.Z$0 = r12
            r11.Z$1 = r3
            r11.Z$2 = r8
            r11.label = r4
            java.lang.Object r11 = r0.emit(r5, r11)
            if (r11 != r2) goto Lb9
        Lb8:
            return r2
        Lb9:
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$awaitCollapse$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
