package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.common.ui.view.ViewExtKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder.EmptyShadeViewBinder;
import com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel.EmptyShadeViewModel;
import com.android.systemui.statusbar.notification.row.StackScrollerDecorView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.util.ui.AnimatedValue;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationListViewBinder$bindEmptyShade$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ StackScrollerDecorView $emptyShadeView;
    final /* synthetic */ EmptyShadeViewModel $emptyShadeViewModel;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NotificationListViewBinder this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindEmptyShade$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ StackScrollerDecorView $emptyShadeView;
        final /* synthetic */ EmptyShadeViewModel $emptyShadeViewModel;
        int label;
        final /* synthetic */ NotificationListViewBinder this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindEmptyShade$2$1$1, reason: invalid class name and collision with other inner class name */
        final class C04811 extends SuspendLambda implements Function2 {
            final /* synthetic */ StackScrollerDecorView $emptyShadeView;
            final /* synthetic */ EmptyShadeViewModel $emptyShadeViewModel;
            int label;
            final /* synthetic */ NotificationListViewBinder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04811(StackScrollerDecorView stackScrollerDecorView, EmptyShadeViewModel emptyShadeViewModel, NotificationListViewBinder notificationListViewBinder, Continuation continuation) {
                super(2, continuation);
                this.$emptyShadeView = stackScrollerDecorView;
                this.$emptyShadeViewModel = emptyShadeViewModel;
                this.this$0 = notificationListViewBinder;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04811(this.$emptyShadeView, this.$emptyShadeViewModel, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04811) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    EmptyShadeViewBinder emptyShadeViewBinder = EmptyShadeViewBinder.INSTANCE;
                    StackScrollerDecorView stackScrollerDecorView = this.$emptyShadeView;
                    EmptyShadeViewModel emptyShadeViewModel = this.$emptyShadeViewModel;
                    NotificationActivityStarter notificationActivityStarter = (NotificationActivityStarter) this.this$0.notificationActivityStarter.get();
                    this.label = 1;
                    if (emptyShadeViewBinder.bind(stackScrollerDecorView, emptyShadeViewModel, notificationActivityStarter, this) == coroutine_suspended) {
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
        public AnonymousClass1(StackScrollerDecorView stackScrollerDecorView, EmptyShadeViewModel emptyShadeViewModel, NotificationListViewBinder notificationListViewBinder, Continuation continuation) {
            super(2, continuation);
            this.$emptyShadeView = stackScrollerDecorView;
            this.$emptyShadeViewModel = emptyShadeViewModel;
            this.this$0 = notificationListViewBinder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$emptyShadeView, this.$emptyShadeViewModel, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StackScrollerDecorView stackScrollerDecorView = this.$emptyShadeView;
                C04811 c04811 = new C04811(stackScrollerDecorView, this.$emptyShadeViewModel, this.this$0, null);
                this.label = 1;
                if (RepeatWhenAttachedKt.repeatWhenAttachedToWindow(stackScrollerDecorView, c04811, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindEmptyShade$2$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ StackScrollerDecorView $emptyShadeView;
        int label;
        final /* synthetic */ NotificationListViewBinder this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindEmptyShade$2$2$1, reason: invalid class name */
        /* loaded from: classes.dex */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ Object $emptyShadeView;
            public final /* synthetic */ int $r8$classId;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindEmptyShade$2$2$1$1, reason: invalid class name and collision with other inner class name */
            public final class C04821 implements Consumer {
                public /* synthetic */ AnimatedValue $shouldShow;

                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    AnimatedValue animatedValue = this.$shouldShow;
                    if (animatedValue instanceof AnimatedValue.Animating) {
                        ((AnimatedValue.Animating) animatedValue).getOnStopAnimating().invoke();
                    }
                }
            }

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object value;
                switch (this.$r8$classId) {
                    case 0:
                        AnimatedValue animatedValue = (AnimatedValue) obj;
                        StackScrollerDecorView stackScrollerDecorView = (StackScrollerDecorView) this.$emptyShadeView;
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
                        boolean zBooleanValue = ((Boolean) value).booleanValue();
                        C04821 c04821 = new C04821();
                        c04821.$shouldShow = animatedValue;
                        VarHandle.storeStoreFence();
                        stackScrollerDecorView.setVisible(zBooleanValue, z, c04821);
                        return Unit.INSTANCE;
                    default:
                        ViewExtKt.setImportantForAccessibilityYesNo((NotificationStackScrollLayout) this.$emptyShadeView, ((Boolean) obj).booleanValue());
                        return Unit.INSTANCE;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NotificationListViewBinder notificationListViewBinder, StackScrollerDecorView stackScrollerDecorView, Continuation continuation) {
            super(2, continuation);
            this.this$0 = notificationListViewBinder;
            this.$emptyShadeView = stackScrollerDecorView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, this.$emptyShadeView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow shouldShowEmptyShadeView = this.this$0.viewModel.getShouldShowEmptyShadeView();
                StackScrollerDecorView stackScrollerDecorView = this.$emptyShadeView;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.$emptyShadeView = stackScrollerDecorView;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (shouldShowEmptyShadeView.collect(anonymousClass1, this) == coroutine_suspended) {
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
    public NotificationListViewBinder$bindEmptyShade$2(StackScrollerDecorView stackScrollerDecorView, EmptyShadeViewModel emptyShadeViewModel, NotificationListViewBinder notificationListViewBinder, Continuation continuation) {
        super(2, continuation);
        this.$emptyShadeView = stackScrollerDecorView;
        this.$emptyShadeViewModel = emptyShadeViewModel;
        this.this$0 = notificationListViewBinder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationListViewBinder$bindEmptyShade$2 notificationListViewBinder$bindEmptyShade$2 = new NotificationListViewBinder$bindEmptyShade$2(this.$emptyShadeView, this.$emptyShadeViewModel, this.this$0, continuation);
        notificationListViewBinder$bindEmptyShade$2.L$0 = obj;
        return notificationListViewBinder$bindEmptyShade$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationListViewBinder$bindEmptyShade$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$emptyShadeView, this.$emptyShadeViewModel, this.this$0, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.this$0, this.$emptyShadeView, null), 7);
        return Unit.INSTANCE;
    }
}
