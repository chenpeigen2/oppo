package com.oplus.systemui.subdisplay.biometrics.ui.binder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.biometrics.ui.viewmodel.RemainingAttempts;
import com.android.systemui.biometrics.ui.viewmodel.SubCredentialViewAnimatorStyle;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.oplus.systemui.subdisplay.biometrics.ui.OplusSubCredentialPasswordView;
import com.oplus.systemui.subdisplay.biometrics.ui.OplusSubCredentialPatternView;
import com.oplus.systemui.subdisplay.security.AutoConfigCOUIButton;
import com.oplus.systemui.subdisplay.security.AutoConfigTextView;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubCredentialViewBinder {
    public static final OplusSubCredentialViewBinder INSTANCE = new OplusSubCredentialViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ Ref$ObjectRef<Job> $errorTimer;
        final /* synthetic */ Ref$ObjectRef<String> $headerTile;
        final /* synthetic */ CredentialView.Host $host;
        final /* synthetic */ AutoConfigCOUIButton $inputPasswordButton;
        final /* synthetic */ RelativeLayout $keyguardContainView;
        final /* synthetic */ ConstraintLayout $lockContainerView;
        final /* synthetic */ AutoConfigTextView $lockTvDescription;
        final /* synthetic */ AutoConfigTextView $lockTvInfo;
        final /* synthetic */ long $maxErrorDuration;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ CredentialViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C09941 extends SuspendLambda implements Function2 {
            final /* synthetic */ Ref$ObjectRef<Job> $errorTimer;
            final /* synthetic */ Ref$ObjectRef<String> $headerTile;
            final /* synthetic */ CredentialView.Host $host;
            final /* synthetic */ AutoConfigCOUIButton $inputPasswordButton;
            final /* synthetic */ RelativeLayout $keyguardContainView;
            final /* synthetic */ ConstraintLayout $lockContainerView;
            final /* synthetic */ AutoConfigTextView $lockTvDescription;
            final /* synthetic */ AutoConfigTextView $lockTvInfo;
            final /* synthetic */ long $maxErrorDuration;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ CredentialViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C09951 extends SuspendLambda implements Function2 {
                final /* synthetic */ Ref$ObjectRef<String> $headerTile;
                final /* synthetic */ CredentialView.Host $host;
                final /* synthetic */ ConstraintLayout $lockContainerView;
                final /* synthetic */ AutoConfigTextView $lockTvInfo;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C09961 implements FlowCollector {
                    public /* synthetic */ Ref$ObjectRef $headerTile;
                    public /* synthetic */ CredentialView.Host $host;
                    public /* synthetic */ ConstraintLayout $lockContainerView;
                    public /* synthetic */ AutoConfigTextView $lockTvInfo;
                    public /* synthetic */ ViewGroup $view;
                    public /* synthetic */ CredentialViewModel $viewModel;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialViewBinder$bind$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                    public final class ViewOnClickListenerC09971 implements View.OnClickListener {
                        public /* synthetic */ CredentialView.Host $host;

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ((AuthContainerView) this.$host).onCredentialAborted();
                        }
                    }

                    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.String] */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        CredentialHeaderViewModel credentialHeaderViewModel = (CredentialHeaderViewModel) obj;
                        this.$headerTile.element = credentialHeaderViewModel.getTitle();
                        AutoConfigTextView autoConfigTextView = this.$lockTvInfo;
                        if (autoConfigTextView != null) {
                            autoConfigTextView.setText(this.$view.getContext().getString(R.string.keyguard_password_lockout));
                        }
                        ConstraintLayout constraintLayout = this.$lockContainerView;
                        if (constraintLayout != null) {
                            CredentialView.Host host = this.$host;
                            ViewOnClickListenerC09971 viewOnClickListenerC09971 = new ViewOnClickListenerC09971();
                            viewOnClickListenerC09971.$host = host;
                            VarHandle.storeStoreFence();
                            constraintLayout.setOnClickListener(viewOnClickListenerC09971);
                        }
                        Object objCheckTimeOut = this.$viewModel.checkTimeOut(credentialHeaderViewModel, continuation);
                        return objCheckTimeOut == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCheckTimeOut : Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C09951(CredentialViewModel credentialViewModel, Ref$ObjectRef ref$ObjectRef, AutoConfigTextView autoConfigTextView, ViewGroup viewGroup, ConstraintLayout constraintLayout, CredentialView.Host host, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$headerTile = ref$ObjectRef;
                    this.$lockTvInfo = autoConfigTextView;
                    this.$view = viewGroup;
                    this.$lockContainerView = constraintLayout;
                    this.$host = host;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C09951(this.$viewModel, this.$headerTile, this.$lockTvInfo, this.$view, this.$lockContainerView, this.$host, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C09951) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow header = this.$viewModel.getHeader();
                        Ref$ObjectRef<String> ref$ObjectRef = this.$headerTile;
                        AutoConfigTextView autoConfigTextView = this.$lockTvInfo;
                        ViewGroup viewGroup = this.$view;
                        ConstraintLayout constraintLayout = this.$lockContainerView;
                        CredentialViewModel credentialViewModel = this.$viewModel;
                        CredentialView.Host host = this.$host;
                        C09961 c09961 = new C09961();
                        c09961.$headerTile = ref$ObjectRef;
                        c09961.$lockTvInfo = autoConfigTextView;
                        c09961.$view = viewGroup;
                        c09961.$lockContainerView = constraintLayout;
                        c09961.$viewModel = credentialViewModel;
                        c09961.$host = host;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (header.collect(c09961, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ Ref$ObjectRef<Job> $errorTimer;
                final /* synthetic */ Ref$ObjectRef<String> $headerTile;
                final /* synthetic */ AutoConfigCOUIButton $inputPasswordButton;
                final /* synthetic */ ConstraintLayout $lockContainerView;
                final /* synthetic */ AutoConfigTextView $lockTvDescription;
                final /* synthetic */ long $maxErrorDuration;
                final /* synthetic */ CredentialViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialViewBinder$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                final class C09981 extends SuspendLambda implements Function2 {
                    final /* synthetic */ CoroutineScope $$this$launch;
                    final /* synthetic */ Ref$ObjectRef<Job> $errorTimer;
                    final /* synthetic */ long $maxErrorDuration;
                    final /* synthetic */ CredentialViewModel $viewModel;
                    /* synthetic */ Object L$0;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialViewBinder$bind$1$1$2$1$1, reason: invalid class name and collision with other inner class name */
                    final class C09991 extends SuspendLambda implements Function2 {
                        final /* synthetic */ long $maxErrorDuration;
                        final /* synthetic */ CredentialViewModel $viewModel;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C09991(long j, CredentialViewModel credentialViewModel, Continuation continuation) {
                            super(2, continuation);
                            this.$maxErrorDuration = j;
                            this.$viewModel = credentialViewModel;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C09991(this.$maxErrorDuration, this.$viewModel, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((C09991) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                long j = this.$maxErrorDuration;
                                this.label = 1;
                                if (DelayKt.delay(j, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.throwOnFailure(obj);
                            }
                            this.$viewModel.resetErrorMessage();
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C09981(Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope, long j, CredentialViewModel credentialViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.$errorTimer = ref$ObjectRef;
                        this.$$this$launch = coroutineScope;
                        this.$maxErrorDuration = j;
                        this.$viewModel = credentialViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        C09981 c09981 = new C09981(this.$errorTimer, this.$$this$launch, this.$maxErrorDuration, this.$viewModel, continuation);
                        c09981.L$0 = obj;
                        return c09981;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C09981) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX WARN: Type inference failed for: r5v5, types: [T, kotlinx.coroutines.Job] */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        String str = (String) this.L$0;
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        Job job = this.$errorTimer.element;
                        if (job != null) {
                            Job.Key key = Job.Key;
                            job.cancel(null);
                        }
                        if (!StringsKt__StringsKt.isBlank(str)) {
                            this.$errorTimer.element = BuildersKt.launch$default(this.$$this$launch, null, null, new C09991(this.$maxErrorDuration, this.$viewModel, null), 3);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialViewBinder$bind$1$1$2$2, reason: invalid class name and collision with other inner class name */
                public final class C10002 implements FlowCollector {
                    public /* synthetic */ Object $headerTile;
                    public /* synthetic */ AutoConfigCOUIButton $inputPasswordButton;
                    public /* synthetic */ ConstraintLayout $lockContainerView;
                    public /* synthetic */ Object $lockTvDescription;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C10002(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                String str = (String) obj;
                                final ConstraintLayout constraintLayout = this.$lockContainerView;
                                if (!StringsKt__StringsKt.isBlank(str)) {
                                    AutoConfigTextView autoConfigTextView = (AutoConfigTextView) this.$lockTvDescription;
                                    if (autoConfigTextView != null) {
                                        autoConfigTextView.setText(str);
                                    }
                                    if (Intrinsics.areEqual(str, ((Ref$ObjectRef) this.$headerTile).element) && constraintLayout != null && constraintLayout.getVisibility() == 0) {
                                        OplusSubCredentialViewBinder.INSTANCE.getClass();
                                        OplusSubCredentialViewBinder$$ExternalSyntheticLambda0 oplusSubCredentialViewBinder$$ExternalSyntheticLambda0 = new OplusSubCredentialViewBinder$$ExternalSyntheticLambda0(0);
                                        oplusSubCredentialViewBinder$$ExternalSyntheticLambda0.f$0 = constraintLayout;
                                        VarHandle.storeStoreFence();
                                        SubAnimationUtils.animatorAlpha(constraintLayout, 1.0f, 0.0f, 300L, oplusSubCredentialViewBinder$$ExternalSyntheticLambda0).start();
                                    } else if (constraintLayout == null || constraintLayout.getVisibility() != 0) {
                                        AutoConfigCOUIButton autoConfigCOUIButton = this.$inputPasswordButton;
                                        if (autoConfigCOUIButton != null) {
                                            autoConfigCOUIButton.setEnabled(false);
                                        }
                                        OplusSubCredentialViewBinder.INSTANCE.getClass();
                                        if (constraintLayout != null) {
                                            ObjectAnimator objectAnimatorAnimatorAlpha = SubAnimationUtils.animatorAlpha(constraintLayout, 0.0f, 1.0f, 300L, null);
                                            objectAnimatorAnimatorAlpha.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialViewBinder$lockViewFadeInAnim$1$1$1
                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                public final void onAnimationStart(Animator animator) {
                                                    constraintLayout.setVisibility(0);
                                                }
                                            });
                                            objectAnimatorAnimatorAlpha.setStartDelay(100L);
                                            objectAnimatorAnimatorAlpha.start();
                                        }
                                    }
                                }
                                break;
                            default:
                                SubCredentialViewAnimatorStyle subCredentialViewAnimatorStyle = (SubCredentialViewAnimatorStyle) obj;
                                if (subCredentialViewAnimatorStyle.getLockout()) {
                                    if (subCredentialViewAnimatorStyle.getEnter()) {
                                        AutoConfigCOUIButton autoConfigCOUIButton2 = this.$inputPasswordButton;
                                        if (autoConfigCOUIButton2 != null) {
                                            autoConfigCOUIButton2.setEnabled(false);
                                        }
                                        OplusSubCredentialViewBinder oplusSubCredentialViewBinder = OplusSubCredentialViewBinder.INSTANCE;
                                        final ConstraintLayout constraintLayout2 = this.$lockContainerView;
                                        final RelativeLayout relativeLayout = (RelativeLayout) this.$lockTvDescription;
                                        boolean onlyAlpha = subCredentialViewAnimatorStyle.getOnlyAlpha();
                                        ViewGroup viewGroup = (ViewGroup) this.$headerTile;
                                        final Runnable runnable = subCredentialViewAnimatorStyle.getRunnable();
                                        oplusSubCredentialViewBinder.getClass();
                                        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialViewBinder$subAnimationEnterInLockOut$listener$1
                                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                            public final void onAnimationEnd(Animator animator) {
                                                Runnable runnable2 = runnable;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                }
                                            }

                                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                            public final void onAnimationStart(Animator animator) {
                                                ConstraintLayout constraintLayout3 = constraintLayout2;
                                                if (constraintLayout3 != null) {
                                                    constraintLayout3.setVisibility(0);
                                                }
                                                RelativeLayout relativeLayout2 = relativeLayout;
                                                if (relativeLayout2 != null) {
                                                    relativeLayout2.setVisibility(8);
                                                }
                                            }
                                        };
                                        if (onlyAlpha) {
                                            ObjectAnimator objectAnimatorAnimatorAlpha2 = SubAnimationUtils.animatorAlpha(viewGroup, 0.0f, 1.0f, 300L, null);
                                            objectAnimatorAnimatorAlpha2.addListener(animatorListenerAdapter);
                                            objectAnimatorAnimatorAlpha2.start();
                                        } else {
                                            Animator animatorKeyguardTipViewEnterAnim = SubAnimationUtils.keyguardTipViewEnterAnim(viewGroup, null);
                                            animatorKeyguardTipViewEnterAnim.addListener(animatorListenerAdapter);
                                            animatorKeyguardTipViewEnterAnim.start();
                                        }
                                    } else {
                                        OplusSubCredentialViewBinder oplusSubCredentialViewBinder2 = OplusSubCredentialViewBinder.INSTANCE;
                                        boolean authSucceeded = subCredentialViewAnimatorStyle.getAuthSucceeded();
                                        ViewGroup viewGroup2 = (ViewGroup) this.$headerTile;
                                        Runnable runnable2 = subCredentialViewAnimatorStyle.getRunnable();
                                        oplusSubCredentialViewBinder2.getClass();
                                        if (viewGroup2 != null) {
                                            OplusSubCredentialViewBinder$$ExternalSyntheticLambda0 oplusSubCredentialViewBinder$$ExternalSyntheticLambda02 = new OplusSubCredentialViewBinder$$ExternalSyntheticLambda0(1);
                                            oplusSubCredentialViewBinder$$ExternalSyntheticLambda02.f$0 = runnable2;
                                            VarHandle.storeStoreFence();
                                            SubAnimationUtils.keyguardTipViewExitAnim(authSucceeded, viewGroup2, oplusSubCredentialViewBinder$$ExternalSyntheticLambda02).start();
                                        }
                                    }
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(CredentialViewModel credentialViewModel, Ref$ObjectRef ref$ObjectRef, long j, AutoConfigTextView autoConfigTextView, Ref$ObjectRef ref$ObjectRef2, ConstraintLayout constraintLayout, AutoConfigCOUIButton autoConfigCOUIButton, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$errorTimer = ref$ObjectRef;
                    this.$maxErrorDuration = j;
                    this.$lockTvDescription = autoConfigTextView;
                    this.$headerTile = ref$ObjectRef2;
                    this.$lockContainerView = constraintLayout;
                    this.$inputPasswordButton = autoConfigCOUIButton;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$viewModel, this.$errorTimer, this.$maxErrorDuration, this.$lockTvDescription, this.$headerTile, this.$lockContainerView, this.$inputPasswordButton, continuation);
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
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowOnEach = FlowKt.onEach(this.$viewModel.getTimeOutMessage(), new C09981(this.$errorTimer, coroutineScope, this.$maxErrorDuration, this.$viewModel, null));
                        AutoConfigTextView autoConfigTextView = this.$lockTvDescription;
                        Ref$ObjectRef<String> ref$ObjectRef = this.$headerTile;
                        ConstraintLayout constraintLayout = this.$lockContainerView;
                        AutoConfigCOUIButton autoConfigCOUIButton = this.$inputPasswordButton;
                        C10002 c10002 = new C10002(0);
                        c10002.$lockTvDescription = autoConfigTextView;
                        c10002.$headerTile = ref$ObjectRef;
                        c10002.$lockContainerView = constraintLayout;
                        c10002.$inputPasswordButton = autoConfigCOUIButton;
                        VarHandle.storeStoreFence();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.label = 1;
                        if (flowOnEach.collect(c10002, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialViewBinder$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ CredentialView.Host $host;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialViewBinder$bind$1$1$3$2, reason: invalid class name */
                public final class AnonymousClass2 implements FlowCollector {
                    public /* synthetic */ CredentialView.Host $host;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        RemainingAttempts remainingAttempts = (RemainingAttempts) obj;
                        CredentialView.Host host = this.$host;
                        Integer remaining = remainingAttempts.getRemaining();
                        remaining.getClass();
                        ((AuthContainerView) host).onCredentialAttemptsRemaining(remaining.intValue(), remainingAttempts.getMessage());
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(CredentialViewModel credentialViewModel, CredentialView.Host host, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$host = host;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$host, continuation);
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
                        Flow remainingAttempts = this.$viewModel.getRemainingAttempts();
                        OplusSubCredentialViewBinder$bind$1$1$3$invokeSuspend$$inlined$filter$1 oplusSubCredentialViewBinder$bind$1$1$3$invokeSuspend$$inlined$filter$1 = new OplusSubCredentialViewBinder$bind$1$1$3$invokeSuspend$$inlined$filter$1();
                        oplusSubCredentialViewBinder$bind$1$1$3$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = remainingAttempts;
                        VarHandle.storeStoreFence();
                        CredentialView.Host host = this.$host;
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                        anonymousClass2.$host = host;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (oplusSubCredentialViewBinder$bind$1$1$3$invokeSuspend$$inlined$filter$1.collect(anonymousClass2, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialViewBinder$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ AutoConfigCOUIButton $inputPasswordButton;
                final /* synthetic */ RelativeLayout $keyguardContainView;
                final /* synthetic */ ConstraintLayout $lockContainerView;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(CredentialViewModel credentialViewModel, AutoConfigCOUIButton autoConfigCOUIButton, ConstraintLayout constraintLayout, RelativeLayout relativeLayout, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$inputPasswordButton = autoConfigCOUIButton;
                    this.$lockContainerView = constraintLayout;
                    this.$keyguardContainView = relativeLayout;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$inputPasswordButton, this.$lockContainerView, this.$keyguardContainView, this.$view, continuation);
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
                        Flow subCredentialViewAnimateStyle = this.$viewModel.getSubCredentialViewAnimateStyle();
                        AutoConfigCOUIButton autoConfigCOUIButton = this.$inputPasswordButton;
                        ConstraintLayout constraintLayout = this.$lockContainerView;
                        RelativeLayout relativeLayout = this.$keyguardContainView;
                        ViewGroup viewGroup = this.$view;
                        AnonymousClass2.C10002 c10002 = new AnonymousClass2.C10002(i2);
                        c10002.$inputPasswordButton = autoConfigCOUIButton;
                        c10002.$lockContainerView = constraintLayout;
                        c10002.$lockTvDescription = relativeLayout;
                        c10002.$headerTile = viewGroup;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (subCredentialViewAnimateStyle.collect(c10002, this) == coroutine_suspended) {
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
            public C09941(CredentialViewModel credentialViewModel, Ref$ObjectRef ref$ObjectRef, AutoConfigTextView autoConfigTextView, ViewGroup viewGroup, ConstraintLayout constraintLayout, CredentialView.Host host, Ref$ObjectRef ref$ObjectRef2, long j, AutoConfigTextView autoConfigTextView2, AutoConfigCOUIButton autoConfigCOUIButton, RelativeLayout relativeLayout, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = credentialViewModel;
                this.$headerTile = ref$ObjectRef;
                this.$lockTvInfo = autoConfigTextView;
                this.$view = viewGroup;
                this.$lockContainerView = constraintLayout;
                this.$host = host;
                this.$errorTimer = ref$ObjectRef2;
                this.$maxErrorDuration = j;
                this.$lockTvDescription = autoConfigTextView2;
                this.$inputPasswordButton = autoConfigCOUIButton;
                this.$keyguardContainView = relativeLayout;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C09941 c09941 = new C09941(this.$viewModel, this.$headerTile, this.$lockTvInfo, this.$view, this.$lockContainerView, this.$host, this.$errorTimer, this.$maxErrorDuration, this.$lockTvDescription, this.$inputPasswordButton, this.$keyguardContainView, continuation);
                c09941.L$0 = obj;
                return c09941;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C09941) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, null, null, new C09951(this.$viewModel, this.$headerTile, this.$lockTvInfo, this.$view, this.$lockContainerView, this.$host, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$viewModel, this.$errorTimer, this.$maxErrorDuration, this.$lockTvDescription, this.$headerTile, this.$lockContainerView, this.$inputPasswordButton, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.$host, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$viewModel, this.$inputPasswordButton, this.$lockContainerView, this.$keyguardContainView, this.$view, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CredentialViewModel credentialViewModel, Ref$ObjectRef ref$ObjectRef, AutoConfigTextView autoConfigTextView, ViewGroup viewGroup, ConstraintLayout constraintLayout, CredentialView.Host host, Ref$ObjectRef ref$ObjectRef2, long j, AutoConfigTextView autoConfigTextView2, AutoConfigCOUIButton autoConfigCOUIButton, RelativeLayout relativeLayout, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = credentialViewModel;
            this.$headerTile = ref$ObjectRef;
            this.$lockTvInfo = autoConfigTextView;
            this.$view = viewGroup;
            this.$lockContainerView = constraintLayout;
            this.$host = host;
            this.$errorTimer = ref$ObjectRef2;
            this.$maxErrorDuration = j;
            this.$lockTvDescription = autoConfigTextView2;
            this.$inputPasswordButton = autoConfigCOUIButton;
            this.$keyguardContainView = relativeLayout;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$headerTile, this.$lockTvInfo, this.$view, this.$lockContainerView, this.$host, this.$errorTimer, this.$maxErrorDuration, this.$lockTvDescription, this.$inputPasswordButton, this.$keyguardContainView, (Continuation) obj3);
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
                C09941 c09941 = new C09941(this.$viewModel, this.$headerTile, this.$lockTvInfo, this.$view, this.$lockContainerView, this.$host, this.$errorTimer, this.$maxErrorDuration, this.$lockTvDescription, this.$inputPasswordButton, this.$keyguardContainView, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c09941, this) == coroutine_suspended) {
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

    public static final void bind(ViewGroup viewGroup, CredentialView.Host host, CredentialViewModel credentialViewModel, long j) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        AutoConfigTextView autoConfigTextView = (AutoConfigTextView) viewGroup.findViewById(R.id.tv_info);
        AutoConfigTextView autoConfigTextView2 = (AutoConfigTextView) viewGroup.findViewById(R.id.tv_description);
        AutoConfigCOUIButton autoConfigCOUIButton = (AutoConfigCOUIButton) viewGroup.findViewById(R.id.input_password_button);
        RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new AnonymousClass1(credentialViewModel, new Ref$ObjectRef(), autoConfigTextView, viewGroup, (ConstraintLayout) viewGroup.findViewById(R.id.content), host, ref$ObjectRef, j, autoConfigTextView2, autoConfigCOUIButton, (RelativeLayout) viewGroup.findViewById(R.id.keyguard_contain_view), null), 3);
        if (viewGroup instanceof OplusSubCredentialPasswordView) {
            OplusSubCredentialPasswordViewBinder.INSTANCE.bind((OplusSubCredentialPasswordView) viewGroup, host, credentialViewModel);
        } else if (viewGroup instanceof OplusSubCredentialPatternView) {
            OplusSubCredentialPatternViewBinder.INSTANCE.bind((OplusSubCredentialPatternView) viewGroup, host, credentialViewModel);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("unexpected view type: ".concat(viewGroup.getClass().getName()));
        }
    }
}
