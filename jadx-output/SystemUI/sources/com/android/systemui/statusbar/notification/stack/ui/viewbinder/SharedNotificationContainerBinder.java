package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import android.animation.ValueAnimator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.common.ui.view.ViewExtKt;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.ui.viewmodel.ViewStateAccessor;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.shade.NotificationPanelView;
import com.android.systemui.shade.NotificationPanelViewControllerEx;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.NotificationStackSizeCalculator;
import com.android.systemui.statusbar.notification.stack.ui.view.SharedNotificationContainer;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.oplus.systemui.notification.container.OplusNotificationContainerEx;
import com.oplus.systemui.notification.container.OplusNotificationContainerExImpl;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SharedNotificationContainerBinder {
    private final CoroutineContext androidUiDispatcher;
    private final Function2 calculateMaxNotifications;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final NotificationStackScrollLayoutController controller;
    private final KeyguardInteractor keyguardInteractor;
    private final CoroutineDispatcher mainImmediateDispatcher;
    private final NotificationPanelView notificationPanelView;
    private final NotificationScrollViewBinder notificationScrollViewBinder;
    private final NotificationStackSizeCalculator notificationStackSizeCalculator;
    private final NotificationPanelViewControllerEx oldPanelViewExt;
    private final Lazy oplusLockscreenShadeTransitionController;
    private final Lazy oplusNotificationContainerEx;
    private final PowerInteractor powerInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ SharedNotificationContainer $view;
        final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SharedNotificationContainerBinder this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C04861 extends SuspendLambda implements Function2 {
            final /* synthetic */ SharedNotificationContainer $view;
            final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SharedNotificationContainerBinder this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C04871 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainer $view;
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes.dex */
                public final class C04881 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object $view;
                    public /* synthetic */ SharedNotificationContainerBinder this$0;

                    public /* synthetic */ C04881(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) throws Throwable {
                        NotificationStackScrollLayout notificationStackScrollLayout;
                        boolean z = false;
                        switch (this.$r8$classId) {
                            case 0:
                                SharedNotificationContainerViewModel.ConfigurationBasedDimensions configurationBasedDimensions = (SharedNotificationContainerViewModel.ConfigurationBasedDimensions) obj;
                                SharedNotificationContainer sharedNotificationContainer = (SharedNotificationContainer) this.$view;
                                SharedNotificationContainerViewModel.HorizontalPosition horizontalPosition = configurationBasedDimensions.getHorizontalPosition();
                                int marginStart = configurationBasedDimensions.getMarginStart();
                                int marginTop = configurationBasedDimensions.getMarginTop();
                                int marginEnd = configurationBasedDimensions.getMarginEnd();
                                int marginBottom = configurationBasedDimensions.getMarginBottom();
                                SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                                float alpha = sharedNotificationContainerBinder.controller.getAlpha();
                                int i = SharedNotificationContainer.$r8$clinit;
                                sharedNotificationContainer.updateConstraints(horizontalPosition, marginStart, marginTop, marginEnd, marginBottom, alpha, false);
                                sharedNotificationContainerBinder.controller.setOverExpansion(0.0f);
                                sharedNotificationContainerBinder.controller.setOverScrollAmount(0);
                                break;
                            default:
                                float fFloatValue = ((Number) obj).floatValue();
                                SharedNotificationContainerBinder sharedNotificationContainerBinder2 = this.this$0;
                                if ((((Boolean) ((SharedNotificationContainerViewModel) this.$view).isOnLockscreenWithoutShade().getValue()).booleanValue() && ((OplusLockscreenShadeTransitionControllerEx) sharedNotificationContainerBinder2.oplusLockscreenShadeTransitionController.get()).isAnimRunning()) || ((notificationStackScrollLayout = sharedNotificationContainerBinder2.controller.mView) != null && notificationStackScrollLayout.mNeedsAnimation && (!notificationStackScrollLayout.mChildrenToAddAnimated.isEmpty() || !notificationStackScrollLayout.mChildrenToRemoveAnimated.isEmpty()))) {
                                    z = true;
                                }
                                sharedNotificationContainerBinder2.controller.mView.updateTopPadding(fFloatValue, z);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C04871(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainer sharedNotificationContainer, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.$view = sharedNotificationContainer;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C04871(this.$viewModel, this.$view, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C04871) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow configurationBasedDimensions = this.$viewModel.getConfigurationBasedDimensions();
                        SharedNotificationContainer sharedNotificationContainer = this.$view;
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C04881 c04881 = new C04881(0);
                        c04881.$view = sharedNotificationContainer;
                        c04881.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (configurationBasedDimensions.collect(c04881, this) == coroutine_suspended) {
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
            public C04861(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainer sharedNotificationContainer, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = sharedNotificationContainerViewModel;
                this.$view = sharedNotificationContainer;
                this.this$0 = sharedNotificationContainerBinder;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C04861 c04861 = new C04861(this.$viewModel, this.$view, this.this$0, continuation);
                c04861.L$0 = obj;
                return c04861;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04861) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, null, null, new C04871(this.$viewModel, this.$view, this.this$0, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainer sharedNotificationContainer, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = sharedNotificationContainerViewModel;
            this.$view = sharedNotificationContainer;
            this.this$0 = sharedNotificationContainerBinder;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$view, this.this$0, (Continuation) obj3);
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
                C04861 c04861 = new C04861(this.$viewModel, this.$view, this.this$0, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c04861, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ SharedNotificationContainer $view;
        final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
        final /* synthetic */ ViewStateAccessor $viewState;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ SharedNotificationContainer $view;
            final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
            final /* synthetic */ ViewStateAccessor $viewState;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SharedNotificationContainerBinder this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes7.dex */
            final class C04891 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes4.dex */
                public final class C04901 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object this$0;

                    public /* synthetic */ C04901(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                if (((Boolean) obj).booleanValue()) {
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    SharedNotificationContainerBinder sharedNotificationContainerBinder = (SharedNotificationContainerBinder) this.this$0;
                                    valueAnimatorOfFloat.setDuration(250L);
                                    SharedNotificationContainerBinder$bind$2$1$1$1$1$1 sharedNotificationContainerBinder$bind$2$1$1$1$1$1 = new SharedNotificationContainerBinder$bind$2$1$1$1$1$1();
                                    sharedNotificationContainerBinder$bind$2$1$1$1$1$1.this$0 = sharedNotificationContainerBinder;
                                    VarHandle.storeStoreFence();
                                    valueAnimatorOfFloat.addUpdateListener(sharedNotificationContainerBinder$bind$2$1$1$1$1$1);
                                    valueAnimatorOfFloat.start();
                                }
                                break;
                            case 1:
                                ((SharedNotificationContainerBinder) this.this$0).controller.setMaxAlphaForGlanceableHub(((Number) obj).floatValue());
                                break;
                            case 2:
                                int iIntValue = ((Number) obj).intValue();
                                SharedNotificationContainerBinder sharedNotificationContainerBinder2 = (SharedNotificationContainerBinder) this.this$0;
                                ((OplusNotificationContainerEx) sharedNotificationContainerBinder2.oplusNotificationContainerEx.get()).setMaxAllowedKeyguardNotifications(iIntValue);
                                sharedNotificationContainerBinder2.controller.setMaxDisplayedNotifications(iIntValue);
                                break;
                            case 3:
                                ((SharedNotificationContainerBinder) this.this$0).controller.setTranslationY(((Number) obj).floatValue());
                                break;
                            case 4:
                                ((SharedNotificationContainerBinder) this.this$0).getKeyguardInteractor().setNotificationStackAbsoluteBottom(((Number) r4.component2()).intValue() + ((Number) ((Pair) obj).component1()).floatValue());
                                break;
                            case 5:
                                ((SharedNotificationContainerBinder) this.this$0).controller.setTranslationX(((Number) obj).floatValue());
                                break;
                            case 6:
                                float fFloatValue = ((Number) obj).floatValue();
                                SharedNotificationContainerBinder sharedNotificationContainerBinder3 = (SharedNotificationContainerBinder) this.this$0;
                                boolean z = false;
                                boolean z2 = ((OplusLockscreenShadeTransitionControllerEx) sharedNotificationContainerBinder3.oplusLockscreenShadeTransitionController.get()).shouldHoldLockscreenShadeExpansion() && fFloatValue != 1.0f;
                                if (fFloatValue == 0.0f && !((WakefulnessModel) sharedNotificationContainerBinder3.powerInteractor.getDetailedWakefulness().getValue()).isAwake()) {
                                    z = true;
                                }
                                if (z2 && !z) {
                                    break;
                                } else {
                                    ((OplusNotificationContainerEx) sharedNotificationContainerBinder3.oplusNotificationContainerEx.get()).onMaxAlphaForKeyguard(fFloatValue);
                                    sharedNotificationContainerBinder3.controller.setMaxAlphaForKeyguard(fFloatValue, "SharedNotificationContainerVB");
                                    break;
                                }
                                break;
                            case 7:
                                ((SharedNotificationContainerBinder) this.this$0).controller.setMaxAlphaFromView(((Number) obj).floatValue());
                                break;
                            case 8:
                                ((SharedNotificationContainerBinder) this.this$0).controller.setBlurRadius(((Number) obj).floatValue());
                                break;
                            default:
                                float fFloatValue2 = ((Number) obj).floatValue();
                                SharedNotificationContainer sharedNotificationContainer = (SharedNotificationContainer) this.this$0;
                                sharedNotificationContainer.setScaleX(fFloatValue2);
                                sharedNotificationContainer.setScaleY(fFloatValue2);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C04891(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C04891(this.$viewModel, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C04891) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow shadeCollapseFadeIn = this.$viewModel.getShadeCollapseFadeIn();
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C04901 c04901 = new C04901(0);
                        c04901.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (shadeCollapseFadeIn.collect(c04901, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$10, reason: invalid class name */
            /* loaded from: classes7.dex */
            final class AnonymousClass10 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass10(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass10(this.$viewModel, this.this$0, continuation);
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
                        Flow glanceableHubAlpha = this.$viewModel.getGlanceableHubAlpha();
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C04891.C04901 c04901 = new C04891.C04901(i2);
                        c04901.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (glanceableHubAlpha.collect(c04901, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$11, reason: invalid class name */
            /* loaded from: classes7.dex */
            final class AnonymousClass11 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainer $view;
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass11(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainer sharedNotificationContainer, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.$view = sharedNotificationContainer;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass11(this.$viewModel, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass11) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow viewScale = this.$viewModel.getViewScale();
                        SharedNotificationContainer sharedNotificationContainer = this.$view;
                        C04891.C04901 c04901 = new C04891.C04901(9);
                        c04901.this$0 = sharedNotificationContainer;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (viewScale.collect(c04901, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$2, reason: invalid class name and collision with other inner class name */
            final class C04912 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C04912(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C04912(this.$viewModel, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C04912) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow maxNotifications = this.$viewModel.getMaxNotifications(this.this$0.calculateMaxNotifications);
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C04891.C04901 c04901 = new C04891.C04901(2);
                        c04901.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (maxNotifications.collect(c04901, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.this$0, continuation);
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
                        StateFlow topPosition = this.$viewModel.getTopPosition();
                        SharedNotificationContainerViewModel sharedNotificationContainerViewModel = this.$viewModel;
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        AnonymousClass1.C04861.C04871.C04881 c04881 = new AnonymousClass1.C04861.C04871.C04881(i2);
                        c04881.$view = sharedNotificationContainerViewModel;
                        c04881.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (topPosition.collect(c04881, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$4, reason: invalid class name */
            /* loaded from: classes7.dex */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.this$0, continuation);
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
                        Flow translationY = this.$viewModel.getTranslationY();
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C04891.C04901 c04901 = new C04891.C04901(3);
                        c04901.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (translationY.collect(c04901, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$5$5, reason: invalid class name and collision with other inner class name */
                final /* synthetic */ class C04925 extends AdaptedFunctionReference implements Function3 {
                    public static final C04925 INSTANCE = new C04925();

                    public C04925() {
                        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return new Pair(Boxing.boxFloat(((Number) obj).floatValue()), Boxing.boxInt(((Number) obj2).intValue()));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.this$0, continuation);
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
                        SharedNotificationContainerViewModel sharedNotificationContainerViewModel = this.$viewModel;
                        Function2 function2 = this.this$0.calculateMaxNotifications;
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        SharedNotificationContainerBinder$$ExternalSyntheticLambda2 sharedNotificationContainerBinder$$ExternalSyntheticLambda2 = new SharedNotificationContainerBinder$$ExternalSyntheticLambda2(i2);
                        sharedNotificationContainerBinder$$ExternalSyntheticLambda2.f$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        Flow notificationStackAbsoluteBottomOnLockscreen = sharedNotificationContainerViewModel.getNotificationStackAbsoluteBottomOnLockscreen(function2, sharedNotificationContainerBinder$$ExternalSyntheticLambda2);
                        Flow configurationBasedDimensions = this.$viewModel.getConfigurationBasedDimensions();
                        SharedNotificationContainerBinder$bind$2$1$5$invokeSuspend$$inlined$map$1 sharedNotificationContainerBinder$bind$2$1$5$invokeSuspend$$inlined$map$1 = new SharedNotificationContainerBinder$bind$2$1$5$invokeSuspend$$inlined$map$1();
                        sharedNotificationContainerBinder$bind$2$1$5$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = configurationBasedDimensions;
                        VarHandle.storeStoreFence();
                        Flow flowCombine = FlowKt.combine(notificationStackAbsoluteBottomOnLockscreen, sharedNotificationContainerBinder$bind$2$1$5$invokeSuspend$$inlined$map$1, C04925.INSTANCE);
                        SharedNotificationContainerBinder sharedNotificationContainerBinder2 = this.this$0;
                        C04891.C04901 c04901 = new C04891.C04901(4);
                        c04901.this$0 = sharedNotificationContainerBinder2;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowCombine.collect(c04901, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$6, reason: invalid class name */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$viewModel, this.this$0, continuation);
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
                        Flow translationX = this.$viewModel.getTranslationX();
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C04891.C04901 c04901 = new C04891.C04901(5);
                        c04901.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (translationX.collect(c04901, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$7, reason: invalid class name */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                final /* synthetic */ ViewStateAccessor $viewState;
                private /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(SharedNotificationContainerBinder sharedNotificationContainerBinder, SharedNotificationContainerViewModel sharedNotificationContainerViewModel, ViewStateAccessor viewStateAccessor, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = sharedNotificationContainerBinder;
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.$viewState = viewStateAccessor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass7 anonymousClass7 = new AnonymousClass7(this.this$0, this.$viewModel, this.$viewState, continuation);
                    anonymousClass7.L$0 = obj;
                    return anonymousClass7;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowMapNotificationKeyguardAlphaFlow = ((OplusNotificationContainerEx) this.this$0.oplusNotificationContainerEx.get()).mapNotificationKeyguardAlphaFlow(this.$viewModel.keyguardAlpha(this.$viewState, coroutineScope));
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C04891.C04901 c04901 = new C04891.C04901(6);
                        c04901.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.label = 1;
                        if (flowMapNotificationKeyguardAlphaFlow.collect(c04901, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$8, reason: invalid class name */
            final class AnonymousClass8 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass8(this.$viewModel, this.this$0, continuation);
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
                        StateFlow panelAlpha = this.$viewModel.getPanelAlpha();
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C04891.C04901 c04901 = new C04891.C04901(7);
                        c04901.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (panelAlpha.collect(c04901, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$2$1$9, reason: invalid class name */
            final class AnonymousClass9 extends SuspendLambda implements Function2 {
                final /* synthetic */ SharedNotificationContainerViewModel $viewModel;
                int label;
                final /* synthetic */ SharedNotificationContainerBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass9(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, SharedNotificationContainerBinder sharedNotificationContainerBinder, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = sharedNotificationContainerViewModel;
                    this.this$0 = sharedNotificationContainerBinder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass9(this.$viewModel, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass9) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow blurRadius = this.$viewModel.getBlurRadius();
                        SharedNotificationContainerBinder sharedNotificationContainerBinder = this.this$0;
                        C04891.C04901 c04901 = new C04891.C04901(8);
                        c04901.this$0 = sharedNotificationContainerBinder;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (blurRadius.collect(c04901, this) == coroutine_suspended) {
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
            public AnonymousClass1(SharedNotificationContainerBinder sharedNotificationContainerBinder, SharedNotificationContainerViewModel sharedNotificationContainerViewModel, ViewStateAccessor viewStateAccessor, SharedNotificationContainer sharedNotificationContainer, Continuation continuation) {
                super(2, continuation);
                this.this$0 = sharedNotificationContainerBinder;
                this.$viewModel = sharedNotificationContainerViewModel;
                this.$viewState = viewStateAccessor;
                this.$view = sharedNotificationContainer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$viewModel, this.$viewState, this.$view, continuation);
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
                ResultKt.throwOnFailure(obj);
                OplusNotificationContainerEx oplusNotificationContainerEx = (OplusNotificationContainerEx) this.this$0.oplusNotificationContainerEx.get();
                oplusNotificationContainerEx.getClass();
                if (!(oplusNotificationContainerEx instanceof OplusNotificationContainerExImpl)) {
                    BuildersKt.launch$default(coroutineScope, null, null, new C04891(this.$viewModel, this.this$0, null), 3);
                }
                BuildersKt.launch$default(coroutineScope, null, null, new C04912(this.$viewModel, this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.this$0, null), 3);
                OplusNotificationContainerEx oplusNotificationContainerEx2 = (OplusNotificationContainerEx) this.this$0.oplusNotificationContainerEx.get();
                oplusNotificationContainerEx2.getClass();
                if (!(oplusNotificationContainerEx2 instanceof OplusNotificationContainerExImpl)) {
                    BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$viewModel, this.this$0, null), 3);
                }
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.$viewModel, this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(this.$viewModel, this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass7(this.this$0, this.$viewModel, this.$viewState, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass8(this.$viewModel, this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass9(this.$viewModel, this.this$0, null), 3);
                if (this.this$0.communalSettingsInteractor.isCommunalFlagEnabled()) {
                    BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass10(this.$viewModel, this.this$0, null), 3);
                    BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass11(this.$viewModel, this.$view, null), 3);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, ViewStateAccessor viewStateAccessor, SharedNotificationContainer sharedNotificationContainer, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = sharedNotificationContainerViewModel;
            this.$viewState = viewStateAccessor;
            this.$view = sharedNotificationContainer;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = SharedNotificationContainerBinder.this.new AnonymousClass2(this.$viewModel, this.$viewState, this.$view, (Continuation) obj3);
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
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(SharedNotificationContainerBinder.this, this.$viewModel, this.$viewState, this.$view, null);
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
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$4, reason: invalid class name */
    public final class AnonymousClass4 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SharedNotificationContainerViewModel $viewModel;

        public /* synthetic */ AnonymousClass4(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.$viewModel.notificationStackChanged();
                    break;
                default:
                    this.$viewModel.notificationStackChangedInstant();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$bind$5, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass5 implements DisposableHandle {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SharedNotificationContainerBinder this$0;

        public /* synthetic */ AnonymousClass5(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.controller.setOnHeightChangedRunnable(null);
                    break;
                default:
                    this.this$0.controller.setOnKeyguardTopLevelNotificationRemovedRunnable(null);
                    break;
            }
        }
    }

    public static int $r8$lambda$Y0VnMHHzdbrXqNApyGxm5LT5UAs(SharedNotificationContainerBinder sharedNotificationContainerBinder, boolean z) {
        float shelfHeight = sharedNotificationContainerBinder.controller.getShelfHeight();
        return sharedNotificationContainerBinder.notificationStackSizeCalculator.computeMaxKeyguardNotifications(sharedNotificationContainerBinder.controller.getView(), ((NotificationStackScrollLayoutExtImpl) sharedNotificationContainerBinder.controller.getView().mExt).getLockscreenNotificationDisplayHeight(true), z ? shelfHeight : 0.0f, shelfHeight);
    }

    public SharedNotificationContainerBinder(NotificationStackScrollLayoutController notificationStackScrollLayoutController, NotificationStackSizeCalculator notificationStackSizeCalculator, NotificationScrollViewBinder notificationScrollViewBinder, CommunalSettingsInteractor communalSettingsInteractor, CoroutineContext coroutineContext, CoroutineDispatcher coroutineDispatcher, KeyguardInteractor keyguardInteractor, Lazy lazy, PowerInteractor powerInteractor, NotificationPanelViewControllerEx notificationPanelViewControllerEx, Lazy lazy2, NotificationPanelView notificationPanelView) {
        this.controller = notificationStackScrollLayoutController;
        this.notificationStackSizeCalculator = notificationStackSizeCalculator;
        this.notificationScrollViewBinder = notificationScrollViewBinder;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.androidUiDispatcher = coroutineContext;
        this.mainImmediateDispatcher = coroutineDispatcher;
        this.keyguardInteractor = keyguardInteractor;
        this.oplusLockscreenShadeTransitionController = lazy;
        this.powerInteractor = powerInteractor;
        this.oldPanelViewExt = notificationPanelViewControllerEx;
        this.oplusNotificationContainerEx = lazy2;
        this.notificationPanelView = notificationPanelView;
        SharedNotificationContainerBinder$$ExternalSyntheticLambda0 sharedNotificationContainerBinder$$ExternalSyntheticLambda0 = new SharedNotificationContainerBinder$$ExternalSyntheticLambda0();
        sharedNotificationContainerBinder$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.calculateMaxNotifications = sharedNotificationContainerBinder$$ExternalSyntheticLambda0;
    }

    public final DisposableHandle bind(SharedNotificationContainer sharedNotificationContainer, SharedNotificationContainerViewModel sharedNotificationContainerViewModel) {
        DisposableHandles disposableHandles = new DisposableHandles();
        disposableHandles.plusAssign(this.oldPanelViewExt.onFinishInflateExt(this.notificationPanelView));
        OplusNotificationContainerEx oplusNotificationContainerEx = (OplusNotificationContainerEx) this.oplusNotificationContainerEx.get();
        oplusNotificationContainerEx.getClass();
        if (!(oplusNotificationContainerEx instanceof OplusNotificationContainerExImpl)) {
            disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(sharedNotificationContainer, null, new AnonymousClass1(sharedNotificationContainerViewModel, sharedNotificationContainer, this, null), 3));
        }
        SharedNotificationContainerBinder$$ExternalSyntheticLambda1 sharedNotificationContainerBinder$$ExternalSyntheticLambda1 = new SharedNotificationContainerBinder$$ExternalSyntheticLambda1();
        sharedNotificationContainerBinder$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(sharedNotificationContainer, this.mainImmediateDispatcher, new AnonymousClass2(sharedNotificationContainerViewModel, new ViewStateAccessor(sharedNotificationContainerBinder$$ExternalSyntheticLambda1), sharedNotificationContainer, null), 2));
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.controller;
        int i = 0;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(i);
        anonymousClass4.$viewModel = sharedNotificationContainerViewModel;
        VarHandle.storeStoreFence();
        notificationStackScrollLayoutController.setOnHeightChangedRunnable(anonymousClass4);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(i);
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(anonymousClass5);
        NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = this.controller;
        int i2 = 1;
        AnonymousClass4 anonymousClass42 = new AnonymousClass4(i2);
        anonymousClass42.$viewModel = sharedNotificationContainerViewModel;
        VarHandle.storeStoreFence();
        notificationStackScrollLayoutController2.setOnKeyguardTopLevelNotificationRemovedRunnable(anonymousClass42);
        AnonymousClass5 anonymousClass52 = new AnonymousClass5(i2);
        anonymousClass52.this$0 = this;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(anonymousClass52);
        SharedNotificationContainerBinder$$ExternalSyntheticLambda2 sharedNotificationContainerBinder$$ExternalSyntheticLambda2 = new SharedNotificationContainerBinder$$ExternalSyntheticLambda2(i);
        sharedNotificationContainerBinder$$ExternalSyntheticLambda2.f$0 = sharedNotificationContainerViewModel;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(ViewExtKt.onLayoutChanged(sharedNotificationContainer, sharedNotificationContainerBinder$$ExternalSyntheticLambda2));
        return disposableHandles;
    }

    public final KeyguardInteractor getKeyguardInteractor() {
        return this.keyguardInteractor;
    }
}
