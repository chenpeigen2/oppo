package com.android.systemui.biometrics.ui.binder;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.widget.LockPatternView;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.ui.CredentialPatternView;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CredentialPatternViewBinder {
    public static final CredentialPatternViewBinder INSTANCE = new CredentialPatternViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPatternViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ CredentialView.Host $host;
        final /* synthetic */ LockPatternView $lockPatternView;
        final /* synthetic */ CredentialViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPatternViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C01041 extends SuspendLambda implements Function2 {
            final /* synthetic */ CredentialView.Host $host;
            final /* synthetic */ LockPatternView $lockPatternView;
            final /* synthetic */ CredentialViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPatternViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C01051 implements LockPatternView.ExternalHapticsPlayer {
                public /* synthetic */ CredentialViewModel $viewModel;

                public final void performCellAddedFeedback() {
                    this.$viewModel.performPatternDotFeedback();
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPatternViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ LockPatternView $lockPatternView;
                final /* synthetic */ CredentialViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPatternViewBinder$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                public final class C01061 implements FlowCollector {
                    public /* synthetic */ CoroutineScope $$this$launch;
                    public /* synthetic */ LockPatternView $lockPatternView;
                    public /* synthetic */ CredentialViewModel $viewModel;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        LockPatternView lockPatternView = this.$lockPatternView;
                        CredentialViewModel credentialViewModel = this.$viewModel;
                        CoroutineScope coroutineScope = this.$$this$launch;
                        CredentialPatternViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0 credentialPatternViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0 = new CredentialPatternViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0();
                        credentialPatternViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$0 = credentialViewModel;
                        credentialPatternViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$1 = lockPatternView;
                        credentialPatternViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$2 = coroutineScope;
                        credentialPatternViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$3 = (CredentialHeaderViewModel) obj;
                        VarHandle.storeStoreFence();
                        lockPatternView.setOnPatternListener(new OnPatternDetectedListener(credentialPatternViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0));
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(CredentialViewModel credentialViewModel, LockPatternView lockPatternView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$lockPatternView = lockPatternView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$viewModel, this.$lockPatternView, continuation);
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
                        LockPatternView lockPatternView = this.$lockPatternView;
                        CredentialViewModel credentialViewModel = this.$viewModel;
                        C01061 c01061 = new C01061();
                        c01061.$lockPatternView = lockPatternView;
                        c01061.$viewModel = credentialViewModel;
                        c01061.$$this$launch = coroutineScope;
                        VarHandle.storeStoreFence();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.label = 1;
                        if (header.collect(c01061, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPatternViewBinder$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ LockPatternView $lockPatternView;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPatternViewBinder$bind$1$1$3$1, reason: invalid class name and collision with other inner class name */
                public final class C01071 implements FlowCollector {
                    public /* synthetic */ LockPatternView $lockPatternView;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        this.$lockPatternView.setInStealthMode(((Boolean) obj).booleanValue());
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(CredentialViewModel credentialViewModel, LockPatternView lockPatternView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$lockPatternView = lockPatternView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$lockPatternView, continuation);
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
                        Flow stealthMode = this.$viewModel.getStealthMode();
                        LockPatternView lockPatternView = this.$lockPatternView;
                        C01071 c01071 = new C01071();
                        c01071.$lockPatternView = lockPatternView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stealthMode.collect(c01071, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPatternViewBinder$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ CredentialView.Host $host;
                final /* synthetic */ LockPatternView $lockPatternView;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPatternViewBinder$bind$1$1$4$3, reason: invalid class name */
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
                /* renamed from: com.android.systemui.biometrics.ui.binder.CredentialPatternViewBinder$bind$1$1$4$4, reason: invalid class name and collision with other inner class name */
                public final class C01084 implements FlowCollector {
                    public /* synthetic */ CredentialView.Host $host;
                    public /* synthetic */ LockPatternView $lockPatternView;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        Pair pair = (Pair) obj;
                        byte[] bArr = (byte[]) pair.component1();
                        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                        boolean z = bArr != null;
                        this.$lockPatternView.setEnabled(!z);
                        if (z) {
                            CredentialView.Host host = this.$host;
                            bArr.getClass();
                            ((AuthContainerView) host).onCredentialMatched(bArr, zBooleanValue);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(LockPatternView lockPatternView, CredentialView.Host host, CredentialViewModel credentialViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$lockPatternView = lockPatternView;
                    this.$host = host;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$lockPatternView, this.$host, this.$viewModel, continuation);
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
                        Flow flowCombine = FlowKt.combine(this.$viewModel.getValidatedAttestation(), this.$viewModel.isCredentialAllowed(), AnonymousClass3.INSTANCE);
                        LockPatternView lockPatternView = this.$lockPatternView;
                        CredentialView.Host host = this.$host;
                        C01084 c01084 = new C01084();
                        c01084.$lockPatternView = lockPatternView;
                        c01084.$host = host;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowCombine.collect(c01084, this) == coroutine_suspended) {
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
            public C01041(LockPatternView lockPatternView, CredentialView.Host host, CredentialViewModel credentialViewModel, Continuation continuation) {
                super(2, continuation);
                this.$lockPatternView = lockPatternView;
                this.$viewModel = credentialViewModel;
                this.$host = host;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01041 c01041 = new C01041(this.$lockPatternView, this.$host, this.$viewModel, continuation);
                c01041.L$0 = obj;
                return c01041;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01041) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                LockPatternView lockPatternView = this.$lockPatternView;
                CredentialViewModel credentialViewModel = this.$viewModel;
                C01051 c01051 = new C01051();
                c01051.$viewModel = credentialViewModel;
                VarHandle.storeStoreFence();
                lockPatternView.setExternalHapticsPlayer(c01051);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$viewModel, this.$lockPatternView, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$lockPatternView, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$lockPatternView, this.$host, this.$viewModel, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LockPatternView lockPatternView, CredentialView.Host host, CredentialViewModel credentialViewModel, Continuation continuation) {
            super(3, continuation);
            this.$lockPatternView = lockPatternView;
            this.$viewModel = credentialViewModel;
            this.$host = host;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            LockPatternView lockPatternView = this.$lockPatternView;
            CredentialViewModel credentialViewModel = this.$viewModel;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(lockPatternView, this.$host, credentialViewModel, (Continuation) obj3);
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
                C01041 c01041 = new C01041(this.$lockPatternView, this.$host, this.$viewModel, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c01041, this) == coroutine_suspended) {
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

    public final void bind(CredentialPatternView credentialPatternView, CredentialView.Host host, CredentialViewModel credentialViewModel) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(credentialPatternView, null, new AnonymousClass1(credentialPatternView.requireViewById(R.id.lockPattern), host, credentialViewModel, null), 3);
    }
}
