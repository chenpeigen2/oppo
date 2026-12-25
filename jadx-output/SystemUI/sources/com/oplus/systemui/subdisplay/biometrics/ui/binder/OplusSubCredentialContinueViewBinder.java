package com.oplus.systemui.subdisplay.biometrics.ui.binder;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.airbnb.lottie.LottieAnimationView;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.biometrics.ui.viewmodel.SubCredentialViewAnimatorStyle;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.oplus.systemui.subdisplay.biometrics.ui.OplusSubCredentialContinueView;
import com.oplus.systemui.subdisplay.security.SubAnimationUtils;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubCredentialContinueViewBinder {
    public static final OplusSubCredentialContinueViewBinder INSTANCE = new OplusSubCredentialContinueViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialContinueViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ CredentialView.Host $host;
        final /* synthetic */ LottieAnimationView $lottieAnimationView;
        final /* synthetic */ OplusSubCredentialContinueView $view;
        final /* synthetic */ CredentialViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialContinueViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C09761 extends SuspendLambda implements Function2 {
            final /* synthetic */ CredentialView.Host $host;
            final /* synthetic */ LottieAnimationView $lottieAnimationView;
            final /* synthetic */ OplusSubCredentialContinueView $view;
            final /* synthetic */ CredentialViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialContinueViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C09771 extends SuspendLambda implements Function2 {
                final /* synthetic */ CredentialView.Host $host;
                final /* synthetic */ OplusSubCredentialContinueView $view;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialContinueViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C09781 implements FlowCollector {
                    public /* synthetic */ Object $host;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ OplusSubCredentialContinueView $view;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialContinueViewBinder$bind$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                    public final class ViewOnClickListenerC09791 implements View.OnClickListener {
                        public /* synthetic */ CredentialView.Host $host;

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ((AuthContainerView) this.$host).onCredentialAborted();
                        }
                    }

                    public /* synthetic */ C09781(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                OplusSubCredentialContinueView oplusSubCredentialContinueView = this.$view;
                                CredentialView.Host host = (CredentialView.Host) this.$host;
                                ViewOnClickListenerC09791 viewOnClickListenerC09791 = new ViewOnClickListenerC09791();
                                viewOnClickListenerC09791.$host = host;
                                VarHandle.storeStoreFence();
                                oplusSubCredentialContinueView.setOnClickListener(viewOnClickListenerC09791);
                                break;
                            default:
                                SubCredentialViewAnimatorStyle subCredentialViewAnimatorStyle = (SubCredentialViewAnimatorStyle) obj;
                                if (subCredentialViewAnimatorStyle.getEnter()) {
                                    OplusSubCredentialContinueViewBinder oplusSubCredentialContinueViewBinder = OplusSubCredentialContinueViewBinder.INSTANCE;
                                    boolean onlyAlpha = subCredentialViewAnimatorStyle.getOnlyAlpha();
                                    LottieAnimationView lottieAnimationView = (LottieAnimationView) this.$host;
                                    OplusSubCredentialContinueView oplusSubCredentialContinueView2 = this.$view;
                                    Runnable runnable = subCredentialViewAnimatorStyle.getRunnable();
                                    oplusSubCredentialContinueViewBinder.getClass();
                                    if (onlyAlpha) {
                                        if (lottieAnimationView != null) {
                                            lottieAnimationView.setProgress(1.0f);
                                        }
                                        OplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda0 oplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda0 = new OplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda0(0);
                                        oplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda0.f$0 = runnable;
                                        VarHandle.storeStoreFence();
                                        SubAnimationUtils.animatorAlpha(oplusSubCredentialContinueView2, 0.0f, 1.0f, 300L, oplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda0).start();
                                    } else {
                                        OplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda1 oplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda1 = new OplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda1();
                                        oplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda1.f$0 = runnable;
                                        oplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda1.f$1 = lottieAnimationView;
                                        VarHandle.storeStoreFence();
                                        SubAnimationUtils.keyguardTipViewEnterAnim(oplusSubCredentialContinueView2, oplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda1).start();
                                    }
                                } else {
                                    OplusSubCredentialContinueViewBinder oplusSubCredentialContinueViewBinder2 = OplusSubCredentialContinueViewBinder.INSTANCE;
                                    boolean authSucceeded = subCredentialViewAnimatorStyle.getAuthSucceeded();
                                    OplusSubCredentialContinueView oplusSubCredentialContinueView3 = this.$view;
                                    Runnable runnable2 = subCredentialViewAnimatorStyle.getRunnable();
                                    oplusSubCredentialContinueViewBinder2.getClass();
                                    OplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda0 oplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda02 = new OplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda0(1);
                                    oplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda02.f$0 = runnable2;
                                    VarHandle.storeStoreFence();
                                    SubAnimationUtils.keyguardTipViewExitAnim(authSucceeded, oplusSubCredentialContinueView3, oplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda02).start();
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C09771(CredentialViewModel credentialViewModel, OplusSubCredentialContinueView oplusSubCredentialContinueView, CredentialView.Host host, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$view = oplusSubCredentialContinueView;
                    this.$host = host;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C09771(this.$viewModel, this.$view, this.$host, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C09771) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow header = this.$viewModel.getHeader();
                        OplusSubCredentialContinueView oplusSubCredentialContinueView = this.$view;
                        CredentialView.Host host = this.$host;
                        C09781 c09781 = new C09781(0);
                        c09781.$view = oplusSubCredentialContinueView;
                        c09781.$host = host;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (header.collect(c09781, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialContinueViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ LottieAnimationView $lottieAnimationView;
                final /* synthetic */ OplusSubCredentialContinueView $view;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(CredentialViewModel credentialViewModel, LottieAnimationView lottieAnimationView, OplusSubCredentialContinueView oplusSubCredentialContinueView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$lottieAnimationView = lottieAnimationView;
                    this.$view = oplusSubCredentialContinueView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$lottieAnimationView, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow subCredentialViewAnimateStyle = this.$viewModel.getSubCredentialViewAnimateStyle();
                        LottieAnimationView lottieAnimationView = this.$lottieAnimationView;
                        OplusSubCredentialContinueView oplusSubCredentialContinueView = this.$view;
                        C09771.C09781 c09781 = new C09771.C09781(i2);
                        c09781.$host = lottieAnimationView;
                        c09781.$view = oplusSubCredentialContinueView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (subCredentialViewAnimateStyle.collect(c09781, this) == coroutine_suspended) {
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
            public C09761(CredentialViewModel credentialViewModel, OplusSubCredentialContinueView oplusSubCredentialContinueView, CredentialView.Host host, LottieAnimationView lottieAnimationView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = credentialViewModel;
                this.$view = oplusSubCredentialContinueView;
                this.$host = host;
                this.$lottieAnimationView = lottieAnimationView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C09761 c09761 = new C09761(this.$viewModel, this.$view, this.$host, this.$lottieAnimationView, continuation);
                c09761.L$0 = obj;
                return c09761;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C09761) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, null, null, new C09771(this.$viewModel, this.$view, this.$host, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$viewModel, this.$lottieAnimationView, this.$view, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CredentialViewModel credentialViewModel, OplusSubCredentialContinueView oplusSubCredentialContinueView, CredentialView.Host host, LottieAnimationView lottieAnimationView, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = credentialViewModel;
            this.$view = oplusSubCredentialContinueView;
            this.$host = host;
            this.$lottieAnimationView = lottieAnimationView;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$view, this.$host, this.$lottieAnimationView, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.STARTED;
                C09761 c09761 = new C09761(this.$viewModel, this.$view, this.$host, this.$lottieAnimationView, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c09761, this) == coroutine_suspended) {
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

    public final void bind(OplusSubCredentialContinueView oplusSubCredentialContinueView, CredentialView.Host host, CredentialViewModel credentialViewModel) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(oplusSubCredentialContinueView, null, new AnonymousClass1(credentialViewModel, oplusSubCredentialContinueView, host, (LottieAnimationView) oplusSubCredentialContinueView.findViewById(R.id.lottie_animation_view), null), 3);
    }
}
