package com.oplus.systemui.subdisplay.biometrics.ui.binder;

import android.animation.Animator;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.biometrics.ui.viewmodel.SubCredentialViewAnimatorStyle;
import com.android.systemui.biometrics.ui.viewmodel.VerifiedResult;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.coui.appcompat.lockview.COUILockPatternView;
import com.oplus.systemui.subdisplay.biometrics.ui.OplusSubCredentialPatternView;
import com.oplus.systemui.subdisplay.security.AutoConfigTextView;
import com.oplus.systemui.subdisplay.security.SubAnimationUtils;
import com.oplus.systemui.subdisplay.security.SubCOUILockPatternView;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubCredentialPatternViewBinder {
    public static final OplusSubCredentialPatternViewBinder INSTANCE = new OplusSubCredentialPatternViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnPatternDetectedListener implements SubCOUILockPatternView.OnPatternListener {
        private final Function1 onDetected;

        public OnPatternDetectedListener(Function1 function1) {
            this.onDetected = function1;
        }

        @Override // com.oplus.systemui.subdisplay.security.SubCOUILockPatternView.OnPatternListener
        public void onPatternCellAdded(List<SubCOUILockPatternView.Cell> list) {
        }

        @Override // com.oplus.systemui.subdisplay.security.SubCOUILockPatternView.OnPatternListener
        public void onPatternDetected(List<SubCOUILockPatternView.Cell> list) {
            this.onDetected.invoke(list);
        }

        @Override // com.oplus.systemui.subdisplay.security.SubCOUILockPatternView.OnPatternListener
        public final void onPatternStart() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPatternViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ Runnable $cancelPatternRunnable;
        final /* synthetic */ AutoConfigTextView $cancelView;
        final /* synthetic */ CredentialView.Host $host;
        final /* synthetic */ RelativeLayout $keyguardContainView;
        final /* synthetic */ SubCOUILockPatternView $lockPatternView;
        final /* synthetic */ Ref$LongRef $timeOut;
        final /* synthetic */ AutoConfigTextView $titleView;
        final /* synthetic */ CredentialViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPatternViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C09881 extends SuspendLambda implements Function2 {
            final /* synthetic */ Runnable $cancelPatternRunnable;
            final /* synthetic */ AutoConfigTextView $cancelView;
            final /* synthetic */ CredentialView.Host $host;
            final /* synthetic */ RelativeLayout $keyguardContainView;
            final /* synthetic */ SubCOUILockPatternView $lockPatternView;
            final /* synthetic */ Ref$LongRef $timeOut;
            final /* synthetic */ AutoConfigTextView $titleView;
            final /* synthetic */ CredentialViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPatternViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C09891 extends SuspendLambda implements Function2 {
                final /* synthetic */ Runnable $cancelPatternRunnable;
                final /* synthetic */ AutoConfigTextView $cancelView;
                final /* synthetic */ CredentialView.Host $host;
                final /* synthetic */ SubCOUILockPatternView $lockPatternView;
                final /* synthetic */ CredentialViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPatternViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C09901 implements FlowCollector {
                    public /* synthetic */ Object $$this$launch;
                    public /* synthetic */ Runnable $cancelPatternRunnable;
                    public /* synthetic */ AutoConfigTextView $cancelView;
                    public /* synthetic */ Object $host;
                    public /* synthetic */ SubCOUILockPatternView $lockPatternView;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object $viewModel;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPatternViewBinder$bind$1$1$1$1$2, reason: invalid class name */
                    public final class AnonymousClass2 implements View.OnClickListener {
                        public /* synthetic */ CredentialView.Host $host;

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ((AuthContainerView) this.$host).onCredentialAborted();
                        }
                    }

                    public /* synthetic */ C09901(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                CredentialHeaderViewModel credentialHeaderViewModel = (CredentialHeaderViewModel) obj;
                                SubCOUILockPatternView subCOUILockPatternView = this.$lockPatternView;
                                if (subCOUILockPatternView != null) {
                                    CredentialViewModel credentialViewModel = (CredentialViewModel) this.$viewModel;
                                    Runnable runnable = this.$cancelPatternRunnable;
                                    CoroutineScope coroutineScope = (CoroutineScope) this.$$this$launch;
                                    OplusSubCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0 oplusSubCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0 = new OplusSubCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0();
                                    oplusSubCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$0 = credentialViewModel;
                                    oplusSubCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$1 = subCOUILockPatternView;
                                    oplusSubCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$2 = runnable;
                                    oplusSubCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$3 = coroutineScope;
                                    oplusSubCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$4 = credentialHeaderViewModel;
                                    VarHandle.storeStoreFence();
                                    subCOUILockPatternView.setOnPatternListener(new OnPatternDetectedListener(oplusSubCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0));
                                }
                                AutoConfigTextView autoConfigTextView = this.$cancelView;
                                if (autoConfigTextView != null) {
                                    CredentialView.Host host = (CredentialView.Host) this.$host;
                                    AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                                    anonymousClass2.$host = host;
                                    VarHandle.storeStoreFence();
                                    autoConfigTextView.setOnClickListener(anonymousClass2);
                                }
                                break;
                            default:
                                Long l = (Long) obj;
                                if (l != null) {
                                    Ref$LongRef ref$LongRef = (Ref$LongRef) this.$viewModel;
                                    SubCOUILockPatternView subCOUILockPatternView2 = this.$lockPatternView;
                                    Runnable runnable2 = this.$cancelPatternRunnable;
                                    RelativeLayout relativeLayout = (RelativeLayout) this.$$this$launch;
                                    AutoConfigTextView autoConfigTextView2 = this.$cancelView;
                                    AutoConfigTextView autoConfigTextView3 = (AutoConfigTextView) this.$host;
                                    long jLongValue = l.longValue();
                                    if (jLongValue > 0 && ref$LongRef.element == 0) {
                                        if (subCOUILockPatternView2 != null) {
                                            subCOUILockPatternView2.setEnabled(false);
                                        }
                                        if (subCOUILockPatternView2 != null) {
                                            Boxing.boxBoolean(subCOUILockPatternView2.post(runnable2));
                                        }
                                        OplusSubCredentialPatternViewBinder.INSTANCE.getClass();
                                        if (relativeLayout != null && subCOUILockPatternView2 != null && autoConfigTextView2 != null && autoConfigTextView3 != null) {
                                            Animator animatorKeyguardPatternViewExitAnim = SubAnimationUtils.keyguardPatternViewExitAnim(false, relativeLayout, subCOUILockPatternView2, autoConfigTextView2, autoConfigTextView3);
                                            animatorKeyguardPatternViewExitAnim.addListener(new OplusSubCredentialPatternViewBinder$subAnimationExitInNormal$1$1$1$1$1$1(null));
                                            animatorKeyguardPatternViewExitAnim.start();
                                        }
                                    } else if (ref$LongRef.element > 0 && jLongValue == 0) {
                                        if (subCOUILockPatternView2 != null) {
                                            subCOUILockPatternView2.setEnabled(true);
                                        }
                                        OplusSubCredentialPatternViewBinder.access$subAnimationEnterInNormal(OplusSubCredentialPatternViewBinder.INSTANCE, relativeLayout, subCOUILockPatternView2, autoConfigTextView2, autoConfigTextView3, null);
                                    }
                                    ref$LongRef.element = jLongValue;
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C09891(CredentialViewModel credentialViewModel, SubCOUILockPatternView subCOUILockPatternView, AutoConfigTextView autoConfigTextView, Runnable runnable, CredentialView.Host host, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$lockPatternView = subCOUILockPatternView;
                    this.$cancelView = autoConfigTextView;
                    this.$cancelPatternRunnable = runnable;
                    this.$host = host;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C09891 c09891 = new C09891(this.$viewModel, this.$lockPatternView, this.$cancelView, this.$cancelPatternRunnable, this.$host, continuation);
                    c09891.L$0 = obj;
                    return c09891;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C09891) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow header = this.$viewModel.getHeader();
                        SubCOUILockPatternView subCOUILockPatternView = this.$lockPatternView;
                        AutoConfigTextView autoConfigTextView = this.$cancelView;
                        CredentialViewModel credentialViewModel = this.$viewModel;
                        Runnable runnable = this.$cancelPatternRunnable;
                        CredentialView.Host host = this.$host;
                        C09901 c09901 = new C09901(0);
                        c09901.$lockPatternView = subCOUILockPatternView;
                        c09901.$cancelView = autoConfigTextView;
                        c09901.$viewModel = credentialViewModel;
                        c09901.$cancelPatternRunnable = runnable;
                        c09901.$$this$launch = coroutineScope;
                        c09901.$host = host;
                        VarHandle.storeStoreFence();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.label = 1;
                        if (header.collect(c09901, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPatternViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ SubCOUILockPatternView $lockPatternView;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPatternViewBinder$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                public final class C09911 implements FlowCollector {
                    public /* synthetic */ SubCOUILockPatternView $lockPatternView;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        SubCOUILockPatternView subCOUILockPatternView = this.$lockPatternView;
                        if (subCOUILockPatternView != null) {
                            subCOUILockPatternView.setInStealthMode(zBooleanValue);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(CredentialViewModel credentialViewModel, SubCOUILockPatternView subCOUILockPatternView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$lockPatternView = subCOUILockPatternView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$lockPatternView, continuation);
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
                        Flow stealthMode = this.$viewModel.getStealthMode();
                        SubCOUILockPatternView subCOUILockPatternView = this.$lockPatternView;
                        C09911 c09911 = new C09911();
                        c09911.$lockPatternView = subCOUILockPatternView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stealthMode.collect(c09911, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPatternViewBinder$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ Runnable $cancelPatternRunnable;
                final /* synthetic */ CredentialView.Host $host;
                final /* synthetic */ SubCOUILockPatternView $lockPatternView;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPatternViewBinder$bind$1$1$3$1, reason: invalid class name and collision with other inner class name */
                public final class C09921 implements FlowCollector {
                    public /* synthetic */ Runnable $cancelPatternRunnable;
                    public /* synthetic */ CredentialView.Host $host;
                    public /* synthetic */ SubCOUILockPatternView $lockPatternView;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        VerifiedResult verifiedResult = (VerifiedResult) obj;
                        SubCOUILockPatternView subCOUILockPatternView = this.$lockPatternView;
                        boolean z = verifiedResult.getAttestation() != null;
                        if (subCOUILockPatternView != null) {
                            subCOUILockPatternView.setEnabled(!z);
                        }
                        if (z) {
                            if (subCOUILockPatternView != null) {
                                subCOUILockPatternView.setDisplayMode(COUILockPatternView.DisplayMode.Correct);
                            }
                            CredentialView.Host host = this.$host;
                            byte[] attestation = verifiedResult.getAttestation();
                            attestation.getClass();
                            ((AuthContainerView) host).onCredentialMatched(attestation, true);
                        } else if (Intrinsics.areEqual(verifiedResult.getResult(), "Error")) {
                            if (subCOUILockPatternView != null) {
                                subCOUILockPatternView.setTactileFeedbackEnabled(false);
                            }
                            OplusSubCredentialPatternViewBinder oplusSubCredentialPatternViewBinder = OplusSubCredentialPatternViewBinder.INSTANCE;
                            Runnable runnable = this.$cancelPatternRunnable;
                            oplusSubCredentialPatternViewBinder.getClass();
                            if (subCOUILockPatternView != null) {
                                subCOUILockPatternView.setEnabled(true);
                            }
                            if (subCOUILockPatternView != null) {
                                subCOUILockPatternView.mInputEnabled = true;
                            }
                            if (subCOUILockPatternView != null) {
                                subCOUILockPatternView.setDisplayMode(COUILockPatternView.DisplayMode.Wrong);
                            }
                            if (subCOUILockPatternView != null) {
                                subCOUILockPatternView.postDelayed(runnable, 1200L);
                            }
                            if (subCOUILockPatternView != null) {
                                subCOUILockPatternView.setTactileFeedbackEnabled(true);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(CredentialViewModel credentialViewModel, SubCOUILockPatternView subCOUILockPatternView, CredentialView.Host host, Runnable runnable, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$lockPatternView = subCOUILockPatternView;
                    this.$host = host;
                    this.$cancelPatternRunnable = runnable;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$lockPatternView, this.$host, this.$cancelPatternRunnable, continuation);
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
                        Flow verifiedResult = this.$viewModel.getVerifiedResult();
                        SubCOUILockPatternView subCOUILockPatternView = this.$lockPatternView;
                        CredentialView.Host host = this.$host;
                        Runnable runnable = this.$cancelPatternRunnable;
                        C09921 c09921 = new C09921();
                        c09921.$lockPatternView = subCOUILockPatternView;
                        c09921.$host = host;
                        c09921.$cancelPatternRunnable = runnable;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (verifiedResult.collect(c09921, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPatternViewBinder$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ Runnable $cancelPatternRunnable;
                final /* synthetic */ AutoConfigTextView $cancelView;
                final /* synthetic */ RelativeLayout $keyguardContainView;
                final /* synthetic */ SubCOUILockPatternView $lockPatternView;
                final /* synthetic */ Ref$LongRef $timeOut;
                final /* synthetic */ AutoConfigTextView $titleView;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(CredentialViewModel credentialViewModel, Ref$LongRef ref$LongRef, SubCOUILockPatternView subCOUILockPatternView, Runnable runnable, RelativeLayout relativeLayout, AutoConfigTextView autoConfigTextView, AutoConfigTextView autoConfigTextView2, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$timeOut = ref$LongRef;
                    this.$lockPatternView = subCOUILockPatternView;
                    this.$cancelPatternRunnable = runnable;
                    this.$keyguardContainView = relativeLayout;
                    this.$titleView = autoConfigTextView;
                    this.$cancelView = autoConfigTextView2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$timeOut, this.$lockPatternView, this.$cancelPatternRunnable, this.$keyguardContainView, this.$titleView, this.$cancelView, continuation);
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
                        Flow timeOut = this.$viewModel.getTimeOut();
                        Ref$LongRef ref$LongRef = this.$timeOut;
                        SubCOUILockPatternView subCOUILockPatternView = this.$lockPatternView;
                        Runnable runnable = this.$cancelPatternRunnable;
                        RelativeLayout relativeLayout = this.$keyguardContainView;
                        AutoConfigTextView autoConfigTextView = this.$titleView;
                        AutoConfigTextView autoConfigTextView2 = this.$cancelView;
                        C09891.C09901 c09901 = new C09891.C09901(i2);
                        c09901.$viewModel = ref$LongRef;
                        c09901.$lockPatternView = subCOUILockPatternView;
                        c09901.$cancelPatternRunnable = runnable;
                        c09901.$$this$launch = relativeLayout;
                        c09901.$cancelView = autoConfigTextView;
                        c09901.$host = autoConfigTextView2;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (timeOut.collect(c09901, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPatternViewBinder$bind$1$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ AutoConfigTextView $cancelView;
                final /* synthetic */ RelativeLayout $keyguardContainView;
                final /* synthetic */ SubCOUILockPatternView $lockPatternView;
                final /* synthetic */ AutoConfigTextView $titleView;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPatternViewBinder$bind$1$1$5$1, reason: invalid class name and collision with other inner class name */
                public final class C09931 implements FlowCollector {
                    public /* synthetic */ AutoConfigTextView $cancelView;
                    public /* synthetic */ RelativeLayout $keyguardContainView;
                    public /* synthetic */ SubCOUILockPatternView $lockPatternView;
                    public /* synthetic */ AutoConfigTextView $titleView;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        SubCredentialViewAnimatorStyle subCredentialViewAnimatorStyle = (SubCredentialViewAnimatorStyle) obj;
                        if (!subCredentialViewAnimatorStyle.getLockout()) {
                            if (subCredentialViewAnimatorStyle.getEnter()) {
                                OplusSubCredentialPatternViewBinder.access$subAnimationEnterInNormal(OplusSubCredentialPatternViewBinder.INSTANCE, this.$keyguardContainView, this.$lockPatternView, this.$titleView, this.$cancelView, subCredentialViewAnimatorStyle.getRunnable());
                            } else {
                                OplusSubCredentialPatternViewBinder oplusSubCredentialPatternViewBinder = OplusSubCredentialPatternViewBinder.INSTANCE;
                                boolean authSucceeded = subCredentialViewAnimatorStyle.getAuthSucceeded();
                                RelativeLayout relativeLayout = this.$keyguardContainView;
                                SubCOUILockPatternView subCOUILockPatternView = this.$lockPatternView;
                                AutoConfigTextView autoConfigTextView = this.$titleView;
                                AutoConfigTextView autoConfigTextView2 = this.$cancelView;
                                Runnable runnable = subCredentialViewAnimatorStyle.getRunnable();
                                oplusSubCredentialPatternViewBinder.getClass();
                                if (relativeLayout != null && subCOUILockPatternView != null && autoConfigTextView != null && autoConfigTextView2 != null) {
                                    Animator animatorKeyguardPatternViewExitAnim = SubAnimationUtils.keyguardPatternViewExitAnim(authSucceeded, relativeLayout, subCOUILockPatternView, autoConfigTextView, autoConfigTextView2);
                                    animatorKeyguardPatternViewExitAnim.addListener(new OplusSubCredentialPatternViewBinder$subAnimationExitInNormal$1$1$1$1$1$1(runnable));
                                    animatorKeyguardPatternViewExitAnim.start();
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(CredentialViewModel credentialViewModel, RelativeLayout relativeLayout, SubCOUILockPatternView subCOUILockPatternView, AutoConfigTextView autoConfigTextView, AutoConfigTextView autoConfigTextView2, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$keyguardContainView = relativeLayout;
                    this.$lockPatternView = subCOUILockPatternView;
                    this.$titleView = autoConfigTextView;
                    this.$cancelView = autoConfigTextView2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.$keyguardContainView, this.$lockPatternView, this.$titleView, this.$cancelView, continuation);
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
                        Flow subCredentialViewAnimateStyle = this.$viewModel.getSubCredentialViewAnimateStyle();
                        RelativeLayout relativeLayout = this.$keyguardContainView;
                        SubCOUILockPatternView subCOUILockPatternView = this.$lockPatternView;
                        AutoConfigTextView autoConfigTextView = this.$titleView;
                        AutoConfigTextView autoConfigTextView2 = this.$cancelView;
                        C09931 c09931 = new C09931();
                        c09931.$keyguardContainView = relativeLayout;
                        c09931.$lockPatternView = subCOUILockPatternView;
                        c09931.$titleView = autoConfigTextView;
                        c09931.$cancelView = autoConfigTextView2;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (subCredentialViewAnimateStyle.collect(c09931, this) == coroutine_suspended) {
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
            public C09881(CredentialViewModel credentialViewModel, SubCOUILockPatternView subCOUILockPatternView, AutoConfigTextView autoConfigTextView, Runnable runnable, CredentialView.Host host, Ref$LongRef ref$LongRef, RelativeLayout relativeLayout, AutoConfigTextView autoConfigTextView2, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = credentialViewModel;
                this.$lockPatternView = subCOUILockPatternView;
                this.$cancelView = autoConfigTextView;
                this.$cancelPatternRunnable = runnable;
                this.$host = host;
                this.$timeOut = ref$LongRef;
                this.$keyguardContainView = relativeLayout;
                this.$titleView = autoConfigTextView2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C09881 c09881 = new C09881(this.$viewModel, this.$lockPatternView, this.$cancelView, this.$cancelPatternRunnable, this.$host, this.$timeOut, this.$keyguardContainView, this.$titleView, continuation);
                c09881.L$0 = obj;
                return c09881;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C09881) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, null, null, new C09891(this.$viewModel, this.$lockPatternView, this.$cancelView, this.$cancelPatternRunnable, this.$host, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$viewModel, this.$lockPatternView, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.$lockPatternView, this.$host, this.$cancelPatternRunnable, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$viewModel, this.$timeOut, this.$lockPatternView, this.$cancelPatternRunnable, this.$keyguardContainView, this.$titleView, this.$cancelView, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.$viewModel, this.$keyguardContainView, this.$lockPatternView, this.$titleView, this.$cancelView, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CredentialViewModel credentialViewModel, SubCOUILockPatternView subCOUILockPatternView, AutoConfigTextView autoConfigTextView, Runnable runnable, CredentialView.Host host, Ref$LongRef ref$LongRef, RelativeLayout relativeLayout, AutoConfigTextView autoConfigTextView2, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = credentialViewModel;
            this.$lockPatternView = subCOUILockPatternView;
            this.$cancelView = autoConfigTextView;
            this.$cancelPatternRunnable = runnable;
            this.$host = host;
            this.$timeOut = ref$LongRef;
            this.$keyguardContainView = relativeLayout;
            this.$titleView = autoConfigTextView2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$lockPatternView, this.$cancelView, this.$cancelPatternRunnable, this.$host, this.$timeOut, this.$keyguardContainView, this.$titleView, (Continuation) obj3);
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
                C09881 c09881 = new C09881(this.$viewModel, this.$lockPatternView, this.$cancelView, this.$cancelPatternRunnable, this.$host, this.$timeOut, this.$keyguardContainView, this.$titleView, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c09881, this) == coroutine_suspended) {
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

    public static final void access$subAnimationEnterInNormal(OplusSubCredentialPatternViewBinder oplusSubCredentialPatternViewBinder, RelativeLayout relativeLayout, SubCOUILockPatternView subCOUILockPatternView, TextView textView, AutoConfigTextView autoConfigTextView, Runnable runnable) {
        oplusSubCredentialPatternViewBinder.getClass();
        if (subCOUILockPatternView != null) {
            subCOUILockPatternView.setEnabled(true);
        }
        if (subCOUILockPatternView != null) {
            subCOUILockPatternView.mInputEnabled = true;
        }
        if (relativeLayout == null || subCOUILockPatternView == null || textView == null || autoConfigTextView == null) {
            return;
        }
        OplusSubCredentialPatternViewBinder$$ExternalSyntheticLambda0 oplusSubCredentialPatternViewBinder$$ExternalSyntheticLambda0 = new OplusSubCredentialPatternViewBinder$$ExternalSyntheticLambda0();
        oplusSubCredentialPatternViewBinder$$ExternalSyntheticLambda0.f$0 = runnable;
        VarHandle.storeStoreFence();
        SubAnimationUtils.keyguardPatternViewEnterAnim(relativeLayout, subCOUILockPatternView, textView, autoConfigTextView, oplusSubCredentialPatternViewBinder$$ExternalSyntheticLambda0).start();
    }

    public final void bind(OplusSubCredentialPatternView oplusSubCredentialPatternView, CredentialView.Host host, CredentialViewModel credentialViewModel) {
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        SubCOUILockPatternView subCOUILockPatternView = (SubCOUILockPatternView) oplusSubCredentialPatternView.findViewById(R.id.biometric_lockPattern);
        AutoConfigTextView autoConfigTextView = (AutoConfigTextView) oplusSubCredentialPatternView.findViewById(R.id.cancel);
        RelativeLayout relativeLayout = (RelativeLayout) oplusSubCredentialPatternView.findViewById(R.id.keyguard_contain_view);
        AutoConfigTextView autoConfigTextView2 = (AutoConfigTextView) oplusSubCredentialPatternView.findViewById(R.id.sub_auth_title);
        OplusSubCredentialPatternViewBinder$bind$cancelPatternRunnable$1 oplusSubCredentialPatternViewBinder$bind$cancelPatternRunnable$1 = new OplusSubCredentialPatternViewBinder$bind$cancelPatternRunnable$1();
        oplusSubCredentialPatternViewBinder$bind$cancelPatternRunnable$1.$lockPatternView = subCOUILockPatternView;
        VarHandle.storeStoreFence();
        RepeatWhenAttachedKt.repeatWhenAttached$default(oplusSubCredentialPatternView, null, new AnonymousClass1(credentialViewModel, subCOUILockPatternView, autoConfigTextView, oplusSubCredentialPatternViewBinder$bind$cancelPatternRunnable$1, host, ref$LongRef, relativeLayout, autoConfigTextView2, null), 3);
    }
}
