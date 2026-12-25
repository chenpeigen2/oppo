package com.android.systemui.statusbar.notification.stack.domain.interactor;

import com.android.systemui.util.kotlin.WithPrev;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class HideNotificationsInteractor$shouldHideNotifications$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ WithPrev $it;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ HideNotificationsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HideNotificationsInteractor$shouldHideNotifications$1$1(HideNotificationsInteractor hideNotificationsInteractor, WithPrev withPrev, Continuation continuation) {
        super(2, continuation);
        this.this$0 = hideNotificationsInteractor;
        this.$it = withPrev;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        HideNotificationsInteractor$shouldHideNotifications$1$1 hideNotificationsInteractor$shouldHideNotifications$1$1 = new HideNotificationsInteractor$shouldHideNotifications$1$1(this.this$0, this.$it, continuation);
        hideNotificationsInteractor$shouldHideNotifications$1$1.L$0 = obj;
        return hideNotificationsInteractor$shouldHideNotifications$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HideNotificationsInteractor$shouldHideNotifications$1$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
    
        if (r0.emit(r11, r10) != r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0099, code lost:
    
        if (r0.emit(r11, r10) != r1) goto L34;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r10.label
            r3 = 0
            r4 = 5
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 0
            r9 = 1
            if (r2 == 0) goto L3b
            if (r2 == r9) goto L37
            if (r2 == r7) goto L31
            if (r2 == r6) goto L2c
            if (r2 == r5) goto L2c
            if (r2 == r4) goto L23
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            return r3
        L23:
            java.lang.Object r10 = r10.L$1
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lb5
        L2c:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L9c
        L31:
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L35 kotlinx.coroutines.TimeoutCancellationException -> L82
            goto L6f
        L35:
            r11 = move-exception
            goto L9f
        L37:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L4d
        L3b:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
            r10.L$0 = r0
            r10.label = r9
            java.lang.Object r11 = r0.emit(r11, r10)
            if (r11 != r1) goto L4d
            goto Lb3
        L4d:
            com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor r11 = r10.this$0     // Catch: java.lang.Throwable -> L35 kotlinx.coroutines.TimeoutCancellationException -> L82
            com.android.systemui.util.kotlin.WithPrev r2 = r10.$it     // Catch: java.lang.Throwable -> L35 kotlinx.coroutines.TimeoutCancellationException -> L82
            r10.L$0 = r0     // Catch: java.lang.Throwable -> L35 kotlinx.coroutines.TimeoutCancellationException -> L82
            r10.label = r7     // Catch: java.lang.Throwable -> L35 kotlinx.coroutines.TimeoutCancellationException -> L82
            r11.getClass()     // Catch: java.lang.Throwable -> L35 kotlinx.coroutines.TimeoutCancellationException -> L82
            com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor$waitForDisplaySwitchFinish$2 r7 = new com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor$waitForDisplaySwitchFinish$2     // Catch: java.lang.Throwable -> L35 kotlinx.coroutines.TimeoutCancellationException -> L82
            r7.<init>(r11, r2, r3)     // Catch: java.lang.Throwable -> L35 kotlinx.coroutines.TimeoutCancellationException -> L82
            r2 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r11 = kotlinx.coroutines.TimeoutKt.withTimeout(r2, r7, r10)     // Catch: java.lang.Throwable -> L35 kotlinx.coroutines.TimeoutCancellationException -> L82
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> L35 kotlinx.coroutines.TimeoutCancellationException -> L82
            if (r11 != r2) goto L6a
            goto L6c
        L6a:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L35 kotlinx.coroutines.TimeoutCancellationException -> L82
        L6c:
            if (r11 != r1) goto L6f
            goto Lb3
        L6f:
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r10.L$0 = r2
            r10.label = r6
            java.lang.Object r10 = r0.emit(r11, r10)
            if (r10 != r1) goto L9c
            goto Lb3
        L82:
            java.lang.String r11 = "DisplaySwitchNotificationsHideInteractor"
            java.lang.String r2 = "Timed out waiting for display switch"
            android.util.Log.e(r11, r2)     // Catch: java.lang.Throwable -> L35
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r10.L$0 = r2
            r10.label = r5
            java.lang.Object r10 = r0.emit(r11, r10)
            if (r10 != r1) goto L9c
            goto Lb3
        L9c:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L9f:
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r10.L$0 = r3
            r10.L$1 = r11
            r10.label = r4
            java.lang.Object r10 = r0.emit(r2, r10)
            if (r10 != r1) goto Lb4
        Lb3:
            return r1
        Lb4:
            r10 = r11
        Lb5:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor$shouldHideNotifications$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
