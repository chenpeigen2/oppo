package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.statusbar.notification.footer.ui.view.FooterView;
import com.android.systemui.statusbar.notification.footer.ui.viewmodel.FooterViewModel;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.util.ui.AnimatedValue;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class NotificationListViewBinder$bindFooter$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ FooterView $footerView;
    final /* synthetic */ FooterViewModel $footerViewModel;
    final /* synthetic */ StateFlow $hasNonClearableSilentNotifications;
    final /* synthetic */ NotificationStackScrollLayout $parentView;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ NotificationListViewBinder this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindFooter$2$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ FooterView $footerView;
        int label;
        final /* synthetic */ NotificationListViewBinder this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindFooter$2$3$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ FooterView $footerView;
            public final /* synthetic */ int $r8$classId;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object value;
                switch (this.$r8$classId) {
                    case 0:
                        AnimatedValue animatedValue = (AnimatedValue) obj;
                        FooterView footerView = this.$footerView;
                        boolean z = animatedValue instanceof AnimatedValue.Animating;
                        if (z) {
                            value = ((AnimatedValue.Animating) animatedValue).getValue();
                        } else {
                            if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                return null;
                            }
                            value = ((AnimatedValue.NotAnimating) animatedValue).getValue();
                        }
                        footerView.setVisible(((Boolean) value).booleanValue(), z, null);
                        return Unit.INSTANCE;
                    default:
                        this.$footerView.setShouldBeHidden(((Boolean) obj).booleanValue());
                        return Unit.INSTANCE;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(NotificationListViewBinder notificationListViewBinder, FooterView footerView, Continuation continuation) {
            super(2, continuation);
            this.this$0 = notificationListViewBinder;
            this.$footerView = footerView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.this$0, this.$footerView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow shouldIncludeFooterView = this.this$0.viewModel.getShouldIncludeFooterView();
                FooterView footerView = this.$footerView;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.$footerView = footerView;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (shouldIncludeFooterView.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindFooter$2$4, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ FooterView $footerView;
        int label;
        final /* synthetic */ NotificationListViewBinder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(NotificationListViewBinder notificationListViewBinder, FooterView footerView, Continuation continuation) {
            super(2, continuation);
            this.this$0 = notificationListViewBinder;
            this.$footerView = footerView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass4(this.this$0, this.$footerView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow shouldHideFooterView = this.this$0.viewModel.getShouldHideFooterView();
                FooterView footerView = this.$footerView;
                AnonymousClass3.AnonymousClass1 anonymousClass1 = new AnonymousClass3.AnonymousClass1(i2);
                anonymousClass1.$footerView = footerView;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (shouldHideFooterView.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationListViewBinder$bindFooter$2(NotificationListViewBinder notificationListViewBinder, FooterView footerView, FooterViewModel footerViewModel, NotificationStackScrollLayout notificationStackScrollLayout, StateFlow stateFlow, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationListViewBinder;
        this.$footerView = footerView;
        this.$footerViewModel = footerViewModel;
        this.$parentView = notificationStackScrollLayout;
        this.$hasNonClearableSilentNotifications = stateFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationListViewBinder$bindFooter$2 notificationListViewBinder$bindFooter$2 = new NotificationListViewBinder$bindFooter$2(this.this$0, this.$footerView, this.$footerViewModel, this.$parentView, this.$hasNonClearableSilentNotifications, continuation);
        notificationListViewBinder$bindFooter$2.L$0 = obj;
        return notificationListViewBinder$bindFooter$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationListViewBinder$bindFooter$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0055, code lost:
    
        if (r11.bindClearAll(r2, r10) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00b0, code lost:
    
        if (com.android.systemui.util.kotlin.DisposableHandleExtKt.awaitCancellationThenDispose(r11, r10) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00b2, code lost:
    
        return r0;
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
            r1 = r0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r10.label
            r7 = 0
            r8 = 2
            r3 = 1
            if (r2 == 0) goto L24
            if (r2 == r3) goto L1f
            if (r2 != r8) goto L19
            java.lang.Object r10 = r10.L$1
            kotlinx.coroutines.DisposableHandle r10 = (kotlinx.coroutines.DisposableHandle) r10
            goto L1f
        L19:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            return r7
        L1f:
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lb3
        L24:
            kotlin.ResultKt.throwOnFailure(r11)
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder r11 = r10.this$0
            dagger.Lazy r11 = com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder.access$getOplusNotificationFooterViewEx$p(r11)
            java.lang.Object r11 = r11.get()
            com.oplus.systemui.notification.container.OplusNotificationFooterViewEx r11 = (com.oplus.systemui.notification.container.OplusNotificationFooterViewEx) r11
            com.android.systemui.statusbar.notification.footer.ui.view.FooterView r2 = r10.$footerView
            boolean r11 = r11.hideFooterView(r2)
            if (r11 == 0) goto L58
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder r11 = r10.this$0
            dagger.Lazy r11 = com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder.access$getOplusNotificationFooterViewEx$p(r11)
            java.lang.Object r11 = r11.get()
            com.oplus.systemui.notification.container.OplusNotificationFooterViewEx r11 = (com.oplus.systemui.notification.container.OplusNotificationFooterViewEx) r11
            com.android.systemui.statusbar.notification.footer.ui.viewmodel.FooterViewModel r2 = r10.$footerViewModel
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r10.L$0 = r1
            r10.label = r3
            java.lang.Object r10 = r11.bindClearAll(r2, r10)
            if (r10 != r0) goto Lb3
            goto Lb2
        L58:
            com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder r11 = com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder.INSTANCE
            com.android.systemui.statusbar.notification.footer.ui.view.FooterView r2 = r10.$footerView
            com.android.systemui.statusbar.notification.footer.ui.viewmodel.FooterViewModel r3 = r10.$footerViewModel
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindFooter$2$disposableHandle$1 r4 = new com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindFooter$2$disposableHandle$1
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder r5 = r10.this$0
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r6 = r10.$parentView
            kotlinx.coroutines.flow.StateFlow r9 = r10.$hasNonClearableSilentNotifications
            r4.<init>()
            r4.this$0 = r5
            r4.$parentView = r6
            r4.$hasNonClearableSilentNotifications = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            javax.inject.Provider r5 = com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder.access$getNotificationActivityStarter$p(r5)
            java.lang.Object r5 = r5.get()
            com.android.systemui.statusbar.notification.NotificationActivityStarter r5 = (com.android.systemui.statusbar.notification.NotificationActivityStarter) r5
            kotlinx.coroutines.DisposableHandle r11 = r11.bindWhileAttached(r2, r3, r4, r5)
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindFooter$2$3 r5 = new com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindFooter$2$3
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder r2 = r10.this$0
            com.android.systemui.statusbar.notification.footer.ui.view.FooterView r3 = r10.$footerView
            r5.<init>(r2, r3, r7)
            r6 = 7
            r2 = 0
            r3 = 0
            r4 = 0
            com.android.app.tracing.coroutines.CoroutineTracingKt.launchTraced$default(r1, r2, r3, r4, r5, r6)
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindFooter$2$4 r5 = new com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindFooter$2$4
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder r2 = r10.this$0
            com.android.systemui.statusbar.notification.footer.ui.view.FooterView r3 = r10.$footerView
            r5.<init>(r2, r3, r7)
            r2 = 0
            r3 = 0
            com.android.app.tracing.coroutines.CoroutineTracingKt.launchTraced$default(r1, r2, r3, r4, r5, r6)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r10.L$0 = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$1 = r1
            r10.label = r8
            java.lang.Object r10 = com.android.systemui.util.kotlin.DisposableHandleExtKt.awaitCancellationThenDispose(r11, r10)
            if (r10 != r0) goto Lb3
        Lb2:
            return r0
        Lb3:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindFooter$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
