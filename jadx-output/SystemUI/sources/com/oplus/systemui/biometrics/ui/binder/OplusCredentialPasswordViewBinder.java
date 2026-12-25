package com.oplus.systemui.biometrics.ui.binder;

import android.os.UserHandle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.biometrics.ui.viewmodel.VerifiedResult;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.lockview.COUISimpleLock;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import com.oplus.systemui.biometrics.ui.OplusCredentialPasswordView;
import com.oplusos.systemui.common.feature.FeatureOption;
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
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCredentialPasswordViewBinder {
    public static final OplusCredentialPasswordViewBinder INSTANCE = new OplusCredentialPasswordViewBinder();
    private static final String LOCK_PASSWORD_ID = "com.android.systemui:id/lockPassword";
    private static final String SYSUI_RES_PACKAGE_PREFIX = "com.android.systemui:id/";
    public static boolean isPinCredential;
    public static int pinLength;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPasswordViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ View $cancelButton;
        final /* synthetic */ View $confirmButton;
        final /* synthetic */ CheckBox $eyeCheckBox;
        final /* synthetic */ CredentialView.Host $host;
        final /* synthetic */ InputMethodManager $imeManager;
        final /* synthetic */ COUILockScreenPwdInputLayout $inputLayout;
        final /* synthetic */ View $loadingLayout;
        final /* synthetic */ OnBackInvokedCallback $onBackInvokedCallback;
        final /* synthetic */ COUIEditText $passwordField;
        final /* synthetic */ boolean $requestFocusForInput;
        final /* synthetic */ COUISimpleLock $simpleLock;
        final /* synthetic */ Ref$LongRef $timeOut;
        final /* synthetic */ OplusCredentialPasswordView $view;
        final /* synthetic */ CredentialViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPasswordViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C06831 extends SuspendLambda implements Function2 {
            final /* synthetic */ View $cancelButton;
            final /* synthetic */ View $confirmButton;
            final /* synthetic */ CheckBox $eyeCheckBox;
            final /* synthetic */ CredentialView.Host $host;
            final /* synthetic */ InputMethodManager $imeManager;
            final /* synthetic */ COUILockScreenPwdInputLayout $inputLayout;
            final /* synthetic */ View $loadingLayout;
            final /* synthetic */ OnBackInvokedCallback $onBackInvokedCallback;
            final /* synthetic */ COUIEditText $passwordField;
            final /* synthetic */ boolean $requestFocusForInput;
            final /* synthetic */ COUISimpleLock $simpleLock;
            final /* synthetic */ Ref$LongRef $timeOut;
            final /* synthetic */ OplusCredentialPasswordView $view;
            final /* synthetic */ CredentialViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPasswordViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C06841 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $confirmButton;
                final /* synthetic */ CheckBox $eyeCheckBox;
                final /* synthetic */ InputMethodManager $imeManager;
                final /* synthetic */ COUILockScreenPwdInputLayout $inputLayout;
                final /* synthetic */ View $loadingLayout;
                final /* synthetic */ COUIEditText $passwordField;
                final /* synthetic */ boolean $requestFocusForInput;
                final /* synthetic */ COUISimpleLock $simpleLock;
                final /* synthetic */ OplusCredentialPasswordView $view;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPasswordViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C06851 implements FlowCollector {
                    public /* synthetic */ View $confirmButton;
                    public /* synthetic */ CheckBox $eyeCheckBox;
                    public /* synthetic */ InputMethodManager $imeManager;
                    public /* synthetic */ COUILockScreenPwdInputLayout $inputLayout;
                    public /* synthetic */ View $loadingLayout;
                    public /* synthetic */ COUIEditText $passwordField;
                    public /* synthetic */ boolean $requestFocusForInput;
                    public /* synthetic */ COUISimpleLock $simpleLock;
                    public /* synthetic */ OplusCredentialPasswordView $view;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        COUISimpleLock cOUISimpleLock = this.$simpleLock;
                        COUIEditText cOUIEditText = this.$passwordField;
                        OplusCredentialPasswordViewBinder.isPinCredential = zBooleanValue;
                        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = this.$inputLayout;
                        View viewFindViewById = cOUILockScreenPwdInputLayout.findViewById(R.id.iv_intput_next);
                        if (viewFindViewById != null) {
                            viewFindViewById.setVisibility(8);
                        }
                        cOUILockScreenPwdInputLayout.getInputView().setPasswordType(1);
                        FeatureOption.INSTANCE.getClass();
                        if (FeatureOption.isDragonfly()) {
                            ViewCompat.setAccessibilityDelegate(cOUILockScreenPwdInputLayout.getInputView().getEditText(), new LockPasswordAccessibilityDelegate(OplusCredentialPasswordViewBinder.LOCK_PASSWORD_ID));
                        } else {
                            ViewCompat.setAccessibilityDelegate(cOUILockScreenPwdInputLayout.getInputView().getEditText(), null);
                        }
                        OplusCredentialPasswordViewBinder oplusCredentialPasswordViewBinder = OplusCredentialPasswordViewBinder.INSTANCE;
                        if (OplusCredentialPasswordViewBinder.access$isPinFourOrPinSix(oplusCredentialPasswordViewBinder)) {
                            if (OplusCredentialPasswordViewBinder.pinLength == 6) {
                                cOUISimpleLock.setSimpleLockType(1);
                                cOUIEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
                            } else {
                                cOUISimpleLock.setSimpleLockType(0);
                                cOUIEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(4)});
                            }
                            this.$eyeCheckBox.setEnabled(false);
                            cOUIEditText.setCursorVisible(false);
                            cOUILockScreenPwdInputLayout.setCOUIInputType(1);
                            cOUISimpleLock.setVisibility(0);
                        } else {
                            cOUIEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(16)});
                            this.$confirmButton.setVisibility(0);
                            this.$confirmButton.setEnabled(false);
                            cOUILockScreenPwdInputLayout.setCOUIInputType(0);
                            cOUIEditText.setInputType(129);
                        }
                        if (OplusCredentialPasswordViewBinder.access$isPinFourOrPinSix(oplusCredentialPasswordViewBinder)) {
                            cOUILockScreenPwdInputLayout.getInputView().setBackgroundColor(this.$view.getContext().getColor(android.R.color.transparent));
                            cOUILockScreenPwdInputLayout.getInputView().invalidate();
                        }
                        this.$loadingLayout.setVisibility(8);
                        cOUIEditText.setLongClickable(false);
                        if (this.$requestFocusForInput) {
                            cOUILockScreenPwdInputLayout.mInputView.getEditText().setFocusable(true);
                            cOUILockScreenPwdInputLayout.mInputView.getEditText().setFocusableInTouchMode(true);
                            cOUILockScreenPwdInputLayout.mInputView.getEditText().requestFocus();
                            this.$imeManager.showSoftInput(cOUIEditText, 0);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C06841(CredentialViewModel credentialViewModel, COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout, COUISimpleLock cOUISimpleLock, COUIEditText cOUIEditText, CheckBox checkBox, View view, OplusCredentialPasswordView oplusCredentialPasswordView, View view2, boolean z, InputMethodManager inputMethodManager, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$inputLayout = cOUILockScreenPwdInputLayout;
                    this.$simpleLock = cOUISimpleLock;
                    this.$passwordField = cOUIEditText;
                    this.$eyeCheckBox = checkBox;
                    this.$confirmButton = view;
                    this.$view = oplusCredentialPasswordView;
                    this.$loadingLayout = view2;
                    this.$requestFocusForInput = z;
                    this.$imeManager = inputMethodManager;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C06841(this.$viewModel, this.$inputLayout, this.$simpleLock, this.$passwordField, this.$eyeCheckBox, this.$confirmButton, this.$view, this.$loadingLayout, this.$requestFocusForInput, this.$imeManager, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C06841) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowIsPinCredential = this.$viewModel.isPinCredential();
                        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = this.$inputLayout;
                        COUISimpleLock cOUISimpleLock = this.$simpleLock;
                        COUIEditText cOUIEditText = this.$passwordField;
                        CheckBox checkBox = this.$eyeCheckBox;
                        View view = this.$confirmButton;
                        OplusCredentialPasswordView oplusCredentialPasswordView = this.$view;
                        View view2 = this.$loadingLayout;
                        boolean z = this.$requestFocusForInput;
                        InputMethodManager inputMethodManager = this.$imeManager;
                        C06851 c06851 = new C06851();
                        c06851.$inputLayout = cOUILockScreenPwdInputLayout;
                        c06851.$simpleLock = cOUISimpleLock;
                        c06851.$passwordField = cOUIEditText;
                        c06851.$eyeCheckBox = checkBox;
                        c06851.$confirmButton = view;
                        c06851.$view = oplusCredentialPasswordView;
                        c06851.$loadingLayout = view2;
                        c06851.$requestFocusForInput = z;
                        c06851.$imeManager = inputMethodManager;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowIsPinCredential.collect(c06851, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPasswordViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $cancelButton;
                final /* synthetic */ View $confirmButton;
                final /* synthetic */ CredentialView.Host $host;
                final /* synthetic */ InputMethodManager $imeManager;
                final /* synthetic */ OnBackInvokedCallback $onBackInvokedCallback;
                final /* synthetic */ COUIEditText $passwordField;
                final /* synthetic */ COUISimpleLock $simpleLock;
                final /* synthetic */ OplusCredentialPasswordView $view;
                final /* synthetic */ CredentialViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPasswordViewBinder$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                public final class C06861 implements FlowCollector {
                    public /* synthetic */ CoroutineScope $$this$launch;
                    public /* synthetic */ View $cancelButton;
                    public /* synthetic */ View $confirmButton;
                    public /* synthetic */ CredentialView.Host $host;
                    public /* synthetic */ InputMethodManager $imeManager;
                    public /* synthetic */ OnBackInvokedCallback $onBackInvokedCallback;
                    public /* synthetic */ COUIEditText $passwordField;
                    public /* synthetic */ COUISimpleLock $simpleLock;
                    public /* synthetic */ OplusCredentialPasswordView $view;
                    public /* synthetic */ CredentialViewModel $viewModel;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPasswordViewBinder$bind$1$1$2$1$4, reason: invalid class name */
                    public final class AnonymousClass4 implements View.OnClickListener {
                        public /* synthetic */ CoroutineScope $$this$launch;
                        public /* synthetic */ CredentialHeaderViewModel $header;
                        public /* synthetic */ COUIEditText $passwordField;
                        public /* synthetic */ CredentialViewModel $viewModel;

                        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                        /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPasswordViewBinder$bind$1$1$2$1$4$1, reason: invalid class name and collision with other inner class name */
                        final class C06871 extends SuspendLambda implements Function2 {
                            final /* synthetic */ CredentialHeaderViewModel $header;
                            final /* synthetic */ String $password;
                            final /* synthetic */ CredentialViewModel $viewModel;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C06871(CredentialViewModel credentialViewModel, String str, CredentialHeaderViewModel credentialHeaderViewModel, Continuation continuation) {
                                super(2, continuation);
                                this.$viewModel = credentialViewModel;
                                this.$password = str;
                                this.$header = credentialHeaderViewModel;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                return new C06871(this.$viewModel, this.$password, this.$header, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ((C06871) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = this.label;
                                if (i == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    CredentialViewModel credentialViewModel = this.$viewModel;
                                    String str = this.$password;
                                    CredentialHeaderViewModel credentialHeaderViewModel = this.$header;
                                    this.label = 1;
                                    if (credentialViewModel.checkCredential(str, credentialHeaderViewModel, this) == coroutine_suspended) {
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

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            String strValueOf = String.valueOf(this.$passwordField.getText());
                            if (TextUtils.isEmpty(strValueOf) || strValueOf.length() < 4) {
                                return;
                            }
                            BuildersKt.launch$default(this.$$this$launch, null, null, new C06871(this.$viewModel, strValueOf, this.$header, null), 3);
                        }
                    }

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPasswordViewBinder$bind$1$1$2$1$5, reason: invalid class name */
                    public final class AnonymousClass5 implements View.OnClickListener {
                        public /* synthetic */ CredentialView.Host $host;
                        public /* synthetic */ InputMethodManager $imeManager;
                        public /* synthetic */ OplusCredentialPasswordView $view;

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.$imeManager.hideSoftInputFromWindow(this.$view.getWindowToken(), 0);
                            ((AuthContainerView) this.$host).onCredentialAborted();
                        }
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        CredentialHeaderViewModel credentialHeaderViewModel = (CredentialHeaderViewModel) obj;
                        COUIEditText cOUIEditText = this.$passwordField;
                        cOUIEditText.setTextOperationUser(UserHandle.of(credentialHeaderViewModel.getUser().getDeviceCredentialOwnerId()));
                        CoroutineScope coroutineScope = this.$$this$launch;
                        CredentialViewModel credentialViewModel = this.$viewModel;
                        OplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0 oplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0 = new OplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0();
                        oplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$0 = coroutineScope;
                        oplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$1 = cOUIEditText;
                        oplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$2 = credentialViewModel;
                        oplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$3 = credentialHeaderViewModel;
                        VarHandle.storeStoreFence();
                        cOUIEditText.setOnEditorActionListener(new OnImeSubmitListener(oplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0));
                        COUISimpleLock cOUISimpleLock = this.$simpleLock;
                        boolean zAccess$isPinFourOrPinSix = OplusCredentialPasswordViewBinder.access$isPinFourOrPinSix(OplusCredentialPasswordViewBinder.INSTANCE);
                        View view = this.$confirmButton;
                        int i = OplusCredentialPasswordViewBinder.pinLength;
                        OplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda1 oplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda1 = new OplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda1();
                        oplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda1.f$0 = coroutineScope;
                        oplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda1.f$1 = credentialViewModel;
                        oplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda1.f$2 = credentialHeaderViewModel;
                        VarHandle.storeStoreFence();
                        OplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda2 oplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda2 = new OplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda2();
                        oplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda2.f$0 = credentialViewModel;
                        VarHandle.storeStoreFence();
                        cOUIEditText.addTextChangedListener(new OnPasswordTextChangeListener(cOUISimpleLock, zAccess$isPinFourOrPinSix, view, i, oplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda1, oplusCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda2));
                        cOUIEditText.setOnKeyListener(new OnBackButtonListener(this.$onBackInvokedCallback));
                        View view2 = this.$confirmButton;
                        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                        anonymousClass4.$passwordField = cOUIEditText;
                        anonymousClass4.$$this$launch = coroutineScope;
                        anonymousClass4.$viewModel = credentialViewModel;
                        anonymousClass4.$header = credentialHeaderViewModel;
                        VarHandle.storeStoreFence();
                        view2.setOnClickListener(anonymousClass4);
                        View view3 = this.$cancelButton;
                        InputMethodManager inputMethodManager = this.$imeManager;
                        OplusCredentialPasswordView oplusCredentialPasswordView = this.$view;
                        CredentialView.Host host = this.$host;
                        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
                        anonymousClass5.$imeManager = inputMethodManager;
                        anonymousClass5.$view = oplusCredentialPasswordView;
                        anonymousClass5.$host = host;
                        VarHandle.storeStoreFence();
                        view3.setOnClickListener(anonymousClass5);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(CredentialViewModel credentialViewModel, COUIEditText cOUIEditText, COUISimpleLock cOUISimpleLock, View view, OnBackInvokedCallback onBackInvokedCallback, View view2, InputMethodManager inputMethodManager, OplusCredentialPasswordView oplusCredentialPasswordView, CredentialView.Host host, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$passwordField = cOUIEditText;
                    this.$simpleLock = cOUISimpleLock;
                    this.$confirmButton = view;
                    this.$onBackInvokedCallback = onBackInvokedCallback;
                    this.$cancelButton = view2;
                    this.$imeManager = inputMethodManager;
                    this.$view = oplusCredentialPasswordView;
                    this.$host = host;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$viewModel, this.$passwordField, this.$simpleLock, this.$confirmButton, this.$onBackInvokedCallback, this.$cancelButton, this.$imeManager, this.$view, this.$host, continuation);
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
                        Flow header = this.$viewModel.getHeader();
                        COUIEditText cOUIEditText = this.$passwordField;
                        COUISimpleLock cOUISimpleLock = this.$simpleLock;
                        View view = this.$confirmButton;
                        OnBackInvokedCallback onBackInvokedCallback = this.$onBackInvokedCallback;
                        View view2 = this.$cancelButton;
                        CredentialViewModel credentialViewModel = this.$viewModel;
                        InputMethodManager inputMethodManager = this.$imeManager;
                        OplusCredentialPasswordView oplusCredentialPasswordView = this.$view;
                        CredentialView.Host host = this.$host;
                        C06861 c06861 = new C06861();
                        c06861.$passwordField = cOUIEditText;
                        c06861.$simpleLock = cOUISimpleLock;
                        c06861.$confirmButton = view;
                        c06861.$onBackInvokedCallback = onBackInvokedCallback;
                        c06861.$cancelButton = view2;
                        c06861.$$this$launch = coroutineScope;
                        c06861.$viewModel = credentialViewModel;
                        c06861.$imeManager = inputMethodManager;
                        c06861.$view = oplusCredentialPasswordView;
                        c06861.$host = host;
                        VarHandle.storeStoreFence();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.label = 1;
                        if (header.collect(c06861, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPasswordViewBinder$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ COUILockScreenPwdInputLayout $inputLayout;
                final /* synthetic */ COUIEditText $passwordField;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPasswordViewBinder$bind$1$1$3$1, reason: invalid class name and collision with other inner class name */
                public final class C06881 implements FlowCollector {
                    public /* synthetic */ COUILockScreenPwdInputLayout $inputLayout;
                    public /* synthetic */ COUIEditText $passwordField;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        if (((Integer) obj) != null) {
                            COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = this.$inputLayout;
                            COUIEditText cOUIEditText = this.$passwordField;
                            if (OplusCredentialPasswordViewBinder.access$isPinFourOrPinSix(OplusCredentialPasswordViewBinder.INSTANCE)) {
                                cOUILockScreenPwdInputLayout.setCOUIInputType(1);
                            } else {
                                cOUILockScreenPwdInputLayout.setCOUIInputType(0);
                                cOUIEditText.setInputType(129);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(CredentialViewModel credentialViewModel, COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout, COUIEditText cOUIEditText, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$inputLayout = cOUILockScreenPwdInputLayout;
                    this.$passwordField = cOUIEditText;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$inputLayout, this.$passwordField, continuation);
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
                        Flow inputFlags = this.$viewModel.getInputFlags();
                        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = this.$inputLayout;
                        COUIEditText cOUIEditText = this.$passwordField;
                        C06881 c06881 = new C06881();
                        c06881.$inputLayout = cOUILockScreenPwdInputLayout;
                        c06881.$passwordField = cOUIEditText;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (inputFlags.collect(c06881, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPasswordViewBinder$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ CredentialView.Host $host;
                final /* synthetic */ InputMethodManager $imeManager;
                final /* synthetic */ COUIEditText $passwordField;
                final /* synthetic */ COUISimpleLock $simpleLock;
                final /* synthetic */ OplusCredentialPasswordView $view;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPasswordViewBinder$bind$1$1$4$1, reason: invalid class name and collision with other inner class name */
                public final class C06891 implements FlowCollector {
                    public /* synthetic */ CredentialView.Host $host;
                    public /* synthetic */ InputMethodManager $imeManager;
                    public /* synthetic */ COUIEditText $passwordField;
                    public /* synthetic */ COUISimpleLock $simpleLock;
                    public /* synthetic */ OplusCredentialPasswordView $view;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        VerifiedResult verifiedResult = (VerifiedResult) obj;
                        if (verifiedResult.getAttestation() != null) {
                            this.$imeManager.hideSoftInputFromWindow(this.$view.getWindowToken(), 0);
                            CredentialView.Host host = this.$host;
                            byte[] attestation = verifiedResult.getAttestation();
                            attestation.getClass();
                            ((AuthContainerView) host).onCredentialMatched(attestation, true);
                        } else if (Intrinsics.areEqual(verifiedResult.getResult(), "Error")) {
                            this.$passwordField.setText("");
                            if (OplusCredentialPasswordViewBinder.access$isPinFourOrPinSix(OplusCredentialPasswordViewBinder.INSTANCE)) {
                                this.$simpleLock.getFailedAnimator().start();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(CredentialViewModel credentialViewModel, InputMethodManager inputMethodManager, OplusCredentialPasswordView oplusCredentialPasswordView, CredentialView.Host host, COUIEditText cOUIEditText, COUISimpleLock cOUISimpleLock, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$imeManager = inputMethodManager;
                    this.$view = oplusCredentialPasswordView;
                    this.$host = host;
                    this.$passwordField = cOUIEditText;
                    this.$simpleLock = cOUISimpleLock;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$imeManager, this.$view, this.$host, this.$passwordField, this.$simpleLock, continuation);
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
                        Flow verifiedResult = this.$viewModel.getVerifiedResult();
                        InputMethodManager inputMethodManager = this.$imeManager;
                        OplusCredentialPasswordView oplusCredentialPasswordView = this.$view;
                        CredentialView.Host host = this.$host;
                        COUIEditText cOUIEditText = this.$passwordField;
                        COUISimpleLock cOUISimpleLock = this.$simpleLock;
                        C06891 c06891 = new C06891();
                        c06891.$imeManager = inputMethodManager;
                        c06891.$view = oplusCredentialPasswordView;
                        c06891.$host = host;
                        c06891.$passwordField = cOUIEditText;
                        c06891.$simpleLock = cOUISimpleLock;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (verifiedResult.collect(c06891, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPasswordViewBinder$bind$1$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ InputMethodManager $imeManager;
                final /* synthetic */ COUILockScreenPwdInputLayout $inputLayout;
                final /* synthetic */ COUIEditText $passwordField;
                final /* synthetic */ COUISimpleLock $simpleLock;
                final /* synthetic */ Ref$LongRef $timeOut;
                final /* synthetic */ OplusCredentialPasswordView $view;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPasswordViewBinder$bind$1$1$5$1, reason: invalid class name and collision with other inner class name */
                public final class C06901 implements FlowCollector {
                    public /* synthetic */ InputMethodManager $imeManager;
                    public /* synthetic */ COUILockScreenPwdInputLayout $inputLayout;
                    public /* synthetic */ COUIEditText $passwordField;
                    public /* synthetic */ COUISimpleLock $simpleLock;
                    public /* synthetic */ Ref$LongRef $timeOut;
                    public /* synthetic */ OplusCredentialPasswordView $view;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        Long l = (Long) obj;
                        if (l != null) {
                            Ref$LongRef ref$LongRef = this.$timeOut;
                            COUIEditText cOUIEditText = this.$passwordField;
                            COUISimpleLock cOUISimpleLock = this.$simpleLock;
                            InputMethodManager inputMethodManager = this.$imeManager;
                            OplusCredentialPasswordView oplusCredentialPasswordView = this.$view;
                            COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = this.$inputLayout;
                            long jLongValue = l.longValue();
                            if (jLongValue > 0 && ref$LongRef.element == 0) {
                                cOUIEditText.setText("");
                                if (OplusCredentialPasswordViewBinder.access$isPinFourOrPinSix(OplusCredentialPasswordViewBinder.INSTANCE)) {
                                    cOUISimpleLock.getFailedAnimator().start();
                                }
                                inputMethodManager.hideSoftInputFromWindow(oplusCredentialPasswordView.getWindowToken(), 0);
                                cOUIEditText.setEnabled(false);
                            } else if (ref$LongRef.element > 0 && jLongValue == 0) {
                                if (OplusCredentialPasswordViewBinder.access$isPinFourOrPinSix(OplusCredentialPasswordViewBinder.INSTANCE)) {
                                    cOUILockScreenPwdInputLayout.setCOUIInputType(1);
                                }
                                cOUIEditText.setEnabled(true);
                                cOUILockScreenPwdInputLayout.mInputView.getEditText().setFocusable(true);
                                cOUILockScreenPwdInputLayout.mInputView.getEditText().setFocusableInTouchMode(true);
                                cOUILockScreenPwdInputLayout.mInputView.getEditText().requestFocus();
                                inputMethodManager.showSoftInput(cOUIEditText, 0);
                            }
                            ref$LongRef.element = jLongValue;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(CredentialViewModel credentialViewModel, Ref$LongRef ref$LongRef, COUIEditText cOUIEditText, COUISimpleLock cOUISimpleLock, InputMethodManager inputMethodManager, OplusCredentialPasswordView oplusCredentialPasswordView, COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$timeOut = ref$LongRef;
                    this.$passwordField = cOUIEditText;
                    this.$simpleLock = cOUISimpleLock;
                    this.$imeManager = inputMethodManager;
                    this.$view = oplusCredentialPasswordView;
                    this.$inputLayout = cOUILockScreenPwdInputLayout;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.$timeOut, this.$passwordField, this.$simpleLock, this.$imeManager, this.$view, this.$inputLayout, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow timeOut = this.$viewModel.getTimeOut();
                        Ref$LongRef ref$LongRef = this.$timeOut;
                        COUIEditText cOUIEditText = this.$passwordField;
                        COUISimpleLock cOUISimpleLock = this.$simpleLock;
                        InputMethodManager inputMethodManager = this.$imeManager;
                        OplusCredentialPasswordView oplusCredentialPasswordView = this.$view;
                        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = this.$inputLayout;
                        C06901 c06901 = new C06901();
                        c06901.$timeOut = ref$LongRef;
                        c06901.$passwordField = cOUIEditText;
                        c06901.$simpleLock = cOUISimpleLock;
                        c06901.$imeManager = inputMethodManager;
                        c06901.$view = oplusCredentialPasswordView;
                        c06901.$inputLayout = cOUILockScreenPwdInputLayout;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (timeOut.collect(c06901, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPasswordViewBinder$bind$1$1$6, reason: invalid class name */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ OnBackInvokedCallback $onBackInvokedCallback;
                final /* synthetic */ OnBackInvokedDispatcher $onBackInvokedDispatcher;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(OnBackInvokedDispatcher onBackInvokedDispatcher, OnBackInvokedCallback onBackInvokedCallback, Continuation continuation) {
                    super(2, continuation);
                    this.$onBackInvokedDispatcher = onBackInvokedDispatcher;
                    this.$onBackInvokedCallback = onBackInvokedCallback;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$onBackInvokedDispatcher, this.$onBackInvokedCallback, continuation);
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
            public C06831(OplusCredentialPasswordView oplusCredentialPasswordView, CredentialViewModel credentialViewModel, COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout, COUISimpleLock cOUISimpleLock, COUIEditText cOUIEditText, CheckBox checkBox, View view, View view2, boolean z, InputMethodManager inputMethodManager, OnBackInvokedCallback onBackInvokedCallback, View view3, CredentialView.Host host, Ref$LongRef ref$LongRef, Continuation continuation) {
                super(2, continuation);
                this.$view = oplusCredentialPasswordView;
                this.$viewModel = credentialViewModel;
                this.$inputLayout = cOUILockScreenPwdInputLayout;
                this.$simpleLock = cOUISimpleLock;
                this.$passwordField = cOUIEditText;
                this.$eyeCheckBox = checkBox;
                this.$confirmButton = view;
                this.$loadingLayout = view2;
                this.$requestFocusForInput = z;
                this.$imeManager = inputMethodManager;
                this.$onBackInvokedCallback = onBackInvokedCallback;
                this.$cancelButton = view3;
                this.$host = host;
                this.$timeOut = ref$LongRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C06831 c06831 = new C06831(this.$view, this.$viewModel, this.$inputLayout, this.$simpleLock, this.$passwordField, this.$eyeCheckBox, this.$confirmButton, this.$loadingLayout, this.$requestFocusForInput, this.$imeManager, this.$onBackInvokedCallback, this.$cancelButton, this.$host, this.$timeOut, continuation);
                c06831.L$0 = obj;
                return c06831;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C06831) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, null, null, new C06841(this.$viewModel, this.$inputLayout, this.$simpleLock, this.$passwordField, this.$eyeCheckBox, this.$confirmButton, this.$view, this.$loadingLayout, this.$requestFocusForInput, this.$imeManager, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$viewModel, this.$passwordField, this.$simpleLock, this.$confirmButton, this.$onBackInvokedCallback, this.$cancelButton, this.$imeManager, this.$view, this.$host, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.$inputLayout, this.$passwordField, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$viewModel, this.$imeManager, this.$view, this.$host, this.$passwordField, this.$simpleLock, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.$viewModel, this.$timeOut, this.$passwordField, this.$simpleLock, this.$imeManager, this.$view, this.$inputLayout, null), 3);
                OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = this.$view.findOnBackInvokedDispatcher();
                if (onBackInvokedDispatcherFindOnBackInvokedDispatcher != null) {
                    Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(onBackInvokedDispatcherFindOnBackInvokedDispatcher, this.$onBackInvokedCallback, null), 3);
                    OnBackInvokedCallback onBackInvokedCallback = this.$onBackInvokedCallback;
                    OplusCredentialPasswordViewBinder$bind$1$1$$ExternalSyntheticLambda0 oplusCredentialPasswordViewBinder$bind$1$1$$ExternalSyntheticLambda0 = new OplusCredentialPasswordViewBinder$bind$1$1$$ExternalSyntheticLambda0();
                    oplusCredentialPasswordViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$0 = onBackInvokedDispatcherFindOnBackInvokedDispatcher;
                    oplusCredentialPasswordViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$1 = onBackInvokedCallback;
                    VarHandle.storeStoreFence();
                    jobLaunch$default.invokeOnCompletion(oplusCredentialPasswordViewBinder$bind$1$1$$ExternalSyntheticLambda0);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OplusCredentialPasswordView oplusCredentialPasswordView, CredentialViewModel credentialViewModel, COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout, COUISimpleLock cOUISimpleLock, COUIEditText cOUIEditText, CheckBox checkBox, View view, View view2, boolean z, InputMethodManager inputMethodManager, OnBackInvokedCallback onBackInvokedCallback, View view3, CredentialView.Host host, Ref$LongRef ref$LongRef, Continuation continuation) {
            super(3, continuation);
            this.$view = oplusCredentialPasswordView;
            this.$viewModel = credentialViewModel;
            this.$inputLayout = cOUILockScreenPwdInputLayout;
            this.$simpleLock = cOUISimpleLock;
            this.$passwordField = cOUIEditText;
            this.$eyeCheckBox = checkBox;
            this.$confirmButton = view;
            this.$loadingLayout = view2;
            this.$requestFocusForInput = z;
            this.$imeManager = inputMethodManager;
            this.$onBackInvokedCallback = onBackInvokedCallback;
            this.$cancelButton = view3;
            this.$host = host;
            this.$timeOut = ref$LongRef;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$viewModel, this.$inputLayout, this.$simpleLock, this.$passwordField, this.$eyeCheckBox, this.$confirmButton, this.$loadingLayout, this.$requestFocusForInput, this.$imeManager, this.$onBackInvokedCallback, this.$cancelButton, this.$host, this.$timeOut, (Continuation) obj3);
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
                OplusCredentialPasswordViewBinder.pinLength = KeyguardPasswordUtils.getNumericPwdLength(this.$view.getContext(), KeyguardUpdateMonitor.getCurrentUser());
                Lifecycle.State state = Lifecycle.State.STARTED;
                C06831 c06831 = new C06831(this.$view, this.$viewModel, this.$inputLayout, this.$simpleLock, this.$passwordField, this.$eyeCheckBox, this.$confirmButton, this.$loadingLayout, this.$requestFocusForInput, this.$imeManager, this.$onBackInvokedCallback, this.$cancelButton, this.$host, this.$timeOut, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c06831, this) == coroutine_suspended) {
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

    public static final boolean access$isPinFourOrPinSix(OplusCredentialPasswordViewBinder oplusCredentialPasswordViewBinder) {
        oplusCredentialPasswordViewBinder.getClass();
        if (!isPinCredential) {
            return false;
        }
        int i = pinLength;
        return i == 4 || i == 6;
    }

    public final void bind(OplusCredentialPasswordView oplusCredentialPasswordView, CredentialView.Host host, CredentialViewModel credentialViewModel, boolean z) {
        Object systemService = oplusCredentialPasswordView.getContext().getSystemService((Class<Object>) InputMethodManager.class);
        systemService.getClass();
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = (COUILockScreenPwdInputLayout) oplusCredentialPasswordView.requireViewById(R.id.input_layout);
        View viewRequireViewById = oplusCredentialPasswordView.requireViewById(R.id.loading_layout);
        COUIEditText editText = cOUILockScreenPwdInputLayout.getInputView().getEditText();
        CheckBox checkBox = (CheckBox) cOUILockScreenPwdInputLayout.getInputView().requireViewById(R.id.checkbox_password);
        COUISimpleLock cOUISimpleLock = (COUISimpleLock) oplusCredentialPasswordView.requireViewById(R.id.pinSimpleLock);
        View viewRequireViewById2 = oplusCredentialPasswordView.requireViewById(R.id.save);
        View viewRequireViewById3 = oplusCredentialPasswordView.requireViewById(R.id.cancel);
        OplusCredentialPasswordViewBinder$bind$onBackInvokedCallback$1 oplusCredentialPasswordViewBinder$bind$onBackInvokedCallback$1 = new OplusCredentialPasswordViewBinder$bind$onBackInvokedCallback$1();
        oplusCredentialPasswordViewBinder$bind$onBackInvokedCallback$1.$host = host;
        VarHandle.storeStoreFence();
        RepeatWhenAttachedKt.repeatWhenAttached$default(oplusCredentialPasswordView, null, new AnonymousClass1(oplusCredentialPasswordView, credentialViewModel, cOUILockScreenPwdInputLayout, cOUISimpleLock, editText, checkBox, viewRequireViewById2, viewRequireViewById, z, (InputMethodManager) systemService, oplusCredentialPasswordViewBinder$bind$onBackInvokedCallback$1, viewRequireViewById3, host, new Ref$LongRef(), null), 3);
    }
}
