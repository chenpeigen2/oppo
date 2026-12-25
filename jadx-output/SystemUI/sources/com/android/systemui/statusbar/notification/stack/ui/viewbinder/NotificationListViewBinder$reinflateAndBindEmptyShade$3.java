package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeView;
import com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel.EmptyShadeViewModel;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class NotificationListViewBinder$reinflateAndBindEmptyShade$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ EmptyShadeViewModel $emptyShadeViewModel;
    final /* synthetic */ NotificationStackScrollLayout $parentView;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    long J$0;
    long J$1;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ NotificationListViewBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationListViewBinder$reinflateAndBindEmptyShade$3(EmptyShadeViewModel emptyShadeViewModel, NotificationStackScrollLayout notificationStackScrollLayout, NotificationListViewBinder notificationListViewBinder, Continuation continuation) {
        super(2, continuation);
        this.$parentView = notificationStackScrollLayout;
        this.this$0 = notificationListViewBinder;
        this.$emptyShadeViewModel = emptyShadeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationListViewBinder$reinflateAndBindEmptyShade$3 notificationListViewBinder$reinflateAndBindEmptyShade$3 = new NotificationListViewBinder$reinflateAndBindEmptyShade$3(this.$emptyShadeViewModel, this.$parentView, this.this$0, continuation);
        notificationListViewBinder$reinflateAndBindEmptyShade$3.L$0 = obj;
        return notificationListViewBinder$reinflateAndBindEmptyShade$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationListViewBinder$reinflateAndBindEmptyShade$3) create((EmptyShadeView) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            r12 = this;
            java.lang.Object r0 = r12.L$0
            com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeView r0 = (com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeView) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r12.label
            r3 = 0
            r4 = 1
            r5 = -1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L35
            int r0 = r12.I$4
            long r1 = r12.J$1
            java.lang.Object r3 = r12.L$6
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r12.L$5
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r12.L$4
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r12.L$3
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r12.L$2
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r12 = r12.L$1
            java.lang.String r12 = (java.lang.String) r12
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L32
            goto Lb9
        L32:
            r12 = move-exception
            goto Lc7
        L35:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            return r3
        L3b:
            kotlin.ResultKt.throwOnFailure(r13)
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r13 = r12.$parentView
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder r2 = r12.this$0
            com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel.EmptyShadeViewModel r6 = r12.$emptyShadeViewModel
            boolean r7 = android.os.Trace.isEnabled()
            if (r7 == 0) goto L56
            java.util.concurrent.ThreadLocalRandom r7 = java.util.concurrent.ThreadLocalRandom.current()
            r8 = 2147483647(0x7fffffff, float:NaN)
            int r7 = r7.nextInt(r4, r8)
            goto L57
        L56:
            r7 = r5
        L57:
            java.lang.String r8 = "bind EmptyShadeView"
            java.lang.String r9 = "AsyncTraces"
            r10 = 4096(0x1000, double:2.0237E-320)
            if (r7 == r5) goto L62
            android.os.Trace.asyncTraceForTrackBegin(r10, r9, r8, r7)
        L62:
            r13.setEmptyShadeView(r0)     // Catch: java.lang.Throwable -> Lc5
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> Lc5
            r12.L$0 = r13     // Catch: java.lang.Throwable -> Lc5
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Throwable -> Lc5
            r12.L$1 = r13     // Catch: java.lang.Throwable -> Lc5
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)     // Catch: java.lang.Throwable -> Lc5
            r12.L$2 = r13     // Catch: java.lang.Throwable -> Lc5
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Throwable -> Lc5
            r12.L$3 = r13     // Catch: java.lang.Throwable -> Lc5
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)     // Catch: java.lang.Throwable -> Lc5
            r12.L$4 = r13     // Catch: java.lang.Throwable -> Lc5
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Throwable -> Lc5
            r12.L$5 = r13     // Catch: java.lang.Throwable -> Lc5
            r12.L$6 = r9     // Catch: java.lang.Throwable -> Lc5
            r13 = 0
            r12.I$0 = r13     // Catch: java.lang.Throwable -> Lc5
            r12.I$1 = r13     // Catch: java.lang.Throwable -> Lc5
            r12.J$0 = r10     // Catch: java.lang.Throwable -> Lc5
            r12.I$2 = r13     // Catch: java.lang.Throwable -> Lc5
            r12.J$1 = r10     // Catch: java.lang.Throwable -> Lc5
            r12.I$3 = r13     // Catch: java.lang.Throwable -> Lc5
            r12.I$4 = r7     // Catch: java.lang.Throwable -> Lc5
            r12.I$5 = r13     // Catch: java.lang.Throwable -> Lc5
            r12.label = r4     // Catch: java.lang.Throwable -> Lc5
            r2.getClass()     // Catch: java.lang.Throwable -> Lc5
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindEmptyShade$2 r13 = new com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindEmptyShade$2     // Catch: java.lang.Throwable -> Lc5
            r13.<init>(r0, r6, r2, r3)     // Catch: java.lang.Throwable -> Lc5
            java.lang.Object r12 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r13, r12)     // Catch: java.lang.Throwable -> Lc5
            java.lang.Object r13 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> Lc5
            if (r12 != r13) goto Lb1
            goto Lb3
        Lb1:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lc5
        Lb3:
            if (r12 != r1) goto Lb6
            return r1
        Lb6:
            r0 = r7
            r3 = r9
            r1 = r10
        Lb9:
            if (r0 == r5) goto Lbe
            android.os.Trace.asyncTraceForTrackEnd(r1, r3, r0)
        Lbe:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        Lc1:
            r0 = r7
            r3 = r9
            r1 = r10
            goto Lc7
        Lc5:
            r12 = move-exception
            goto Lc1
        Lc7:
            if (r0 == r5) goto Lcc
            android.os.Trace.asyncTraceForTrackEnd(r1, r3, r0)
        Lcc:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$reinflateAndBindEmptyShade$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
