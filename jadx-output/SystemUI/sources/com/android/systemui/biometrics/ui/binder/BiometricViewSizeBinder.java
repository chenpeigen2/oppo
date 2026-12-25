package com.android.systemui.biometrics.ui.binder;

import android.animation.Animator;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.transition.AutoTransition;
import android.transition.ChangeBounds;
import android.transition.TransitionManager;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.biometrics.domain.interactor.BiometricPromptView;
import com.android.systemui.biometrics.ui.BiometricPromptLayoutState;
import com.android.systemui.biometrics.ui.PromptPosition;
import com.android.systemui.biometrics.ui.PromptPositionKt;
import com.android.systemui.biometrics.ui.PromptSizeKt;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricViewSizeBinder {
    public static final BiometricViewSizeBinder INSTANCE = new BiometricViewSizeBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewSizeBinder$bind$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ ConstraintSet $baseConstraintSet;
        final /* synthetic */ View $buttonBar;
        final /* synthetic */ Ref$ObjectRef<PromptPosition> $currentPosition;
        final /* synthetic */ Ref$ObjectRef<BiometricPromptView> $currentView;
        final /* synthetic */ Drawable $defaultPanelBackground;
        final /* synthetic */ boolean $isLargeScreen;
        final /* synthetic */ boolean $isPassword;
        final /* synthetic */ boolean $isSub;
        final /* synthetic */ View $panelView;
        final /* synthetic */ Ref$ObjectRef<BiometricPromptLayoutState> $previousLayoutState;
        final /* synthetic */ View $view;
        final /* synthetic */ PromptViewModel $viewModel;
        final /* synthetic */ List<View> $viewsToHideWhenSmall;
        final /* synthetic */ WindowManager $windowManager;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewSizeBinder$bind$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ ConstraintSet $baseConstraintSet;
            final /* synthetic */ View $buttonBar;
            final /* synthetic */ Ref$ObjectRef<PromptPosition> $currentPosition;
            final /* synthetic */ Ref$ObjectRef<BiometricPromptView> $currentView;
            final /* synthetic */ Drawable $defaultPanelBackground;
            final /* synthetic */ boolean $isLargeScreen;
            final /* synthetic */ boolean $isPassword;
            final /* synthetic */ boolean $isSub;
            final /* synthetic */ View $panelView;
            final /* synthetic */ Ref$ObjectRef<BiometricPromptLayoutState> $previousLayoutState;
            final /* synthetic */ View $view;
            final /* synthetic */ PromptViewModel $viewModel;
            final /* synthetic */ List<View> $viewsToHideWhenSmall;
            final /* synthetic */ WindowManager $windowManager;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewSizeBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
            public final class C01001 implements FlowCollector {
                public /* synthetic */ ConstraintSet $baseConstraintSet;
                public /* synthetic */ View $buttonBar;
                public /* synthetic */ Ref$ObjectRef $currentPosition;
                public /* synthetic */ Ref$ObjectRef $currentView;
                public /* synthetic */ Drawable $defaultPanelBackground;
                public /* synthetic */ boolean $isLargeScreen;
                public /* synthetic */ boolean $isPassword;
                public /* synthetic */ boolean $isSub;
                public /* synthetic */ View $panelView;
                public /* synthetic */ Ref$ObjectRef $previousLayoutState;
                public /* synthetic */ View $view;
                public /* synthetic */ List $viewsToHideWhenSmall;
                public /* synthetic */ WindowManager $windowManager;

                /* JADX WARN: Failed to inline method: com.android.systemui.biometrics.ui.binder.BiometricViewSizeBinderKt.access$showContentOrHide(android.view.View, boolean):void */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v1, types: [T, com.android.systemui.biometrics.domain.interactor.BiometricPromptView] */
                /* JADX WARN: Type inference failed for: r2v2, types: [T, com.android.systemui.biometrics.domain.interactor.BiometricPromptView] */
                /* JADX WARN: Type inference failed for: r3v1, types: [T, com.android.systemui.biometrics.ui.BiometricPromptLayoutState, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r4v27, types: [T, com.android.systemui.biometrics.ui.PromptPosition] */
                /* JADX WARN: Type inference failed for: r5v1, types: [T, com.android.systemui.biometrics.ui.PromptPosition] */
                /* JADX WARN: Unknown register number '(r14v18 android.view.View)' in method call: com.android.systemui.biometrics.ui.binder.BiometricViewSizeBinderKt.access$showContentOrHide(android.view.View, boolean):void */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                    int measuredHeight;
                    int i;
                    boolean z;
                    boolean z2;
                    int i2;
                    int width;
                    int measuredHeight2;
                    Drawable drawableNewDrawable;
                    Drawable drawableMutate;
                    Ref$ObjectRef ref$ObjectRef = this.$currentView;
                    Ref$ObjectRef ref$ObjectRef2 = this.$currentPosition;
                    ?? r3 = (BiometricPromptLayoutState) obj;
                    boolean z3 = this.$isLargeScreen;
                    Ref$ObjectRef ref$ObjectRef3 = this.$previousLayoutState;
                    ConstraintSet constraintSet = new ConstraintSet();
                    constraintSet.clone(this.$baseConstraintSet);
                    if (this.$isSub) {
                        boolean z4 = r3.getActiveView() == BiometricPromptView.CREDENTIAL;
                        boolean z5 = r3.getActiveView() == BiometricPromptView.FALLBACK;
                        boolean z6 = r3.getActiveView() == BiometricPromptView.BIOMETRIC;
                        boolean z7 = z6 && !r3.getHideSensorIcon();
                        for (View view : this.$viewsToHideWhenSmall) {
                            if (view.getId() == R.id.title || view.getId() == R.id.subtitle || view.getId() == R.id.description) {
                                view.setVisibility(8);
                            } else {
                                view.setVisibility((false || ((view instanceof TextView) && StringsKt__StringsKt.isBlank(((TextView) view).getText())) || ((view instanceof ImageView) && ((ImageView) view).getDrawable() == null)) ? 8 : 0);
                            }
                        }
                        constraintSet.setGuidelineBegin(R.id.leftGuideline, 0);
                        constraintSet.setGuidelineEnd(R.id.rightGuideline, 0);
                        constraintSet.setVisibility(R.id.credential_view, z4 ? 0 : 8);
                        if (z4) {
                            constraintSet.clear(R.id.credential_view, 3);
                            constraintSet.clear(R.id.credential_view, 4);
                            constraintSet.clear(R.id.credential_view, 6);
                            constraintSet.clear(R.id.credential_view, 7);
                            constraintSet.connect(R.id.credential_view, 3, 0, 3);
                            constraintSet.connect(R.id.credential_view, 4, 0, 4);
                            constraintSet.connect(R.id.credential_view, 6, 0, 6);
                            constraintSet.connect(R.id.credential_view, 7, 0, 7);
                        }
                        if (this.$view.findViewById(R.id.compose_credential_view) != null) {
                            constraintSet.setVisibility(R.id.compose_credential_view, 8);
                        }
                        constraintSet.setVisibility(R.id.fallback_view, z5 ? 0 : 8);
                        constraintSet.setVisibility(R.id.auth_screen, z6 ? 0 : 8);
                        constraintSet.setVisibility(R.id.biometric_flow, 8);
                        constraintSet.setVisibility(R.id.biometric_icon, z7 ? 0 : 8);
                        boolean zIsLaidOut = this.$buttonBar.isLaidOut();
                        View view2 = this.$buttonBar;
                        if (zIsLaidOut) {
                            measuredHeight2 = view2.getHeight();
                        } else {
                            view2.measure(0, 0);
                            measuredHeight2 = this.$buttonBar.getMeasuredHeight();
                        }
                        OplusPromptIconViewBinderEx oplusPromptIconViewBinder = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPromptIconViewBinder();
                        oplusPromptIconViewBinder.applySubDisplayToolbarLayout(constraintSet, measuredHeight2, this.$buttonBar);
                        oplusPromptIconViewBinder.applySubDisplayBiometricIconLayout(constraintSet, z7);
                        constraintSet.applyTo((ConstraintLayout) this.$view);
                        if (z4) {
                            oplusPromptIconViewBinder.hideSubDisplayTitle(this.$view);
                        }
                        ref$ObjectRef3.element = r3;
                        ref$ObjectRef2.element = PromptPosition.Bottom;
                        ref$ObjectRef.element = r3.getActiveView();
                        this.$panelView.setVisibility(0);
                        if (this.$isPassword && z4) {
                            this.$panelView.setBackgroundColor(0);
                        } else {
                            Drawable drawable = this.$defaultPanelBackground;
                            if (drawable != null) {
                                View view3 = this.$panelView;
                                Drawable.ConstantState constantState = drawable.getConstantState();
                                if (constantState != null && (drawableNewDrawable = constantState.newDrawable()) != null && (drawableMutate = drawableNewDrawable.mutate()) != null) {
                                    drawable = drawableMutate;
                                }
                                view3.setBackground(drawable);
                            }
                        }
                        this.$panelView.invalidateOutline();
                        return Unit.INSTANCE;
                    }
                    int i3 = this.$windowManager.getMaximumWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.navigationBars()).bottom;
                    int i4 = this.$windowManager.getMaximumWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.statusBars()).top;
                    Rect guidelineBounds = r3.getGuidelineBounds();
                    View view4 = this.$buttonBar;
                    View view5 = this.$view;
                    constraintSet.setGuidelineEnd(R.id.bottomGuideline, i3);
                    if (view4.isLaidOut()) {
                        measuredHeight = view4.getHeight();
                    } else {
                        view4.measure(0, 0);
                        measuredHeight = view4.getMeasuredHeight();
                    }
                    int i5 = guidelineBounds.left;
                    if (i5 >= 0) {
                        constraintSet.setGuidelineBegin(R.id.leftGuideline, i5);
                    } else if (i5 < 0) {
                        constraintSet.setGuidelineEnd(R.id.leftGuideline, Math.abs(i5));
                    }
                    int i6 = guidelineBounds.right;
                    if (i6 >= 0) {
                        constraintSet.setGuidelineEnd(R.id.rightGuideline, i6);
                    } else if (i6 < 0) {
                        constraintSet.setGuidelineBegin(R.id.rightGuideline, Math.abs(i6));
                    }
                    int i7 = guidelineBounds.top;
                    if (i7 >= 0) {
                        constraintSet.setGuidelineBegin(R.id.topGuideline, i7 + measuredHeight);
                    } else if (i7 < 0) {
                        constraintSet.setGuidelineEnd(R.id.topGuideline, Math.abs(i7));
                    }
                    if (view5.findViewById(R.id.midGuideline) != null) {
                        int i8 = guidelineBounds.left;
                        if (i8 >= 0) {
                            width = Math.abs(i8);
                            i = 2;
                        } else {
                            i = 2;
                            width = ((ConstraintLayout) view5).getWidth() - Math.abs(guidelineBounds.left);
                        }
                        int i9 = guidelineBounds.right;
                        constraintSet.setGuidelineBegin(R.id.midGuideline, (width + (i9 >= 0 ? ((ConstraintLayout) view5).getWidth() - Math.abs(guidelineBounds.right) : Math.abs(i9))) / 2);
                    } else {
                        i = 2;
                    }
                    boolean zIsSmall = PromptSizeKt.isSmall(r3.getSize());
                    boolean z8 = r3.getActiveView() == BiometricPromptView.CREDENTIAL;
                    boolean z9 = r3.getActiveView() == BiometricPromptView.FALLBACK;
                    boolean z10 = r3.getActiveView() == BiometricPromptView.BIOMETRIC;
                    if (PromptPositionKt.isCenter(r3.getPosition()) && z3) {
                        int i10 = z9 ? R.id.fallback_view : z8 ? R.id.compose_credential_view : R.id.biometric_flow;
                        constraintSet.clear(R.id.panel);
                        constraintSet.clear(i10);
                        if (i10 == R.id.biometric_flow) {
                            constraintSet.setVisibility(R.id.biometric_flow, 0);
                            z = z3;
                            z2 = z10;
                            ((Flow) this.$view.requireViewById(R.id.biometric_flow)).setReferencedIds(new int[]{R.id.scrollView, R.id.biometric_icon, R.id.indicator, R.id.button_bar});
                            i2 = 0;
                        } else {
                            z = z3;
                            z2 = z10;
                            i2 = 0;
                        }
                        constraintSet.connect(i10, 3, i2, 3);
                        constraintSet.connect(i10, 4, i2, 4);
                        constraintSet.connect(i10, 6, i2, 6);
                        constraintSet.connect(i10, 7, i2, 7);
                        constraintSet.constrainHeight(i10, -2);
                        constraintSet.constrainWidth(i10, i2);
                        constraintSet.setVerticalBias(i10, 0.5f);
                        constraintSet.connect(R.id.panel, 3, i10, 3);
                        constraintSet.connect(R.id.panel, 4, i10, 4);
                        constraintSet.connect(R.id.panel, 6, i10, 6);
                        constraintSet.connect(R.id.panel, 7, i10, 7);
                        int dimensionPixelSize = ((ConstraintLayout) this.$view).getResources().getDimensionPixelSize(R.dimen.biometric_prompt_panel_max_width);
                        int dimensionPixelSize2 = ((ConstraintLayout) this.$view).getResources().getDisplayMetrics().heightPixels - (((ConstraintLayout) this.$view).getResources().getDimensionPixelSize(R.dimen.biometric_prompt_center_vertical_padding) * 2);
                        constraintSet.constrainMaxWidth(i10, dimensionPixelSize);
                        constraintSet.constrainMaxHeight(i10, dimensionPixelSize2);
                        constraintSet.constrainHeight(R.id.panel, 0);
                        constraintSet.constrainWidth(R.id.panel, 0);
                    } else {
                        z = z3;
                        z2 = z10;
                    }
                    Iterator it = this.$viewsToHideWhenSmall.iterator();
                    while (it.hasNext()) {
                        BiometricViewSizeBinderKt.access$showContentOrHide((View) it.next(), zIsSmall);
                    }
                    if (z || !z8) {
                        constraintSet.constrainMaxWidth(R.id.panel, ((ConstraintLayout) this.$view).getResources().getDimensionPixelSize(((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPromptViewModel().getPanelMaxWidth()));
                    } else {
                        constraintSet.constrainMaxWidth(R.id.panel, 0);
                        constraintSet.setGuidelineBegin(R.id.leftGuideline, 0);
                        constraintSet.setGuidelineBegin(R.id.topGuideline, 0);
                        constraintSet.setGuidelineEnd(R.id.rightGuideline, 0);
                    }
                    constraintSet.setVisibility(z ? R.id.compose_credential_view : R.id.credential_view, z8 ? 0 : 8);
                    constraintSet.setVisibility(R.id.fallback_view, z9 ? 0 : 8);
                    constraintSet.setVisibility(R.id.auth_screen, z2 ? 0 : 8);
                    boolean z11 = z2 && !r3.getHideSensorIcon();
                    constraintSet.setVisibility(R.id.biometric_icon, z11 ? 0 : 8);
                    if (!z11) {
                        constraintSet.clear(R.id.scrollView, 4);
                        constraintSet.connect(R.id.scrollView, 4, R.id.bottomGuideline, 3);
                    }
                    constraintSet.constrainWidth(R.id.biometric_icon, r3.getIconSize().getFirst().intValue());
                    constraintSet.constrainHeight(R.id.biometric_icon, r3.getIconSize().getSecond().intValue());
                    if (!PromptPositionKt.isCenter(r3.getPosition())) {
                        Rect iconPosition = r3.getIconPosition();
                        int i11 = i;
                        BiometricViewSizeBinderKt.access$applyMarginConstraint(constraintSet, 1, iconPosition.left, i11);
                        BiometricViewSizeBinderKt.access$applyMarginConstraint(constraintSet, i11, iconPosition.right, 1);
                        BiometricViewSizeBinderKt.access$applyMarginConstraint(constraintSet, 3, iconPosition.top, 4);
                        BiometricViewSizeBinderKt.access$applyMarginConstraint(constraintSet, 4, iconPosition.bottom, 3);
                        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPromptIconViewBinder().setIndicatorPositon(constraintSet, iconPosition.bottom);
                    }
                    if (PromptPositionKt.isLeft(r3.getPosition())) {
                        constraintSet.clear(R.id.scrollView, 1);
                        constraintSet.clear(R.id.scrollView, 2);
                        constraintSet.connect(R.id.scrollView, 1, R.id.midGuideline, 1);
                        constraintSet.connect(R.id.scrollView, 2, R.id.rightGuideline, 2);
                    }
                    T t = ref$ObjectRef3.element;
                    if (t != 0 && !t.equals(r3)) {
                        T t2 = ref$ObjectRef3.element;
                        t2.getClass();
                        int i12 = (PromptSizeKt.isMedium(((BiometricPromptLayoutState) t2).getSize()) && PromptSizeKt.isLarge(r3.getSize())) ? 450 : 150;
                        TransitionManager.beginDelayedTransition((ViewGroup) this.$view, (PromptSizeKt.isLarge(r3.getSize()) || r3.getActiveView() == BiometricPromptView.CREDENTIAL) ? new ChangeBounds().setDuration(i12) : new AutoTransition().setDuration(i12));
                    }
                    constraintSet.applyTo((ConstraintLayout) this.$view);
                    ref$ObjectRef3.element = r3;
                    ref$ObjectRef2.element = r3.getPosition();
                    ref$ObjectRef.element = r3.getActiveView();
                    this.$panelView.setVisibility(0);
                    this.$panelView.invalidateOutline();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PromptViewModel promptViewModel, ConstraintSet constraintSet, boolean z, List list, View view, View view2, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, View view3, boolean z2, Drawable drawable, WindowManager windowManager, boolean z3, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = promptViewModel;
                this.$baseConstraintSet = constraintSet;
                this.$isSub = z;
                this.$viewsToHideWhenSmall = list;
                this.$view = view;
                this.$buttonBar = view2;
                this.$previousLayoutState = ref$ObjectRef;
                this.$currentPosition = ref$ObjectRef2;
                this.$currentView = ref$ObjectRef3;
                this.$panelView = view3;
                this.$isPassword = z2;
                this.$defaultPanelBackground = drawable;
                this.$windowManager = windowManager;
                this.$isLargeScreen = z3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$viewModel, this.$baseConstraintSet, this.$isSub, this.$viewsToHideWhenSmall, this.$view, this.$buttonBar, this.$previousLayoutState, this.$currentPosition, this.$currentView, this.$panelView, this.$isPassword, this.$defaultPanelBackground, this.$windowManager, this.$isLargeScreen, continuation);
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
                    kotlinx.coroutines.flow.Flow layoutState = this.$viewModel.getLayoutState();
                    ConstraintSet constraintSet = this.$baseConstraintSet;
                    boolean z = this.$isSub;
                    List<View> list = this.$viewsToHideWhenSmall;
                    View view = this.$view;
                    View view2 = this.$buttonBar;
                    Ref$ObjectRef<BiometricPromptLayoutState> ref$ObjectRef = this.$previousLayoutState;
                    Ref$ObjectRef<PromptPosition> ref$ObjectRef2 = this.$currentPosition;
                    Ref$ObjectRef<BiometricPromptView> ref$ObjectRef3 = this.$currentView;
                    View view3 = this.$panelView;
                    boolean z2 = this.$isPassword;
                    Drawable drawable = this.$defaultPanelBackground;
                    WindowManager windowManager = this.$windowManager;
                    boolean z3 = this.$isLargeScreen;
                    C01001 c01001 = new C01001();
                    c01001.$baseConstraintSet = constraintSet;
                    c01001.$isSub = z;
                    c01001.$viewsToHideWhenSmall = list;
                    c01001.$view = view;
                    c01001.$buttonBar = view2;
                    c01001.$previousLayoutState = ref$ObjectRef;
                    c01001.$currentPosition = ref$ObjectRef2;
                    c01001.$currentView = ref$ObjectRef3;
                    c01001.$panelView = view3;
                    c01001.$isPassword = z2;
                    c01001.$defaultPanelBackground = drawable;
                    c01001.$windowManager = windowManager;
                    c01001.$isLargeScreen = z3;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (layoutState.collect(c01001, this) == coroutine_suspended) {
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
        public AnonymousClass2(PromptViewModel promptViewModel, ConstraintSet constraintSet, boolean z, List list, View view, View view2, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, View view3, boolean z2, Drawable drawable, WindowManager windowManager, boolean z3, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = promptViewModel;
            this.$baseConstraintSet = constraintSet;
            this.$isSub = z;
            this.$viewsToHideWhenSmall = list;
            this.$view = view;
            this.$buttonBar = view2;
            this.$previousLayoutState = ref$ObjectRef;
            this.$currentPosition = ref$ObjectRef2;
            this.$currentView = ref$ObjectRef3;
            this.$panelView = view3;
            this.$isPassword = z2;
            this.$defaultPanelBackground = drawable;
            this.$windowManager = windowManager;
            this.$isLargeScreen = z3;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$viewModel, this.$baseConstraintSet, this.$isSub, this.$viewsToHideWhenSmall, this.$view, this.$buttonBar, this.$previousLayoutState, this.$currentPosition, this.$currentView, this.$panelView, this.$isPassword, this.$defaultPanelBackground, this.$windowManager, this.$isLargeScreen, (Continuation) obj3);
            anonymousClass2.L$0 = (LifecycleOwner) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new AnonymousClass1(this.$viewModel, this.$baseConstraintSet, this.$isSub, this.$viewsToHideWhenSmall, this.$view, this.$buttonBar, this.$previousLayoutState, this.$currentPosition, this.$currentView, this.$panelView, this.$isPassword, this.$defaultPanelBackground, this.$windowManager, this.$isLargeScreen, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [T, com.android.systemui.biometrics.ui.PromptPosition] */
    public final void bind(View view, PromptViewModel promptViewModel, List<? extends View> list, Animator.AnimatorListener animatorListener, final boolean z, boolean z2) {
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        WindowManager windowManager = WindowManagerUtils.getWindowManager(view.getContext());
        View viewRequireViewById = view.requireViewById(R.id.panel);
        Drawable background = viewRequireViewById.getBackground();
        Drawable drawableMutate = (background == null || (constantState = background.getConstantState()) == null || (drawableNewDrawable = constantState.newDrawable()) == null) ? null : drawableNewDrawable.mutate();
        View viewRequireViewById2 = view.requireViewById(R.id.button_bar);
        float dimension = view.getResources().getDimension(R.dimen.biometric_dialog_corner_size);
        TypedValue.applyDimension(1, 1.0f, view.getResources().getDisplayMetrics());
        final int i = (int) dimension;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = PromptPosition.Bottom;
        final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        viewRequireViewById.setOutlineProvider(new ViewOutlineProvider() { // from class: com.android.systemui.biometrics.ui.binder.BiometricViewSizeBinder.bind.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view2, Outline outline) {
                if (z && ref$ObjectRef2.element == BiometricPromptView.CREDENTIAL) {
                    outline.setRect(0, 0, view2.getWidth(), view2.getHeight());
                    return;
                }
                int iOrdinal = ((PromptPosition) ref$ObjectRef.element).ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    int width = view2.getWidth();
                    int height = view2.getHeight();
                    int i2 = i;
                    outline.setRoundRect(0, 0, width, height + i2, i2);
                    return;
                }
                if (iOrdinal == 2) {
                    outline.setRoundRect(-i, 0, view2.getWidth(), view2.getHeight(), i);
                    return;
                }
                if (iOrdinal == 3) {
                    outline.setRoundRect(0, 0, view2.getWidth() + i, view2.getHeight(), i);
                } else if (iOrdinal == 4) {
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), i);
                } else {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                }
            }
        });
        ConstraintSet constraintSet = new ConstraintSet();
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        constraintSet.clone(constraintLayout);
        ConstraintSet constraintSet2 = new ConstraintSet();
        constraintSet2.clone(constraintLayout);
        new ConstraintSet().clone(constraintSet2);
        ConstraintSet constraintSet3 = new ConstraintSet();
        constraintSet3.clone(constraintSet2);
        constraintSet3.constrainMaxWidth(R.id.panel, 0);
        constraintSet3.setGuidelineBegin(R.id.leftGuideline, 0);
        constraintSet3.setGuidelineEnd(R.id.rightGuideline, 0);
        constraintSet3.setVisibility(R.id.auth_screen, 8);
        constraintSet3.setVisibility(R.id.credential_view, 0);
        constraintSet3.setVisibility(R.id.fallback_view, 8);
        RepeatWhenAttachedKt.repeatWhenAttached$default(view, null, new AnonymousClass2(promptViewModel, constraintSet, z, list, view, viewRequireViewById2, ref$ObjectRef3, ref$ObjectRef, ref$ObjectRef2, viewRequireViewById, z2, drawableMutate, windowManager, false, null), 3);
    }
}
