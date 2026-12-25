package com.oplus.systemui.keyguard.ui.binder;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx;
import com.android.systemui.keyguard.shared.quickaffordance.ExtendAction;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel;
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
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ View $ambientIndicationArea;
    final /* synthetic */ Context $context;
    final /* synthetic */ OplusKeyguardDependencyEx $keyguardDependencyEx;
    final /* synthetic */ OplusKeyguardBottomAreaController $oplusKeyguardBottomAreaController;
    final /* synthetic */ OplusKeyguardStyleBaseUIControllerImpl $oplusKeyguardStyleBaseUIController;
    final /* synthetic */ OplusKeyguardUnlockAnimationControllerExImpl $oplusKeyguardUnlockAnimationController;
    final /* synthetic */ Ref$IntRef $startViewVisibilityRecord;
    final /* synthetic */ ViewGroup $view;
    final /* synthetic */ OplusKeyguardBottomAreaViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.ui.binder.OplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ View $ambientIndicationArea;
        final /* synthetic */ Context $context;
        final /* synthetic */ OplusKeyguardDependencyEx $keyguardDependencyEx;
        final /* synthetic */ OplusKeyguardBottomAreaController $oplusKeyguardBottomAreaController;
        final /* synthetic */ OplusKeyguardStyleBaseUIControllerImpl $oplusKeyguardStyleBaseUIController;
        final /* synthetic */ OplusKeyguardUnlockAnimationControllerExImpl $oplusKeyguardUnlockAnimationController;
        final /* synthetic */ Ref$IntRef $startViewVisibilityRecord;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ OplusKeyguardBottomAreaViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.ui.binder.OplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C07281 extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            final /* synthetic */ Ref$ObjectRef<ExtendAction> $currentStartButtonAction;
            final /* synthetic */ OplusKeyguardBottomAreaController $oplusKeyguardBottomAreaController;
            final /* synthetic */ OplusKeyguardStyleBaseUIControllerImpl $oplusKeyguardStyleBaseUIController;
            final /* synthetic */ OplusKeyguardUnlockAnimationControllerExImpl $oplusKeyguardUnlockAnimationController;
            final /* synthetic */ Ref$IntRef $startViewVisibilityRecord;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ OplusKeyguardBottomAreaViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.ui.binder.OplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1$1$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes2.dex */
            public final class C07291 implements FlowCollector {
                public /* synthetic */ Context $context;
                public /* synthetic */ Ref$ObjectRef $currentStartButtonAction;
                public /* synthetic */ OplusKeyguardBottomAreaController $oplusKeyguardBottomAreaController;
                public /* synthetic */ OplusKeyguardStyleBaseUIControllerImpl $oplusKeyguardStyleBaseUIController;
                public /* synthetic */ OplusKeyguardUnlockAnimationControllerExImpl $oplusKeyguardUnlockAnimationController;
                public /* synthetic */ Ref$IntRef $startViewVisibilityRecord;
                public /* synthetic */ ViewGroup $view;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r8v2, types: [T, com.android.systemui.keyguard.shared.quickaffordance.ExtendAction] */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                    KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel = (KeyguardQuickAffordanceViewModel) obj;
                    Ref$IntRef ref$IntRef = this.$startViewVisibilityRecord;
                    Ref$ObjectRef ref$ObjectRef = this.$currentStartButtonAction;
                    OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl = this.$oplusKeyguardStyleBaseUIController;
                    ImageView startButton = oplusKeyguardStyleBaseUIControllerImpl.getStartButton();
                    ImageView imageView = (ImageView) this.$view.findViewById(R.id.start_button);
                    if (!Intrinsics.areEqual(startButton, imageView)) {
                        imageView.setVisibility(8);
                    } else if (Intrinsics.areEqual(Boxing.boxBoolean(false), oplusKeyguardStyleBaseUIControllerImpl.isPluginAvailable())) {
                        imageView.setVisibility(0);
                    }
                    OplusKeyguardBottomAreaViewBinder.access$updateButton(OplusKeyguardBottomAreaViewBinder.INSTANCE, this.$context, startButton, keyguardQuickAffordanceViewModel, this.$oplusKeyguardUnlockAnimationController, this.$oplusKeyguardBottomAreaController, (ExtendAction) ref$ObjectRef.element);
                    ref$ObjectRef.element = keyguardQuickAffordanceViewModel.getExtendAction();
                    OplusKeyguardBottomAreaControllerEx oplusKeyguardBottomAreaController = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController();
                    oplusKeyguardBottomAreaController.setCurrentStartSelection(keyguardQuickAffordanceViewModel.getConfigKey());
                    int visibility = startButton != null ? startButton.getVisibility() : 8;
                    if (visibility != ref$IntRef.element || oplusKeyguardBottomAreaController.needUpdateStudySpace(visibility)) {
                        ref$IntRef.element = visibility;
                        oplusKeyguardBottomAreaController.updateStudySpaceVisibility();
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C07281(OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel, OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl, ViewGroup viewGroup, Context context, OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl, OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController, Ref$ObjectRef ref$ObjectRef, Ref$IntRef ref$IntRef, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = oplusKeyguardBottomAreaViewModel;
                this.$oplusKeyguardStyleBaseUIController = oplusKeyguardStyleBaseUIControllerImpl;
                this.$view = viewGroup;
                this.$context = context;
                this.$oplusKeyguardUnlockAnimationController = oplusKeyguardUnlockAnimationControllerExImpl;
                this.$oplusKeyguardBottomAreaController = oplusKeyguardBottomAreaController;
                this.$currentStartButtonAction = ref$ObjectRef;
                this.$startViewVisibilityRecord = ref$IntRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C07281(this.$viewModel, this.$oplusKeyguardStyleBaseUIController, this.$view, this.$context, this.$oplusKeyguardUnlockAnimationController, this.$oplusKeyguardBottomAreaController, this.$currentStartButtonAction, this.$startViewVisibilityRecord, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07281) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow startButton = this.$viewModel.getStartButton();
                    OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl = this.$oplusKeyguardStyleBaseUIController;
                    ViewGroup viewGroup = this.$view;
                    Context context = this.$context;
                    OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl = this.$oplusKeyguardUnlockAnimationController;
                    OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = this.$oplusKeyguardBottomAreaController;
                    Ref$ObjectRef<ExtendAction> ref$ObjectRef = this.$currentStartButtonAction;
                    Ref$IntRef ref$IntRef = this.$startViewVisibilityRecord;
                    C07291 c07291 = new C07291();
                    c07291.$oplusKeyguardStyleBaseUIController = oplusKeyguardStyleBaseUIControllerImpl;
                    c07291.$view = viewGroup;
                    c07291.$context = context;
                    c07291.$oplusKeyguardUnlockAnimationController = oplusKeyguardUnlockAnimationControllerExImpl;
                    c07291.$oplusKeyguardBottomAreaController = oplusKeyguardBottomAreaController;
                    c07291.$currentStartButtonAction = ref$ObjectRef;
                    c07291.$startViewVisibilityRecord = ref$IntRef;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (startButton.collect(c07291, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.keyguard.ui.binder.OplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            final /* synthetic */ Ref$ObjectRef<ExtendAction> $currentEndButtonAction;
            final /* synthetic */ OplusKeyguardBottomAreaController $oplusKeyguardBottomAreaController;
            final /* synthetic */ OplusKeyguardStyleBaseUIControllerImpl $oplusKeyguardStyleBaseUIController;
            final /* synthetic */ OplusKeyguardUnlockAnimationControllerExImpl $oplusKeyguardUnlockAnimationController;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ OplusKeyguardBottomAreaViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.ui.binder.OplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1$1$2$1, reason: invalid class name and collision with other inner class name */
            public final class C07301 implements FlowCollector {
                public /* synthetic */ Context $context;
                public /* synthetic */ Ref$ObjectRef $currentEndButtonAction;
                public /* synthetic */ OplusKeyguardBottomAreaController $oplusKeyguardBottomAreaController;
                public /* synthetic */ OplusKeyguardStyleBaseUIControllerImpl $oplusKeyguardStyleBaseUIController;
                public /* synthetic */ OplusKeyguardUnlockAnimationControllerExImpl $oplusKeyguardUnlockAnimationController;
                public /* synthetic */ ViewGroup $view;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v6, types: [T, com.android.systemui.keyguard.shared.quickaffordance.ExtendAction] */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                    KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel = (KeyguardQuickAffordanceViewModel) obj;
                    Ref$ObjectRef ref$ObjectRef = this.$currentEndButtonAction;
                    OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl = this.$oplusKeyguardStyleBaseUIController;
                    ImageView endButton = oplusKeyguardStyleBaseUIControllerImpl.getEndButton();
                    ImageView imageView = (ImageView) this.$view.findViewById(R.id.end_button);
                    if (!Intrinsics.areEqual(endButton, imageView)) {
                        imageView.setVisibility(8);
                    } else if (Intrinsics.areEqual(Boxing.boxBoolean(false), oplusKeyguardStyleBaseUIControllerImpl.isPluginAvailable())) {
                        imageView.setVisibility(0);
                    }
                    OplusKeyguardBottomAreaViewBinder.access$updateButton(OplusKeyguardBottomAreaViewBinder.INSTANCE, this.$context, endButton, keyguardQuickAffordanceViewModel, this.$oplusKeyguardUnlockAnimationController, this.$oplusKeyguardBottomAreaController, (ExtendAction) ref$ObjectRef.element);
                    ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().setCurrentEndSelection(keyguardQuickAffordanceViewModel.getConfigKey());
                    ref$ObjectRef.element = keyguardQuickAffordanceViewModel.getExtendAction();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel, OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl, ViewGroup viewGroup, Context context, OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl, OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = oplusKeyguardBottomAreaViewModel;
                this.$oplusKeyguardStyleBaseUIController = oplusKeyguardStyleBaseUIControllerImpl;
                this.$view = viewGroup;
                this.$context = context;
                this.$oplusKeyguardUnlockAnimationController = oplusKeyguardUnlockAnimationControllerExImpl;
                this.$oplusKeyguardBottomAreaController = oplusKeyguardBottomAreaController;
                this.$currentEndButtonAction = ref$ObjectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$viewModel, this.$oplusKeyguardStyleBaseUIController, this.$view, this.$context, this.$oplusKeyguardUnlockAnimationController, this.$oplusKeyguardBottomAreaController, this.$currentEndButtonAction, continuation);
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
                    Flow endButton = this.$viewModel.getEndButton();
                    OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl = this.$oplusKeyguardStyleBaseUIController;
                    ViewGroup viewGroup = this.$view;
                    Context context = this.$context;
                    OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl = this.$oplusKeyguardUnlockAnimationController;
                    OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = this.$oplusKeyguardBottomAreaController;
                    Ref$ObjectRef<ExtendAction> ref$ObjectRef = this.$currentEndButtonAction;
                    C07301 c07301 = new C07301();
                    c07301.$oplusKeyguardStyleBaseUIController = oplusKeyguardStyleBaseUIControllerImpl;
                    c07301.$view = viewGroup;
                    c07301.$context = context;
                    c07301.$oplusKeyguardUnlockAnimationController = oplusKeyguardUnlockAnimationControllerExImpl;
                    c07301.$oplusKeyguardBottomAreaController = oplusKeyguardBottomAreaController;
                    c07301.$currentEndButtonAction = ref$ObjectRef;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (endButton.collect(c07301, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.keyguard.ui.binder.OplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1$1$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ View $ambientIndicationArea;
            final /* synthetic */ OplusKeyguardDependencyEx $keyguardDependencyEx;
            final /* synthetic */ OplusKeyguardBottomAreaViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel, View view, OplusKeyguardDependencyEx oplusKeyguardDependencyEx, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = oplusKeyguardBottomAreaViewModel;
                this.$ambientIndicationArea = view;
                this.$keyguardDependencyEx = oplusKeyguardDependencyEx;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$viewModel, this.$ambientIndicationArea, this.$keyguardDependencyEx, continuation);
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
                    Flow alpha = this.$viewModel.getAlpha();
                    View view = this.$ambientIndicationArea;
                    OplusKeyguardDependencyEx oplusKeyguardDependencyEx = this.$keyguardDependencyEx;
                    OplusKeyguardBottomAreaViewBinder$updateButtonAlpha$4 oplusKeyguardBottomAreaViewBinder$updateButtonAlpha$4 = new OplusKeyguardBottomAreaViewBinder$updateButtonAlpha$4(1);
                    oplusKeyguardBottomAreaViewBinder$updateButtonAlpha$4.$viewId = view;
                    oplusKeyguardBottomAreaViewBinder$updateButtonAlpha$4.$oplusKeyguardStyleBaseUIController = oplusKeyguardDependencyEx;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (alpha.collect(oplusKeyguardBottomAreaViewBinder$updateButtonAlpha$4, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.keyguard.ui.binder.OplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1$1$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ OplusKeyguardBottomAreaViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.ui.binder.OplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1$1$4$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes4.dex */
            public final class C07311 implements FlowCollector {
                public /* synthetic */ ViewGroup $view;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    float fFloatValue = ((Number) obj).floatValue();
                    OplusKeyguardBottomAreaViewBinder oplusKeyguardBottomAreaViewBinder = OplusKeyguardBottomAreaViewBinder.INSTANCE;
                    ViewGroup viewGroup = this.$view;
                    oplusKeyguardBottomAreaViewBinder.getClass();
                    viewGroup.setScaleX(fFloatValue);
                    viewGroup.setScaleY(fFloatValue);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel, ViewGroup viewGroup, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = oplusKeyguardBottomAreaViewModel;
                this.$view = viewGroup;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$viewModel, this.$view, continuation);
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
                    Flow bottomAreaScale = this.$viewModel.getBottomAreaScale();
                    ViewGroup viewGroup = this.$view;
                    C07311 c07311 = new C07311();
                    c07311.$view = viewGroup;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (bottomAreaScale.collect(c07311, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.keyguard.ui.binder.OplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1$1$5, reason: invalid class name */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusKeyguardBottomAreaController $oplusKeyguardBottomAreaController;
            final /* synthetic */ OplusKeyguardStyleBaseUIControllerImpl $oplusKeyguardStyleBaseUIController;
            final /* synthetic */ OplusKeyguardBottomAreaViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel, OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl, OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = oplusKeyguardBottomAreaViewModel;
                this.$oplusKeyguardStyleBaseUIController = oplusKeyguardStyleBaseUIControllerImpl;
                this.$oplusKeyguardBottomAreaController = oplusKeyguardBottomAreaController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.$viewModel, this.$oplusKeyguardStyleBaseUIController, this.$oplusKeyguardBottomAreaController, continuation);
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
                    OplusKeyguardBottomAreaViewBinder oplusKeyguardBottomAreaViewBinder = OplusKeyguardBottomAreaViewBinder.INSTANCE;
                    Flow startButton = this.$viewModel.getStartButton();
                    Flow buttonAlpha = this.$viewModel.getButtonAlpha();
                    Flow baseUIStateFlow = this.$oplusKeyguardStyleBaseUIController.getBaseUIStateFlow();
                    Flow dragOverrideAlphaFlow = this.$oplusKeyguardBottomAreaController.getDragOverrideAlphaFlow(true);
                    OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl = this.$oplusKeyguardStyleBaseUIController;
                    this.label = 1;
                    if (OplusKeyguardBottomAreaViewBinder.access$updateButtonAlpha(oplusKeyguardBottomAreaViewBinder, "bottom_start", startButton, buttonAlpha, baseUIStateFlow, dragOverrideAlphaFlow, oplusKeyguardStyleBaseUIControllerImpl, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.keyguard.ui.binder.OplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1$1$6, reason: invalid class name */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusKeyguardBottomAreaController $oplusKeyguardBottomAreaController;
            final /* synthetic */ OplusKeyguardStyleBaseUIControllerImpl $oplusKeyguardStyleBaseUIController;
            final /* synthetic */ OplusKeyguardBottomAreaViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel, OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl, OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = oplusKeyguardBottomAreaViewModel;
                this.$oplusKeyguardStyleBaseUIController = oplusKeyguardStyleBaseUIControllerImpl;
                this.$oplusKeyguardBottomAreaController = oplusKeyguardBottomAreaController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass6(this.$viewModel, this.$oplusKeyguardStyleBaseUIController, this.$oplusKeyguardBottomAreaController, continuation);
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
                    OplusKeyguardBottomAreaViewBinder oplusKeyguardBottomAreaViewBinder = OplusKeyguardBottomAreaViewBinder.INSTANCE;
                    Flow endButton = this.$viewModel.getEndButton();
                    Flow buttonAlpha = this.$viewModel.getButtonAlpha();
                    Flow baseUIStateFlow = this.$oplusKeyguardStyleBaseUIController.getBaseUIStateFlow();
                    Flow dragOverrideAlphaFlow = this.$oplusKeyguardBottomAreaController.getDragOverrideAlphaFlow(false);
                    OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl = this.$oplusKeyguardStyleBaseUIController;
                    this.label = 1;
                    if (OplusKeyguardBottomAreaViewBinder.access$updateButtonAlpha(oplusKeyguardBottomAreaViewBinder, "bottom_end", endButton, buttonAlpha, baseUIStateFlow, dragOverrideAlphaFlow, oplusKeyguardStyleBaseUIControllerImpl, this) == coroutine_suspended) {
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
        public AnonymousClass1(OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel, OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl, ViewGroup viewGroup, Context context, OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl, OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController, Ref$IntRef ref$IntRef, View view, OplusKeyguardDependencyEx oplusKeyguardDependencyEx, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = oplusKeyguardBottomAreaViewModel;
            this.$oplusKeyguardStyleBaseUIController = oplusKeyguardStyleBaseUIControllerImpl;
            this.$view = viewGroup;
            this.$context = context;
            this.$oplusKeyguardUnlockAnimationController = oplusKeyguardUnlockAnimationControllerExImpl;
            this.$oplusKeyguardBottomAreaController = oplusKeyguardBottomAreaController;
            this.$startViewVisibilityRecord = ref$IntRef;
            this.$ambientIndicationArea = view;
            this.$keyguardDependencyEx = oplusKeyguardDependencyEx;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$oplusKeyguardStyleBaseUIController, this.$view, this.$context, this.$oplusKeyguardUnlockAnimationController, this.$oplusKeyguardBottomAreaController, this.$startViewVisibilityRecord, this.$ambientIndicationArea, this.$keyguardDependencyEx, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [T, com.android.systemui.keyguard.shared.quickaffordance.ExtendAction$Invalid] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
            ?? r1 = ExtendAction.Invalid.INSTANCE;
            ref$ObjectRefM.element = r1;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = r1;
            CoroutineTracingKt.launchTraced$default(coroutineScope, "OplusKeyguardBottomAreaViewBinder#viewModel.startButton", null, null, new C07281(this.$viewModel, this.$oplusKeyguardStyleBaseUIController, this.$view, this.$context, this.$oplusKeyguardUnlockAnimationController, this.$oplusKeyguardBottomAreaController, ref$ObjectRefM, this.$startViewVisibilityRecord, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "OplusKeyguardBottomAreaViewBinder#viewModel.endButton", null, null, new AnonymousClass2(this.$viewModel, this.$oplusKeyguardStyleBaseUIController, this.$view, this.$context, this.$oplusKeyguardUnlockAnimationController, this.$oplusKeyguardBottomAreaController, ref$ObjectRef, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "OplusKeyguardBottomAreaViewBinder#viewModel.alpha", null, null, new AnonymousClass3(this.$viewModel, this.$ambientIndicationArea, this.$keyguardDependencyEx, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "OplusKeyguardBottomAreaViewBinder#updateBottomAreaScale", Dispatchers.getMain().getImmediate(), null, new AnonymousClass4(this.$viewModel, this.$view, null), 4);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "OplusKeyguardBottomAreaViewBinder#updateButtonAlpha", Dispatchers.getMain().getImmediate(), null, new AnonymousClass5(this.$viewModel, this.$oplusKeyguardStyleBaseUIController, this.$oplusKeyguardBottomAreaController, null), 4);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "OplusKeyguardBottomAreaViewBinder#updateButtonAlpha", Dispatchers.getMain().getImmediate(), null, new AnonymousClass6(this.$viewModel, this.$oplusKeyguardStyleBaseUIController, this.$oplusKeyguardBottomAreaController, null), 4);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1(OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel, OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl, ViewGroup viewGroup, Context context, OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl, OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController, Ref$IntRef ref$IntRef, View view, OplusKeyguardDependencyEx oplusKeyguardDependencyEx, Continuation continuation) {
        super(3, continuation);
        this.$viewModel = oplusKeyguardBottomAreaViewModel;
        this.$oplusKeyguardStyleBaseUIController = oplusKeyguardStyleBaseUIControllerImpl;
        this.$view = viewGroup;
        this.$context = context;
        this.$oplusKeyguardUnlockAnimationController = oplusKeyguardUnlockAnimationControllerExImpl;
        this.$oplusKeyguardBottomAreaController = oplusKeyguardBottomAreaController;
        this.$startViewVisibilityRecord = ref$IntRef;
        this.$ambientIndicationArea = view;
        this.$keyguardDependencyEx = oplusKeyguardDependencyEx;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1 oplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1 = new OplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1(this.$viewModel, this.$oplusKeyguardStyleBaseUIController, this.$view, this.$context, this.$oplusKeyguardUnlockAnimationController, this.$oplusKeyguardBottomAreaController, this.$startViewVisibilityRecord, this.$ambientIndicationArea, this.$keyguardDependencyEx, (Continuation) obj3);
        oplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1.L$0 = (LifecycleOwner) obj;
        return oplusKeyguardBottomAreaViewBinder$bind$disposableHandle$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$oplusKeyguardStyleBaseUIController, this.$view, this.$context, this.$oplusKeyguardUnlockAnimationController, this.$oplusKeyguardBottomAreaController, this.$startViewVisibilityRecord, this.$ambientIndicationArea, this.$keyguardDependencyEx, null);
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
