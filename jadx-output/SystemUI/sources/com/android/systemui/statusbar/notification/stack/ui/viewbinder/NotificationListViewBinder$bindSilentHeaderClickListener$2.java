package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import android.view.View;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class NotificationListViewBinder$bindSilentHeaderClickListener$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ StateFlow $hasNonClearableSilentNotifications;
    final /* synthetic */ NotificationStackScrollLayout $parentView;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ NotificationListViewBinder this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindSilentHeaderClickListener$2$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ StateFlow $hasClearableAlertingNotifications;
        public /* synthetic */ StateFlow $hasNonClearableSilentNotifications;
        public /* synthetic */ NotificationStackScrollLayout $parentView;
        public /* synthetic */ NotificationListViewBinder this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NotificationListViewBinder notificationListViewBinder = this.this$0;
            NotificationStackScrollLayout notificationStackScrollLayout = this.$parentView;
            boolean z = !((Boolean) this.$hasClearableAlertingNotifications.getValue()).booleanValue();
            boolean z2 = !((Boolean) this.$hasNonClearableSilentNotifications.getValue()).booleanValue();
            notificationListViewBinder.getClass();
            notificationStackScrollLayout.clearNotifications(2, z, z2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindSilentHeaderClickListener$2$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationListViewBinder$bindSilentHeaderClickListener$2(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, StateFlow stateFlow, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationListViewBinder;
        this.$parentView = notificationStackScrollLayout;
        this.$hasNonClearableSilentNotifications = stateFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationListViewBinder$bindSilentHeaderClickListener$2 notificationListViewBinder$bindSilentHeaderClickListener$2 = new NotificationListViewBinder$bindSilentHeaderClickListener$2(this.this$0, this.$parentView, this.$hasNonClearableSilentNotifications, continuation);
        notificationListViewBinder$bindSilentHeaderClickListener$2.L$0 = obj;
        return notificationListViewBinder$bindSilentHeaderClickListener$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationListViewBinder$bindSilentHeaderClickListener$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        if (kotlinx.coroutines.DelayKt.awaitCancellation(r8) == r1) goto L20;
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
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r8.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L27
            if (r2 == r4) goto L23
            if (r2 == r3) goto L19
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L19:
            java.lang.Object r0 = r8.L$1
            kotlinx.coroutines.flow.StateFlow r0 = (kotlinx.coroutines.flow.StateFlow) r0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L21
            goto L79
        L21:
            r9 = move-exception
            goto L7f
        L23:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L43
        L27:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder r9 = r8.this$0
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel r9 = com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder.access$getViewModel$p(r9)
            kotlinx.coroutines.flow.Flow r9 = r9.getHasClearableAlertingNotifications()
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r8.L$0 = r2
            r8.label = r4
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.stateIn(r9, r0, r8)
            if (r9 != r1) goto L43
            goto L78
        L43:
            kotlinx.coroutines.flow.StateFlow r9 = (kotlinx.coroutines.flow.StateFlow) r9
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder r2 = r8.this$0
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderController r2 = com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder.access$getSilentHeaderController$p(r2)
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindSilentHeaderClickListener$2$1 r4 = new com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindSilentHeaderClickListener$2$1
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder r5 = r8.this$0
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r6 = r8.$parentView
            kotlinx.coroutines.flow.StateFlow r7 = r8.$hasNonClearableSilentNotifications
            r4.<init>()
            r4.this$0 = r5
            r4.$parentView = r6
            r4.$hasClearableAlertingNotifications = r9
            r4.$hasNonClearableSilentNotifications = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r2.setOnClearSectionClickListener(r4)
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> L21
            r8.L$0 = r0     // Catch: java.lang.Throwable -> L21
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)     // Catch: java.lang.Throwable -> L21
            r8.L$1 = r9     // Catch: java.lang.Throwable -> L21
            r8.label = r3     // Catch: java.lang.Throwable -> L21
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.awaitCancellation(r8)     // Catch: java.lang.Throwable -> L21
            if (r9 != r1) goto L79
        L78:
            return r1
        L79:
            kotlin.KotlinNothingValueException r9 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L21
            r9.<init>()     // Catch: java.lang.Throwable -> L21
            throw r9     // Catch: java.lang.Throwable -> L21
        L7f:
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder r8 = r8.this$0
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderController r8 = com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder.access$getSilentHeaderController$p(r8)
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindSilentHeaderClickListener$2$2 r0 = com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindSilentHeaderClickListener$2.AnonymousClass2.INSTANCE
            r8.setOnClearSectionClickListener(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindSilentHeaderClickListener$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
