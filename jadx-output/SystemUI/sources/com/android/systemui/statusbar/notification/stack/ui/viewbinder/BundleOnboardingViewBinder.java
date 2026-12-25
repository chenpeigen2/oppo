package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.stack.NotificationActivityStarterScope;
import com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView;
import com.android.systemui.statusbar.notification.stack.OnboardingAffordanceViewExtKt;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.BundleOnboardingViewModel;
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
public final class BundleOnboardingViewBinder {
    private final NotificationActivityStarter activityStarter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.BundleOnboardingViewBinder$bind$1, reason: invalid class name */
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
            return BundleOnboardingViewBinder.this.bind(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.BundleOnboardingViewBinder$bind$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ OnboardingAffordanceView $view;
        final /* synthetic */ BundleOnboardingViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BundleOnboardingViewBinder this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.BundleOnboardingViewBinder$bind$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ OnboardingAffordanceView $view;
            final /* synthetic */ BundleOnboardingViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.BundleOnboardingViewBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
            public final class C04781 implements FlowCollector {
                public /* synthetic */ BundleOnboardingViewModel $viewModel;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.$viewModel.dismissAffordance();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BundleOnboardingViewModel bundleOnboardingViewModel, OnboardingAffordanceView onboardingAffordanceView, Continuation continuation) {
                super(2, continuation);
                this.$view = onboardingAffordanceView;
                this.$viewModel = bundleOnboardingViewModel;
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
                    BundleOnboardingViewModel bundleOnboardingViewModel = this.$viewModel;
                    C04781 c04781 = new C04781();
                    c04781.$viewModel = bundleOnboardingViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (onDismissClicked.collect(c04781, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.BundleOnboardingViewBinder$bind$2$2, reason: invalid class name and collision with other inner class name */
        final class C04792 extends SuspendLambda implements Function2 {
            final /* synthetic */ OnboardingAffordanceView $view;
            final /* synthetic */ BundleOnboardingViewModel $viewModel;
            int label;
            final /* synthetic */ BundleOnboardingViewBinder this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.BundleOnboardingViewBinder$bind$2$2$1, reason: invalid class name */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ OnboardingAffordanceView $view;
                public /* synthetic */ BundleOnboardingViewModel $viewModel;
                public /* synthetic */ BundleOnboardingViewBinder this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.BundleOnboardingViewBinder$bind$2$2$1$1, reason: invalid class name and collision with other inner class name */
                final class C04801 extends SuspendLambda implements Function2 {
                    final /* synthetic */ BundleOnboardingViewModel $viewModel;
                    private /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C04801(BundleOnboardingViewModel bundleOnboardingViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = bundleOnboardingViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        C04801 c04801 = new C04801(this.$viewModel, continuation);
                        c04801.L$0 = obj;
                        return c04801;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C04801) create((NotificationActivityStarterScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        NotificationActivityStarterScope notificationActivityStarterScope = (NotificationActivityStarterScope) this.L$0;
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            NotificationActivityStarter.SettingsIntent settingsIntent = BundleOnboardingViewBinderKt.settingsIntent;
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
                    Object objActivityStarterScope = OnboardingAffordanceViewExtKt.activityStarterScope(this.$view, this.this$0.activityStarter, new C04801(this.$viewModel, null), continuation);
                    return objActivityStarterScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objActivityStarterScope : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04792(OnboardingAffordanceView onboardingAffordanceView, BundleOnboardingViewBinder bundleOnboardingViewBinder, BundleOnboardingViewModel bundleOnboardingViewModel, Continuation continuation) {
                super(2, continuation);
                this.$view = onboardingAffordanceView;
                this.this$0 = bundleOnboardingViewBinder;
                this.$viewModel = bundleOnboardingViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04792(this.$view, this.this$0, this.$viewModel, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04792) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow onTurnOnClicked = OnboardingAffordanceViewExtKt.getOnTurnOnClicked(this.$view);
                    OnboardingAffordanceView onboardingAffordanceView = this.$view;
                    BundleOnboardingViewBinder bundleOnboardingViewBinder = this.this$0;
                    BundleOnboardingViewModel bundleOnboardingViewModel = this.$viewModel;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.$view = onboardingAffordanceView;
                    anonymousClass1.this$0 = bundleOnboardingViewBinder;
                    anonymousClass1.$viewModel = bundleOnboardingViewModel;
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OnboardingAffordanceView onboardingAffordanceView, BundleOnboardingViewBinder bundleOnboardingViewBinder, BundleOnboardingViewModel bundleOnboardingViewModel, Continuation continuation) {
            super(2, continuation);
            this.$view = onboardingAffordanceView;
            this.$viewModel = bundleOnboardingViewModel;
            this.this$0 = bundleOnboardingViewBinder;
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
            BuildersKt.launch$default(coroutineScope, null, null, new C04792(this.$view, this.this$0, this.$viewModel, null), 3);
            return Unit.INSTANCE;
        }
    }

    public BundleOnboardingViewBinder(NotificationActivityStarter notificationActivityStarter) {
        this.activityStarter = notificationActivityStarter;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object bind(com.android.systemui.statusbar.notification.stack.ui.viewmodel.BundleOnboardingViewModel r6, com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.statusbar.notification.stack.ui.viewbinder.BundleOnboardingViewBinder.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.BundleOnboardingViewBinder$bind$1 r0 = (com.android.systemui.statusbar.notification.stack.ui.viewbinder.BundleOnboardingViewBinder.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.BundleOnboardingViewBinder$bind$1 r0 = new com.android.systemui.statusbar.notification.stack.ui.viewbinder.BundleOnboardingViewBinder$bind$1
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
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.BundleOnboardingViewModel r5 = (com.android.systemui.statusbar.notification.stack.ui.viewmodel.BundleOnboardingViewModel) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L55
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.BundleOnboardingViewBinder$bind$2 r8 = new com.android.systemui.statusbar.notification.stack.ui.viewbinder.BundleOnboardingViewBinder$bind$2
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
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewbinder.BundleOnboardingViewBinder.bind(com.android.systemui.statusbar.notification.stack.ui.viewmodel.BundleOnboardingViewModel, com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
