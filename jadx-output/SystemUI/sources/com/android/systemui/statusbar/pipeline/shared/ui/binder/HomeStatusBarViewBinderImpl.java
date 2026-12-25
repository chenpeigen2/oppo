package com.android.systemui.statusbar.pipeline.shared.ui.binder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.animation.Interpolators;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.MediaProjectionStopDialogModel;
import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;
import com.android.systemui.statusbar.pipeline.shared.ui.model.SystemInfoCombinedVisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.VisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class HomeStatusBarViewBinderImpl implements HomeStatusBarViewBinder {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ StatusBarVisibilityChangeListener $listener;
        final /* synthetic */ View $notificationIconsArea;
        final /* synthetic */ Function1 $systemEventChipAnimateIn;
        final /* synthetic */ Function1 $systemEventChipAnimateOut;
        final /* synthetic */ View $systemInfoView;
        final /* synthetic */ View $view;
        final /* synthetic */ HomeStatusBarViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HomeStatusBarViewBinderImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C05311 extends SuspendLambda implements Function2 {
            final /* synthetic */ StatusBarVisibilityChangeListener $listener;
            final /* synthetic */ View $notificationIconsArea;
            final /* synthetic */ Function1 $systemEventChipAnimateIn;
            final /* synthetic */ Function1 $systemEventChipAnimateOut;
            final /* synthetic */ View $systemInfoView;
            final /* synthetic */ View $view;
            final /* synthetic */ HomeStatusBarViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ HomeStatusBarViewBinderImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $lightsOutView;
                final /* synthetic */ HomeStatusBarViewModel $viewModel;
                int label;
                final /* synthetic */ HomeStatusBarViewBinderImpl this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$3$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes2.dex */
                public final class C05321 implements FlowCollector {
                    public /* synthetic */ View $lightsOutView;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ HomeStatusBarViewBinderImpl this$0;

                    public /* synthetic */ C05321(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl = this.this$0;
                                final View view = this.$lightsOutView;
                                homeStatusBarViewBinderImpl.getClass();
                                view.animate().cancel();
                                final float f = zBooleanValue ? 1.0f : 0.0f;
                                long j = zBooleanValue ? 750L : 250L;
                                final int i = zBooleanValue ? 0 : 8;
                                if (zBooleanValue) {
                                    view.setAlpha(0.0f);
                                    view.setVisibility(0);
                                }
                                view.animate().alpha(f).setDuration(j).setListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$animateLightsOutView$1
                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animator) {
                                        view.setAlpha(f);
                                        view.setVisibility(i);
                                        view.animate().setListener(null);
                                    }
                                }).start();
                                break;
                            default:
                                HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl2 = this.this$0;
                                View view2 = this.$lightsOutView;
                                homeStatusBarViewBinderImpl2.getClass();
                                HomeStatusBarViewBinderImpl.adjustVisibility(view2, (VisibilityModel) obj);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(HomeStatusBarViewModel homeStatusBarViewModel, HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl, View view, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = homeStatusBarViewModel;
                    this.this$0 = homeStatusBarViewBinderImpl;
                    this.$lightsOutView = view;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.this$0, this.$lightsOutView, continuation);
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
                        Flow areNotificationsLightsOut = this.$viewModel.getAreNotificationsLightsOut();
                        HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl = this.this$0;
                        View view = this.$lightsOutView;
                        C05321 c05321 = new C05321(0);
                        c05321.this$0 = homeStatusBarViewBinderImpl;
                        c05321.$lightsOutView = view;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (areNotificationsLightsOut.collect(c05321, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ HomeStatusBarViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$4$1, reason: invalid class name and collision with other inner class name */
                public final class C05331 implements FlowCollector {
                    public static final C05331 INSTANCE = new C05331();

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        MediaProjectionStopDialogModel mediaProjectionStopDialogModel = (MediaProjectionStopDialogModel) obj;
                        if (mediaProjectionStopDialogModel instanceof MediaProjectionStopDialogModel.Shown) {
                            ((MediaProjectionStopDialogModel.Shown) mediaProjectionStopDialogModel).createAndShowDialog();
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(HomeStatusBarViewModel homeStatusBarViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = homeStatusBarViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, continuation);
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
                        StateFlow mediaProjectionStopDialogDueToCallEndedState = this.$viewModel.getMediaProjectionStopDialogDueToCallEndedState();
                        this.label = 1;
                        if (mediaProjectionStopDialogDueToCallEndedState.collect(C05331.INSTANCE, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$6, reason: invalid class name */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $operatorNameView;
                final /* synthetic */ HomeStatusBarViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$6$1, reason: invalid class name and collision with other inner class name */
                public final class C05341 implements FlowCollector {
                    public /* synthetic */ View $operatorNameView;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        this.$operatorNameView.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(HomeStatusBarViewModel homeStatusBarViewModel, View view, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = homeStatusBarViewModel;
                    this.$operatorNameView = view;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$viewModel, this.$operatorNameView, continuation);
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
                        Flow shouldShowOperatorNameView = this.$viewModel.getShouldShowOperatorNameView();
                        View view = this.$operatorNameView;
                        C05341 c05341 = new C05341();
                        c05341.$operatorNameView = view;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (shouldShowOperatorNameView.collect(c05341, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$7, reason: invalid class name */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $notificationIconsArea;
                final /* synthetic */ HomeStatusBarViewModel $viewModel;
                int label;
                final /* synthetic */ HomeStatusBarViewBinderImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(HomeStatusBarViewModel homeStatusBarViewModel, HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl, View view, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = homeStatusBarViewModel;
                    this.this$0 = homeStatusBarViewBinderImpl;
                    this.$notificationIconsArea = view;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass7(this.$viewModel, this.this$0, this.$notificationIconsArea, continuation);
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
                        Flow flowIsNotificationIconContainerVisible = this.$viewModel.isNotificationIconContainerVisible();
                        HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl = this.this$0;
                        View view = this.$notificationIconsArea;
                        AnonymousClass3.C05321 c05321 = new AnonymousClass3.C05321(i2);
                        c05321.this$0 = homeStatusBarViewBinderImpl;
                        c05321.$lightsOutView = view;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowIsNotificationIconContainerVisible.collect(c05321, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$8, reason: invalid class name */
            final class AnonymousClass8 extends SuspendLambda implements Function2 {
                final /* synthetic */ Function1 $systemEventChipAnimateIn;
                final /* synthetic */ Function1 $systemEventChipAnimateOut;
                final /* synthetic */ View $systemInfoView;
                final /* synthetic */ HomeStatusBarViewModel $viewModel;
                int label;
                final /* synthetic */ HomeStatusBarViewBinderImpl this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$8$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes2.dex */
                public final class C05351 implements FlowCollector {
                    public /* synthetic */ Function1 $systemEventChipAnimateIn;
                    public /* synthetic */ Function1 $systemEventChipAnimateOut;
                    public /* synthetic */ View $systemInfoView;
                    public /* synthetic */ HomeStatusBarViewBinderImpl this$0;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        Function1 function1;
                        SystemInfoCombinedVisibilityModel systemInfoCombinedVisibilityModel = (SystemInfoCombinedVisibilityModel) obj;
                        VisibilityModel visibilityModelComponent1 = systemInfoCombinedVisibilityModel.component1();
                        SystemEventAnimationState systemEventAnimationStateComponent2 = systemInfoCombinedVisibilityModel.component2();
                        this.this$0.getClass();
                        int iOrdinal = systemEventAnimationStateComponent2.ordinal();
                        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
                            this.$systemInfoView.setVisibility(visibilityModelComponent1.getVisibility());
                            int iOrdinal2 = systemEventAnimationStateComponent2.ordinal();
                            if (iOrdinal2 == 2) {
                                Function1 function12 = this.$systemEventChipAnimateIn;
                                if (function12 != null) {
                                    function12.invoke(this.$systemInfoView);
                                }
                            } else if (iOrdinal2 == 4 && (function1 = this.$systemEventChipAnimateOut) != null) {
                                function1.invoke(this.$systemInfoView);
                            }
                        } else {
                            HomeStatusBarViewBinderImpl.adjustVisibility(this.$systemInfoView, visibilityModelComponent1);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(HomeStatusBarViewModel homeStatusBarViewModel, HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl, View view, Function1 function1, Function1 function12, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = homeStatusBarViewModel;
                    this.this$0 = homeStatusBarViewBinderImpl;
                    this.$systemInfoView = view;
                    this.$systemEventChipAnimateIn = function1;
                    this.$systemEventChipAnimateOut = function12;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass8(this.$viewModel, this.this$0, this.$systemInfoView, this.$systemEventChipAnimateIn, this.$systemEventChipAnimateOut, continuation);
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
                        StateFlow systemInfoCombinedVis = this.$viewModel.getSystemInfoCombinedVis();
                        HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl = this.this$0;
                        View view = this.$systemInfoView;
                        Function1 function1 = this.$systemEventChipAnimateIn;
                        Function1 function12 = this.$systemEventChipAnimateOut;
                        C05351 c05351 = new C05351();
                        c05351.this$0 = homeStatusBarViewBinderImpl;
                        c05351.$systemInfoView = view;
                        c05351.$systemEventChipAnimateIn = function1;
                        c05351.$systemEventChipAnimateOut = function12;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (systemInfoCombinedVis.collect(c05351, this) == coroutine_suspended) {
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
            public C05311(View view, HomeStatusBarViewModel homeStatusBarViewModel, HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl, View view2, View view3, Function1 function1, Function1 function12, Continuation continuation) {
                super(2, continuation);
                this.$view = view;
                this.$viewModel = homeStatusBarViewModel;
                this.this$0 = homeStatusBarViewBinderImpl;
                this.$notificationIconsArea = view2;
                this.$systemInfoView = view3;
                this.$systemEventChipAnimateIn = function1;
                this.$systemEventChipAnimateOut = function12;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C05311 c05311 = new C05311(this.$view, this.$viewModel, this.this$0, this.$notificationIconsArea, this.$systemInfoView, this.$systemEventChipAnimateIn, this.$systemEventChipAnimateOut, continuation);
                c05311.L$0 = obj;
                return c05311;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05311) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.this$0, this.$view.requireViewById(R.id.notification_lights_out), null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$viewModel, null), 3);
                View viewRequireViewById = this.$view.requireViewById(R.id.operator_name_frame);
                viewRequireViewById.setVisibility(8);
                StatusBarOperatorNameViewBinder.INSTANCE.bind(viewRequireViewById, this.$viewModel.getOperatorNameViewModel(), this.$viewModel.getAreaTint());
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(this.$viewModel, viewRequireViewById, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass7(this.$viewModel, this.this$0, this.$notificationIconsArea, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass8(this.$viewModel, this.this$0, this.$systemInfoView, this.$systemEventChipAnimateIn, this.$systemEventChipAnimateOut, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, HomeStatusBarViewModel homeStatusBarViewModel, HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl, View view2, View view3, Function1 function1, Function1 function12, Continuation continuation) {
            super(3, continuation);
            this.$view = view;
            this.$viewModel = homeStatusBarViewModel;
            this.this$0 = homeStatusBarViewBinderImpl;
            this.$notificationIconsArea = view2;
            this.$systemInfoView = view3;
            this.$systemEventChipAnimateIn = function1;
            this.$systemEventChipAnimateOut = function12;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$viewModel, this.this$0, this.$notificationIconsArea, this.$systemInfoView, this.$systemEventChipAnimateIn, this.$systemEventChipAnimateOut, (Continuation) obj3);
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
                C05311 c05311 = new C05311(this.$view, this.$viewModel, this.this$0, this.$notificationIconsArea, this.$systemInfoView, this.$systemEventChipAnimateIn, this.$systemEventChipAnimateOut, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c05311, this) == coroutine_suspended) {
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

    public static void adjustVisibility(View view, VisibilityModel visibilityModel) {
        if (visibilityModel.getVisibility() == 0) {
            boolean shouldAnimateChange = visibilityModel.getShouldAnimateChange();
            view.animate().cancel();
            if (view.getVisibility() != 0 || view.getAlpha() < 1.0f) {
                view.setVisibility(0);
                if (shouldAnimateChange) {
                    view.animate().alpha(1.0f).setDuration(320L).setInterpolator(Interpolators.ALPHA_IN).setStartDelay(50L).withEndAction(null);
                    return;
                } else {
                    view.setAlpha(1.0f);
                    return;
                }
            }
            return;
        }
        int visibility = visibilityModel.getVisibility();
        boolean shouldAnimateChange2 = visibilityModel.getShouldAnimateChange();
        view.animate().cancel();
        if (view.getVisibility() == 4 && visibility == 4) {
            return;
        }
        if (view.getVisibility() == 8 && visibility == 8) {
            return;
        }
        boolean z = view.getVisibility() == 4 || view.getVisibility() == 8;
        if (!shouldAnimateChange2 || z) {
            view.setAlpha(0.0f);
            view.setVisibility(visibility);
            return;
        }
        ViewPropertyAnimator interpolator = view.animate().alpha(0.0f).setDuration(160L).setStartDelay(0L).setInterpolator(Interpolators.ALPHA_OUT);
        HomeStatusBarViewBinderImpl$hide$1 homeStatusBarViewBinderImpl$hide$1 = new HomeStatusBarViewBinderImpl$hide$1();
        homeStatusBarViewBinderImpl$hide$1.$this_hide = view;
        homeStatusBarViewBinderImpl$hide$1.$state = visibility;
        VarHandle.storeStoreFence();
        interpolator.withEndAction(homeStatusBarViewBinderImpl$hide$1);
    }

    public final void animate(View view, VisibilityModel visibilityModel) {
        adjustVisibility(view, visibilityModel);
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinder
    public void bind(int i, View view, HomeStatusBarViewModel homeStatusBarViewModel, Function1 function1, Function1 function12, StatusBarVisibilityChangeListener statusBarVisibilityChangeListener) {
        View viewRequireViewById = view.requireViewById(R.id.ongoing_activity_chip_primary);
        View viewRequireViewById2 = view.requireViewById(R.id.status_bar_end_side_content);
        View viewRequireViewById3 = view.requireViewById(R.id.clock);
        View viewRequireViewById4 = view.requireViewById(R.id.notification_icon_area);
        if (viewRequireViewById.getVisibility() != 4 && viewRequireViewById.getVisibility() != 8) {
            viewRequireViewById.setAlpha(0.0f);
            viewRequireViewById.setVisibility(8);
        }
        if (viewRequireViewById2.getVisibility() != 4 && viewRequireViewById2.getVisibility() != 8) {
            viewRequireViewById2.setAlpha(0.0f);
            viewRequireViewById2.setVisibility(4);
        }
        if (viewRequireViewById3.getVisibility() != 4 && viewRequireViewById3.getVisibility() != 8) {
            viewRequireViewById3.setAlpha(0.0f);
            viewRequireViewById3.setVisibility(4);
        }
        if (viewRequireViewById4.getVisibility() != 4 && viewRequireViewById4.getVisibility() != 8) {
            viewRequireViewById4.setAlpha(0.0f);
            viewRequireViewById4.setVisibility(4);
        }
        RepeatWhenAttachedKt.repeatWhenAttached$default(view, null, new AnonymousClass1(view, homeStatusBarViewModel, this, viewRequireViewById4, viewRequireViewById2, function1, function12, null), 3);
    }
}
