package com.android.systemui.biometrics.ui.binder;

import android.view.inputmethod.InputMethodManager;
import android.widget.ImeAwareEditText;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.LifecycleOwner;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.domain.interactor.BiometricPromptView;
import com.android.systemui.biometrics.ui.CredentialPasswordView;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CredentialPasswordViewBinder {
    public static final CredentialPasswordViewBinder INSTANCE = new CredentialPasswordViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ CredentialView.Host $host;
        final /* synthetic */ InputMethodManager $imeManager;
        final /* synthetic */ OnBackInvokedCallback $onBackInvokedCallback;
        final /* synthetic */ ImeAwareEditText $passwordField;
        final /* synthetic */ boolean $requestFocusForInput;
        final /* synthetic */ CredentialPasswordView $view;
        final /* synthetic */ CredentialViewModel $viewModel;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder$bind$1$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ CredentialView.Host $host;
            final /* synthetic */ InputMethodManager $imeManager;
            final /* synthetic */ OnBackInvokedCallback $onBackInvokedCallback;
            final /* synthetic */ ImeAwareEditText $passwordField;
            final /* synthetic */ CredentialPasswordView $view;
            final /* synthetic */ CredentialViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder$bind$1$4$1, reason: invalid class name and collision with other inner class name */
            final class C01011 extends SuspendLambda implements Function2 {
                final /* synthetic */ InputMethodManager $imeManager;
                final /* synthetic */ CredentialPasswordView $view;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder$bind$1$4$1$1, reason: invalid class name and collision with other inner class name */
                public final class C01021 implements FlowCollector {
                    public /* synthetic */ InputMethodManager $imeManager;
                    public /* synthetic */ CredentialPasswordView $view;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        if (((BiometricPromptView) obj) != BiometricPromptView.CREDENTIAL) {
                            this.$imeManager.hideSoftInputFromWindow(this.$view.getWindowToken(), 0);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01011(CredentialViewModel credentialViewModel, InputMethodManager inputMethodManager, CredentialPasswordView credentialPasswordView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$imeManager = inputMethodManager;
                    this.$view = credentialPasswordView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01011(this.$viewModel, this.$imeManager, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01011) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow currentView = this.$viewModel.getCurrentView();
                        InputMethodManager inputMethodManager = this.$imeManager;
                        CredentialPasswordView credentialPasswordView = this.$view;
                        C01021 c01021 = new C01021();
                        c01021.$imeManager = inputMethodManager;
                        c01021.$view = credentialPasswordView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (currentView.collect(c01021, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder$bind$1$4$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ CredentialView.Host $host;
                final /* synthetic */ InputMethodManager $imeManager;
                final /* synthetic */ ImeAwareEditText $passwordField;
                final /* synthetic */ CredentialPasswordView $view;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder$bind$1$4$2$3, reason: invalid class name */
                final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
                    public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                    public AnonymousClass3() {
                        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return new Pair((byte[]) obj, Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder$bind$1$4$2$4, reason: invalid class name and collision with other inner class name */
                public final class C01034 implements FlowCollector {
                    public /* synthetic */ CredentialView.Host $host;
                    public /* synthetic */ InputMethodManager $imeManager;
                    public /* synthetic */ ImeAwareEditText $passwordField;
                    public /* synthetic */ CredentialPasswordView $view;
                    public /* synthetic */ CredentialViewModel $viewModel;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        Pair pair = (Pair) obj;
                        byte[] bArr = (byte[]) pair.component1();
                        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                        if (bArr == null) {
                            this.$passwordField.setText("");
                            return Unit.INSTANCE;
                        }
                        this.$imeManager.hideSoftInputFromWindow(this.$view.getWindowToken(), 0);
                        ((AuthContainerView) this.$host).onCredentialMatched(bArr, zBooleanValue);
                        Object objResetAttestation = this.$viewModel.resetAttestation(continuation);
                        return objResetAttestation == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objResetAttestation : Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(CredentialViewModel credentialViewModel, InputMethodManager inputMethodManager, CredentialPasswordView credentialPasswordView, CredentialView.Host host, ImeAwareEditText imeAwareEditText, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$imeManager = inputMethodManager;
                    this.$view = credentialPasswordView;
                    this.$host = host;
                    this.$passwordField = imeAwareEditText;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$imeManager, this.$view, this.$host, this.$passwordField, continuation);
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
                        Flow flowCombine = FlowKt.combine(this.$viewModel.getValidatedAttestation(), this.$viewModel.isCredentialAllowed(), AnonymousClass3.INSTANCE);
                        InputMethodManager inputMethodManager = this.$imeManager;
                        CredentialPasswordView credentialPasswordView = this.$view;
                        CredentialView.Host host = this.$host;
                        CredentialViewModel credentialViewModel = this.$viewModel;
                        ImeAwareEditText imeAwareEditText = this.$passwordField;
                        C01034 c01034 = new C01034();
                        c01034.$imeManager = inputMethodManager;
                        c01034.$view = credentialPasswordView;
                        c01034.$host = host;
                        c01034.$viewModel = credentialViewModel;
                        c01034.$passwordField = imeAwareEditText;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowCombine.collect(c01034, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder$bind$1$4$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ OnBackInvokedCallback $onBackInvokedCallback;
                final /* synthetic */ OnBackInvokedDispatcher $onBackInvokedDispatcher;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(OnBackInvokedDispatcher onBackInvokedDispatcher, OnBackInvokedCallback onBackInvokedCallback, Continuation continuation) {
                    super(2, continuation);
                    this.$onBackInvokedDispatcher = onBackInvokedDispatcher;
                    this.$onBackInvokedCallback = onBackInvokedCallback;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$onBackInvokedDispatcher, this.$onBackInvokedCallback, continuation);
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
                        this.$onBackInvokedDispatcher.registerOnBackInvokedCallback(0, this.$onBackInvokedCallback);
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
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(CredentialPasswordView credentialPasswordView, CredentialViewModel credentialViewModel, InputMethodManager inputMethodManager, CredentialView.Host host, ImeAwareEditText imeAwareEditText, OnBackInvokedCallback onBackInvokedCallback, Continuation continuation) {
                super(2, continuation);
                this.$view = credentialPasswordView;
                this.$viewModel = credentialViewModel;
                this.$imeManager = inputMethodManager;
                this.$host = host;
                this.$passwordField = imeAwareEditText;
                this.$onBackInvokedCallback = onBackInvokedCallback;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$view, this.$viewModel, this.$imeManager, this.$host, this.$passwordField, this.$onBackInvokedCallback, continuation);
                anonymousClass4.L$0 = obj;
                return anonymousClass4;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C01011(this.$viewModel, this.$imeManager, this.$view, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$viewModel, this.$imeManager, this.$view, this.$host, this.$passwordField, null), 7);
                OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = this.$view.findOnBackInvokedDispatcher();
                if (onBackInvokedDispatcherFindOnBackInvokedDispatcher != null) {
                    Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(onBackInvokedDispatcherFindOnBackInvokedDispatcher, this.$onBackInvokedCallback, null), 7);
                    OnBackInvokedCallback onBackInvokedCallback = this.$onBackInvokedCallback;
                    CredentialPasswordViewBinder$bind$1$4$$ExternalSyntheticLambda0 credentialPasswordViewBinder$bind$1$4$$ExternalSyntheticLambda0 = new CredentialPasswordViewBinder$bind$1$4$$ExternalSyntheticLambda0();
                    credentialPasswordViewBinder$bind$1$4$$ExternalSyntheticLambda0.f$0 = onBackInvokedDispatcherFindOnBackInvokedDispatcher;
                    credentialPasswordViewBinder$bind$1$4$$ExternalSyntheticLambda0.f$1 = onBackInvokedCallback;
                    VarHandle.storeStoreFence();
                    jobLaunchTraced$default.invokeOnCompletion(credentialPasswordViewBinder$bind$1$4$$ExternalSyntheticLambda0);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CredentialViewModel credentialViewModel, ImeAwareEditText imeAwareEditText, boolean z, OnBackInvokedCallback onBackInvokedCallback, CredentialPasswordView credentialPasswordView, InputMethodManager inputMethodManager, CredentialView.Host host, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = credentialViewModel;
            this.$passwordField = imeAwareEditText;
            this.$requestFocusForInput = z;
            this.$onBackInvokedCallback = onBackInvokedCallback;
            this.$view = credentialPasswordView;
            this.$imeManager = inputMethodManager;
            this.$host = host;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$passwordField, this.$requestFocusForInput, this.$onBackInvokedCallback, this.$view, this.$imeManager, this.$host, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:37:0x0129, code lost:
        
            if (androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle(r1, r5, r9, r17) != r2) goto L39;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00b3 A[PHI: r3 r5
  0x00b3: PHI (r3v7 com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel) = 
  (r3v6 com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel)
  (r3v14 com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel)
 binds: [B:28:0x00b0, B:15:0x0032] A[DONT_GENERATE, DONT_INLINE]
  0x00b3: PHI (r5v2 java.lang.Object) = (r5v1 java.lang.Object), (r5v12 java.lang.Object) binds: [B:28:0x00b0, B:15:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instructions count: 303
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void bind(CredentialPasswordView credentialPasswordView, CredentialView.Host host, CredentialViewModel credentialViewModel, boolean z) {
        Object systemService = credentialPasswordView.getContext().getSystemService((Class<Object>) InputMethodManager.class);
        systemService.getClass();
        ImeAwareEditText imeAwareEditTextRequireViewById = credentialPasswordView.requireViewById(R.id.lockPassword);
        CredentialPasswordViewBinder$bind$onBackInvokedCallback$1 credentialPasswordViewBinder$bind$onBackInvokedCallback$1 = new CredentialPasswordViewBinder$bind$onBackInvokedCallback$1();
        credentialPasswordViewBinder$bind$onBackInvokedCallback$1.$host = host;
        VarHandle.storeStoreFence();
        RepeatWhenAttachedKt.repeatWhenAttached$default(credentialPasswordView, null, new AnonymousClass1(credentialViewModel, imeAwareEditTextRequireViewById, z, credentialPasswordViewBinder$bind$onBackInvokedCallback$1, credentialPasswordView, (InputMethodManager) systemService, host, null), 3);
    }
}
