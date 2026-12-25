package com.android.systemui.keyguard.ui.binder;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardJankViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardJankBinder {
    public static final KeyguardJankBinder INSTANCE = new KeyguardJankBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardJankBinder$bind$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ KeyguardClockInteractor $clockInteractor;
        final /* synthetic */ InteractionJankMonitor $jankMonitor;
        final /* synthetic */ KeyguardViewMediator $keyguardViewMediator;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ KeyguardJankViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardJankBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C02691 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardClockInteractor $clockInteractor;
            final /* synthetic */ InteractionJankMonitor $jankMonitor;
            final /* synthetic */ KeyguardViewMediator $keyguardViewMediator;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ KeyguardJankViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardJankBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C02701 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockInteractor $clockInteractor;
                final /* synthetic */ InteractionJankMonitor $jankMonitor;
                final /* synthetic */ KeyguardViewMediator $keyguardViewMediator;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardJankViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardJankBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C02711 implements FlowCollector {
                    public /* synthetic */ KeyguardClockInteractor $clockInteractor;
                    public /* synthetic */ InteractionJankMonitor $jankMonitor;
                    public /* synthetic */ KeyguardViewMediator $keyguardViewMediator;
                    public /* synthetic */ ViewGroup $view;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        KeyguardViewMediator keyguardViewMediator;
                        TransitionStep transitionStep = (TransitionStep) obj;
                        KeyguardJankBinder.access$bind$processStep(this.$clockInteractor, this.$view, this.$jankMonitor, transitionStep, 41);
                        if (transitionStep.getTransitionState() == TransitionState.FINISHED && (keyguardViewMediator = this.$keyguardViewMediator) != null) {
                            keyguardViewMediator.maybeHandlePendingLock();
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02701(KeyguardJankViewModel keyguardJankViewModel, KeyguardViewMediator keyguardViewMediator, KeyguardClockInteractor keyguardClockInteractor, ViewGroup viewGroup, InteractionJankMonitor interactionJankMonitor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardJankViewModel;
                    this.$keyguardViewMediator = keyguardViewMediator;
                    this.$clockInteractor = keyguardClockInteractor;
                    this.$view = viewGroup;
                    this.$jankMonitor = interactionJankMonitor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02701(this.$viewModel, this.$keyguardViewMediator, this.$clockInteractor, this.$view, this.$jankMonitor, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02701) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow goneToAodTransition = this.$viewModel.getGoneToAodTransition();
                        KeyguardViewMediator keyguardViewMediator = this.$keyguardViewMediator;
                        KeyguardClockInteractor keyguardClockInteractor = this.$clockInteractor;
                        ViewGroup viewGroup = this.$view;
                        InteractionJankMonitor interactionJankMonitor = this.$jankMonitor;
                        C02711 c02711 = new C02711();
                        c02711.$keyguardViewMediator = keyguardViewMediator;
                        c02711.$clockInteractor = keyguardClockInteractor;
                        c02711.$view = viewGroup;
                        c02711.$jankMonitor = interactionJankMonitor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (goneToAodTransition.collect(c02711, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardJankBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockInteractor $clockInteractor;
                final /* synthetic */ InteractionJankMonitor $jankMonitor;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardJankViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardJankBinder$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes.dex */
                public final class C02721 implements FlowCollector {
                    public /* synthetic */ KeyguardClockInteractor $clockInteractor;
                    public /* synthetic */ InteractionJankMonitor $jankMonitor;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ ViewGroup $view;

                    public /* synthetic */ C02721(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                KeyguardJankBinder.access$bind$processStep(this.$clockInteractor, this.$view, this.$jankMonitor, (TransitionStep) obj, 160);
                                break;
                            case 1:
                                KeyguardJankBinder.access$bind$processStep(this.$clockInteractor, this.$view, this.$jankMonitor, (TransitionStep) obj, 24);
                                break;
                            case 2:
                                KeyguardJankBinder.access$bind$processStep(this.$clockInteractor, this.$view, this.$jankMonitor, (TransitionStep) obj, 23);
                                break;
                            default:
                                KeyguardJankBinder.access$bind$processStep(this.$clockInteractor, this.$view, this.$jankMonitor, (TransitionStep) obj, 159);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(KeyguardJankViewModel keyguardJankViewModel, KeyguardClockInteractor keyguardClockInteractor, ViewGroup viewGroup, InteractionJankMonitor interactionJankMonitor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardJankViewModel;
                    this.$clockInteractor = keyguardClockInteractor;
                    this.$view = viewGroup;
                    this.$jankMonitor = interactionJankMonitor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$clockInteractor, this.$view, this.$jankMonitor, continuation);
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
                        Flow goneToDozingTransition = this.$viewModel.getGoneToDozingTransition();
                        KeyguardClockInteractor keyguardClockInteractor = this.$clockInteractor;
                        ViewGroup viewGroup = this.$view;
                        InteractionJankMonitor interactionJankMonitor = this.$jankMonitor;
                        C02721 c02721 = new C02721(0);
                        c02721.$clockInteractor = keyguardClockInteractor;
                        c02721.$view = viewGroup;
                        c02721.$jankMonitor = interactionJankMonitor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (goneToDozingTransition.collect(c02721, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardJankBinder$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockInteractor $clockInteractor;
                final /* synthetic */ InteractionJankMonitor $jankMonitor;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardJankViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(KeyguardJankViewModel keyguardJankViewModel, KeyguardClockInteractor keyguardClockInteractor, ViewGroup viewGroup, InteractionJankMonitor interactionJankMonitor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardJankViewModel;
                    this.$clockInteractor = keyguardClockInteractor;
                    this.$view = viewGroup;
                    this.$jankMonitor = interactionJankMonitor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$clockInteractor, this.$view, this.$jankMonitor, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow lockscreenToAodTransition = this.$viewModel.getLockscreenToAodTransition();
                        KeyguardClockInteractor keyguardClockInteractor = this.$clockInteractor;
                        ViewGroup viewGroup = this.$view;
                        InteractionJankMonitor interactionJankMonitor = this.$jankMonitor;
                        AnonymousClass2.C02721 c02721 = new AnonymousClass2.C02721(i2);
                        c02721.$clockInteractor = keyguardClockInteractor;
                        c02721.$view = viewGroup;
                        c02721.$jankMonitor = interactionJankMonitor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (lockscreenToAodTransition.collect(c02721, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardJankBinder$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockInteractor $clockInteractor;
                final /* synthetic */ InteractionJankMonitor $jankMonitor;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardJankViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(KeyguardJankViewModel keyguardJankViewModel, KeyguardClockInteractor keyguardClockInteractor, ViewGroup viewGroup, InteractionJankMonitor interactionJankMonitor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardJankViewModel;
                    this.$clockInteractor = keyguardClockInteractor;
                    this.$view = viewGroup;
                    this.$jankMonitor = interactionJankMonitor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$clockInteractor, this.$view, this.$jankMonitor, continuation);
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
                        Flow aodToLockscreenTransition = this.$viewModel.getAodToLockscreenTransition();
                        KeyguardClockInteractor keyguardClockInteractor = this.$clockInteractor;
                        ViewGroup viewGroup = this.$view;
                        InteractionJankMonitor interactionJankMonitor = this.$jankMonitor;
                        AnonymousClass2.C02721 c02721 = new AnonymousClass2.C02721(2);
                        c02721.$clockInteractor = keyguardClockInteractor;
                        c02721.$view = viewGroup;
                        c02721.$jankMonitor = interactionJankMonitor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (aodToLockscreenTransition.collect(c02721, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardJankBinder$bind$1$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockInteractor $clockInteractor;
                final /* synthetic */ InteractionJankMonitor $jankMonitor;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ KeyguardJankViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(KeyguardJankViewModel keyguardJankViewModel, KeyguardClockInteractor keyguardClockInteractor, ViewGroup viewGroup, InteractionJankMonitor interactionJankMonitor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardJankViewModel;
                    this.$clockInteractor = keyguardClockInteractor;
                    this.$view = viewGroup;
                    this.$jankMonitor = interactionJankMonitor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.$clockInteractor, this.$view, this.$jankMonitor, continuation);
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
                        Flow lockscreenToDozingTransition = this.$viewModel.getLockscreenToDozingTransition();
                        KeyguardClockInteractor keyguardClockInteractor = this.$clockInteractor;
                        ViewGroup viewGroup = this.$view;
                        InteractionJankMonitor interactionJankMonitor = this.$jankMonitor;
                        AnonymousClass2.C02721 c02721 = new AnonymousClass2.C02721(3);
                        c02721.$clockInteractor = keyguardClockInteractor;
                        c02721.$view = viewGroup;
                        c02721.$jankMonitor = interactionJankMonitor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (lockscreenToDozingTransition.collect(c02721, this) == coroutine_suspended) {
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
            public C02691(KeyguardJankViewModel keyguardJankViewModel, KeyguardViewMediator keyguardViewMediator, KeyguardClockInteractor keyguardClockInteractor, ViewGroup viewGroup, InteractionJankMonitor interactionJankMonitor, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardJankViewModel;
                this.$keyguardViewMediator = keyguardViewMediator;
                this.$clockInteractor = keyguardClockInteractor;
                this.$view = viewGroup;
                this.$jankMonitor = interactionJankMonitor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C02691 c02691 = new C02691(this.$viewModel, this.$keyguardViewMediator, this.$clockInteractor, this.$view, this.$jankMonitor, continuation);
                c02691.L$0 = obj;
                return c02691;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02691) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02701(this.$viewModel, this.$keyguardViewMediator, this.$clockInteractor, this.$view, this.$jankMonitor, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$viewModel, this.$clockInteractor, this.$view, this.$jankMonitor, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$clockInteractor, this.$view, this.$jankMonitor, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$viewModel, this.$clockInteractor, this.$view, this.$jankMonitor, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$viewModel, this.$clockInteractor, this.$view, this.$jankMonitor, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardJankViewModel keyguardJankViewModel, KeyguardViewMediator keyguardViewMediator, KeyguardClockInteractor keyguardClockInteractor, ViewGroup viewGroup, InteractionJankMonitor interactionJankMonitor, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = keyguardJankViewModel;
            this.$keyguardViewMediator = keyguardViewMediator;
            this.$clockInteractor = keyguardClockInteractor;
            this.$view = viewGroup;
            this.$jankMonitor = interactionJankMonitor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$keyguardViewMediator, this.$clockInteractor, this.$view, this.$jankMonitor, (Continuation) obj3);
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
                Lifecycle.State state = Lifecycle.State.CREATED;
                C02691 c02691 = new C02691(this.$viewModel, this.$keyguardViewMediator, this.$clockInteractor, this.$view, this.$jankMonitor, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c02691, this) == coroutine_suspended) {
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

    public static final void access$bind$processStep(KeyguardClockInteractor keyguardClockInteractor, ViewGroup viewGroup, InteractionJankMonitor interactionJankMonitor, TransitionStep transitionStep, int i) {
        String renderedClockId = keyguardClockInteractor.getRenderedClockId();
        int iOrdinal = transitionStep.getTransitionState().ordinal();
        if (iOrdinal == 0) {
            interactionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withView(i, viewGroup).setTag(renderedClockId));
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                interactionJankMonitor.end(i);
            } else if (iOrdinal == 3) {
                interactionJankMonitor.cancel(i);
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            }
        }
    }

    public static final DisposableHandle bind(ViewGroup viewGroup, KeyguardJankViewModel keyguardJankViewModel, InteractionJankMonitor interactionJankMonitor, KeyguardClockInteractor keyguardClockInteractor, KeyguardViewMediator keyguardViewMediator, CoroutineDispatcher coroutineDispatcher) {
        if (interactionJankMonitor == null) {
            return null;
        }
        return RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, coroutineDispatcher, new AnonymousClass1(keyguardJankViewModel, keyguardViewMediator, keyguardClockInteractor, viewGroup, interactionJankMonitor, null), 2);
    }
}
