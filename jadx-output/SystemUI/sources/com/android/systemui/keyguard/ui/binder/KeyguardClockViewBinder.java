package com.android.systemui.keyguard.ui.binder;

import android.transition.AutoTransition;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.viewpager2.widget.ViewPager2;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.shared.model.BurnInModel;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.keyguard.ui.view.layout.sections.ClockSection;
import com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.keyguard.ui.clocks.AodClockBurnInModel;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout;
import com.android.systemui.util.kotlin.DisposableHandles;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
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
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardClockViewBinder {
    public static final KeyguardClockViewBinder INSTANCE = new KeyguardClockViewBinder();
    private static final String TAG;
    public static final Transition defaultTransition;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ KeyguardClockInteractor $keyguardClockInteractor;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C02551 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardClockInteractor $keyguardClockInteractor;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02551(KeyguardClockInteractor keyguardClockInteractor, Continuation continuation) {
                super(2, continuation);
                this.$keyguardClockInteractor = keyguardClockInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02551(this.$keyguardClockInteractor, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02551) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.$keyguardClockInteractor.getClockEventController().registerListeners();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardClockInteractor keyguardClockInteractor, Continuation continuation) {
            super(3, continuation);
            this.$keyguardClockInteractor = keyguardClockInteractor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$keyguardClockInteractor, (Continuation) obj3);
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
                C02551 c02551 = new C02551(this.$keyguardClockInteractor, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c02551, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ AodBurnInViewModel $aodBurnInViewModel;
        final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
        final /* synthetic */ ClockSection $clockSection;
        final /* synthetic */ ConstraintLayout $keyguardRootView;
        final /* synthetic */ KeyguardRootViewModel $rootViewModel;
        final /* synthetic */ KeyguardClockViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ AodBurnInViewModel $aodBurnInViewModel;
            final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
            final /* synthetic */ ClockSection $clockSection;
            final /* synthetic */ ConstraintLayout $keyguardRootView;
            final /* synthetic */ KeyguardRootViewModel $rootViewModel;
            final /* synthetic */ KeyguardClockViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
            final class C02561 extends SuspendLambda implements Function2 {
                final /* synthetic */ ClockSection $clockSection;
                final /* synthetic */ ConstraintLayout $keyguardRootView;
                final /* synthetic */ Ref$ObjectRef<ClockController> $lastClock;
                final /* synthetic */ KeyguardClockViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C02571 implements FlowCollector {
                    public /* synthetic */ ClockSection $clockSection;
                    public /* synthetic */ ConstraintLayout $keyguardRootView;
                    public /* synthetic */ Ref$ObjectRef $lastClock;
                    public /* synthetic */ KeyguardClockViewModel $viewModel;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.android.systemui.plugins.keyguard.ui.clocks.ClockController, java.lang.Object] */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        ?? r6 = (ClockController) obj;
                        KeyguardClockViewModel keyguardClockViewModel = this.$viewModel;
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        Ref$ObjectRef ref$ObjectRef = this.$lastClock;
                        if (!Intrinsics.areEqual(ref$ObjectRef.element, (Object) r6)) {
                            KeyguardClockViewBinder.INSTANCE.cleanupClockViews((ClockController) ref$ObjectRef.element, constraintLayout, keyguardClockViewModel.getBurnInLayer());
                            ref$ObjectRef.element = r6;
                        }
                        KeyguardClockViewBinder keyguardClockViewBinder = KeyguardClockViewBinder.INSTANCE;
                        keyguardClockViewBinder.addClockViews(r6, constraintLayout);
                        keyguardClockViewBinder.updateBurnInLayer(constraintLayout, keyguardClockViewModel, (ClockSize) keyguardClockViewModel.getClockSize().getValue());
                        keyguardClockViewBinder.applyConstraints(this.$clockSection, constraintLayout, true, null);
                        if (r6 != 0) {
                            r6.getEventListeners().fire(new KeyguardClockViewBinder$bind$2$1$1$1$$ExternalSyntheticLambda0());
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02561(KeyguardClockViewModel keyguardClockViewModel, Ref$ObjectRef ref$ObjectRef, ConstraintLayout constraintLayout, ClockSection clockSection, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardClockViewModel;
                    this.$lastClock = ref$ObjectRef;
                    this.$keyguardRootView = constraintLayout;
                    this.$clockSection = clockSection;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02561(this.$viewModel, this.$lastClock, this.$keyguardRootView, this.$clockSection, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02561) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow currentClock = this.$viewModel.getCurrentClock();
                        Ref$ObjectRef<ClockController> ref$ObjectRef = this.$lastClock;
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        KeyguardClockViewModel keyguardClockViewModel = this.$viewModel;
                        ClockSection clockSection = this.$clockSection;
                        C02571 c02571 = new C02571();
                        c02571.$lastClock = ref$ObjectRef;
                        c02571.$keyguardRootView = constraintLayout;
                        c02571.$viewModel = keyguardClockViewModel;
                        c02571.$clockSection = clockSection;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (currentClock.collect(c02571, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                final /* synthetic */ ConstraintLayout $keyguardRootView;
                final /* synthetic */ KeyguardClockViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$3$1, reason: invalid class name and collision with other inner class name */
                public final class C02581 implements FlowCollector {
                    public /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                    public /* synthetic */ ConstraintLayout $keyguardRootView;
                    public /* synthetic */ KeyguardClockViewModel $viewModel;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        KeyguardClockViewBinder.INSTANCE.updateBurnInLayer(this.$keyguardRootView, this.$viewModel, (ClockSize) obj);
                        this.$blueprintInteractor.refreshBlueprint(IntraBlueprintTransition.Type.ClockSize);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(KeyguardClockViewModel keyguardClockViewModel, ConstraintLayout constraintLayout, KeyguardBlueprintInteractor keyguardBlueprintInteractor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardClockViewModel;
                    this.$keyguardRootView = constraintLayout;
                    this.$blueprintInteractor = keyguardBlueprintInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$keyguardRootView, this.$blueprintInteractor, continuation);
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
                        StateFlow clockSize = this.$viewModel.getClockSize();
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        KeyguardClockViewModel keyguardClockViewModel = this.$viewModel;
                        KeyguardBlueprintInteractor keyguardBlueprintInteractor = this.$blueprintInteractor;
                        C02581 c02581 = new C02581();
                        c02581.$keyguardRootView = constraintLayout;
                        c02581.$viewModel = keyguardClockViewModel;
                        c02581.$blueprintInteractor = keyguardBlueprintInteractor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (clockSize.collect(c02581, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                final /* synthetic */ KeyguardClockViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$4$1, reason: invalid class name and collision with other inner class name */
                public final class C02591 implements FlowCollector {
                    public /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ KeyguardClockViewModel $viewModel;

                    public /* synthetic */ C02591(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                ((Boolean) obj).booleanValue();
                                ClockController clockController = (ClockController) this.$viewModel.getCurrentClock().getValue();
                                if (clockController != null) {
                                    KeyguardBlueprintInteractor keyguardBlueprintInteractor = this.$blueprintInteractor;
                                    if (clockController.getLargeClock().getConfig().getHasCustomPositionUpdatedAnimation()) {
                                        keyguardBlueprintInteractor.refreshBlueprint(IntraBlueprintTransition.Type.DefaultClockStepping);
                                    } else {
                                        keyguardBlueprintInteractor.refreshBlueprint(IntraBlueprintTransition.Type.DefaultTransition);
                                    }
                                }
                                break;
                            default:
                                ((Boolean) obj).booleanValue();
                                ClockController clockController2 = (ClockController) this.$viewModel.getCurrentClock().getValue();
                                if (clockController2 != null) {
                                    KeyguardBlueprintInteractor keyguardBlueprintInteractor2 = this.$blueprintInteractor;
                                    if (clockController2.getConfig().getUseCustomClockScene()) {
                                        keyguardBlueprintInteractor2.refreshBlueprint(IntraBlueprintTransition.Type.DefaultTransition);
                                    }
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(KeyguardClockViewModel keyguardClockViewModel, KeyguardBlueprintInteractor keyguardBlueprintInteractor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardClockViewModel;
                    this.$blueprintInteractor = keyguardBlueprintInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$blueprintInteractor, continuation);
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
                        StateFlow clockShouldBeCentered = this.$viewModel.getClockShouldBeCentered();
                        KeyguardClockViewModel keyguardClockViewModel = this.$viewModel;
                        KeyguardBlueprintInteractor keyguardBlueprintInteractor = this.$blueprintInteractor;
                        C02591 c02591 = new C02591(0);
                        c02591.$viewModel = keyguardClockViewModel;
                        c02591.$blueprintInteractor = keyguardBlueprintInteractor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (clockShouldBeCentered.collect(c02591, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                final /* synthetic */ KeyguardRootViewModel $rootViewModel;
                final /* synthetic */ KeyguardClockViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$5$2, reason: invalid class name and collision with other inner class name */
                final class C02602 extends SuspendLambda implements Function3 {
                    /* synthetic */ boolean Z$0;
                    /* synthetic */ boolean Z$1;
                    int label;

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                        C02602 c02602 = new C02602(3, (Continuation) obj3);
                        c02602.Z$0 = zBooleanValue;
                        c02602.Z$1 = zBooleanValue2;
                        return c02602.invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        boolean z = this.Z$0;
                        boolean z2 = this.Z$1;
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            return Boxing.boxBoolean(z && z2);
                        }
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(KeyguardClockViewModel keyguardClockViewModel, KeyguardRootViewModel keyguardRootViewModel, KeyguardBlueprintInteractor keyguardBlueprintInteractor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardClockViewModel;
                    this.$rootViewModel = keyguardRootViewModel;
                    this.$blueprintInteractor = keyguardBlueprintInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.$rootViewModel, this.$blueprintInteractor, continuation);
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
                        StateFlow hasAodIcons = this.$viewModel.getHasAodIcons();
                        StateFlow stateFlowIsNotifIconContainerVisible = this.$rootViewModel.isNotifIconContainerVisible();
                        KeyguardClockViewBinder$bind$2$1$5$invokeSuspend$$inlined$map$1 keyguardClockViewBinder$bind$2$1$5$invokeSuspend$$inlined$map$1 = new KeyguardClockViewBinder$bind$2$1$5$invokeSuspend$$inlined$map$1();
                        keyguardClockViewBinder$bind$2$1$5$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsNotifIconContainerVisible;
                        VarHandle.storeStoreFence();
                        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(hasAodIcons, keyguardClockViewBinder$bind$2$1$5$invokeSuspend$$inlined$map$1, new C02602(3, null)));
                        KeyguardClockViewModel keyguardClockViewModel = this.$viewModel;
                        KeyguardBlueprintInteractor keyguardBlueprintInteractor = this.$blueprintInteractor;
                        AnonymousClass4.C02591 c02591 = new AnonymousClass4.C02591(i2);
                        c02591.$viewModel = keyguardClockViewModel;
                        c02591.$blueprintInteractor = keyguardBlueprintInteractor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowDistinctUntilChanged.collect(c02591, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$6, reason: invalid class name */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ AodBurnInViewModel $aodBurnInViewModel;
                final /* synthetic */ KeyguardClockViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$6$1, reason: invalid class name and collision with other inner class name */
                public final class C02611 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ KeyguardClockViewModel $viewModel;

                    public /* synthetic */ C02611(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        ClockFaceController largeClock;
                        ClockFaceLayout layout;
                        ClockFaceController largeClock2;
                        ClockFaceEvents events;
                        switch (this.$r8$classId) {
                            case 0:
                                BurnInModel burnInModel = (BurnInModel) obj;
                                ClockController clockController = (ClockController) this.$viewModel.getCurrentClock().getValue();
                                if (clockController != null && (largeClock = clockController.getLargeClock()) != null && (layout = largeClock.getLayout()) != null) {
                                    layout.applyAodBurnIn(new AodClockBurnInModel(burnInModel.getScale(), burnInModel.getTranslationX(), burnInModel.getTranslationY()));
                                }
                                break;
                            default:
                                int iIntValue = ((Number) obj).intValue();
                                ClockController clockController2 = (ClockController) this.$viewModel.getCurrentClock().getValue();
                                if (clockController2 != null && (largeClock2 = clockController2.getLargeClock()) != null && (events = largeClock2.getEvents()) != null) {
                                    events.onFontSettingChanged(iIntValue);
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(AodBurnInViewModel aodBurnInViewModel, KeyguardClockViewModel keyguardClockViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$aodBurnInViewModel = aodBurnInViewModel;
                    this.$viewModel = keyguardClockViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$aodBurnInViewModel, this.$viewModel, continuation);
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
                        StateFlow movement = this.$aodBurnInViewModel.getMovement();
                        KeyguardClockViewModel keyguardClockViewModel = this.$viewModel;
                        C02611 c02611 = new C02611(0);
                        c02611.$viewModel = keyguardClockViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (movement.collect(c02611, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$7, reason: invalid class name */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(KeyguardClockViewModel keyguardClockViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardClockViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass7(this.$viewModel, continuation);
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
                        Flow largeClockTextSize = this.$viewModel.getLargeClockTextSize();
                        KeyguardClockViewModel keyguardClockViewModel = this.$viewModel;
                        AnonymousClass6.C02611 c02611 = new AnonymousClass6.C02611(i2);
                        c02611.$viewModel = keyguardClockViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (largeClockTextSize.collect(c02611, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$8, reason: invalid class name */
            final class AnonymousClass8 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                final /* synthetic */ KeyguardClockViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$8$1, reason: invalid class name and collision with other inner class name */
                public final class C02621 implements FlowCollector {
                    public /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C02621(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                ((Boolean) obj).getClass();
                                this.$blueprintInteractor.refreshBlueprint(new IntraBlueprintTransition.Config(IntraBlueprintTransition.Type.SmartspaceVisibility, null, 8));
                                break;
                            default:
                                ((Boolean) obj).getClass();
                                this.$blueprintInteractor.refreshBlueprint(new IntraBlueprintTransition.Config(IntraBlueprintTransition.Type.SmartspaceVisibility, null, 8));
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(KeyguardClockViewModel keyguardClockViewModel, KeyguardBlueprintInteractor keyguardBlueprintInteractor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardClockViewModel;
                    this.$blueprintInteractor = keyguardBlueprintInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass8(this.$viewModel, this.$blueprintInteractor, continuation);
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
                        StateFlow shouldDateWeatherBeBelowSmallClock = this.$viewModel.getShouldDateWeatherBeBelowSmallClock();
                        KeyguardBlueprintInteractor keyguardBlueprintInteractor = this.$blueprintInteractor;
                        C02621 c02621 = new C02621(0);
                        c02621.$blueprintInteractor = keyguardBlueprintInteractor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (shouldDateWeatherBeBelowSmallClock.collect(c02621, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$2$1$9, reason: invalid class name */
            final class AnonymousClass9 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                final /* synthetic */ KeyguardClockViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass9(KeyguardClockViewModel keyguardClockViewModel, KeyguardBlueprintInteractor keyguardBlueprintInteractor, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardClockViewModel;
                    this.$blueprintInteractor = keyguardBlueprintInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass9(this.$viewModel, this.$blueprintInteractor, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass9) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow shouldDateWeatherBeBelowLargeClock = this.$viewModel.getShouldDateWeatherBeBelowLargeClock();
                        KeyguardBlueprintInteractor keyguardBlueprintInteractor = this.$blueprintInteractor;
                        AnonymousClass8.C02621 c02621 = new AnonymousClass8.C02621(i2);
                        c02621.$blueprintInteractor = keyguardBlueprintInteractor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (shouldDateWeatherBeBelowLargeClock.collect(c02621, this) == coroutine_suspended) {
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
            public AnonymousClass1(KeyguardClockViewModel keyguardClockViewModel, ConstraintLayout constraintLayout, ClockSection clockSection, KeyguardBlueprintInteractor keyguardBlueprintInteractor, KeyguardRootViewModel keyguardRootViewModel, AodBurnInViewModel aodBurnInViewModel, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardClockViewModel;
                this.$keyguardRootView = constraintLayout;
                this.$clockSection = clockSection;
                this.$blueprintInteractor = keyguardBlueprintInteractor;
                this.$rootViewModel = keyguardRootViewModel;
                this.$aodBurnInViewModel = aodBurnInViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$keyguardRootView, this.$clockSection, this.$blueprintInteractor, this.$rootViewModel, this.$aodBurnInViewModel, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
                Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02561(this.$viewModel, ref$ObjectRefM, this.$keyguardRootView, this.$clockSection, null), 7);
                ConstraintLayout constraintLayout = this.$keyguardRootView;
                KeyguardClockViewModel keyguardClockViewModel = this.$viewModel;
                KeyguardClockViewBinder$bind$2$1$$ExternalSyntheticLambda0 keyguardClockViewBinder$bind$2$1$$ExternalSyntheticLambda0 = new KeyguardClockViewBinder$bind$2$1$$ExternalSyntheticLambda0();
                keyguardClockViewBinder$bind$2$1$$ExternalSyntheticLambda0.f$0 = ref$ObjectRefM;
                keyguardClockViewBinder$bind$2$1$$ExternalSyntheticLambda0.f$1 = constraintLayout;
                keyguardClockViewBinder$bind$2$1$$ExternalSyntheticLambda0.f$2 = keyguardClockViewModel;
                VarHandle.storeStoreFence();
                jobLaunchTraced$default.invokeOnCompletion(keyguardClockViewBinder$bind$2$1$$ExternalSyntheticLambda0);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$keyguardRootView, this.$blueprintInteractor, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$viewModel, this.$blueprintInteractor, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$viewModel, this.$rootViewModel, this.$blueprintInteractor, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(this.$aodBurnInViewModel, this.$viewModel, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(this.$viewModel, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, Bundler$$ExternalSyntheticOutline0.m(KeyguardClockViewBinder.TAG, "#clockViewModel.shouldDateWeatherBeBelowSmallClock"), null, null, new AnonymousClass8(this.$viewModel, this.$blueprintInteractor, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, Bundler$$ExternalSyntheticOutline0.m(KeyguardClockViewBinder.TAG, "#clockViewModel.shouldDateWeatherBeBelowLargeClock"), null, null, new AnonymousClass9(this.$viewModel, this.$blueprintInteractor, null), 6);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(KeyguardClockViewModel keyguardClockViewModel, ConstraintLayout constraintLayout, ClockSection clockSection, KeyguardBlueprintInteractor keyguardBlueprintInteractor, KeyguardRootViewModel keyguardRootViewModel, AodBurnInViewModel aodBurnInViewModel, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = keyguardClockViewModel;
            this.$keyguardRootView = constraintLayout;
            this.$clockSection = clockSection;
            this.$blueprintInteractor = keyguardBlueprintInteractor;
            this.$rootViewModel = keyguardRootViewModel;
            this.$aodBurnInViewModel = aodBurnInViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$viewModel, this.$keyguardRootView, this.$clockSection, this.$blueprintInteractor, this.$rootViewModel, this.$aodBurnInViewModel, (Continuation) obj3);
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
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$keyguardRootView, this.$clockSection, this.$blueprintInteractor, this.$rootViewModel, this.$aodBurnInViewModel, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        final /* synthetic */ KeyguardClockViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$3$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardClockViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder$bind$3$1$1, reason: invalid class name and collision with other inner class name */
            public final class C02631 implements FlowCollector {
                public static final C02631 INSTANCE = new C02631();

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    ClockController clockController = (ClockController) obj;
                    if (clockController != null) {
                        ClockFaceController smallClock = clockController.getSmallClock();
                        smallClock.getEvents().onThemeChanged(smallClock.getTheme());
                        ClockFaceController largeClock = clockController.getLargeClock();
                        largeClock.getEvents().onThemeChanged(largeClock.getTheme());
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(KeyguardClockViewModel keyguardClockViewModel, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardClockViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$viewModel, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow currentClock = this.$viewModel.getCurrentClock();
                    this.label = 1;
                    if (currentClock.collect(C02631.INSTANCE, this) == coroutine_suspended) {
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
        public AnonymousClass3(KeyguardClockViewModel keyguardClockViewModel, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = keyguardClockViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$viewModel, (Continuation) obj3);
            anonymousClass3.L$0 = (LifecycleOwner) obj;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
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

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(KeyguardClockViewBinder.class).getSimpleName();
        simpleName.getClass();
        TAG = simpleName;
        defaultTransition = new AutoTransition().excludeTarget(ViewPager2.class, true);
    }

    public static final DisposableHandle bind(ClockSection clockSection, ConstraintLayout constraintLayout, KeyguardClockViewModel keyguardClockViewModel, KeyguardClockInteractor keyguardClockInteractor, KeyguardBlueprintInteractor keyguardBlueprintInteractor, KeyguardRootViewModel keyguardRootViewModel, AodBurnInViewModel aodBurnInViewModel) {
        DisposableHandles disposableHandles = new DisposableHandles();
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout, null, new AnonymousClass1(keyguardClockInteractor, null), 3));
        disposableHandles.plusAssign(keyguardClockInteractor.getClockEventController().bind(constraintLayout));
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout, null, new AnonymousClass2(keyguardClockViewModel, constraintLayout, clockSection, keyguardBlueprintInteractor, keyguardRootViewModel, aodBurnInViewModel, null), 3));
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout, null, new AnonymousClass3(keyguardClockViewModel, null), 3));
        return disposableHandles;
    }

    public final void addClockViews(ClockController clockController, ConstraintLayout constraintLayout) {
        if (clockController != null) {
            for (View view : clockController.getSmallClock().getLayout().getViews()) {
                if (view.getParent() != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                }
                constraintLayout.addView(view);
                view.setVisibility(4);
            }
            for (View view2 : clockController.getLargeClock().getLayout().getViews()) {
                if (view2.getId() == -1) {
                    view2.setId(View.generateViewId());
                }
                if (view2.getParent() != null) {
                    ((ViewGroup) view2.getParent()).removeView(view2);
                }
                constraintLayout.addView(view2);
                view2.setVisibility(4);
            }
        }
    }

    public final void applyConstraints(ClockSection clockSection, ConstraintLayout constraintLayout, boolean z, TransitionSet transitionSet) {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        clockSection.applyConstraints(constraintSet);
        if (z) {
            if (transitionSet != null) {
                TransitionManager.beginDelayedTransition(constraintLayout, transitionSet);
            } else {
                TransitionManager.beginDelayedTransition(constraintLayout, defaultTransition);
            }
        }
        constraintSet.applyTo(constraintLayout);
    }

    public final void cleanupClockViews(ClockController clockController, ConstraintLayout constraintLayout, Layer layer) {
        if (clockController != null) {
            for (View view : clockController.getSmallClock().getLayout().getViews()) {
                if (layer != null) {
                    layer.removeView(view);
                }
                constraintLayout.removeView(view);
            }
            Iterator<T> it = clockController.getLargeClock().getLayout().getViews().iterator();
            while (it.hasNext()) {
                constraintLayout.removeView((View) it.next());
            }
        }
    }

    public final void updateBurnInLayer(ConstraintLayout constraintLayout, KeyguardClockViewModel keyguardClockViewModel, ClockSize clockSize) {
        Layer burnInLayer = keyguardClockViewModel.getBurnInLayer();
        ClockController clockController = (ClockController) keyguardClockViewModel.getCurrentClock().getValue();
        if (clockController != null) {
            int iOrdinal = clockSize.ordinal();
            if (iOrdinal == 0) {
                for (View view : clockController.getSmallClock().getLayout().getViews()) {
                    if (burnInLayer != null) {
                        burnInLayer.addView(view);
                    }
                }
            } else if (iOrdinal != 1) {
                Log.w(TAG, "Unknown clock size: " + clockSize);
            } else {
                for (View view2 : clockController.getSmallClock().getLayout().getViews()) {
                    if (burnInLayer != null) {
                        burnInLayer.removeView(view2);
                    }
                }
            }
        }
        Layer burnInLayer2 = keyguardClockViewModel.getBurnInLayer();
        if (burnInLayer2 != null) {
            burnInLayer2.updatePostLayout();
        }
    }
}
