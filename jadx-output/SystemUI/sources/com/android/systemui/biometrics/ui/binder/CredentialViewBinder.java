package com.android.systemui.biometrics.ui.binder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.AuthPanelController;
import com.android.systemui.biometrics.plugins.AuthContextPlugins;
import com.android.systemui.biometrics.shared.model.FallbackOptionModel;
import com.android.systemui.biometrics.ui.CredentialPasswordView;
import com.android.systemui.biometrics.ui.CredentialPatternView;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.biometrics.ui.viewmodel.RemainingAttempts;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CredentialViewBinder {
    public static final CredentialViewBinder INSTANCE = new CredentialViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ CredentialView.Host $host;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    ((AuthContainerView) this.$host).onCredentialAborted();
                    break;
                default:
                    ((AuthContainerView) this.$host).onCredentialAborted();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ boolean $animatePanel;
        final /* synthetic */ ImageButton $backButton;
        final /* synthetic */ Button $cancelButton;
        final /* synthetic */ LinearLayout $customizedViewContainer;
        final /* synthetic */ TextView $descriptionView;
        final /* synthetic */ Button $emergencyButtonView;
        final /* synthetic */ Ref$ObjectRef<Job> $errorTimer;
        final /* synthetic */ TextView $errorView;
        final /* synthetic */ Button $fallbackButton;
        final /* synthetic */ CredentialView.Host $host;
        final /* synthetic */ ImageView $iconView;
        final /* synthetic */ Spaghetti.Callback $legacyCallback;
        final /* synthetic */ long $maxErrorDuration;
        final /* synthetic */ AuthPanelController $panelViewController;
        final /* synthetic */ AuthContextPlugins $plugins;
        final /* synthetic */ TextView $subtitleView;
        final /* synthetic */ TextView $titleView;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ CredentialViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2, reason: invalid class name and collision with other inner class name */
        final class C01092 extends SuspendLambda implements Function2 {
            final /* synthetic */ ImageButton $backButton;
            final /* synthetic */ Button $cancelButton;
            final /* synthetic */ LinearLayout $customizedViewContainer;
            final /* synthetic */ TextView $descriptionView;
            final /* synthetic */ Button $emergencyButtonView;
            final /* synthetic */ Ref$ObjectRef<Job> $errorTimer;
            final /* synthetic */ TextView $errorView;
            final /* synthetic */ Button $fallbackButton;
            final /* synthetic */ CredentialView.Host $host;
            final /* synthetic */ ImageView $iconView;
            final /* synthetic */ Spaghetti.Callback $legacyCallback;
            final /* synthetic */ long $maxErrorDuration;
            final /* synthetic */ AuthContextPlugins $plugins;
            final /* synthetic */ TextView $subtitleView;
            final /* synthetic */ TextView $titleView;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ CredentialViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$2, reason: invalid class name and collision with other inner class name */
            final class C01102 extends SuspendLambda implements Function2 {
                final /* synthetic */ LinearLayout $customizedViewContainer;
                final /* synthetic */ TextView $descriptionView;
                final /* synthetic */ Button $emergencyButtonView;
                final /* synthetic */ ImageView $iconView;
                final /* synthetic */ Spaghetti.Callback $legacyCallback;
                final /* synthetic */ TextView $subtitleView;
                final /* synthetic */ TextView $titleView;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$2$1, reason: invalid class name */
                public final class AnonymousClass1 implements FlowCollector {
                    public /* synthetic */ LinearLayout $customizedViewContainer;
                    public /* synthetic */ TextView $descriptionView;
                    public /* synthetic */ Button $emergencyButtonView;
                    public /* synthetic */ ImageView $iconView;
                    public /* synthetic */ Spaghetti.Callback $legacyCallback;
                    public /* synthetic */ TextView $subtitleView;
                    public /* synthetic */ TextView $titleView;
                    public /* synthetic */ ViewGroup $view;
                    public /* synthetic */ CredentialViewModel $viewModel;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$2$1$1, reason: invalid class name and collision with other inner class name */
                    final /* synthetic */ class C01111 extends FunctionReferenceImpl implements Function0 {
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            ((Spaghetti.Callback) this.receiver).onContentViewMoreOptionsButtonPressed();
                            return Unit.INSTANCE;
                        }
                    }

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$2$1$2, reason: invalid class name and collision with other inner class name */
                    public final class ViewOnClickListenerC01122 implements View.OnClickListener {
                        public /* synthetic */ ViewGroup $view;
                        public /* synthetic */ CredentialViewModel $viewModel;

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.$viewModel.doEmergencyCall(this.$view.getContext());
                        }
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        CredentialHeaderViewModel credentialHeaderViewModel = (CredentialHeaderViewModel) obj;
                        CredentialViewModel credentialViewModel = this.$viewModel;
                        this.$titleView.setText(credentialHeaderViewModel.getTitle());
                        this.$view.announceForAccessibility(credentialHeaderViewModel.getTitle());
                        CredentialViewBinderKt.access$setTextOrHide(this.$subtitleView, credentialHeaderViewModel.getSubtitle());
                        CredentialViewBinderKt.access$setTextOrHide(this.$descriptionView, credentialHeaderViewModel.getDescription());
                        BiometricCustomizedViewBinder.INSTANCE.bind(this.$customizedViewContainer, credentialHeaderViewModel.getContentView(), new C01111(0, this.$legacyCallback, Spaghetti.Callback.class, "onContentViewMoreOptionsButtonPressed", "onContentViewMoreOptionsButtonPressed()V", 0));
                        ImageView imageView = this.$iconView;
                        if (imageView != null) {
                            imageView.setImageDrawable(credentialHeaderViewModel.getIcon());
                        }
                        if (credentialHeaderViewModel.getShowEmergencyCallButton()) {
                            this.$emergencyButtonView.setVisibility(0);
                            Button button = this.$emergencyButtonView;
                            ViewGroup viewGroup = this.$view;
                            ViewOnClickListenerC01122 viewOnClickListenerC01122 = new ViewOnClickListenerC01122();
                            viewOnClickListenerC01122.$viewModel = credentialViewModel;
                            viewOnClickListenerC01122.$view = viewGroup;
                            VarHandle.storeStoreFence();
                            button.setOnClickListener(viewOnClickListenerC01122);
                        }
                        if (((Boolean) credentialViewModel.getAnimateContents().getValue()).booleanValue()) {
                            ViewGroup viewGroup2 = this.$view;
                            viewGroup2.setTranslationY(viewGroup2.getResources().getDimension(R.dimen.biometric_dialog_credential_translation_offset));
                            viewGroup2.setAlpha(0.0f);
                            CredentialViewBinderKt$animateCredentialViewIn$1 credentialViewBinderKt$animateCredentialViewIn$1 = new CredentialViewBinderKt$animateCredentialViewIn$1();
                            credentialViewBinderKt$animateCredentialViewIn$1.$this_animateCredentialViewIn = viewGroup2;
                            VarHandle.storeStoreFence();
                            viewGroup2.postOnAnimation(credentialViewBinderKt$animateCredentialViewIn$1);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01102(CredentialViewModel credentialViewModel, TextView textView, ViewGroup viewGroup, TextView textView2, TextView textView3, LinearLayout linearLayout, Spaghetti.Callback callback, ImageView imageView, Button button, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$titleView = textView;
                    this.$view = viewGroup;
                    this.$subtitleView = textView2;
                    this.$descriptionView = textView3;
                    this.$customizedViewContainer = linearLayout;
                    this.$legacyCallback = callback;
                    this.$iconView = imageView;
                    this.$emergencyButtonView = button;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01102(this.$viewModel, this.$titleView, this.$view, this.$subtitleView, this.$descriptionView, this.$customizedViewContainer, this.$legacyCallback, this.$iconView, this.$emergencyButtonView, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01102) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow header = this.$viewModel.getHeader();
                        TextView textView = this.$titleView;
                        ViewGroup viewGroup = this.$view;
                        TextView textView2 = this.$subtitleView;
                        TextView textView3 = this.$descriptionView;
                        LinearLayout linearLayout = this.$customizedViewContainer;
                        Spaghetti.Callback callback = this.$legacyCallback;
                        ImageView imageView = this.$iconView;
                        Button button = this.$emergencyButtonView;
                        CredentialViewModel credentialViewModel = this.$viewModel;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                        anonymousClass1.$titleView = textView;
                        anonymousClass1.$view = viewGroup;
                        anonymousClass1.$subtitleView = textView2;
                        anonymousClass1.$descriptionView = textView3;
                        anonymousClass1.$customizedViewContainer = linearLayout;
                        anonymousClass1.$legacyCallback = callback;
                        anonymousClass1.$iconView = imageView;
                        anonymousClass1.$emergencyButtonView = button;
                        anonymousClass1.$viewModel = credentialViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (header.collect(anonymousClass1, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ Button $cancelButton;
                final /* synthetic */ Ref$ObjectRef<Job> $errorTimer;
                final /* synthetic */ TextView $errorView;
                final /* synthetic */ long $maxErrorDuration;
                final /* synthetic */ CredentialViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$3$1, reason: invalid class name */
                final class AnonymousClass1 extends SuspendLambda implements Function2 {
                    final /* synthetic */ CoroutineScope $$this$launch;
                    final /* synthetic */ Ref$ObjectRef<Job> $errorTimer;
                    final /* synthetic */ long $maxErrorDuration;
                    final /* synthetic */ CredentialViewModel $viewModel;
                    /* synthetic */ Object L$0;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$3$1$1, reason: invalid class name and collision with other inner class name */
                    final class C01131 extends SuspendLambda implements Function2 {
                        final /* synthetic */ long $maxErrorDuration;
                        final /* synthetic */ CredentialViewModel $viewModel;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C01131(long j, CredentialViewModel credentialViewModel, Continuation continuation) {
                            super(2, continuation);
                            this.$maxErrorDuration = j;
                            this.$viewModel = credentialViewModel;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C01131(this.$maxErrorDuration, this.$viewModel, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((C01131) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                    public AnonymousClass1(Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope, long j, CredentialViewModel credentialViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.$errorTimer = ref$ObjectRef;
                        this.$$this$launch = coroutineScope;
                        this.$maxErrorDuration = j;
                        this.$viewModel = credentialViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$errorTimer, this.$$this$launch, this.$maxErrorDuration, this.$viewModel, continuation);
                        anonymousClass1.L$0 = obj;
                        return anonymousClass1;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass1) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX WARN: Type inference failed for: r9v4, types: [T, kotlinx.coroutines.Job] */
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
                            this.$errorTimer.element = CoroutineTracingKt.launchTraced$default(this.$$this$launch, null, null, null, new C01131(this.$maxErrorDuration, this.$viewModel, null), 7);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$3$2, reason: invalid class name and collision with other inner class name */
                public final class C01142 implements FlowCollector {
                    public /* synthetic */ Button $cancelButton;
                    public /* synthetic */ TextView $errorView;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        String str = (String) obj;
                        boolean z = str == null || StringsKt__StringsKt.isBlank(str);
                        this.$errorView.setVisibility(z ? this.$cancelButton != null ? 4 : 8 : 0);
                        TextView textView = this.$errorView;
                        if (z) {
                            str = "";
                        }
                        textView.setText(str);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(CredentialViewModel credentialViewModel, Ref$ObjectRef ref$ObjectRef, long j, TextView textView, Button button, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$errorTimer = ref$ObjectRef;
                    this.$maxErrorDuration = j;
                    this.$errorView = textView;
                    this.$cancelButton = button;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$viewModel, this.$errorTimer, this.$maxErrorDuration, this.$errorView, this.$cancelButton, continuation);
                    anonymousClass3.L$0 = obj;
                    return anonymousClass3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowOnEach = FlowKt.onEach(this.$viewModel.getErrorMessage(), new AnonymousClass1(this.$errorTimer, coroutineScope, this.$maxErrorDuration, this.$viewModel, null));
                        TextView textView = this.$errorView;
                        Button button = this.$cancelButton;
                        C01142 c01142 = new C01142();
                        c01142.$errorView = textView;
                        c01142.$cancelButton = button;
                        VarHandle.storeStoreFence();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.label = 1;
                        if (flowOnEach.collect(c01142, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ CredentialView.Host $host;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$4$2, reason: invalid class name and collision with other inner class name */
                public final class C01152 implements FlowCollector {
                    public /* synthetic */ CredentialView.Host $host;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C01152(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                RemainingAttempts remainingAttempts = (RemainingAttempts) obj;
                                CredentialView.Host host = this.$host;
                                Integer remaining = remainingAttempts.getRemaining();
                                remaining.getClass();
                                ((AuthContainerView) host).onCredentialAttemptsRemaining(remaining.intValue(), remainingAttempts.getMessage());
                                break;
                            default:
                                if (((Boolean) obj).booleanValue()) {
                                    ((AuthContainerView) this.$host).onCredentialAborted();
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(CredentialViewModel credentialViewModel, CredentialView.Host host, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$host = host;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$host, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow remainingAttempts = this.$viewModel.getRemainingAttempts();
                        CredentialViewBinder$bind$2$2$4$invokeSuspend$$inlined$filter$1 credentialViewBinder$bind$2$2$4$invokeSuspend$$inlined$filter$1 = new CredentialViewBinder$bind$2$2$4$invokeSuspend$$inlined$filter$1();
                        credentialViewBinder$bind$2$2$4$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = remainingAttempts;
                        VarHandle.storeStoreFence();
                        CredentialView.Host host = this.$host;
                        C01152 c01152 = new C01152(0);
                        c01152.$host = host;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (credentialViewBinder$bind$2$2$4$invokeSuspend$$inlined$filter$1.collect(c01152, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ CredentialView.Host $host;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(CredentialViewModel credentialViewModel, CredentialView.Host host, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$host = host;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.$host, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow stateFlowIsShadeInteracted = this.$viewModel.isShadeInteracted();
                        CredentialView.Host host = this.$host;
                        AnonymousClass4.C01152 c01152 = new AnonymousClass4.C01152(i2);
                        c01152.$host = host;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stateFlowIsShadeInteracted.collect(c01152, this) == coroutine_suspended) {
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

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$6, reason: invalid class name */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ ImageButton $backButton;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$6$1, reason: invalid class name */
                public final class AnonymousClass1 implements FlowCollector {
                    public /* synthetic */ Object $backButton;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ AnonymousClass1(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        Button button;
                        switch (this.$r8$classId) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                ImageButton imageButton = (ImageButton) this.$backButton;
                                if (imageButton != null) {
                                    imageButton.setVisibility(zBooleanValue ? 0 : 8);
                                }
                                break;
                            default:
                                if (((Boolean) obj).booleanValue() && (button = (Button) this.$backButton) != null) {
                                    button.setVisibility(0);
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(CredentialViewModel credentialViewModel, ImageButton imageButton, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$backButton = imageButton;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$viewModel, this.$backButton, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowIsBackButtonVisible = this.$viewModel.isBackButtonVisible();
                        ImageButton imageButton = this.$backButton;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                        anonymousClass1.$backButton = imageButton;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowIsBackButtonVisible.collect(anonymousClass1, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$7, reason: invalid class name */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ Button $fallbackButton;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(CredentialViewModel credentialViewModel, Button button, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$fallbackButton = button;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass7(this.$viewModel, this.$fallbackButton, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow showFallbackButton = this.$viewModel.getShowFallbackButton();
                        Button button = this.$fallbackButton;
                        AnonymousClass6.AnonymousClass1 anonymousClass1 = new AnonymousClass6.AnonymousClass1(i2);
                        anonymousClass1.$backButton = button;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (showFallbackButton.collect(anonymousClass1, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$8, reason: invalid class name */
            final class AnonymousClass8 extends SuspendLambda implements Function2 {
                final /* synthetic */ Button $fallbackButton;
                final /* synthetic */ Spaghetti.Callback $legacyCallback;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$8$1, reason: invalid class name */
                public final class AnonymousClass1 implements FlowCollector {
                    public /* synthetic */ Button $fallbackButton;
                    public /* synthetic */ Spaghetti.Callback $legacyCallback;
                    public /* synthetic */ ViewGroup $view;
                    public /* synthetic */ CredentialViewModel $viewModel;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$8$1$1, reason: invalid class name and collision with other inner class name */
                    public final class ViewOnClickListenerC01161 implements View.OnClickListener {
                        public final /* synthetic */ int $r8$classId;
                        public /* synthetic */ Object $viewModel;

                        public /* synthetic */ ViewOnClickListenerC01161(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            switch (this.$r8$classId) {
                                case 0:
                                    ((CredentialViewModel) this.$viewModel).onSwitchToFallbackScreen();
                                    break;
                                default:
                                    ((Spaghetti.Callback) this.$viewModel).onFallbackOptionPressed(0);
                                    break;
                            }
                        }
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        List list = (List) obj;
                        List list2 = list;
                        int i = 0;
                        int i2 = 1;
                        if (list2.size() > 1) {
                            Button button = this.$fallbackButton;
                            if (button != null) {
                                button.setText(this.$view.getContext().getString(R.string.biometric_dialog_fallback_button));
                            }
                            Button button2 = this.$fallbackButton;
                            if (button2 != null) {
                                CredentialViewModel credentialViewModel = this.$viewModel;
                                ViewOnClickListenerC01161 viewOnClickListenerC01161 = new ViewOnClickListenerC01161(i);
                                viewOnClickListenerC01161.$viewModel = credentialViewModel;
                                VarHandle.storeStoreFence();
                                button2.setOnClickListener(viewOnClickListenerC01161);
                            }
                        } else if (list2.size() == 1) {
                            Button button3 = this.$fallbackButton;
                            if (button3 != null) {
                                button3.setText(((FallbackOptionModel) list.get(0)).getText());
                            }
                            Button button4 = this.$fallbackButton;
                            if (button4 != null) {
                                Spaghetti.Callback callback = this.$legacyCallback;
                                ViewOnClickListenerC01161 viewOnClickListenerC011612 = new ViewOnClickListenerC01161(i2);
                                viewOnClickListenerC011612.$viewModel = callback;
                                VarHandle.storeStoreFence();
                                button4.setOnClickListener(viewOnClickListenerC011612);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(CredentialViewModel credentialViewModel, Button button, ViewGroup viewGroup, Spaghetti.Callback callback, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$fallbackButton = button;
                    this.$view = viewGroup;
                    this.$legacyCallback = callback;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass8(this.$viewModel, this.$fallbackButton, this.$view, this.$legacyCallback, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow fallbackOptions = this.$viewModel.getFallbackOptions();
                        Button button = this.$fallbackButton;
                        ViewGroup viewGroup = this.$view;
                        CredentialViewModel credentialViewModel = this.$viewModel;
                        Spaghetti.Callback callback = this.$legacyCallback;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                        anonymousClass1.$fallbackButton = button;
                        anonymousClass1.$view = viewGroup;
                        anonymousClass1.$viewModel = credentialViewModel;
                        anonymousClass1.$legacyCallback = callback;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (fallbackOptions.collect(anonymousClass1, this) == coroutine_suspended) {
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
            public C01092(ViewGroup viewGroup, CredentialViewModel credentialViewModel, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout, Spaghetti.Callback callback, ImageView imageView, Button button, Ref$ObjectRef ref$ObjectRef, long j, TextView textView4, Button button2, CredentialView.Host host, ImageButton imageButton, Button button3, Continuation continuation) {
                super(2, continuation);
                this.$view = viewGroup;
                this.$viewModel = credentialViewModel;
                this.$titleView = textView;
                this.$subtitleView = textView2;
                this.$descriptionView = textView3;
                this.$customizedViewContainer = linearLayout;
                this.$legacyCallback = callback;
                this.$iconView = imageView;
                this.$emergencyButtonView = button;
                this.$errorTimer = ref$ObjectRef;
                this.$maxErrorDuration = j;
                this.$errorView = textView4;
                this.$cancelButton = button2;
                this.$host = host;
                this.$backButton = imageButton;
                this.$fallbackButton = button3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01092 c01092 = new C01092(this.$view, this.$viewModel, this.$titleView, this.$subtitleView, this.$descriptionView, this.$customizedViewContainer, this.$legacyCallback, this.$iconView, this.$emergencyButtonView, this.$errorTimer, this.$maxErrorDuration, this.$errorView, this.$cancelButton, this.$host, this.$backButton, this.$fallbackButton, continuation);
                c01092.L$0 = obj;
                return c01092;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01092) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C01102(this.$viewModel, this.$titleView, this.$view, this.$subtitleView, this.$descriptionView, this.$customizedViewContainer, this.$legacyCallback, this.$iconView, this.$emergencyButtonView, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$errorTimer, this.$maxErrorDuration, this.$errorView, this.$cancelButton, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$viewModel, this.$host, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$viewModel, this.$host, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(this.$viewModel, this.$backButton, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(this.$viewModel, this.$fallbackButton, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass8(this.$viewModel, this.$fallbackButton, this.$view, this.$legacyCallback, null), 7);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.label = 1;
                        if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                } catch (Throwable unused) {
                    return Unit.INSTANCE;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, AuthPanelController authPanelController, ViewGroup viewGroup, CredentialViewModel credentialViewModel, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout, Spaghetti.Callback callback, ImageView imageView, Button button, Ref$ObjectRef ref$ObjectRef, long j, TextView textView4, Button button2, CredentialView.Host host, ImageButton imageButton, Button button3, Continuation continuation) {
            super(3, continuation);
            this.$animatePanel = z;
            this.$panelViewController = authPanelController;
            this.$view = viewGroup;
            this.$viewModel = credentialViewModel;
            this.$titleView = textView;
            this.$subtitleView = textView2;
            this.$descriptionView = textView3;
            this.$customizedViewContainer = linearLayout;
            this.$legacyCallback = callback;
            this.$iconView = imageView;
            this.$emergencyButtonView = button;
            this.$errorTimer = ref$ObjectRef;
            this.$maxErrorDuration = j;
            this.$errorView = textView4;
            this.$cancelButton = button2;
            this.$host = host;
            this.$backButton = imageButton;
            this.$fallbackButton = button3;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$animatePanel, this.$panelViewController, this.$view, this.$viewModel, this.$titleView, this.$subtitleView, this.$descriptionView, this.$customizedViewContainer, this.$legacyCallback, this.$iconView, this.$emergencyButtonView, this.$errorTimer, this.$maxErrorDuration, this.$errorView, this.$cancelButton, this.$host, this.$backButton, this.$fallbackButton, (Continuation) obj3);
            anonymousClass2.L$0 = (LifecycleOwner) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$animatePanel) {
                    AuthPanelController authPanelController = this.$panelViewController;
                    authPanelController.setUseFullScreen(true);
                    authPanelController.updateForContentDimensions(authPanelController.getContainerWidth(), authPanelController.getContainerHeight(), 0);
                }
                Lifecycle.State state = Lifecycle.State.STARTED;
                C01092 c01092 = new C01092(this.$view, this.$viewModel, this.$titleView, this.$subtitleView, this.$descriptionView, this.$customizedViewContainer, this.$legacyCallback, this.$iconView, this.$emergencyButtonView, this.$errorTimer, this.$maxErrorDuration, this.$errorView, this.$cancelButton, this.$host, this.$backButton, this.$fallbackButton, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c01092, this) == coroutine_suspended) {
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

    public static final void bind(ViewGroup viewGroup, CredentialView.Host host, CredentialViewModel credentialViewModel, AuthPanelController authPanelController, boolean z, Spaghetti.Callback callback, AuthContextPlugins authContextPlugins, long j, boolean z2) {
        TextView textView = (TextView) viewGroup.requireViewById(R.id.title);
        TextView textView2 = (TextView) viewGroup.requireViewById(R.id.subtitle);
        TextView textView3 = (TextView) viewGroup.requireViewById(R.id.description);
        LinearLayout linearLayout = (LinearLayout) viewGroup.requireViewById(R.id.customized_view_container);
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.icon);
        TextView textView4 = (TextView) viewGroup.requireViewById(R.id.error);
        ImageButton imageButton = (ImageButton) viewGroup.findViewById(R.id.back_button);
        Button button = (Button) viewGroup.findViewById(R.id.cancel_button);
        Button button2 = (Button) viewGroup.requireViewById(R.id.emergencyCallButton);
        Button button3 = (Button) viewGroup.findViewById(R.id.fallback_button);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (imageButton != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.$host = host;
            VarHandle.storeStoreFence();
            imageButton.setOnClickListener(anonymousClass1);
        }
        RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new AnonymousClass2(z, authPanelController, viewGroup, credentialViewModel, textView, textView2, textView3, linearLayout, callback, imageView, button2, ref$ObjectRef, j, textView4, button, host, imageButton, button3, null), 3);
        if (button != null) {
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
            anonymousClass12.$host = host;
            VarHandle.storeStoreFence();
            button.setOnClickListener(anonymousClass12);
        }
        if (viewGroup instanceof CredentialPasswordView) {
            CredentialPasswordViewBinder.INSTANCE.bind((CredentialPasswordView) viewGroup, host, credentialViewModel, z2);
        } else if (viewGroup instanceof CredentialPatternView) {
            CredentialPatternViewBinder.INSTANCE.bind((CredentialPatternView) viewGroup, host, credentialViewModel);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("unexpected view type: ".concat(viewGroup.getClass().getName()));
        }
    }

    public static final void bindCompose(ComposeView composeView, CredentialViewModel.Factory factory, CredentialView.Host host, Spaghetti.Callback callback) {
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnDetachedFromWindow.INSTANCE);
        composeView.setFocusable(true);
        composeView.setFocusableInTouchMode(true);
        CredentialViewBinder$$ExternalSyntheticLambda0 credentialViewBinder$$ExternalSyntheticLambda0 = new CredentialViewBinder$$ExternalSyntheticLambda0(0);
        credentialViewBinder$$ExternalSyntheticLambda0.f$0 = factory;
        credentialViewBinder$$ExternalSyntheticLambda0.f$1 = host;
        credentialViewBinder$$ExternalSyntheticLambda0.f$2 = callback;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-860847235, true, credentialViewBinder$$ExternalSyntheticLambda0));
    }
}
