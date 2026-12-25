package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.stack.NotificationActivityStarterScope;
import com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView;
import com.android.systemui.statusbar.notification.stack.OnboardingAffordanceViewExtKt;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SummarizationOnboardingViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SummarizationOnboardingViewBinder {
    private final NotificationActivityStarter activityStarter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SummarizationOnboardingViewBinder.this.bind(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ OnboardingAffordanceView $view;
        final /* synthetic */ SummarizationOnboardingViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SummarizationOnboardingViewBinder this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ OnboardingAffordanceView $view;
            final /* synthetic */ SummarizationOnboardingViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
            public final class C04931 implements FlowCollector {
                public /* synthetic */ SummarizationOnboardingViewModel $viewModel;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.$viewModel.dismissAffordance();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SummarizationOnboardingViewModel summarizationOnboardingViewModel, OnboardingAffordanceView onboardingAffordanceView, Continuation continuation) {
                super(2, continuation);
                this.$view = onboardingAffordanceView;
                this.$viewModel = summarizationOnboardingViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$viewModel, this.$view, continuation);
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
                    Flow onDismissClicked = OnboardingAffordanceViewExtKt.getOnDismissClicked(this.$view);
                    SummarizationOnboardingViewModel summarizationOnboardingViewModel = this.$viewModel;
                    C04931 c04931 = new C04931();
                    c04931.$viewModel = summarizationOnboardingViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (onDismissClicked.collect(c04931, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2$2, reason: invalid class name and collision with other inner class name */
        final class C04942 extends SuspendLambda implements Function2 {
            final /* synthetic */ OnboardingAffordanceView $view;
            final /* synthetic */ SummarizationOnboardingViewModel $viewModel;
            int label;
            final /* synthetic */ SummarizationOnboardingViewBinder this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2$2$1, reason: invalid class name */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ OnboardingAffordanceView $view;
                public /* synthetic */ SummarizationOnboardingViewModel $viewModel;
                public /* synthetic */ SummarizationOnboardingViewBinder this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2$2$1$1, reason: invalid class name and collision with other inner class name */
                final class C04951 extends SuspendLambda implements Function2 {
                    final /* synthetic */ SummarizationOnboardingViewModel $viewModel;
                    private /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C04951(SummarizationOnboardingViewModel summarizationOnboardingViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = summarizationOnboardingViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        C04951 c04951 = new C04951(this.$viewModel, continuation);
                        c04951.L$0 = obj;
                        return c04951;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C04951) create((NotificationActivityStarterScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        NotificationActivityStarterScope notificationActivityStarterScope = (NotificationActivityStarterScope) this.L$0;
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            NotificationActivityStarter.SettingsIntent settingsIntent = SummarizationOnboardingViewBinderKt.settingsIntent;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(notificationActivityStarterScope);
                            this.label = 1;
                            if (notificationActivityStarterScope.startSettingsIntent(settingsIntent, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        this.$viewModel.dismissAffordance();
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object objActivityStarterScope = OnboardingAffordanceViewExtKt.activityStarterScope(this.$view, this.this$0.activityStarter, new C04951(this.$viewModel, null), continuation);
                    return objActivityStarterScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objActivityStarterScope : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04942(OnboardingAffordanceView onboardingAffordanceView, SummarizationOnboardingViewBinder summarizationOnboardingViewBinder, SummarizationOnboardingViewModel summarizationOnboardingViewModel, Continuation continuation) {
                super(2, continuation);
                this.$view = onboardingAffordanceView;
                this.this$0 = summarizationOnboardingViewBinder;
                this.$viewModel = summarizationOnboardingViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04942(this.$view, this.this$0, this.$viewModel, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04942) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow onTurnOnClicked = OnboardingAffordanceViewExtKt.getOnTurnOnClicked(this.$view);
                    OnboardingAffordanceView onboardingAffordanceView = this.$view;
                    SummarizationOnboardingViewBinder summarizationOnboardingViewBinder = this.this$0;
                    SummarizationOnboardingViewModel summarizationOnboardingViewModel = this.$viewModel;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.$view = onboardingAffordanceView;
                    anonymousClass1.this$0 = summarizationOnboardingViewBinder;
                    anonymousClass1.$viewModel = summarizationOnboardingViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (onTurnOnClicked.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ OnboardingAffordanceView $view;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(OnboardingAffordanceView onboardingAffordanceView, Continuation continuation) {
                super(2, continuation);
                this.$view = onboardingAffordanceView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OnboardingAffordanceView onboardingAffordanceView, SummarizationOnboardingViewBinder summarizationOnboardingViewBinder, SummarizationOnboardingViewModel summarizationOnboardingViewModel, Continuation continuation) {
            super(2, continuation);
            this.$view = onboardingAffordanceView;
            this.$viewModel = summarizationOnboardingViewModel;
            this.this$0 = summarizationOnboardingViewBinder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$view, this.this$0, this.$viewModel, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$viewModel, this.$view, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new C04942(this.$view, this.this$0, this.$viewModel, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$view, null), 3);
            return Unit.INSTANCE;
        }
    }

    public SummarizationOnboardingViewBinder(NotificationActivityStarter notificationActivityStarter) {
        this.activityStarter = notificationActivityStarter;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object bind(com.android.systemui.statusbar.notification.stack.ui.viewmodel.SummarizationOnboardingViewModel r6, com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$1 r0 = (com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$1 r0 = new com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            java.lang.Object r5 = r0.L$1
            com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView r5 = (com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView) r5
            java.lang.Object r5 = r0.L$0
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.SummarizationOnboardingViewModel r5 = (com.android.systemui.statusbar.notification.stack.ui.viewmodel.SummarizationOnboardingViewModel) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L55
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2 r8 = new com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2
            r8.<init>(r7, r5, r6, r3)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r5
            r0.label = r4
            java.lang.Object r5 = com.android.systemui.lifecycle.RepeatWhenAttachedKt.repeatWhenAttachedToWindow(r7, r8, r0)
            if (r5 != r1) goto L55
            return r1
        L55:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder.bind(com.android.systemui.statusbar.notification.stack.ui.viewmodel.SummarizationOnboardingViewModel, com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
