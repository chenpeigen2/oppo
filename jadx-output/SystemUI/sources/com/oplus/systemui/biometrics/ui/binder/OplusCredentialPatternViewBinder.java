package com.oplus.systemui.biometrics.ui.binder;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.biometrics.ui.viewmodel.VerifiedResult;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.coui.appcompat.lockview.COUILockPatternView;
import com.oplus.keyguard.security.view.helper.OplusKeyguardPatternViewHelper;
import com.oplus.systemui.biometrics.ui.OplusCredentialPatternView;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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
public final class OplusCredentialPatternViewBinder {
    public static final OplusCredentialPatternViewBinder INSTANCE = new OplusCredentialPatternViewBinder();
    private static final Runnable cancelPatternRunnable = OplusCredentialPatternViewBinder$cancelPatternRunnable$1.INSTANCE;
    private static COUILockPatternView lockPatternView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPatternViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ CredentialView.Host $host;
        final /* synthetic */ Ref$LongRef $timeOut;
        final /* synthetic */ CredentialViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPatternViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C06911 extends SuspendLambda implements Function2 {
            final /* synthetic */ CredentialView.Host $host;
            final /* synthetic */ Ref$LongRef $timeOut;
            final /* synthetic */ CredentialViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPatternViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C06921 extends SuspendLambda implements Function2 {
                final /* synthetic */ CredentialViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPatternViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C06931 implements FlowCollector {
                    public /* synthetic */ CoroutineScope $$this$launch;
                    public /* synthetic */ CredentialViewModel $viewModel;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        CredentialHeaderViewModel credentialHeaderViewModel = (CredentialHeaderViewModel) obj;
                        COUILockPatternView cOUILockPatternView = OplusCredentialPatternViewBinder.lockPatternView;
                        if (cOUILockPatternView != null) {
                            CoroutineScope coroutineScope = this.$$this$launch;
                            CredentialViewModel credentialViewModel = this.$viewModel;
                            OplusCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0 oplusCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0 = new OplusCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0();
                            oplusCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$0 = coroutineScope;
                            oplusCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$1 = credentialViewModel;
                            oplusCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0.f$2 = credentialHeaderViewModel;
                            VarHandle.storeStoreFence();
                            OplusCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda1 oplusCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda1 = new OplusCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda1();
                            oplusCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda1.f$0 = credentialViewModel;
                            VarHandle.storeStoreFence();
                            cOUILockPatternView.setOnPatternListener(new OnPatternDetectedListener(oplusCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0, oplusCredentialPatternViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda1));
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C06921(CredentialViewModel credentialViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C06921 c06921 = new C06921(this.$viewModel, continuation);
                    c06921.L$0 = obj;
                    return c06921;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C06921) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow header = this.$viewModel.getHeader();
                        CredentialViewModel credentialViewModel = this.$viewModel;
                        C06931 c06931 = new C06931();
                        c06931.$$this$launch = coroutineScope;
                        c06931.$viewModel = credentialViewModel;
                        VarHandle.storeStoreFence();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.label = 1;
                        if (header.collect(c06931, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPatternViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPatternViewBinder$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                public final class C06941 implements FlowCollector {
                    public static final C06941 INSTANCE = new C06941();

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        ((Boolean) obj).booleanValue();
                        COUILockPatternView cOUILockPatternView = OplusCredentialPatternViewBinder.lockPatternView;
                        if (cOUILockPatternView != null) {
                            cOUILockPatternView.setInStealthMode(OplusKeyguardPatternViewHelper.INSTANCE.getPatternStealMode().get());
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(CredentialViewModel credentialViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, continuation);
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
                        this.label = 1;
                        if (stealthMode.collect(C06941.INSTANCE, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPatternViewBinder$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ CredentialView.Host $host;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPatternViewBinder$bind$1$1$3$1, reason: invalid class name and collision with other inner class name */
                public final class C06951 implements FlowCollector {
                    public /* synthetic */ Object $host;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C06951(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        COUILockPatternView cOUILockPatternView;
                        switch (this.$r8$classId) {
                            case 0:
                                VerifiedResult verifiedResult = (VerifiedResult) obj;
                                boolean z = verifiedResult.getAttestation() != null;
                                COUILockPatternView cOUILockPatternView2 = OplusCredentialPatternViewBinder.lockPatternView;
                                if (cOUILockPatternView2 != null) {
                                    cOUILockPatternView2.setEnabled(!z);
                                }
                                if (z) {
                                    COUILockPatternView cOUILockPatternView3 = OplusCredentialPatternViewBinder.lockPatternView;
                                    if (cOUILockPatternView3 != null) {
                                        cOUILockPatternView3.setDisplayMode(COUILockPatternView.DisplayMode.Correct);
                                    }
                                    CredentialView.Host host = (CredentialView.Host) this.$host;
                                    byte[] attestation = verifiedResult.getAttestation();
                                    attestation.getClass();
                                    ((AuthContainerView) host).onCredentialMatched(attestation, true);
                                } else if (Intrinsics.areEqual(verifiedResult.getResult(), "Error")) {
                                    COUILockPatternView cOUILockPatternView4 = OplusCredentialPatternViewBinder.lockPatternView;
                                    if (cOUILockPatternView4 != null) {
                                        cOUILockPatternView4.setTactileFeedbackEnabled(false);
                                    }
                                    OplusCredentialPatternViewBinder.access$doWrongAnim(OplusCredentialPatternViewBinder.INSTANCE);
                                    COUILockPatternView cOUILockPatternView5 = OplusCredentialPatternViewBinder.lockPatternView;
                                    if (cOUILockPatternView5 != null) {
                                        cOUILockPatternView5.setTactileFeedbackEnabled(true);
                                    }
                                }
                                break;
                            default:
                                Long l = (Long) obj;
                                if (l != null) {
                                    Ref$LongRef ref$LongRef = (Ref$LongRef) this.$host;
                                    long jLongValue = l.longValue();
                                    if (jLongValue > 0 && ref$LongRef.element == 0) {
                                        COUILockPatternView cOUILockPatternView6 = OplusCredentialPatternViewBinder.lockPatternView;
                                        if (cOUILockPatternView6 != null) {
                                            cOUILockPatternView6.setEnabled(false);
                                        }
                                        COUILockPatternView cOUILockPatternView7 = OplusCredentialPatternViewBinder.lockPatternView;
                                        if (cOUILockPatternView7 != null) {
                                            Boxing.boxBoolean(cOUILockPatternView7.post(OplusCredentialPatternViewBinder.cancelPatternRunnable));
                                        }
                                    } else if (ref$LongRef.element > 0 && jLongValue == 0 && (cOUILockPatternView = OplusCredentialPatternViewBinder.lockPatternView) != null) {
                                        cOUILockPatternView.setEnabled(true);
                                    }
                                    ref$LongRef.element = jLongValue;
                                }
                                break;
                        }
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
                        Flow verifiedResult = this.$viewModel.getVerifiedResult();
                        CredentialView.Host host = this.$host;
                        C06951 c06951 = new C06951(0);
                        c06951.$host = host;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (verifiedResult.collect(c06951, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusCredentialPatternViewBinder$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ Ref$LongRef $timeOut;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(CredentialViewModel credentialViewModel, Ref$LongRef ref$LongRef, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$timeOut = ref$LongRef;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$timeOut, continuation);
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
                        AnonymousClass3.C06951 c06951 = new AnonymousClass3.C06951(i2);
                        c06951.$host = ref$LongRef;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (timeOut.collect(c06951, this) == coroutine_suspended) {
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
            public C06911(CredentialViewModel credentialViewModel, CredentialView.Host host, Ref$LongRef ref$LongRef, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = credentialViewModel;
                this.$host = host;
                this.$timeOut = ref$LongRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C06911 c06911 = new C06911(this.$viewModel, this.$host, this.$timeOut, continuation);
                c06911.L$0 = obj;
                return c06911;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C06911) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, null, null, new C06921(this.$viewModel, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$viewModel, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.$host, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$viewModel, this.$timeOut, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CredentialViewModel credentialViewModel, CredentialView.Host host, Ref$LongRef ref$LongRef, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = credentialViewModel;
            this.$host = host;
            this.$timeOut = ref$LongRef;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$host, this.$timeOut, (Continuation) obj3);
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
                C06911 c06911 = new C06911(this.$viewModel, this.$host, this.$timeOut, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c06911, this) == coroutine_suspended) {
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

    public static final void access$clearTexts(OplusCredentialPatternViewBinder oplusCredentialPatternViewBinder) {
        oplusCredentialPatternViewBinder.getClass();
        COUILockPatternView cOUILockPatternView = lockPatternView;
        if (cOUILockPatternView != null) {
            cOUILockPatternView.clearPattern();
        }
    }

    public static final void access$doWrongAnim(OplusCredentialPatternViewBinder oplusCredentialPatternViewBinder) {
        oplusCredentialPatternViewBinder.getClass();
        COUILockPatternView cOUILockPatternView = lockPatternView;
        if (cOUILockPatternView != null) {
            cOUILockPatternView.setEnabled(true);
        }
        COUILockPatternView cOUILockPatternView2 = lockPatternView;
        if (cOUILockPatternView2 != null) {
            cOUILockPatternView2.enableInput();
        }
        COUILockPatternView cOUILockPatternView3 = lockPatternView;
        if (cOUILockPatternView3 != null) {
            cOUILockPatternView3.setDisplayMode(COUILockPatternView.DisplayMode.Wrong);
        }
        COUILockPatternView cOUILockPatternView4 = lockPatternView;
        if (cOUILockPatternView4 != null) {
            cOUILockPatternView4.postDelayed(cancelPatternRunnable, 1200L);
        }
    }

    public final void bind(OplusCredentialPatternView oplusCredentialPatternView, CredentialView.Host host, CredentialViewModel credentialViewModel) {
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        lockPatternView = (COUILockPatternView) oplusCredentialPatternView.requireViewById(R.id.biometric_lockPattern);
        RepeatWhenAttachedKt.repeatWhenAttached$default(oplusCredentialPatternView, null, new AnonymousClass1(credentialViewModel, host, ref$LongRef, null), 3);
    }
}
