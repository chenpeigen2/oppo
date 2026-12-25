package com.android.systemui.volume.dialog.ui.binder;

import android.animation.Animator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Insets;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.common.ui.view.ViewExtKt;
import com.android.systemui.util.kotlin.DisposableHandleExtKt;
import com.android.systemui.util.view.ViewTreeObserverExtKt;
import com.android.systemui.volume.dialog.captions.ui.viewmodel.VolumeDialogCaptionsButtonViewModel;
import com.android.systemui.volume.dialog.ui.utils.JankListenerFactory;
import com.android.systemui.volume.dialog.ui.utils.SuspendAnimatorsKt;
import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel;
import com.android.systemui.volume.dialog.utils.VolumeTracer;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogViewBinder {
    private final VolumeDialogCaptionsButtonViewModel captionsButtonViewModel;
    public final float halfOpenedOffsetPx;
    private final JankListenerFactory jankListenerFactory;
    private final Lazy mainSliderHorizontalMargin$delegate;
    private final Lazy mainSliderVerticalMargin$delegate;
    private final Lazy mainSliderWidth$delegate;
    private final Lazy mainSliderWidthWithCaptions$delegate;
    private final Lazy mainSliderWithCaptionsToggleHorizontalMargin$delegate;
    private final Lazy mainSliderWithCaptionsToggleVerticalMargin$delegate;
    private final VolumeTracer tracer;
    private final List<ViewBinder> viewBinders;
    private final VolumeDialogViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Accessibility extends View.AccessibilityDelegate {
        private final VolumeDialogViewModel viewModel;

        public Accessibility(VolumeDialogViewModel volumeDialogViewModel) {
            this.viewModel = volumeDialogViewModel;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            String str = (String) this.viewModel.getDialogTitle().getValue();
            if (str.length() <= 0) {
                return true;
            }
            accessibilityEvent.getText().add(str);
            return true;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            this.viewModel.resetDialogTimeout();
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder$bind$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnHoverListener {
        public /* synthetic */ VolumeDialogViewBinder this$0;

        @Override // android.view.View.OnHoverListener
        public final boolean onHover(View view, MotionEvent motionEvent) {
            this.this$0.viewModel.onHover(motionEvent.getActionMasked() == 9 || motionEvent.getActionMasked() == 7);
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder$bind$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Dialog $dialog;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Dialog dialog, Continuation continuation) {
            super(2, continuation);
            this.$dialog = dialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$dialog, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str = (String) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Window window = this.$dialog.getWindow();
            if (window != null) {
                window.setTitle(str);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder$bind$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function3 {
        final /* synthetic */ ViewGroup $root;
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ VolumeDialogViewBinder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(ViewGroup viewGroup, VolumeDialogViewBinder volumeDialogViewBinder, Continuation continuation) {
            super(3, continuation);
            this.this$0 = volumeDialogViewBinder;
            this.$root = viewGroup;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            VolumeDialogViewBinder volumeDialogViewBinder = this.this$0;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$root, volumeDialogViewBinder, (Continuation) obj3);
            anonymousClass4.L$0 = (Boolean) obj;
            anonymousClass4.Z$0 = zBooleanValue;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objSuspendAnimate;
            Boolean bool = (Boolean) this.L$0;
            boolean z = this.Z$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VolumeDialogViewBinder volumeDialogViewBinder = this.this$0;
                ViewGroup viewGroup = this.$root;
                float f = z ? volumeDialogViewBinder.halfOpenedOffsetPx : 0.0f;
                boolean z2 = bool != null;
                this.L$0 = SpillingKt.nullOutSpilledVariable(bool);
                this.Z$0 = z;
                this.label = 1;
                volumeDialogViewBinder.getClass();
                if (z2) {
                    objSuspendAnimate = SuspendAnimatorsKt.suspendAnimate(viewGroup.animate().setDuration(150L).translationY(f), (Animator.AnimatorListener) null, this);
                    if (objSuspendAnimate != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objSuspendAnimate = Unit.INSTANCE;
                    }
                } else {
                    viewGroup.setTranslationY(f);
                    objSuspendAnimate = Unit.INSTANCE;
                }
                if (objSuspendAnimate == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder$bind$5, reason: invalid class name */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        final /* synthetic */ ViewGroup $root;
        int label;
        final /* synthetic */ VolumeDialogViewBinder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(ViewGroup viewGroup, VolumeDialogViewBinder volumeDialogViewBinder, Continuation continuation) {
            super(2, continuation);
            this.$root = viewGroup;
            this.this$0 = volumeDialogViewBinder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass5(this.$root, this.this$0, continuation);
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
                ViewTreeObserver viewTreeObserver = this.$root.getViewTreeObserver();
                VolumeDialogViewBinder volumeDialogViewBinder = this.this$0;
                VolumeDialogViewBinder$bind$5$$ExternalSyntheticLambda0 volumeDialogViewBinder$bind$5$$ExternalSyntheticLambda0 = new VolumeDialogViewBinder$bind$5$$ExternalSyntheticLambda0();
                volumeDialogViewBinder$bind$5$$ExternalSyntheticLambda0.f$0 = volumeDialogViewBinder;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (ViewTreeObserverExtKt.listenToComputeInternalInsets(viewTreeObserver, volumeDialogViewBinder$bind$5$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder$bind$6, reason: invalid class name */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isVolumeDialogVertical;
        final /* synthetic */ View $mainSliderContainer;
        final /* synthetic */ ViewGroup $root;
        int label;
        final /* synthetic */ VolumeDialogViewBinder this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder$bind$6$1, reason: invalid class name */
        public final class AnonymousClass1 implements View.OnApplyWindowInsetsListener {
            public /* synthetic */ boolean $isVolumeDialogVertical;
            public /* synthetic */ View $mainSliderContainer;
            public /* synthetic */ VolumeDialogViewBinder this$0;

            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                Insets insets = windowInsets.getInsets(WindowInsets.Type.displayCutout() | WindowInsets.Type.navigationBars() | WindowInsets.Type.statusBars());
                view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
                boolean z = this.$isVolumeDialogVertical;
                View view2 = this.$mainSliderContainer;
                if (!z) {
                    if (view2 != null) {
                        ViewExtKt.updateMargin$default(view2, this.this$0.getSliderHorizontalMargin() - view.getPaddingLeft(), 0, this.this$0.getSliderHorizontalMargin() - view.getPaddingRight(), 0, 10);
                    }
                    View view3 = this.$mainSliderContainer;
                    if (view3 != null) {
                        VolumeDialogViewBinder volumeDialogViewBinder = this.this$0;
                        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                        if (layoutParams == null) {
                            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                            return null;
                        }
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                        layoutParams2.matchConstraintMaxWidth = volumeDialogViewBinder.getSliderWidth();
                        view3.setLayoutParams(layoutParams2);
                    }
                } else if (view2 != null) {
                    ViewExtKt.updateMargin$default(view2, 0, this.this$0.getSliderVerticalMargin() - view.getPaddingTop(), 0, this.this$0.getSliderVerticalMargin() - view.getPaddingBottom(), 5);
                }
                return WindowInsets.CONSUMED;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(ViewGroup viewGroup, boolean z, View view, VolumeDialogViewBinder volumeDialogViewBinder, Continuation continuation) {
            super(2, continuation);
            this.$root = viewGroup;
            this.$isVolumeDialogVertical = z;
            this.$mainSliderContainer = view;
            this.this$0 = volumeDialogViewBinder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass6(this.$root, this.$isVolumeDialogVertical, this.$mainSliderContainer, this.this$0, continuation);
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
                ViewGroup viewGroup = this.$root;
                boolean z = this.$isVolumeDialogVertical;
                View view = this.$mainSliderContainer;
                VolumeDialogViewBinder volumeDialogViewBinder = this.this$0;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$isVolumeDialogVertical = z;
                anonymousClass1.$mainSliderContainer = view;
                anonymousClass1.this$0 = volumeDialogViewBinder;
                VarHandle.storeStoreFence();
                DisposableHandle disposableHandleOnApplyWindowInsets = ViewExtKt.onApplyWindowInsets(viewGroup, anonymousClass1);
                this.label = 1;
                if (DisposableHandleExtKt.awaitCancellationThenDispose(disposableHandleOnApplyWindowInsets, this) == coroutine_suspended) {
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

    public VolumeDialogViewBinder(Context context, VolumeDialogViewModel volumeDialogViewModel, VolumeDialogCaptionsButtonViewModel volumeDialogCaptionsButtonViewModel, JankListenerFactory jankListenerFactory, VolumeTracer volumeTracer, List<ViewBinder> list) {
        this.viewModel = volumeDialogViewModel;
        this.captionsButtonViewModel = volumeDialogCaptionsButtonViewModel;
        this.jankListenerFactory = jankListenerFactory;
        this.tracer = volumeTracer;
        this.viewBinders = list;
        this.halfOpenedOffsetPx = context.getResources().getDimensionPixelSize(R.dimen.volume_dialog_half_opened_offset);
        VolumeDialogViewBinder$$ExternalSyntheticLambda0 volumeDialogViewBinder$$ExternalSyntheticLambda0 = new VolumeDialogViewBinder$$ExternalSyntheticLambda0(0);
        volumeDialogViewBinder$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        this.mainSliderVerticalMargin$delegate = LazyKt__LazyJVMKt.lazy(volumeDialogViewBinder$$ExternalSyntheticLambda0);
        VolumeDialogViewBinder$$ExternalSyntheticLambda0 volumeDialogViewBinder$$ExternalSyntheticLambda02 = new VolumeDialogViewBinder$$ExternalSyntheticLambda0(1);
        volumeDialogViewBinder$$ExternalSyntheticLambda02.f$0 = context;
        VarHandle.storeStoreFence();
        this.mainSliderHorizontalMargin$delegate = LazyKt__LazyJVMKt.lazy(volumeDialogViewBinder$$ExternalSyntheticLambda02);
        VolumeDialogViewBinder$$ExternalSyntheticLambda0 volumeDialogViewBinder$$ExternalSyntheticLambda03 = new VolumeDialogViewBinder$$ExternalSyntheticLambda0(2);
        volumeDialogViewBinder$$ExternalSyntheticLambda03.f$0 = context;
        VarHandle.storeStoreFence();
        this.mainSliderWithCaptionsToggleVerticalMargin$delegate = LazyKt__LazyJVMKt.lazy(volumeDialogViewBinder$$ExternalSyntheticLambda03);
        VolumeDialogViewBinder$$ExternalSyntheticLambda0 volumeDialogViewBinder$$ExternalSyntheticLambda04 = new VolumeDialogViewBinder$$ExternalSyntheticLambda0(3);
        volumeDialogViewBinder$$ExternalSyntheticLambda04.f$0 = context;
        VarHandle.storeStoreFence();
        this.mainSliderWithCaptionsToggleHorizontalMargin$delegate = LazyKt__LazyJVMKt.lazy(volumeDialogViewBinder$$ExternalSyntheticLambda04);
        VolumeDialogViewBinder$$ExternalSyntheticLambda0 volumeDialogViewBinder$$ExternalSyntheticLambda05 = new VolumeDialogViewBinder$$ExternalSyntheticLambda0(4);
        volumeDialogViewBinder$$ExternalSyntheticLambda05.f$0 = context;
        VarHandle.storeStoreFence();
        this.mainSliderWidth$delegate = LazyKt__LazyJVMKt.lazy(volumeDialogViewBinder$$ExternalSyntheticLambda05);
        VolumeDialogViewBinder$$ExternalSyntheticLambda0 volumeDialogViewBinder$$ExternalSyntheticLambda06 = new VolumeDialogViewBinder$$ExternalSyntheticLambda0(5);
        volumeDialogViewBinder$$ExternalSyntheticLambda06.f$0 = context;
        VarHandle.storeStoreFence();
        this.mainSliderWidthWithCaptions$delegate = LazyKt__LazyJVMKt.lazy(volumeDialogViewBinder$$ExternalSyntheticLambda06);
    }

    private final int getMainSliderHorizontalMargin() {
        return ((Number) this.mainSliderHorizontalMargin$delegate.getValue()).intValue();
    }

    private final int getMainSliderVerticalMargin() {
        return ((Number) this.mainSliderVerticalMargin$delegate.getValue()).intValue();
    }

    private final int getMainSliderWidth() {
        return ((Number) this.mainSliderWidth$delegate.getValue()).intValue();
    }

    private final int getMainSliderWidthWithCaptions() {
        return ((Number) this.mainSliderWidthWithCaptions$delegate.getValue()).intValue();
    }

    private final int getMainSliderWithCaptionsToggleHorizontalMargin() {
        return ((Number) this.mainSliderWithCaptionsToggleHorizontalMargin$delegate.getValue()).intValue();
    }

    private final int getMainSliderWithCaptionsToggleVerticalMargin() {
        return ((Number) this.mainSliderWithCaptionsToggleVerticalMargin$delegate.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSliderHorizontalMargin() {
        return ((Boolean) this.captionsButtonViewModel.isVisible().getValue()).booleanValue() ? getMainSliderWithCaptionsToggleHorizontalMargin() : getMainSliderHorizontalMargin();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSliderVerticalMargin() {
        return ((Boolean) this.captionsButtonViewModel.isVisible().getValue()).booleanValue() ? getMainSliderWithCaptionsToggleVerticalMargin() : getMainSliderVerticalMargin();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSliderWidth() {
        return ((Boolean) this.captionsButtonViewModel.isVisible().getValue()).booleanValue() ? getMainSliderWidthWithCaptions() : getMainSliderWidth();
    }

    public final void bind(CoroutineScope coroutineScope, Dialog dialog, boolean z) {
        ViewGroup viewGroup = (ViewGroup) dialog.requireViewById(R.id.volume_dialog);
        View viewFindViewById = viewGroup.findViewById(R.id.volume_dialog_main_slider_container);
        viewGroup.setAccessibilityDelegate(new Accessibility(this.viewModel));
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.setOnHoverListener(anonymousClass1);
        Flow dialogVisibilityModel = this.viewModel.getDialogVisibilityModel();
        viewGroup.setAlpha((float) Math.ceil(0.0d));
        viewGroup.setTranslationX(MathHelpersKt.lerp(0.0f, viewGroup.getWidth(), 0));
        SpringAnimation springAnimation = (SpringAnimation) new SpringAnimation(new FloatValueHolder(0.0f)).setSpring(new SpringForce().setStiffness(700.0f).setDampingRatio(0.9f)).setMinimumVisibleChange(0.01f);
        VolumeDialogViewBinder$animateVisibility$animation$1 volumeDialogViewBinder$animateVisibility$animation$1 = new VolumeDialogViewBinder$animateVisibility$animation$1();
        volumeDialogViewBinder$animateVisibility$animation$1.this$0 = this;
        volumeDialogViewBinder$animateVisibility$animation$1.$view = viewGroup;
        VarHandle.storeStoreFence();
        springAnimation.addUpdateListener(volumeDialogViewBinder$animateVisibility$animation$1);
        CoroutineTracingKt.launchInTraced(FlowKt.onEach(FlowKt.conflate(dialogVisibilityModel), new VolumeDialogViewBinder$animateVisibility$1(this, new Ref$ObjectRef(), springAnimation, viewGroup, dialog, null)), "VDVB#visibilityModel", coroutineScope);
        StateFlow dialogTitle = this.viewModel.getDialogTitle();
        VolumeDialogViewBinder$bind$$inlined$filter$1 volumeDialogViewBinder$bind$$inlined$filter$1 = new VolumeDialogViewBinder$bind$$inlined$filter$1();
        volumeDialogViewBinder$bind$$inlined$filter$1.$this_unsafeTransform$inlined = dialogTitle;
        VarHandle.storeStoreFence();
        CoroutineTracingKt.launchInTraced(FlowKt.onEach(volumeDialogViewBinder$bind$$inlined$filter$1, new AnonymousClass3(dialog, null)), "VDVB#dialogTitle", coroutineScope);
        CoroutineTracingKt.launchInTraced(FlowKt.scan(this.viewModel.isHalfOpened(), null, new AnonymousClass4(viewGroup, this, null)), "VDVB#isHalfOpened", coroutineScope);
        CoroutineTracingKt.launchTraced$default(coroutineScope, "VDVB#viewTreeObserver", null, null, new AnonymousClass5(viewGroup, this, null), 6);
        CoroutineTracingKt.launchTraced$default(coroutineScope, "VDVB#insets", null, null, new AnonymousClass6(viewGroup, z, viewFindViewById, this, null), 6);
        Iterator<ViewBinder> it = this.viewBinders.iterator();
        while (it.hasNext()) {
            it.next().bind(coroutineScope, viewGroup);
        }
    }
}
