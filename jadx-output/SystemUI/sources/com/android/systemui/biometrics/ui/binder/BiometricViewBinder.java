package com.android.systemui.biometrics.ui.binder;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx;
import com.android.systemui.biometrics.ui.NegativeButtonState;
import com.android.systemui.biometrics.ui.PositiveButtonState;
import com.android.systemui.biometrics.ui.PromptSize;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.FingerprintStartMode;
import com.android.systemui.biometrics.ui.viewmodel.PromptAuthState;
import com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel;
import com.android.systemui.biometrics.ui.viewmodel.PromptMessage;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import com.android.systemui.common.ui.view.ViewExtKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.VibratorHelper;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricViewBinder {
    public static final BiometricViewBinder INSTANCE = new BiometricViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ AccessibilityManager $accessibilityManager;
        final /* synthetic */ Spaghetti $adapter;
        final /* synthetic */ View $backgroundView;
        final /* synthetic */ Ref$BooleanRef $boundSize;
        final /* synthetic */ Button $cancelButton;
        final /* synthetic */ Button $confirmationButton;
        final /* synthetic */ Button $credentialFallbackButton;
        final /* synthetic */ LinearLayout $customizedViewContainer;
        final /* synthetic */ TextView $descriptionView;
        final /* synthetic */ Button $fallbackButton;
        final /* synthetic */ LottieAnimationView $iconView;
        final /* synthetic */ TextView $indicatorMessageView;
        final /* synthetic */ boolean $isPassword;
        final /* synthetic */ boolean $isSub;
        final /* synthetic */ Animator.AnimatorListener $jankListener;
        final /* synthetic */ Spaghetti.Callback $legacyCallback;
        final /* synthetic */ TextView $logoDescriptionView;
        final /* synthetic */ ImageView $logoView;
        final /* synthetic */ MSDLPlayer $msdlPlayer;
        final /* synthetic */ Button $negativeButton;
        final /* synthetic */ Button $retryButton;
        final /* synthetic */ TextView $subtitleView;
        final /* synthetic */ int $textColorError;
        final /* synthetic */ int $textColorHint;
        final /* synthetic */ TextView $titleView;
        final /* synthetic */ VibratorHelper $vibratorHelper;
        final /* synthetic */ View $view;
        final /* synthetic */ PromptViewModel $viewModel;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final /* synthetic */ class C00881 extends FunctionReferenceImpl implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ((Spaghetti.Callback) this.receiver).onContentViewMoreOptionsButtonPressed();
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$2, reason: invalid class name */
        public final class AnonymousClass2 implements View.OnClickListener {
            public /* synthetic */ Spaghetti.Callback $legacyCallback;
            public final /* synthetic */ int $r8$classId;

            public /* synthetic */ AnonymousClass2(int i) {
                this.$r8$classId = i;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (this.$r8$classId) {
                    case 0:
                        this.$legacyCallback.onUserCanceled();
                        break;
                    case 1:
                        this.$legacyCallback.onUserCanceled();
                        break;
                    case 2:
                        this.$legacyCallback.onButtonNegative();
                        break;
                    default:
                        this.$legacyCallback.onFallbackOptionPressed(0);
                        break;
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$3, reason: invalid class name */
        public final class AnonymousClass3 implements View.OnClickListener {
            public /* synthetic */ Spaghetti.Callback $legacyCallback;
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ PromptViewModel $viewModel;

            public /* synthetic */ AnonymousClass3(int i) {
                this.$r8$classId = i;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (this.$r8$classId) {
                    case 0:
                        this.$viewModel.onSwitchToCredential();
                        this.$legacyCallback.onUseDeviceCredential();
                        break;
                    default:
                        PromptViewModel.showAuthenticating$default(this.$viewModel, null, 1);
                        this.$legacyCallback.onButtonTryAgain();
                        break;
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$4, reason: invalid class name */
        public final class AnonymousClass4 implements View.OnClickListener {
            public /* synthetic */ boolean $isSub;
            public /* synthetic */ Spaghetti.Callback $legacyCallback;
            public /* synthetic */ PromptViewModel $viewModel;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z = this.$isSub;
                PromptViewModel promptViewModel = this.$viewModel;
                if (z) {
                    promptViewModel.onSwitchToCredential();
                    this.$legacyCallback.onUseDeviceCredential();
                } else {
                    promptViewModel.onSwitchToFallback();
                    this.$legacyCallback.onPauseAuthentication();
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$5, reason: invalid class name */
        public final class AnonymousClass5 implements View.OnClickListener {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ PromptViewModel $viewModel;

            public /* synthetic */ AnonymousClass5(int i) {
                this.$r8$classId = i;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (this.$r8$classId) {
                    case 0:
                        this.$viewModel.confirmAuthenticated();
                        break;
                    default:
                        this.$viewModel.confirmAuthenticated();
                        break;
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$7, reason: invalid class name */
        final class AnonymousClass7 extends SuspendLambda implements Function2 {
            final /* synthetic */ LottieAnimationView $iconView;
            final /* synthetic */ PromptViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$7$1, reason: invalid class name and collision with other inner class name */
            public final class C00891 implements FlowCollector {
                public /* synthetic */ Object $iconView;
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ Object $viewModel;

                public /* synthetic */ C00891(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            if (!((Boolean) obj).booleanValue()) {
                                PromptIconViewBinder.bind((LottieAnimationView) this.$iconView, (PromptViewModel) this.$viewModel);
                            }
                            return Unit.INSTANCE;
                        case 1:
                            FingerprintStartMode fingerprintStartMode = (FingerprintStartMode) obj;
                            if (((FingerprintStartMode) this.$iconView) == FingerprintStartMode.Pending && fingerprintStartMode == FingerprintStartMode.Delayed) {
                                ((Spaghetti.Callback) this.$viewModel).onStartDelayedFingerprintSensor();
                            }
                            return Unit.INSTANCE;
                        case 2:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            View view = (View) this.$iconView;
                            Spaghetti.Callback callback = (Spaghetti.Callback) this.$viewModel;
                            BiometricViewBinder$bind$1$9$1$2$1 biometricViewBinder$bind$1$9$1$2$1 = new BiometricViewBinder$bind$1$9$1$2$1();
                            biometricViewBinder$bind$1$9$1$2$1.$dismissOnClick = zBooleanValue;
                            biometricViewBinder$bind$1$9$1$2$1.$legacyCallback = callback;
                            VarHandle.storeStoreFence();
                            view.setOnClickListener(biometricViewBinder$bind$1$9$1$2$1);
                            return Unit.INSTANCE;
                        default:
                            PositiveButtonState positiveButtonState = (PositiveButtonState) obj;
                            if (positiveButtonState instanceof PositiveButtonState.Confirm) {
                                ((Button) this.$iconView).setVisibility(0);
                                ((Button) this.$viewModel).setVisibility(8);
                            } else if (positiveButtonState instanceof PositiveButtonState.TryAgain) {
                                ((Button) this.$iconView).setVisibility(8);
                                ((Button) this.$viewModel).setVisibility(0);
                            } else {
                                if (!(positiveButtonState instanceof PositiveButtonState.Gone)) {
                                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                    return null;
                                }
                                ((Button) this.$iconView).setVisibility(8);
                                ((Button) this.$viewModel).setVisibility(8);
                            }
                            return Unit.INSTANCE;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(PromptViewModel promptViewModel, LottieAnimationView lottieAnimationView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = promptViewModel;
                this.$iconView = lottieAnimationView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass7(this.$viewModel, this.$iconView, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow hideSensorIcon = this.$viewModel.getHideSensorIcon();
                    LottieAnimationView lottieAnimationView = this.$iconView;
                    PromptViewModel promptViewModel = this.$viewModel;
                    C00891 c00891 = new C00891(0);
                    c00891.$iconView = lottieAnimationView;
                    c00891.$viewModel = promptViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (hideSensorIcon.collect(c00891, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$8, reason: invalid class name */
        final class AnonymousClass8 extends SuspendLambda implements Function2 {
            final /* synthetic */ Spaghetti.Callback $legacyCallback;
            final /* synthetic */ PromptViewModel $viewModel;
            Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(PromptViewModel promptViewModel, Spaghetti.Callback callback, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = promptViewModel;
                this.$legacyCallback = callback;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass8(this.$viewModel, this.$legacyCallback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
            
                if (r1.collect(r5, r7) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r7.label
                    r2 = 0
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L21
                    if (r1 == r4) goto L1d
                    if (r1 == r3) goto L15
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                    return r2
                L15:
                    java.lang.Object r7 = r7.L$0
                    com.android.systemui.biometrics.ui.viewmodel.FingerprintStartMode r7 = (com.android.systemui.biometrics.ui.viewmodel.FingerprintStartMode) r7
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L58
                L1d:
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L33
                L21:
                    kotlin.ResultKt.throwOnFailure(r8)
                    com.android.systemui.biometrics.ui.viewmodel.PromptViewModel r8 = r7.$viewModel
                    kotlinx.coroutines.flow.StateFlow r8 = r8.getFingerprintStartMode()
                    r7.label = r4
                    java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.first(r8, r7)
                    if (r8 != r0) goto L33
                    goto L57
                L33:
                    com.android.systemui.biometrics.ui.viewmodel.FingerprintStartMode r8 = (com.android.systemui.biometrics.ui.viewmodel.FingerprintStartMode) r8
                    com.android.systemui.biometrics.ui.viewmodel.PromptViewModel r1 = r7.$viewModel
                    kotlinx.coroutines.flow.StateFlow r1 = r1.getFingerprintStartMode()
                    com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$7$1 r5 = new com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$7$1
                    com.android.systemui.biometrics.ui.binder.Spaghetti$Callback r6 = r7.$legacyCallback
                    r5.<init>(r4)
                    r5.$iconView = r8
                    r5.$viewModel = r6
                    java.lang.invoke.VarHandle.storeStoreFence()
                    java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                    r7.L$0 = r8
                    r7.label = r3
                    java.lang.Object r7 = r1.collect(r5, r7)
                    if (r7 != r0) goto L58
                L57:
                    return r0
                L58:
                    kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.binder.BiometricViewBinder.AnonymousClass1.AnonymousClass8.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9, reason: invalid class name */
        final class AnonymousClass9 extends SuspendLambda implements Function2 {
            final /* synthetic */ AccessibilityManager $accessibilityManager;
            final /* synthetic */ View $backgroundView;
            final /* synthetic */ Button $cancelButton;
            final /* synthetic */ Button $confirmationButton;
            final /* synthetic */ Button $credentialFallbackButton;
            final /* synthetic */ Button $fallbackButton;
            final /* synthetic */ LottieAnimationView $iconView;
            final /* synthetic */ TextView $indicatorMessageView;
            final /* synthetic */ boolean $isSub;
            final /* synthetic */ Spaghetti.Callback $legacyCallback;
            final /* synthetic */ MSDLPlayer $msdlPlayer;
            final /* synthetic */ Button $negativeButton;
            final /* synthetic */ Button $retryButton;
            final /* synthetic */ TextView $subtitleView;
            final /* synthetic */ int $textColorError;
            final /* synthetic */ int $textColorHint;
            final /* synthetic */ VibratorHelper $vibratorHelper;
            final /* synthetic */ View $view;
            final /* synthetic */ PromptViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$1, reason: invalid class name and collision with other inner class name */
            final class C00901 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $backgroundView;
                final /* synthetic */ Spaghetti.Callback $legacyCallback;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$1$1, reason: invalid class name and collision with other inner class name */
                final class C00911 extends SuspendLambda implements Function3 {
                    /* synthetic */ Object L$0;
                    /* synthetic */ Object L$1;
                    int label;

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        C00911 c00911 = new C00911(3, (Continuation) obj3);
                        c00911.L$0 = (PromptAuthState) obj;
                        c00911.L$1 = (PromptSize) obj2;
                        return c00911.invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        PromptAuthState promptAuthState = (PromptAuthState) this.L$0;
                        PromptSize promptSize = (PromptSize) this.L$1;
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        boolean z = false;
                        if (!promptAuthState.isAuthenticated && promptSize != PromptSize.SMALL && promptSize != PromptSize.LARGE) {
                            z = true;
                        }
                        return Boxing.boxBoolean(z);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00901(PromptViewModel promptViewModel, View view, Spaghetti.Callback callback, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$backgroundView = view;
                    this.$legacyCallback = callback;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C00901(this.$viewModel, this.$backgroundView, this.$legacyCallback, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C00901) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowCombine = FlowKt.combine(this.$viewModel.isAuthenticated(), this.$viewModel.getSize(), new C00911(3, null));
                        View view = this.$backgroundView;
                        Spaghetti.Callback callback = this.$legacyCallback;
                        AnonymousClass7.C00891 c00891 = new AnonymousClass7.C00891(2);
                        c00891.$iconView = view;
                        c00891.$viewModel = callback;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowCombine.collect(c00891, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$10, reason: invalid class name */
            final class AnonymousClass10 extends SuspendLambda implements Function2 {
                final /* synthetic */ MSDLPlayer $msdlPlayer;
                final /* synthetic */ VibratorHelper $vibratorHelper;
                final /* synthetic */ View $view;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass10(PromptViewModel promptViewModel, VibratorHelper vibratorHelper, View view, MSDLPlayer mSDLPlayer, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$vibratorHelper = vibratorHelper;
                    this.$view = view;
                    this.$msdlPlayer = mSDLPlayer;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass10(this.$viewModel, this.$vibratorHelper, this.$view, this.$msdlPlayer, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass10) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow hapticsToPlay = this.$viewModel.getHapticsToPlay();
                        VibratorHelper vibratorHelper = this.$vibratorHelper;
                        View view = this.$view;
                        MSDLPlayer mSDLPlayer = this.$msdlPlayer;
                        PromptViewModel promptViewModel = this.$viewModel;
                        AnonymousClass8.C00961 c00961 = new AnonymousClass8.C00961(i2);
                        c00961.$subtitleView = vibratorHelper;
                        c00961.$backgroundView = view;
                        c00961.$$this$launch = mSDLPlayer;
                        c00961.$legacyCallback = promptViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (hapticsToPlay.collect(c00961, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$11, reason: invalid class name */
            final class AnonymousClass11 extends SuspendLambda implements Function2 {
                final /* synthetic */ Spaghetti.Callback $legacyCallback;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$11$3, reason: invalid class name */
                final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
                    public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                    public AnonymousClass3() {
                        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return new Pair(Boxing.boxBoolean(((Boolean) obj).booleanValue()), Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass11(PromptViewModel promptViewModel, Spaghetti.Callback callback, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$legacyCallback = callback;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass11(this.$viewModel, this.$legacyCallback, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass11) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowCombine = FlowKt.combine(this.$viewModel.getCanTryAgainNow(), this.$viewModel.getHasFingerOnSensor(), AnonymousClass3.INSTANCE);
                        Spaghetti.Callback callback = this.$legacyCallback;
                        AnonymousClass2.C00921 c00921 = new AnonymousClass2.C00921(i2);
                        c00921.$legacyCallback = callback;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowCombine.collect(c00921, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ Spaghetti.Callback $legacyCallback;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$2$1, reason: invalid class name and collision with other inner class name */
                public final class C00921 implements FlowCollector {
                    public /* synthetic */ Object $legacyCallback;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C00921(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                if (((Boolean) obj).booleanValue()) {
                                    ((Spaghetti.Callback) this.$legacyCallback).onUserCanceled();
                                }
                                break;
                            case 1:
                                Pair pair = (Pair) obj;
                                boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                                boolean zBooleanValue2 = ((Boolean) pair.component2()).booleanValue();
                                if (zBooleanValue && zBooleanValue2) {
                                    ((Spaghetti.Callback) this.$legacyCallback).onButtonTryAgain();
                                }
                                break;
                            default:
                                ((TextView) this.$legacyCallback).setVisibility(((Boolean) obj).booleanValue() ? 0 : 4);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(PromptViewModel promptViewModel, Spaghetti.Callback callback, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$legacyCallback = callback;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$legacyCallback, continuation);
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
                        StateFlow stateFlowIsShadeInteracted = this.$viewModel.isShadeInteracted();
                        Spaghetti.Callback callback = this.$legacyCallback;
                        C00921 c00921 = new C00921(0);
                        c00921.$legacyCallback = callback;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stateFlowIsShadeInteracted.collect(c00921, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ TextView $indicatorMessageView;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(PromptViewModel promptViewModel, TextView textView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$indicatorMessageView = textView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$indicatorMessageView, continuation);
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
                        Flow flowIsIndicatorMessageVisible = this.$viewModel.isIndicatorMessageVisible();
                        TextView textView = this.$indicatorMessageView;
                        AnonymousClass2.C00921 c00921 = new AnonymousClass2.C00921(2);
                        c00921.$legacyCallback = textView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowIsIndicatorMessageVisible.collect(c00921, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ Button $confirmationButton;
                final /* synthetic */ Button $retryButton;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(PromptViewModel promptViewModel, Button button, Button button2, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$confirmationButton = button;
                    this.$retryButton = button2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$confirmationButton, this.$retryButton, continuation);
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
                        Flow positiveButtonState = this.$viewModel.getPositiveButtonState();
                        Button button = this.$confirmationButton;
                        Button button2 = this.$retryButton;
                        AnonymousClass7.C00891 c00891 = new AnonymousClass7.C00891(3);
                        c00891.$iconView = button;
                        c00891.$viewModel = button2;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (positiveButtonState.collect(c00891, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ Button $cancelButton;
                final /* synthetic */ Button $credentialFallbackButton;
                final /* synthetic */ Button $fallbackButton;
                final /* synthetic */ boolean $isSub;
                final /* synthetic */ Spaghetti.Callback $legacyCallback;
                final /* synthetic */ Button $negativeButton;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$5$1, reason: invalid class name and collision with other inner class name */
                public final class C00931 implements FlowCollector {
                    public /* synthetic */ Button $cancelButton;
                    public /* synthetic */ Button $credentialFallbackButton;
                    public /* synthetic */ Button $fallbackButton;
                    public /* synthetic */ boolean $isSub;
                    public /* synthetic */ Spaghetti.Callback $legacyCallback;
                    public /* synthetic */ Button $negativeButton;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        NegativeButtonState negativeButtonState = (NegativeButtonState) obj;
                        this.$negativeButton.setVisibility(8);
                        this.$cancelButton.setVisibility(0);
                        Button button = this.$cancelButton;
                        Spaghetti.Callback callback = this.$legacyCallback;
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
                        anonymousClass2.$legacyCallback = callback;
                        VarHandle.storeStoreFence();
                        button.setOnClickListener(anonymousClass2);
                        ViewCompat.setAccessibilityDelegate(this.$cancelButton, null);
                        this.$credentialFallbackButton.setVisibility(8);
                        this.$fallbackButton.setVisibility(8);
                        if (negativeButtonState instanceof NegativeButtonState.Cancel) {
                            this.$cancelButton.setText(((NegativeButtonState.Cancel) negativeButtonState).getText());
                            this.$cancelButton.setVisibility(0);
                        } else if (negativeButtonState instanceof NegativeButtonState.SetNegative) {
                            this.$cancelButton.setText(((NegativeButtonState.SetNegative) negativeButtonState).getText());
                            Button button2 = this.$cancelButton;
                            AnonymousClass2 anonymousClass22 = new AnonymousClass2(2);
                            anonymousClass22.$legacyCallback = callback;
                            VarHandle.storeStoreFence();
                            button2.setOnClickListener(anonymousClass22);
                            ViewCompat.setAccessibilityDelegate(this.$cancelButton, new ButtonAccessibilityDelegate("button_negative"));
                        } else if (negativeButtonState instanceof NegativeButtonState.SingleFallback) {
                            this.$negativeButton.setText(((NegativeButtonState.SingleFallback) negativeButtonState).getText());
                            this.$negativeButton.setVisibility(0);
                            Button button3 = this.$negativeButton;
                            AnonymousClass2 anonymousClass23 = new AnonymousClass2(3);
                            anonymousClass23.$legacyCallback = callback;
                            VarHandle.storeStoreFence();
                            button3.setOnClickListener(anonymousClass23);
                        } else if (negativeButtonState instanceof NegativeButtonState.UseCredential) {
                            this.$credentialFallbackButton.setText(((NegativeButtonState.UseCredential) negativeButtonState).getText());
                            this.$credentialFallbackButton.setVisibility(0);
                        } else if (negativeButtonState instanceof NegativeButtonState.FallbackOptions) {
                            if (this.$isSub) {
                                this.$credentialFallbackButton.setVisibility(0);
                                this.$fallbackButton.setVisibility(4);
                            } else {
                                this.$fallbackButton.setText(((NegativeButtonState.FallbackOptions) negativeButtonState).getText());
                                this.$fallbackButton.setVisibility(0);
                            }
                        } else {
                            if (!(negativeButtonState instanceof NegativeButtonState.Gone)) {
                                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                return null;
                            }
                            this.$negativeButton.setVisibility(8);
                            this.$cancelButton.setVisibility(8);
                            this.$credentialFallbackButton.setVisibility(8);
                            this.$fallbackButton.setVisibility(8);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(PromptViewModel promptViewModel, Button button, Button button2, Button button3, Button button4, boolean z, Spaghetti.Callback callback, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$negativeButton = button;
                    this.$cancelButton = button2;
                    this.$credentialFallbackButton = button3;
                    this.$fallbackButton = button4;
                    this.$isSub = z;
                    this.$legacyCallback = callback;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.$negativeButton, this.$cancelButton, this.$credentialFallbackButton, this.$fallbackButton, this.$isSub, this.$legacyCallback, continuation);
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
                        Flow negativeButtonState = this.$viewModel.getNegativeButtonState();
                        Button button = this.$negativeButton;
                        Button button2 = this.$cancelButton;
                        Button button3 = this.$credentialFallbackButton;
                        Button button4 = this.$fallbackButton;
                        boolean z = this.$isSub;
                        Spaghetti.Callback callback = this.$legacyCallback;
                        C00931 c00931 = new C00931();
                        c00931.$negativeButton = button;
                        c00931.$cancelButton = button2;
                        c00931.$credentialFallbackButton = button3;
                        c00931.$fallbackButton = button4;
                        c00931.$isSub = z;
                        c00931.$legacyCallback = callback;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (negativeButtonState.collect(c00931, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$6, reason: invalid class name */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ AccessibilityManager $accessibilityManager;
                final /* synthetic */ LottieAnimationView $iconView;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$6$1, reason: invalid class name and collision with other inner class name */
                public final class C00941 implements FlowCollector {
                    public /* synthetic */ AccessibilityManager $accessibilityManager;
                    public /* synthetic */ LottieAnimationView $iconView;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ PromptViewModel $viewModel;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$6$1$1, reason: invalid class name and collision with other inner class name */
                    public final class ViewOnTouchListenerC00951 implements View.OnTouchListener {
                        public /* synthetic */ PromptViewModel $viewModel;

                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            return this.$viewModel.onOverlayTouch(motionEvent);
                        }
                    }

                    public /* synthetic */ C00941(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                LottieAnimationView lottieAnimationView = this.$iconView;
                                if (!zBooleanValue || this.$accessibilityManager.isEnabled()) {
                                    lottieAnimationView.setOnTouchListener(null);
                                } else {
                                    PromptViewModel promptViewModel = this.$viewModel;
                                    ViewOnTouchListenerC00951 viewOnTouchListenerC00951 = new ViewOnTouchListenerC00951();
                                    viewOnTouchListenerC00951.$viewModel = promptViewModel;
                                    VarHandle.storeStoreFence();
                                    ViewExtKt.onTouchListener(lottieAnimationView, viewOnTouchListenerC00951);
                                }
                                break;
                            default:
                                Pair pair = (Pair) obj;
                                boolean zBooleanValue2 = ((Boolean) pair.component1()).booleanValue();
                                PromptAuthState promptAuthState = (PromptAuthState) pair.component2();
                                if (this.$accessibilityManager.isEnabled() && zBooleanValue2 && promptAuthState.isAuthenticated) {
                                    LottieAnimationView lottieAnimationView2 = this.$iconView;
                                    PromptViewModel promptViewModel2 = this.$viewModel;
                                    AnonymousClass5 anonymousClass5 = new AnonymousClass5(1);
                                    anonymousClass5.$viewModel = promptViewModel2;
                                    VarHandle.storeStoreFence();
                                    lottieAnimationView2.setOnClickListener(anonymousClass5);
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(PromptViewModel promptViewModel, AccessibilityManager accessibilityManager, LottieAnimationView lottieAnimationView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$accessibilityManager = accessibilityManager;
                    this.$iconView = lottieAnimationView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$viewModel, this.$accessibilityManager, this.$iconView, continuation);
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
                        Flow flowIsIconConfirmButton = this.$viewModel.isIconConfirmButton();
                        AccessibilityManager accessibilityManager = this.$accessibilityManager;
                        LottieAnimationView lottieAnimationView = this.$iconView;
                        PromptViewModel promptViewModel = this.$viewModel;
                        C00941 c00941 = new C00941(0);
                        c00941.$accessibilityManager = accessibilityManager;
                        c00941.$iconView = lottieAnimationView;
                        c00941.$viewModel = promptViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowIsIconConfirmButton.collect(c00941, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$7, reason: invalid class name */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ AccessibilityManager $accessibilityManager;
                final /* synthetic */ LottieAnimationView $iconView;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$7$3, reason: invalid class name */
                final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
                    public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                    public AnonymousClass3() {
                        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return new Pair(Boxing.boxBoolean(((Boolean) obj).booleanValue()), (PromptAuthState) obj2);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(PromptViewModel promptViewModel, AccessibilityManager accessibilityManager, LottieAnimationView lottieAnimationView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$accessibilityManager = accessibilityManager;
                    this.$iconView = lottieAnimationView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass7(this.$viewModel, this.$accessibilityManager, this.$iconView, continuation);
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
                        Flow flowCombine = FlowKt.combine(this.$viewModel.isIconConfirmButton(), this.$viewModel.isAuthenticated(), AnonymousClass3.INSTANCE);
                        AccessibilityManager accessibilityManager = this.$accessibilityManager;
                        LottieAnimationView lottieAnimationView = this.$iconView;
                        PromptViewModel promptViewModel = this.$viewModel;
                        AnonymousClass6.C00941 c00941 = new AnonymousClass6.C00941(i2);
                        c00941.$accessibilityManager = accessibilityManager;
                        c00941.$iconView = lottieAnimationView;
                        c00941.$viewModel = promptViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowCombine.collect(c00941, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$8, reason: invalid class name */
            final class AnonymousClass8 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $backgroundView;
                final /* synthetic */ Spaghetti.Callback $legacyCallback;
                final /* synthetic */ TextView $subtitleView;
                final /* synthetic */ PromptViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$8$1, reason: invalid class name and collision with other inner class name */
                public final class C00961 implements FlowCollector {
                    public /* synthetic */ Object $$this$launch;
                    public /* synthetic */ View $backgroundView;
                    public /* synthetic */ Object $legacyCallback;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object $subtitleView;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$8$1$1, reason: invalid class name and collision with other inner class name */
                    final class C00971 extends SuspendLambda implements Function2 {
                        final /* synthetic */ PromptAuthState $authState;
                        final /* synthetic */ Spaghetti.Callback $legacyCallback;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C00971(PromptAuthState promptAuthState, Spaghetti.Callback callback, Continuation continuation) {
                            super(2, continuation);
                            this.$authState = promptAuthState;
                            this.$legacyCallback = callback;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C00971(this.$authState, this.$legacyCallback, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((C00971) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                long delay = this.$authState.getDelay();
                                this.label = 1;
                                if (DelayKt.delay(delay, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.throwOnFailure(obj);
                            }
                            boolean zIsAuthenticatedAndExplicitlyConfirmed = this.$authState.isAuthenticatedAndExplicitlyConfirmed();
                            Spaghetti.Callback callback = this.$legacyCallback;
                            if (zIsAuthenticatedAndExplicitlyConfirmed) {
                                callback.onAuthenticatedAndConfirmed();
                            } else {
                                callback.onAuthenticated();
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    public /* synthetic */ C00961(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                PromptAuthState promptAuthState = (PromptAuthState) obj;
                                if (promptAuthState.isAuthenticated) {
                                    ((TextView) this.$subtitleView).setImportantForAccessibility(2);
                                    this.$backgroundView.setOnClickListener(null);
                                    this.$backgroundView.setImportantForAccessibility(2);
                                }
                                if (promptAuthState.isAuthenticated && !promptAuthState.needsUserConfirmation) {
                                    CoroutineTracingKt.launchTraced$default((CoroutineScope) this.$$this$launch, null, null, null, new C00971(promptAuthState, (Spaghetti.Callback) this.$legacyCallback, null), 7);
                                }
                                return Unit.INSTANCE;
                            default:
                                PromptViewModel.HapticsToPlay hapticsToPlay = (PromptViewModel.HapticsToPlay) obj;
                                if (hapticsToPlay instanceof PromptViewModel.HapticsToPlay.HapticConstant) {
                                    PromptViewModel.HapticsToPlay.HapticConstant hapticConstant = (PromptViewModel.HapticsToPlay.HapticConstant) hapticsToPlay;
                                    Integer flag = hapticConstant.getFlag();
                                    VibratorHelper vibratorHelper = (VibratorHelper) this.$subtitleView;
                                    View view = this.$backgroundView;
                                    if (flag != null) {
                                        int constant = hapticConstant.getConstant();
                                        int iIntValue = hapticConstant.getFlag().intValue();
                                        vibratorHelper.getClass();
                                        view.performHapticFeedback(constant, iIntValue);
                                    } else {
                                        int constant2 = hapticConstant.getConstant();
                                        vibratorHelper.getClass();
                                        view.performHapticFeedback(constant2);
                                    }
                                } else if (hapticsToPlay instanceof PromptViewModel.HapticsToPlay.MSDL) {
                                    PromptViewModel.HapticsToPlay.MSDL msdl = (PromptViewModel.HapticsToPlay.MSDL) hapticsToPlay;
                                    ((MSDLPlayer) this.$$this$launch).playToken(msdl.getToken(), msdl.getProperties());
                                } else if (!(hapticsToPlay instanceof PromptViewModel.HapticsToPlay.None)) {
                                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                    return null;
                                }
                                ((PromptViewModel) this.$legacyCallback).clearHaptics();
                                return Unit.INSTANCE;
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(PromptViewModel promptViewModel, TextView textView, View view, Spaghetti.Callback callback, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$subtitleView = textView;
                    this.$backgroundView = view;
                    this.$legacyCallback = callback;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass8 anonymousClass8 = new AnonymousClass8(this.$viewModel, this.$subtitleView, this.$backgroundView, this.$legacyCallback, continuation);
                    anonymousClass8.L$0 = obj;
                    return anonymousClass8;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowIsAuthenticated = this.$viewModel.isAuthenticated();
                        TextView textView = this.$subtitleView;
                        View view = this.$backgroundView;
                        Spaghetti.Callback callback = this.$legacyCallback;
                        C00961 c00961 = new C00961(0);
                        c00961.$subtitleView = textView;
                        c00961.$backgroundView = view;
                        c00961.$$this$launch = coroutineScope;
                        c00961.$legacyCallback = callback;
                        VarHandle.storeStoreFence();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.label = 1;
                        if (flowIsAuthenticated.collect(c00961, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$9, reason: invalid class name and collision with other inner class name */
            final class C00989 extends SuspendLambda implements Function2 {
                final /* synthetic */ AccessibilityManager $accessibilityManager;
                final /* synthetic */ TextView $indicatorMessageView;
                final /* synthetic */ int $textColorError;
                final /* synthetic */ int $textColorHint;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$1$9$9$1, reason: invalid class name and collision with other inner class name */
                public final class C00991 implements FlowCollector {
                    public /* synthetic */ AccessibilityManager $accessibilityManager;
                    public /* synthetic */ TextView $indicatorMessageView;
                    public /* synthetic */ int $textColorError;
                    public /* synthetic */ int $textColorHint;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        PromptMessage promptMessage = (PromptMessage) obj;
                        boolean z = promptMessage instanceof PromptMessage.Error;
                        this.$indicatorMessageView.setText(promptMessage.getMessage());
                        this.$indicatorMessageView.setTextColor(z ? this.$textColorError : this.$textColorHint);
                        this.$indicatorMessageView.setSelected((this.$accessibilityManager.isEnabled() && this.$accessibilityManager.isTouchExplorationEnabled()) ? false : true);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00989(PromptViewModel promptViewModel, TextView textView, int i, int i2, AccessibilityManager accessibilityManager, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$indicatorMessageView = textView;
                    this.$textColorError = i;
                    this.$textColorHint = i2;
                    this.$accessibilityManager = accessibilityManager;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C00989(this.$viewModel, this.$indicatorMessageView, this.$textColorError, this.$textColorHint, this.$accessibilityManager, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C00989) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow message = this.$viewModel.getMessage();
                        TextView textView = this.$indicatorMessageView;
                        int i2 = this.$textColorError;
                        int i3 = this.$textColorHint;
                        AccessibilityManager accessibilityManager = this.$accessibilityManager;
                        C00991 c00991 = new C00991();
                        c00991.$indicatorMessageView = textView;
                        c00991.$textColorError = i2;
                        c00991.$textColorHint = i3;
                        c00991.$accessibilityManager = accessibilityManager;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (message.collect(c00991, this) == coroutine_suspended) {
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
            public AnonymousClass9(PromptViewModel promptViewModel, View view, Spaghetti.Callback callback, TextView textView, Button button, Button button2, Button button3, Button button4, Button button5, Button button6, boolean z, AccessibilityManager accessibilityManager, LottieAnimationView lottieAnimationView, TextView textView2, int i, int i2, VibratorHelper vibratorHelper, View view2, MSDLPlayer mSDLPlayer, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = promptViewModel;
                this.$backgroundView = view;
                this.$legacyCallback = callback;
                this.$indicatorMessageView = textView;
                this.$confirmationButton = button;
                this.$retryButton = button2;
                this.$negativeButton = button3;
                this.$cancelButton = button4;
                this.$credentialFallbackButton = button5;
                this.$fallbackButton = button6;
                this.$isSub = z;
                this.$accessibilityManager = accessibilityManager;
                this.$iconView = lottieAnimationView;
                this.$subtitleView = textView2;
                this.$textColorError = i;
                this.$textColorHint = i2;
                this.$vibratorHelper = vibratorHelper;
                this.$view = view2;
                this.$msdlPlayer = mSDLPlayer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass9 anonymousClass9 = new AnonymousClass9(this.$viewModel, this.$backgroundView, this.$legacyCallback, this.$indicatorMessageView, this.$confirmationButton, this.$retryButton, this.$negativeButton, this.$cancelButton, this.$credentialFallbackButton, this.$fallbackButton, this.$isSub, this.$accessibilityManager, this.$iconView, this.$subtitleView, this.$textColorError, this.$textColorHint, this.$vibratorHelper, this.$view, this.$msdlPlayer, continuation);
                anonymousClass9.L$0 = obj;
                return anonymousClass9;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass9) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C00901(this.$viewModel, this.$backgroundView, this.$legacyCallback, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$viewModel, this.$legacyCallback, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$indicatorMessageView, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$viewModel, this.$confirmationButton, this.$retryButton, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$viewModel, this.$negativeButton, this.$cancelButton, this.$credentialFallbackButton, this.$fallbackButton, this.$isSub, this.$legacyCallback, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(this.$viewModel, this.$accessibilityManager, this.$iconView, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(this.$viewModel, this.$accessibilityManager, this.$iconView, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass8(this.$viewModel, this.$subtitleView, this.$backgroundView, this.$legacyCallback, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C00989(this.$viewModel, this.$indicatorMessageView, this.$textColorError, this.$textColorHint, this.$accessibilityManager, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass10(this.$viewModel, this.$vibratorHelper, this.$view, this.$msdlPlayer, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass11(this.$viewModel, this.$legacyCallback, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PromptViewModel promptViewModel, boolean z, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view, LinearLayout linearLayout, Spaghetti.Callback callback, Button button, Button button2, Button button3, Button button4, Button button5, Spaghetti spaghetti, Ref$BooleanRef ref$BooleanRef, Animator.AnimatorListener animatorListener, boolean z2, LottieAnimationView lottieAnimationView, View view2, TextView textView5, Button button6, AccessibilityManager accessibilityManager, int i, int i2, VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = promptViewModel;
            this.$isSub = z;
            this.$logoView = imageView;
            this.$logoDescriptionView = textView;
            this.$titleView = textView2;
            this.$subtitleView = textView3;
            this.$descriptionView = textView4;
            this.$view = view;
            this.$customizedViewContainer = linearLayout;
            this.$legacyCallback = callback;
            this.$cancelButton = button;
            this.$credentialFallbackButton = button2;
            this.$fallbackButton = button3;
            this.$confirmationButton = button4;
            this.$retryButton = button5;
            this.$adapter = spaghetti;
            this.$boundSize = ref$BooleanRef;
            this.$jankListener = animatorListener;
            this.$isPassword = z2;
            this.$iconView = lottieAnimationView;
            this.$backgroundView = view2;
            this.$indicatorMessageView = textView5;
            this.$negativeButton = button6;
            this.$accessibilityManager = accessibilityManager;
            this.$textColorError = i;
            this.$textColorHint = i2;
            this.$vibratorHelper = vibratorHelper;
            this.$msdlPlayer = mSDLPlayer;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$isSub, this.$logoView, this.$logoDescriptionView, this.$titleView, this.$subtitleView, this.$descriptionView, this.$view, this.$customizedViewContainer, this.$legacyCallback, this.$cancelButton, this.$credentialFallbackButton, this.$fallbackButton, this.$confirmationButton, this.$retryButton, this.$adapter, this.$boundSize, this.$jankListener, this.$isPassword, this.$iconView, this.$backgroundView, this.$indicatorMessageView, this.$negativeButton, this.$accessibilityManager, this.$textColorError, this.$textColorHint, this.$vibratorHelper, this.$msdlPlayer, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:72:0x0496, code lost:
        
            if (androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle(r1, r3, r16, r38) == r2) goto L73;
         */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0128  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x012a  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x016a A[PHI: r3 r4 r5 r10 r12 r13
  0x016a: PHI (r3v15 java.util.List<java.lang.Integer>) = (r3v12 java.util.List<java.lang.Integer>), (r3v18 java.util.List<java.lang.Integer>) binds: [B:28:0x0166, B:12:0x00db] A[DONT_GENERATE, DONT_INLINE]
  0x016a: PHI (r4v1 java.util.List<java.lang.Integer>) = (r4v0 java.util.List<java.lang.Integer>), (r4v4 java.util.List<java.lang.Integer>) binds: [B:28:0x0166, B:12:0x00db] A[DONT_GENERATE, DONT_INLINE]
  0x016a: PHI (r5v1 java.util.List<java.lang.Integer>) = (r5v0 java.util.List<java.lang.Integer>), (r5v4 java.util.List<java.lang.Integer>) binds: [B:28:0x0166, B:12:0x00db] A[DONT_GENERATE, DONT_INLINE]
  0x016a: PHI (r10v2 java.util.List<java.lang.Integer>) = (r10v1 java.util.List<java.lang.Integer>), (r10v5 java.util.List<java.lang.Integer>) binds: [B:28:0x0166, B:12:0x00db] A[DONT_GENERATE, DONT_INLINE]
  0x016a: PHI (r12v2 com.android.systemui.biometrics.shared.model.BiometricModalities) = 
  (r12v1 com.android.systemui.biometrics.shared.model.BiometricModalities)
  (r12v5 com.android.systemui.biometrics.shared.model.BiometricModalities)
 binds: [B:28:0x0166, B:12:0x00db] A[DONT_GENERATE, DONT_INLINE]
  0x016a: PHI (r13v3 java.lang.Object) = (r13v2 java.lang.Object), (r13v6 java.lang.Object) binds: [B:28:0x0166, B:12:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0170  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0193  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x01cb  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0213 A[PHI: r3 r4 r5 r9 r10 r12 r13 r14 r18
  0x0213: PHI (r3v23 android.widget.TextView) = (r3v20 android.widget.TextView), (r3v26 android.widget.TextView) binds: [B:43:0x020f, B:10:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x0213: PHI (r4v8 kotlin.Pair) = (r4v5 kotlin.Pair), (r4v11 kotlin.Pair) binds: [B:43:0x020f, B:10:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x0213: PHI (r5v8 java.util.List<java.lang.Integer>) = (r5v5 java.util.List<java.lang.Integer>), (r5v11 java.util.List<java.lang.Integer>) binds: [B:43:0x020f, B:10:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x0213: PHI (r9v9 com.android.systemui.biometrics.shared.model.BiometricModalities) = 
  (r9v7 com.android.systemui.biometrics.shared.model.BiometricModalities)
  (r9v11 com.android.systemui.biometrics.shared.model.BiometricModalities)
 binds: [B:43:0x020f, B:10:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x0213: PHI (r10v9 java.util.List<java.lang.Integer>) = (r10v6 java.util.List<java.lang.Integer>), (r10v11 java.util.List<java.lang.Integer>) binds: [B:43:0x020f, B:10:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x0213: PHI (r12v9 java.util.List<java.lang.Integer>) = (r12v6 java.util.List<java.lang.Integer>), (r12v11 java.util.List<java.lang.Integer>) binds: [B:43:0x020f, B:10:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x0213: PHI (r13v10 java.util.List<java.lang.Integer>) = (r13v7 java.util.List<java.lang.Integer>), (r13v13 java.util.List<java.lang.Integer>) binds: [B:43:0x020f, B:10:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x0213: PHI (r14v18 java.lang.Object) = (r14v14 java.lang.Object), (r14v25 java.lang.Object) binds: [B:43:0x020f, B:10:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x0213: PHI (r18v5 char) = (r18v3 char), (r18v6 char) binds: [B:43:0x020f, B:10:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x024e  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0267  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0271  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x02a1  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x02c9  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0320 A[PHI: r4 r5 r9 r10 r13 r15 r18 r26
  0x0320: PHI (r4v16 java.util.List<java.lang.Integer>) = (r4v12 java.util.List<java.lang.Integer>), (r4v31 java.util.List<java.lang.Integer>) binds: [B:62:0x02c7, B:67:0x0305] A[DONT_GENERATE, DONT_INLINE]
  0x0320: PHI (r5v16 com.android.systemui.biometrics.shared.model.BiometricModalities) = 
  (r5v12 com.android.systemui.biometrics.shared.model.BiometricModalities)
  (r5v24 com.android.systemui.biometrics.shared.model.BiometricModalities)
 binds: [B:62:0x02c7, B:67:0x0305] A[DONT_GENERATE, DONT_INLINE]
  0x0320: PHI (r9v14 java.util.List<java.lang.Integer>) = (r9v12 java.util.List<java.lang.Integer>), (r9v17 java.util.List<java.lang.Integer>) binds: [B:62:0x02c7, B:67:0x0305] A[DONT_GENERATE, DONT_INLINE]
  0x0320: PHI (r10v16 java.util.List<java.lang.Integer>) = (r10v13 java.util.List<java.lang.Integer>), (r10v17 java.util.List<java.lang.Integer>) binds: [B:62:0x02c7, B:67:0x0305] A[DONT_GENERATE, DONT_INLINE]
  0x0320: PHI (r13v18 kotlin.Pair) = (r13v14 kotlin.Pair), (r13v19 kotlin.Pair) binds: [B:62:0x02c7, B:67:0x0305] A[DONT_GENERATE, DONT_INLINE]
  0x0320: PHI (r15v23 java.util.List<java.lang.Integer>) = (r15v21 java.util.List<java.lang.Integer>), (r15v24 java.util.List<java.lang.Integer>) binds: [B:62:0x02c7, B:67:0x0305] A[DONT_GENERATE, DONT_INLINE]
  0x0320: PHI (r18v9 char) = (r18v7 char), (r18v12 char) binds: [B:62:0x02c7, B:67:0x0305] A[DONT_GENERATE, DONT_INLINE]
  0x0320: PHI (r26v3 char) = (r26v1 char), (r26v6 char) binds: [B:62:0x02c7, B:67:0x0305] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0396  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r39) {
            /*
                Method dump skipped, instructions count: 1200
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.binder.BiometricViewBinder.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public static final Spaghetti bind(final View view, PromptViewModel promptViewModel, Animator.AnimatorListener animatorListener, View view2, Spaghetti.Callback callback, CoroutineScope coroutineScope, VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, boolean z, boolean z2, boolean z3, OplusBiometricViewCreateFactoryEx oplusBiometricViewCreateFactoryEx, PromptFallbackViewModel.Factory factory) throws Resources.NotFoundException {
        Object systemService = view.getContext().getSystemService((Class<Object>) AccessibilityManager.class);
        systemService.getClass();
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        int color = view.getResources().getColor(R.color.biometric_dialog_error, view.getContext().getTheme());
        TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(R.style.TextAppearance_AuthCredential_Indicator, new int[]{android.R.attr.textColor});
        int color2 = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        ImageView imageView = (ImageView) view.requireViewById(R.id.logo);
        TextView textView = (TextView) view.requireViewById(R.id.logo_description);
        TextView textView2 = (TextView) view.requireViewById(R.id.title);
        TextView textView3 = (TextView) view.requireViewById(R.id.subtitle);
        TextView textView4 = (TextView) view.requireViewById(R.id.description);
        LinearLayout linearLayout = (LinearLayout) view.requireViewById(R.id.customized_view_container);
        textView2.setSelected((accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) ? false : true);
        textView3.setSelected((accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) ? false : true);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) view.requireViewById(R.id.biometric_icon);
        TextView textView5 = (TextView) view.requireViewById(R.id.indicator);
        Button button = (Button) view.requireViewById(R.id.button_negative);
        Button button2 = (Button) view.requireViewById(R.id.button_cancel);
        Button button3 = z2 ? (Button) view.requireViewById(R.id.button_use_pattern) : (Button) view.requireViewById(R.id.button_use_credential);
        button3.getClass();
        Button button4 = (Button) view.requireViewById(R.id.button_fallback);
        Button button5 = (Button) view.requireViewById(R.id.button_confirm);
        Button button6 = (Button) view.requireViewById(R.id.button_try_again);
        FrameLayout frameLayout = (FrameLayout) view.requireViewById(R.id.fallback_view);
        frameLayout.removeAllViews();
        oplusBiometricViewCreateFactoryEx.createBiometricFallbackView(LayoutInflater.from(view.getContext()), frameLayout, promptViewModel, callback);
        ViewCompat.setAccessibilityDelegate(button2, new AccessibilityDelegateCompat() { // from class: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$cancelDelegate$1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view3, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view3, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, view.getContext().getString(R.string.biometric_dialog_cancel_authentication)));
            }
        });
        Spaghetti spaghetti = new Spaghetti(view, promptViewModel, view.getContext().getApplicationContext(), coroutineScope);
        RepeatWhenAttachedKt.repeatWhenAttached$default(view, null, new AnonymousClass1(promptViewModel, z, imageView, textView, textView2, textView3, textView4, view, linearLayout, callback, button2, button3, button4, button5, button6, spaghetti, new Ref$BooleanRef(), animatorListener, z3, lottieAnimationView, view2, textView5, button, accessibilityManager, color, color2, vibratorHelper, mSDLPlayer, null), 3);
        return spaghetti;
    }
}
