package com.oplus.systemui.biometrics.ui.binder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.AuthPanelController;
import com.android.systemui.biometrics.Utils;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.binder.BiometricCustomizedViewBinder;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.biometrics.ui.viewmodel.RemainingAttempts;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.oplus.systemui.biometrics.ui.OplusCredentialPasswordView;
import com.oplus.systemui.biometrics.ui.OplusCredentialPatternView;
import com.oplusos.systemui.util.OpUtils;
import java.lang.invoke.VarHandle;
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
public final class OplusCredentialViewBinder {
    public static final OplusCredentialViewBinder INSTANCE = new OplusCredentialViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ boolean $animatePanel;
        final /* synthetic */ View $cancelButton;
        final /* synthetic */ LinearLayout $customizedViewContainer;
        final /* synthetic */ TextView $descriptionView;
        final /* synthetic */ Ref$ObjectRef<Job> $errorTimer;
        final /* synthetic */ TextView $errorView;
        final /* synthetic */ Ref$ObjectRef<String> $headerTitle;
        final /* synthetic */ CredentialView.Host $host;
        final /* synthetic */ ImageView $iconView;
        final /* synthetic */ boolean $isPattern;
        final /* synthetic */ Spaghetti.Callback $legacyCallback;
        final /* synthetic */ long $maxErrorDuration;
        final /* synthetic */ AuthPanelController $panelViewController;
        final /* synthetic */ TextView $subtitleView;
        final /* synthetic */ TextView $titleView;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ CredentialViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialViewBinder$bind$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ View $cancelButton;
            final /* synthetic */ LinearLayout $customizedViewContainer;
            final /* synthetic */ TextView $descriptionView;
            final /* synthetic */ Ref$ObjectRef<Job> $errorTimer;
            final /* synthetic */ TextView $errorView;
            final /* synthetic */ Ref$ObjectRef<String> $headerTitle;
            final /* synthetic */ CredentialView.Host $host;
            final /* synthetic */ ImageView $iconView;
            final /* synthetic */ boolean $isPattern;
            final /* synthetic */ Spaghetti.Callback $legacyCallback;
            final /* synthetic */ long $maxErrorDuration;
            final /* synthetic */ TextView $subtitleView;
            final /* synthetic */ TextView $titleView;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ CredentialViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialViewBinder$bind$1$2$1, reason: invalid class name and collision with other inner class name */
            final class C06961 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $cancelButton;
                final /* synthetic */ LinearLayout $customizedViewContainer;
                final /* synthetic */ TextView $descriptionView;
                final /* synthetic */ Ref$ObjectRef<String> $headerTitle;
                final /* synthetic */ CredentialView.Host $host;
                final /* synthetic */ ImageView $iconView;
                final /* synthetic */ boolean $isPattern;
                final /* synthetic */ Spaghetti.Callback $legacyCallback;
                final /* synthetic */ TextView $subtitleView;
                final /* synthetic */ TextView $titleView;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialViewBinder$bind$1$2$1$1, reason: invalid class name and collision with other inner class name */
                public final class C06971 implements FlowCollector {
                    public /* synthetic */ View $cancelButton;
                    public /* synthetic */ LinearLayout $customizedViewContainer;
                    public /* synthetic */ TextView $descriptionView;
                    public /* synthetic */ Ref$ObjectRef $headerTitle;
                    public /* synthetic */ CredentialView.Host $host;
                    public /* synthetic */ ImageView $iconView;
                    public /* synthetic */ boolean $isPattern;
                    public /* synthetic */ Spaghetti.Callback $legacyCallback;
                    public /* synthetic */ TextView $subtitleView;
                    public /* synthetic */ TextView $titleView;
                    public /* synthetic */ ViewGroup $view;
                    public /* synthetic */ CredentialViewModel $viewModel;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialViewBinder$bind$1$2$1$1$1, reason: invalid class name and collision with other inner class name */
                    final /* synthetic */ class C06981 extends FunctionReferenceImpl implements Function0 {
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            ((Spaghetti.Callback) this.receiver).onContentViewMoreOptionsButtonPressed();
                            return Unit.INSTANCE;
                        }
                    }

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialViewBinder$bind$1$2$1$1$2, reason: invalid class name and collision with other inner class name */
                    public final class ViewOnClickListenerC06992 implements View.OnClickListener {
                        public /* synthetic */ CredentialView.Host $host;

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ((AuthContainerView) this.$host).onCredentialAborted();
                        }
                    }

                    /* JADX WARN: Type inference failed for: r2v5, types: [T, java.lang.String] */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        String string;
                        CredentialHeaderViewModel credentialHeaderViewModel = (CredentialHeaderViewModel) obj;
                        CredentialViewModel credentialViewModel = this.$viewModel;
                        TextView textView = this.$titleView;
                        if (OpUtils.sIsClosedSuperFirewall) {
                            string = credentialHeaderViewModel.getTitle();
                        } else {
                            string = this.$view.getContext().getString(this.$isPattern ? R.string.oplus_biometric_pattern_title : R.string.oplus_biometric_password_title);
                            string.getClass();
                        }
                        textView.setText(string);
                        this.$headerTitle.element = credentialHeaderViewModel.getTitle();
                        this.$view.announceForAccessibility(credentialHeaderViewModel.getTitle());
                        OplusCredentialViewBinderKt.access$setTextOrHide(this.$subtitleView, credentialHeaderViewModel.getSubtitle());
                        OplusCredentialViewBinderKt.access$setTextOrHide(this.$descriptionView, credentialHeaderViewModel.getDescription());
                        BiometricCustomizedViewBinder.INSTANCE.bind(this.$customizedViewContainer, credentialHeaderViewModel.getContentView(), new C06981(0, this.$legacyCallback, Spaghetti.Callback.class, "onContentViewMoreOptionsButtonPressed", "onContentViewMoreOptionsButtonPressed()V", 0));
                        ImageView imageView = this.$iconView;
                        if (imageView != null) {
                            imageView.setImageDrawable(credentialHeaderViewModel.getIcon());
                        }
                        boolean zIsManagedProfile = Utils.isManagedProfile(this.$view.getContext(), credentialHeaderViewModel.getUser().getDeviceCredentialOwnerId());
                        ImageView imageView2 = this.$iconView;
                        if (zIsManagedProfile) {
                            if (imageView2 != null) {
                                imageView2.setVisibility(0);
                            }
                        } else if (imageView2 != null) {
                            imageView2.setVisibility(8);
                        }
                        if (((Boolean) credentialViewModel.getAnimateContents().getValue()).booleanValue()) {
                            ViewGroup viewGroup = this.$view;
                            viewGroup.setTranslationY(viewGroup.getResources().getDimension(R.dimen.biometric_dialog_credential_translation_offset));
                            viewGroup.setAlpha(0.0f);
                            OplusCredentialViewBinderKt$animateCredentialViewIn$1 oplusCredentialViewBinderKt$animateCredentialViewIn$1 = new OplusCredentialViewBinderKt$animateCredentialViewIn$1();
                            oplusCredentialViewBinderKt$animateCredentialViewIn$1.$this_animateCredentialViewIn = viewGroup;
                            VarHandle.storeStoreFence();
                            viewGroup.postOnAnimation(oplusCredentialViewBinderKt$animateCredentialViewIn$1);
                        }
                        View view = this.$cancelButton;
                        if (view != null) {
                            CredentialView.Host host = this.$host;
                            ViewOnClickListenerC06992 viewOnClickListenerC06992 = new ViewOnClickListenerC06992();
                            viewOnClickListenerC06992.$host = host;
                            VarHandle.storeStoreFence();
                            view.setOnClickListener(viewOnClickListenerC06992);
                        }
                        Object objCheckTimeOut = credentialViewModel.checkTimeOut(credentialHeaderViewModel, continuation);
                        return objCheckTimeOut == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCheckTimeOut : Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C06961(CredentialViewModel credentialViewModel, TextView textView, ViewGroup viewGroup, boolean z, Ref$ObjectRef ref$ObjectRef, TextView textView2, TextView textView3, LinearLayout linearLayout, Spaghetti.Callback callback, ImageView imageView, View view, CredentialView.Host host, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$titleView = textView;
                    this.$view = viewGroup;
                    this.$isPattern = z;
                    this.$headerTitle = ref$ObjectRef;
                    this.$subtitleView = textView2;
                    this.$descriptionView = textView3;
                    this.$customizedViewContainer = linearLayout;
                    this.$legacyCallback = callback;
                    this.$iconView = imageView;
                    this.$cancelButton = view;
                    this.$host = host;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C06961(this.$viewModel, this.$titleView, this.$view, this.$isPattern, this.$headerTitle, this.$subtitleView, this.$descriptionView, this.$customizedViewContainer, this.$legacyCallback, this.$iconView, this.$cancelButton, this.$host, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C06961) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                        boolean z = this.$isPattern;
                        Ref$ObjectRef<String> ref$ObjectRef = this.$headerTitle;
                        TextView textView2 = this.$subtitleView;
                        TextView textView3 = this.$descriptionView;
                        LinearLayout linearLayout = this.$customizedViewContainer;
                        Spaghetti.Callback callback = this.$legacyCallback;
                        ImageView imageView = this.$iconView;
                        CredentialViewModel credentialViewModel = this.$viewModel;
                        View view = this.$cancelButton;
                        CredentialView.Host host = this.$host;
                        C06971 c06971 = new C06971();
                        c06971.$titleView = textView;
                        c06971.$view = viewGroup;
                        c06971.$isPattern = z;
                        c06971.$headerTitle = ref$ObjectRef;
                        c06971.$subtitleView = textView2;
                        c06971.$descriptionView = textView3;
                        c06971.$customizedViewContainer = linearLayout;
                        c06971.$legacyCallback = callback;
                        c06971.$iconView = imageView;
                        c06971.$viewModel = credentialViewModel;
                        c06971.$cancelButton = view;
                        c06971.$host = host;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (header.collect(c06971, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialViewBinder$bind$1$2$2, reason: invalid class name and collision with other inner class name */
            final class C07002 extends SuspendLambda implements Function2 {
                final /* synthetic */ Ref$ObjectRef<Job> $errorTimer;
                final /* synthetic */ Ref$ObjectRef<String> $headerTitle;
                final /* synthetic */ boolean $isPattern;
                final /* synthetic */ long $maxErrorDuration;
                final /* synthetic */ TextView $titleView;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ CredentialViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialViewBinder$bind$1$2$2$1, reason: invalid class name and collision with other inner class name */
                final class C07011 extends SuspendLambda implements Function2 {
                    final /* synthetic */ CoroutineScope $$this$launch;
                    final /* synthetic */ Ref$ObjectRef<Job> $errorTimer;
                    final /* synthetic */ Ref$ObjectRef<String> $headerTitle;
                    final /* synthetic */ boolean $isPattern;
                    final /* synthetic */ long $maxErrorDuration;
                    final /* synthetic */ TextView $titleView;
                    final /* synthetic */ ViewGroup $view;
                    final /* synthetic */ CredentialViewModel $viewModel;
                    /* synthetic */ Object L$0;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialViewBinder$bind$1$2$2$1$1, reason: invalid class name and collision with other inner class name */
                    final class C07021 extends SuspendLambda implements Function2 {
                        final /* synthetic */ Ref$ObjectRef<String> $headerTitle;
                        final /* synthetic */ boolean $isPattern;
                        final /* synthetic */ long $maxErrorDuration;
                        final /* synthetic */ String $msg;
                        final /* synthetic */ TextView $titleView;
                        final /* synthetic */ ViewGroup $view;
                        final /* synthetic */ CredentialViewModel $viewModel;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C07021(long j, String str, Ref$ObjectRef ref$ObjectRef, TextView textView, ViewGroup viewGroup, boolean z, CredentialViewModel credentialViewModel, Continuation continuation) {
                            super(2, continuation);
                            this.$maxErrorDuration = j;
                            this.$msg = str;
                            this.$headerTitle = ref$ObjectRef;
                            this.$titleView = textView;
                            this.$view = viewGroup;
                            this.$isPattern = z;
                            this.$viewModel = credentialViewModel;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C07021(this.$maxErrorDuration, this.$msg, this.$headerTitle, this.$titleView, this.$view, this.$isPattern, this.$viewModel, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((C07021) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                            if (!Intrinsics.areEqual(this.$msg, this.$headerTitle.element) || OpUtils.sIsClosedSuperFirewall) {
                                this.$titleView.setText(this.$msg);
                            } else {
                                this.$titleView.setText(this.$view.getContext().getString(this.$isPattern ? R.string.oplus_biometric_pattern_title : R.string.oplus_biometric_password_title));
                            }
                            this.$viewModel.resetErrorMessage();
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C07011(Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope, long j, Ref$ObjectRef ref$ObjectRef2, TextView textView, ViewGroup viewGroup, boolean z, CredentialViewModel credentialViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.$errorTimer = ref$ObjectRef;
                        this.$$this$launch = coroutineScope;
                        this.$maxErrorDuration = j;
                        this.$headerTitle = ref$ObjectRef2;
                        this.$titleView = textView;
                        this.$view = viewGroup;
                        this.$isPattern = z;
                        this.$viewModel = credentialViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        C07011 c07011 = new C07011(this.$errorTimer, this.$$this$launch, this.$maxErrorDuration, this.$headerTitle, this.$titleView, this.$view, this.$isPattern, this.$viewModel, continuation);
                        c07011.L$0 = obj;
                        return c07011;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C07011) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX WARN: Type inference failed for: r12v4, types: [T, kotlinx.coroutines.Job] */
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
                            this.$errorTimer.element = BuildersKt.launch$default(this.$$this$launch, null, null, new C07021(this.$maxErrorDuration, str, this.$headerTitle, this.$titleView, this.$view, this.$isPattern, this.$viewModel, null), 3);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialViewBinder$bind$1$2$2$2, reason: invalid class name and collision with other inner class name */
                public final class C07032 implements FlowCollector {
                    public /* synthetic */ Ref$ObjectRef $headerTitle;
                    public /* synthetic */ boolean $isPattern;
                    public /* synthetic */ TextView $titleView;
                    public /* synthetic */ ViewGroup $view;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        String str = (String) obj;
                        if (!StringsKt__StringsKt.isBlank(str)) {
                            if (!Intrinsics.areEqual(str, this.$headerTitle.element) || OpUtils.sIsClosedSuperFirewall) {
                                this.$titleView.setText(str);
                            } else {
                                this.$titleView.setText(this.$view.getContext().getString(this.$isPattern ? R.string.oplus_biometric_pattern_title : R.string.oplus_biometric_password_title));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07002(CredentialViewModel credentialViewModel, Ref$ObjectRef ref$ObjectRef, long j, Ref$ObjectRef ref$ObjectRef2, TextView textView, ViewGroup viewGroup, boolean z, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$errorTimer = ref$ObjectRef;
                    this.$maxErrorDuration = j;
                    this.$headerTitle = ref$ObjectRef2;
                    this.$titleView = textView;
                    this.$view = viewGroup;
                    this.$isPattern = z;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C07002 c07002 = new C07002(this.$viewModel, this.$errorTimer, this.$maxErrorDuration, this.$headerTitle, this.$titleView, this.$view, this.$isPattern, continuation);
                    c07002.L$0 = obj;
                    return c07002;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07002) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowOnEach = FlowKt.onEach(this.$viewModel.getTimeOutMessage(), new C07011(this.$errorTimer, coroutineScope, this.$maxErrorDuration, this.$headerTitle, this.$titleView, this.$view, this.$isPattern, this.$viewModel, null));
                        Ref$ObjectRef<String> ref$ObjectRef = this.$headerTitle;
                        TextView textView = this.$titleView;
                        ViewGroup viewGroup = this.$view;
                        boolean z = this.$isPattern;
                        C07032 c07032 = new C07032();
                        c07032.$headerTitle = ref$ObjectRef;
                        c07032.$titleView = textView;
                        c07032.$view = viewGroup;
                        c07032.$isPattern = z;
                        VarHandle.storeStoreFence();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.label = 1;
                        if (flowOnEach.collect(c07032, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialViewBinder$bind$1$2$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ TextView $errorView;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialViewBinder$bind$1$2$3$1, reason: invalid class name and collision with other inner class name */
                public final class C07041 implements FlowCollector {
                    public /* synthetic */ Object $errorView;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C07041(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        TextView textView;
                        switch (this.$r8$classId) {
                            case 0:
                                String str = (String) obj;
                                TextView textView2 = (TextView) this.$errorView;
                                if (textView2 != null) {
                                    OplusCredentialViewBinderKt.access$setTextOrHide(textView2, str);
                                }
                                if (StringsKt__StringsKt.isBlank(str) && (textView = (TextView) this.$errorView) != null) {
                                    textView.setVisibility(4);
                                }
                                break;
                            default:
                                RemainingAttempts remainingAttempts = (RemainingAttempts) obj;
                                CredentialView.Host host = (CredentialView.Host) this.$errorView;
                                Integer remaining = remainingAttempts.getRemaining();
                                remaining.getClass();
                                ((AuthContainerView) host).onCredentialAttemptsRemaining(remaining.intValue(), remainingAttempts.getMessage());
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(CredentialViewModel credentialViewModel, TextView textView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$errorView = textView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$errorView, continuation);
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
                        Flow failMessage = this.$viewModel.getFailMessage();
                        TextView textView = this.$errorView;
                        C07041 c07041 = new C07041(0);
                        c07041.$errorView = textView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (failMessage.collect(c07041, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialViewBinder$bind$1$2$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ CredentialView.Host $host;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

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
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow remainingAttempts = this.$viewModel.getRemainingAttempts();
                        OplusCredentialViewBinder$bind$1$2$4$invokeSuspend$$inlined$filter$1 oplusCredentialViewBinder$bind$1$2$4$invokeSuspend$$inlined$filter$1 = new OplusCredentialViewBinder$bind$1$2$4$invokeSuspend$$inlined$filter$1();
                        oplusCredentialViewBinder$bind$1$2$4$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = remainingAttempts;
                        VarHandle.storeStoreFence();
                        CredentialView.Host host = this.$host;
                        AnonymousClass3.C07041 c07041 = new AnonymousClass3.C07041(i2);
                        c07041.$errorView = host;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (oplusCredentialViewBinder$bind$1$2$4$invokeSuspend$$inlined$filter$1.collect(c07041, this) == coroutine_suspended) {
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
            public AnonymousClass2(CredentialViewModel credentialViewModel, TextView textView, ViewGroup viewGroup, boolean z, Ref$ObjectRef ref$ObjectRef, TextView textView2, TextView textView3, LinearLayout linearLayout, Spaghetti.Callback callback, ImageView imageView, View view, CredentialView.Host host, Ref$ObjectRef ref$ObjectRef2, long j, TextView textView4, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = credentialViewModel;
                this.$titleView = textView;
                this.$view = viewGroup;
                this.$isPattern = z;
                this.$headerTitle = ref$ObjectRef;
                this.$subtitleView = textView2;
                this.$descriptionView = textView3;
                this.$customizedViewContainer = linearLayout;
                this.$legacyCallback = callback;
                this.$iconView = imageView;
                this.$cancelButton = view;
                this.$host = host;
                this.$errorTimer = ref$ObjectRef2;
                this.$maxErrorDuration = j;
                this.$errorView = textView4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$viewModel, this.$titleView, this.$view, this.$isPattern, this.$headerTitle, this.$subtitleView, this.$descriptionView, this.$customizedViewContainer, this.$legacyCallback, this.$iconView, this.$cancelButton, this.$host, this.$errorTimer, this.$maxErrorDuration, this.$errorView, continuation);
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
                BuildersKt.launch$default(coroutineScope, null, null, new C06961(this.$viewModel, this.$titleView, this.$view, this.$isPattern, this.$headerTitle, this.$subtitleView, this.$descriptionView, this.$customizedViewContainer, this.$legacyCallback, this.$iconView, this.$cancelButton, this.$host, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new C07002(this.$viewModel, this.$errorTimer, this.$maxErrorDuration, this.$headerTitle, this.$titleView, this.$view, this.$isPattern, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.$errorView, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$viewModel, this.$host, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, AuthPanelController authPanelController, CredentialViewModel credentialViewModel, TextView textView, ViewGroup viewGroup, boolean z2, Ref$ObjectRef ref$ObjectRef, TextView textView2, TextView textView3, LinearLayout linearLayout, Spaghetti.Callback callback, ImageView imageView, View view, CredentialView.Host host, Ref$ObjectRef ref$ObjectRef2, long j, TextView textView4, Continuation continuation) {
            super(3, continuation);
            this.$animatePanel = z;
            this.$panelViewController = authPanelController;
            this.$viewModel = credentialViewModel;
            this.$titleView = textView;
            this.$view = viewGroup;
            this.$isPattern = z2;
            this.$headerTitle = ref$ObjectRef;
            this.$subtitleView = textView2;
            this.$descriptionView = textView3;
            this.$customizedViewContainer = linearLayout;
            this.$legacyCallback = callback;
            this.$iconView = imageView;
            this.$cancelButton = view;
            this.$host = host;
            this.$errorTimer = ref$ObjectRef2;
            this.$maxErrorDuration = j;
            this.$errorView = textView4;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$animatePanel, this.$panelViewController, this.$viewModel, this.$titleView, this.$view, this.$isPattern, this.$headerTitle, this.$subtitleView, this.$descriptionView, this.$customizedViewContainer, this.$legacyCallback, this.$iconView, this.$cancelButton, this.$host, this.$errorTimer, this.$maxErrorDuration, this.$errorView, (Continuation) obj3);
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
                if (this.$animatePanel) {
                    AuthPanelController authPanelController = this.$panelViewController;
                    authPanelController.setUseFullScreen(true);
                    authPanelController.updateForContentDimensions(authPanelController.getContainerWidth(), authPanelController.getContainerHeight(), 0);
                }
                Lifecycle.State state = Lifecycle.State.STARTED;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$viewModel, this.$titleView, this.$view, this.$isPattern, this.$headerTitle, this.$subtitleView, this.$descriptionView, this.$customizedViewContainer, this.$legacyCallback, this.$iconView, this.$cancelButton, this.$host, this.$errorTimer, this.$maxErrorDuration, this.$errorView, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass2, this) == coroutine_suspended) {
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

    public static final void bind(ViewGroup viewGroup, CredentialView.Host host, CredentialViewModel credentialViewModel, AuthPanelController authPanelController, boolean z, Spaghetti.Callback callback, boolean z2, long j, boolean z3) {
        TextView textView = (TextView) viewGroup.requireViewById(R.id.title);
        TextView textView2 = (TextView) viewGroup.requireViewById(R.id.subtitle);
        TextView textView3 = (TextView) viewGroup.requireViewById(R.id.description);
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.icon);
        TextView textView4 = (TextView) viewGroup.requireViewById(R.id.error);
        View viewFindViewById = viewGroup.findViewById(R.id.cancel);
        RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new AnonymousClass1(z, authPanelController, credentialViewModel, textView, viewGroup, z2, new Ref$ObjectRef(), textView2, textView3, (LinearLayout) viewGroup.requireViewById(R.id.customized_view_container), callback, imageView, viewFindViewById, host, new Ref$ObjectRef(), j, textView4, null), 3);
        if (viewGroup instanceof OplusCredentialPasswordView) {
            OplusCredentialPasswordViewBinder.INSTANCE.bind((OplusCredentialPasswordView) viewGroup, host, credentialViewModel, z3);
        } else if (viewGroup instanceof OplusCredentialPatternView) {
            OplusCredentialPatternViewBinder.INSTANCE.bind((OplusCredentialPatternView) viewGroup, host, credentialViewModel);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("unexpected view type: ".concat(viewGroup.getClass().getName()));
        }
    }
}
