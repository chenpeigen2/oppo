package com.android.systemui.statusbar.ui.binder;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.animation.Animator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.SnapshotViewBindingKt;
import com.android.systemui.lifecycle.SnapshotViewBindingKt$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;
import com.android.systemui.statusbar.phone.KeyguardStatusBarView;
import com.android.systemui.statusbar.ui.viewmodel.KeyguardStatusBarViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class KeyguardStatusBarViewBinder {
    public static final KeyguardStatusBarViewBinder INSTANCE = new KeyguardStatusBarViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.ui.binder.KeyguardStatusBarViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ Ref$ObjectRef<Animator> $currentAnimator;
        final /* synthetic */ Ref$ObjectRef<SystemEventAnimationState> $lastAnimState;
        final /* synthetic */ View $systemInfoView;
        final /* synthetic */ int $translationXIn;
        final /* synthetic */ int $translationXOut;
        final /* synthetic */ KeyguardStatusBarView $view;
        final /* synthetic */ KeyguardStatusBarViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.ui.binder.KeyguardStatusBarViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C05781 extends SuspendLambda implements Function2 {
            final /* synthetic */ Ref$ObjectRef<Animator> $currentAnimator;
            final /* synthetic */ Ref$ObjectRef<SystemEventAnimationState> $lastAnimState;
            final /* synthetic */ View $systemInfoView;
            final /* synthetic */ int $translationXIn;
            final /* synthetic */ int $translationXOut;
            final /* synthetic */ KeyguardStatusBarView $view;
            final /* synthetic */ KeyguardStatusBarViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.ui.binder.KeyguardStatusBarViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C05791 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardStatusBarView $view;
                final /* synthetic */ KeyguardStatusBarViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.ui.binder.KeyguardStatusBarViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C05801 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ KeyguardStatusBarView $view;

                    public /* synthetic */ C05801(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                KeyguardStatusBarView keyguardStatusBarView = this.$view;
                                if (zBooleanValue) {
                                    KeyguardStatusBarViewBinder.INSTANCE.getClass();
                                    keyguardStatusBarView.animate().cancel();
                                    if (keyguardStatusBarView.getVisibility() != 0 || keyguardStatusBarView.getAlpha() < 1.0f) {
                                        keyguardStatusBarView.setVisibility(0);
                                        keyguardStatusBarView.animate().alpha(1.0f).setDuration(320L).setInterpolator(Interpolators.ALPHA_IN).setStartDelay(50L).withEndAction(null);
                                    }
                                } else {
                                    KeyguardStatusBarViewBinder.INSTANCE.getClass();
                                    keyguardStatusBarView.animate().cancel();
                                    if (keyguardStatusBarView.getVisibility() != 4) {
                                        keyguardStatusBarView.getVisibility();
                                        if (keyguardStatusBarView.getVisibility() == 4 || keyguardStatusBarView.getVisibility() == 8) {
                                            keyguardStatusBarView.setAlpha(0.0f);
                                            keyguardStatusBarView.setVisibility(4);
                                        } else {
                                            ViewPropertyAnimator interpolator = keyguardStatusBarView.animate().alpha(0.0f).setDuration(160L).setStartDelay(0L).setInterpolator(Interpolators.ALPHA_OUT);
                                            KeyguardStatusBarViewBinder$hide$1 keyguardStatusBarViewBinder$hide$1 = new KeyguardStatusBarViewBinder$hide$1();
                                            keyguardStatusBarViewBinder$hide$1.$this_hide = keyguardStatusBarView;
                                            VarHandle.storeStoreFence();
                                            interpolator.withEndAction(keyguardStatusBarViewBinder$hide$1);
                                        }
                                    }
                                }
                                break;
                            default:
                                this.$view.setKeyguardUserSwitcherEnabled(((Boolean) obj).booleanValue());
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C05791(KeyguardStatusBarViewModel keyguardStatusBarViewModel, KeyguardStatusBarView keyguardStatusBarView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardStatusBarViewModel;
                    this.$view = keyguardStatusBarView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C05791(this.$viewModel, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C05791) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow stateFlowIsVisible = this.$viewModel.isVisible();
                        KeyguardStatusBarView keyguardStatusBarView = this.$view;
                        C05801 c05801 = new C05801(0);
                        c05801.$view = keyguardStatusBarView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stateFlowIsVisible.collect(c05801, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.ui.binder.KeyguardStatusBarViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardStatusBarView $view;
                final /* synthetic */ KeyguardStatusBarViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(KeyguardStatusBarViewModel keyguardStatusBarViewModel, KeyguardStatusBarView keyguardStatusBarView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardStatusBarViewModel;
                    this.$view = keyguardStatusBarView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(this.$viewModel.isKeyguardUserSwitcherEnabled());
                        KeyguardStatusBarView keyguardStatusBarView = this.$view;
                        C05791.C05801 c05801 = new C05791.C05801(i2);
                        c05801.$view = keyguardStatusBarView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowDistinctUntilChanged.collect(c05801, this) == coroutine_suspended) {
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
            public C05781(KeyguardStatusBarView keyguardStatusBarView, KeyguardStatusBarViewModel keyguardStatusBarViewModel, View view, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, int i, int i2, Continuation continuation) {
                super(2, continuation);
                this.$view = keyguardStatusBarView;
                this.$viewModel = keyguardStatusBarViewModel;
                this.$systemInfoView = view;
                this.$lastAnimState = ref$ObjectRef;
                this.$currentAnimator = ref$ObjectRef2;
                this.$translationXIn = i;
                this.$translationXOut = i2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C05781 c05781 = new C05781(this.$view, this.$viewModel, this.$systemInfoView, this.$lastAnimState, this.$currentAnimator, this.$translationXIn, this.$translationXOut, continuation);
                c05781.L$0 = obj;
                return c05781;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05781) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C05791(this.$viewModel, this.$view, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$viewModel, this.$view, null), 7);
                KeyguardStatusBarView keyguardStatusBarView = this.$view;
                KeyguardStatusBarViewModel keyguardStatusBarViewModel = this.$viewModel;
                View view = this.$systemInfoView;
                Ref$ObjectRef<SystemEventAnimationState> ref$ObjectRef = this.$lastAnimState;
                Ref$ObjectRef<Animator> ref$ObjectRef2 = this.$currentAnimator;
                int i = this.$translationXIn;
                int i2 = this.$translationXOut;
                KeyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda0 keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda0 = new KeyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda0();
                keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$0 = keyguardStatusBarViewModel;
                keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$1 = view;
                keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$2 = ref$ObjectRef;
                keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$3 = ref$ObjectRef2;
                keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$4 = i;
                keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$5 = i2;
                VarHandle.storeStoreFence();
                SnapshotViewBindingKt.setSnapshotBinding(keyguardStatusBarView, new SnapshotViewBindingKt$$ExternalSyntheticLambda1(), keyguardStatusBarViewBinder$bind$1$1$$ExternalSyntheticLambda0);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardStatusBarView keyguardStatusBarView, KeyguardStatusBarViewModel keyguardStatusBarViewModel, View view, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, int i, int i2, Continuation continuation) {
            super(3, continuation);
            this.$view = keyguardStatusBarView;
            this.$viewModel = keyguardStatusBarViewModel;
            this.$systemInfoView = view;
            this.$lastAnimState = ref$ObjectRef;
            this.$currentAnimator = ref$ObjectRef2;
            this.$translationXIn = i;
            this.$translationXOut = i2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$viewModel, this.$systemInfoView, this.$lastAnimState, this.$currentAnimator, this.$translationXIn, this.$translationXOut, (Continuation) obj3);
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
                C05781 c05781 = new C05781(this.$view, this.$viewModel, this.$systemInfoView, this.$lastAnimState, this.$currentAnimator, this.$translationXIn, this.$translationXOut, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c05781, this) == coroutine_suspended) {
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

    public static final void bind(KeyguardStatusBarView keyguardStatusBarView, KeyguardStatusBarViewModel keyguardStatusBarViewModel) throws Resources.NotFoundException {
        View viewRequireViewById = keyguardStatusBarView.requireViewById(R.id.system_icons_container);
        Resources resources = keyguardStatusBarView.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.ongoing_appops_chip_animation_in_status_bar_translation_x);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.ongoing_appops_chip_animation_out_status_bar_translation_x);
        RepeatWhenAttachedKt.repeatWhenAttached$default(keyguardStatusBarView, null, new AnonymousClass1(keyguardStatusBarView, keyguardStatusBarViewModel, viewRequireViewById, new Ref$ObjectRef(), new Ref$ObjectRef(), dimensionPixelSize, dimensionPixelSize2, null), 3);
    }
}
