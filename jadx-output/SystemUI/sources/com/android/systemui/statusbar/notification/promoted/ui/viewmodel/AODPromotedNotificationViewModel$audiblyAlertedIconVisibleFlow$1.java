package com.android.systemui.statusbar.notification.promoted.ui.viewmodel;

import com.android.systemui.util.time.SystemClock;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.time.Duration;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class AODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ SystemClock $systemClock;
    long J$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1(SystemClock systemClock, Continuation continuation) {
        super(3, continuation);
        this.$systemClock = systemClock;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1 aODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1 = new AODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1(this.$systemClock, (Continuation) obj3);
        aODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1.L$0 = (FlowCollector) obj;
        aODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1.L$1 = (Duration) obj2;
        return aODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0099, code lost:
    
        if (r0.emit(r12, r11) == r2) goto L27;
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
            kotlin.time.Duration r1 = (kotlin.time.Duration) r1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r11.label
            r4 = 3
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L31
            if (r3 == r6) goto L2b
            if (r3 == r5) goto L25
            if (r3 != r4) goto L1e
            kotlin.ResultKt.throwOnFailure(r12)
            goto L9c
        L1e:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L25:
            long r5 = r11.J$0
            kotlin.ResultKt.throwOnFailure(r12)
            goto L7f
        L2b:
            long r6 = r11.J$0
            kotlin.ResultKt.throwOnFailure(r12)
            goto L65
        L31:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlin.time.Duration$Companion r12 = kotlin.time.Duration.Companion
            com.android.systemui.util.time.SystemClock r12 = r11.$systemClock
            com.android.systemui.util.time.SystemClockImpl r12 = (com.android.systemui.util.time.SystemClockImpl) r12
            r12.getClass()
            long r7 = java.lang.System.currentTimeMillis()
            kotlin.time.DurationUnit r12 = kotlin.time.DurationUnit.MILLISECONDS
            long r7 = kotlin.time.DurationKt.toDuration(r7, r12)
            if (r1 == 0) goto L80
            long r9 = r1.rawValue
            int r12 = kotlin.time.Duration.m11080compareToLRDsOJo(r9, r7)
            if (r12 <= 0) goto L80
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            r11.L$0 = r0
            r11.L$1 = r1
            r11.J$0 = r7
            r11.label = r6
            java.lang.Object r12 = r0.emit(r12, r11)
            if (r12 != r2) goto L64
            goto L9b
        L64:
            r6 = r7
        L65:
            long r8 = r1.rawValue
            long r8 = kotlin.time.Duration.m11093minusLRDsOJo(r8, r6)
            r11.L$0 = r0
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r11.L$1 = r12
            r11.J$0 = r6
            r11.label = r5
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r8, r11)
            if (r12 != r2) goto L7e
            goto L9b
        L7e:
            r5 = r6
        L7f:
            r7 = r5
        L80:
            r12 = 0
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r12)
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r11.L$0 = r3
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r11.L$1 = r1
            r11.J$0 = r7
            r11.label = r4
            java.lang.Object r11 = r0.emit(r12, r11)
            if (r11 != r2) goto L9c
        L9b:
            return r2
        L9c:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.promoted.ui.viewmodel.AODPromotedNotificationViewModel$audiblyAlertedIconVisibleFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
