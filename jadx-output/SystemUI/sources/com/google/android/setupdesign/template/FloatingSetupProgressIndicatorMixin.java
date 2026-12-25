package com.google.android.setupdesign.template;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.android.systemui.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.setupcompat.PartnerCustomizationLayout;
import com.google.android.setupcompat.internal.TemplateLayout;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.restore.restoreprogress.ProgressUiType;
import com.google.android.setupcompat.template.Mixin;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupdesign.FeatureHighlightPopup;
import com.google.android.setupdesign.R$styleable;
import com.google.android.setupdesign.data.SetupProgressUiData;
import com.google.android.setupdesign.data.SetupProgressViewModel;
import com.google.android.setupdesign.view.GradientCircularProgressIndicator;
import com.google.android.setupdesign.view.SetupProgressBottomSheet;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FloatingSetupProgressIndicatorMixin implements Mixin {
    public static final Companion Companion = new Companion();
    private static final Logger logger = new Logger("SetupProgressIndicatorMixin");
    private final Context context;
    private SetupProgressBottomSheet currentBottomSheet;
    private FeatureHighlightPopup featureHighlightPopup;
    private GradientCircularProgressIndicator gradientIndicator;
    private FrameLayout indicatorClickTarget;
    private View indicatorContainer;
    private final Lazy isOneTapEnabled$delegate;
    private ImageView progressIconView;
    private SetupProgressViewModel setupProgressViewModel;
    public final boolean showSetupProgressIndicator;
    private final TemplateLayout templateLayout;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupdesign.template.FloatingSetupProgressIndicatorMixin$onAttachedToWindow$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ LifecycleOwner $viewLifecycleOwner;
        int label;
        final /* synthetic */ FloatingSetupProgressIndicatorMixin this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.google.android.setupdesign.template.FloatingSetupProgressIndicatorMixin$onAttachedToWindow$1$1, reason: invalid class name and collision with other inner class name */
        final class C06461 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ FloatingSetupProgressIndicatorMixin this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.google.android.setupdesign.template.FloatingSetupProgressIndicatorMixin$onAttachedToWindow$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C06471 implements FlowCollector {
                public /* synthetic */ FloatingSetupProgressIndicatorMixin this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    FloatingSetupProgressIndicatorMixin.access$updateProgressUI(this.this$0, (SetupProgressUiData) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06461(FloatingSetupProgressIndicatorMixin floatingSetupProgressIndicatorMixin, Continuation continuation) {
                super(2, continuation);
                this.this$0 = floatingSetupProgressIndicatorMixin;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C06461(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C06461) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                StateFlow uiState;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SetupProgressViewModel setupProgressViewModel = this.this$0.setupProgressViewModel;
                    if (setupProgressViewModel == null || (uiState = setupProgressViewModel.getUiState()) == null) {
                        return Unit.INSTANCE;
                    }
                    FloatingSetupProgressIndicatorMixin floatingSetupProgressIndicatorMixin = this.this$0;
                    C06471 c06471 = new C06471();
                    c06471.this$0 = floatingSetupProgressIndicatorMixin;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (uiState.collect(c06471, this) == coroutine_suspended) {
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
        public AnonymousClass1(LifecycleOwner lifecycleOwner, FloatingSetupProgressIndicatorMixin floatingSetupProgressIndicatorMixin, Continuation continuation) {
            super(2, continuation);
            this.$viewLifecycleOwner = lifecycleOwner;
            this.this$0 = floatingSetupProgressIndicatorMixin;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$viewLifecycleOwner, this.this$0, continuation);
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
                LifecycleOwner lifecycleOwner = this.$viewLifecycleOwner;
                Lifecycle.State state = Lifecycle.State.STARTED;
                C06461 c06461 = new C06461(this.this$0, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c06461, this) == coroutine_suspended) {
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

    /* renamed from: $r8$lambda$B-_Lhfq_0ctoZjQ9hW-BPtt76Vc, reason: not valid java name */
    public static boolean m8966$r8$lambda$B_Lhfq_0ctoZjQ9hWBPtt76Vc(FloatingSetupProgressIndicatorMixin floatingSetupProgressIndicatorMixin) {
        try {
            Bundle bundleCall = floatingSetupProgressIndicatorMixin.context.getContentResolver().call(PartnerConfigHelper.getContentUri(), PartnerConfigHelper.IS_ONE_TAP_ENABLED, (String) null, (Bundle) null);
            PartnerConfigHelper.oneTapBundle = bundleCall;
            if (bundleCall == null || bundleCall.isEmpty()) {
                return false;
            }
            return PartnerConfigHelper.oneTapBundle.getBoolean(PartnerConfigHelper.IS_ONE_TAP_ENABLED);
        } catch (IllegalArgumentException | SecurityException unused) {
            Log.w("PartnerConfigHelper", "SetupWizard One Tap status unknown; return as false.");
            PartnerConfigHelper.oneTapBundle = null;
            return false;
        }
    }

    public static void $r8$lambda$Uie6NuT_0wXae2Qx_oRjAeH6W94(FloatingSetupProgressIndicatorMixin floatingSetupProgressIndicatorMixin) {
        SetupProgressViewModel setupProgressViewModel = floatingSetupProgressIndicatorMixin.setupProgressViewModel;
        if (setupProgressViewModel != null) {
            setupProgressViewModel.notifyProgressIndicatorClicked();
        }
        SetupProgressBottomSheet setupProgressBottomSheet = floatingSetupProgressIndicatorMixin.currentBottomSheet;
        if (setupProgressBottomSheet == null || !setupProgressBottomSheet.isShowing()) {
            Context context = floatingSetupProgressIndicatorMixin.context;
            Logger logger2 = PartnerCustomizationLayout.LOG;
            Activity activityLookupActivityFromContext = PartnerConfigHelper.lookupActivityFromContext(context);
            if (activityLookupActivityFromContext == null) {
                logger.e("Cannot show BottomSheet. Context is not an Activity.");
                return;
            }
            try {
                SetupProgressViewModel setupProgressViewModel2 = floatingSetupProgressIndicatorMixin.setupProgressViewModel;
                if (setupProgressViewModel2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                SetupProgressBottomSheet setupProgressBottomSheet2 = new SetupProgressBottomSheet(activityLookupActivityFromContext, setupProgressViewModel2);
                setupProgressBottomSheet2.show();
                floatingSetupProgressIndicatorMixin.currentBottomSheet = setupProgressBottomSheet2;
            } catch (WindowManager.BadTokenException e) {
                logger.e("Failed to show BottomSheet", e);
            } catch (IllegalStateException e2) {
                logger.e("Failed to show BottomSheet", e2);
            }
        }
    }

    /* renamed from: $r8$lambda$gGkaR-yOzTxfC1ebN5-yb8ypKS8, reason: not valid java name */
    public static Unit m8967$r8$lambda$gGkaRyOzTxfC1ebN5yb8ypKS8(FloatingSetupProgressIndicatorMixin floatingSetupProgressIndicatorMixin) {
        SetupProgressViewModel setupProgressViewModel = floatingSetupProgressIndicatorMixin.setupProgressViewModel;
        if (setupProgressViewModel != null) {
            setupProgressViewModel.persistToolTip = false;
        }
        return Unit.INSTANCE;
    }

    public FloatingSetupProgressIndicatorMixin(TemplateLayout templateLayout, AttributeSet attributeSet, int i) {
        this.templateLayout = templateLayout;
        Context context = templateLayout.getContext();
        this.context = context;
        FloatingSetupProgressIndicatorMixin$$ExternalSyntheticLambda1 floatingSetupProgressIndicatorMixin$$ExternalSyntheticLambda1 = new FloatingSetupProgressIndicatorMixin$$ExternalSyntheticLambda1(0);
        floatingSetupProgressIndicatorMixin$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.isOneTapEnabled$delegate = LazyKt__LazyJVMKt.lazy(floatingSetupProgressIndicatorMixin$$ExternalSyntheticLambda1);
        this.showSetupProgressIndicator = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudSetupProgressIndicatorMixin, i, 0);
        this.showSetupProgressIndicator = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static final void access$updateProgressUI(FloatingSetupProgressIndicatorMixin floatingSetupProgressIndicatorMixin, SetupProgressUiData setupProgressUiData) {
        View viewFindManagedViewById;
        int color;
        boolean z = floatingSetupProgressIndicatorMixin.showSetupProgressIndicator;
        View view = floatingSetupProgressIndicatorMixin.indicatorContainer;
        if (!z) {
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (view == null) {
            floatingSetupProgressIndicatorMixin.indicatorContainer = floatingSetupProgressIndicatorMixin.templateLayout.findManagedViewById(R.id.sud_layout_floating_setup_progress_indicator_container);
            View indicator = floatingSetupProgressIndicatorMixin.getIndicator();
            if (indicator == null) {
                logger.e("Indicator view is null after inflation attempt");
            } else {
                floatingSetupProgressIndicatorMixin.gradientIndicator = (GradientCircularProgressIndicator) indicator.findViewById(R.id.sud_setup_progress_gradient_indicator);
                floatingSetupProgressIndicatorMixin.progressIconView = (ImageView) indicator.findViewById(R.id.sud_setup_progress_indicator_icon);
                FrameLayout frameLayout = (FrameLayout) indicator;
                floatingSetupProgressIndicatorMixin.indicatorClickTarget = frameLayout;
                FloatingSetupProgressIndicatorMixin$$ExternalSyntheticLambda0 floatingSetupProgressIndicatorMixin$$ExternalSyntheticLambda0 = new FloatingSetupProgressIndicatorMixin$$ExternalSyntheticLambda0();
                floatingSetupProgressIndicatorMixin$$ExternalSyntheticLambda0.f$0 = floatingSetupProgressIndicatorMixin;
                VarHandle.storeStoreFence();
                frameLayout.setOnClickListener(floatingSetupProgressIndicatorMixin$$ExternalSyntheticLambda0);
            }
        }
        if (setupProgressUiData.getProgressUiType() == ProgressUiType.UNKNOWN) {
            logger.w("ProgressUiType not set. Not updating progress UI.");
            return;
        }
        ProgressUiType progressUiType = setupProgressUiData.getProgressUiType();
        ProgressUiType progressUiType2 = ProgressUiType.NONE;
        View view2 = floatingSetupProgressIndicatorMixin.indicatorContainer;
        if (progressUiType == progressUiType2) {
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        int color2 = 0;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        GradientCircularProgressIndicator gradientCircularProgressIndicator = floatingSetupProgressIndicatorMixin.gradientIndicator;
        int i = 1;
        if (gradientCircularProgressIndicator != null) {
            gradientCircularProgressIndicator.setIndeterminate(setupProgressUiData.getProgressIndeterminate());
            gradientCircularProgressIndicator.setProgress(setupProgressUiData.getProgressValue());
            int iOrdinal = setupProgressUiData.getProgressUiType().ordinal();
            if (iOrdinal == 1) {
                gradientCircularProgressIndicator.setIndicatorColors(new int[]{gradientCircularProgressIndicator.getContext().getColor(R.color.sud_color_primary)});
            } else if (iOrdinal == 2) {
                gradientCircularProgressIndicator.setIndicatorColors(new int[]{gradientCircularProgressIndicator.getContext().getColor(R.color.sud_color_primary), gradientCircularProgressIndicator.getContext().getColor(R.color.sud_color_secondary), gradientCircularProgressIndicator.getContext().getColor(R.color.sud_color_primary_container)});
            } else if (iOrdinal == 3) {
                gradientCircularProgressIndicator.setIndicatorColors(new int[]{gradientCircularProgressIndicator.getContext().getColor(R.color.sud_color_tertiary_container), gradientCircularProgressIndicator.getContext().getColor(R.color.sud_color_on_tertiary)});
            } else if (iOrdinal != 4) {
                logger.e("Unsupported ProgressUiType: " + setupProgressUiData.getProgressUiType());
            } else {
                try {
                    color = MaterialColors.getColor(android.R.attr.colorError, gradientCircularProgressIndicator);
                } catch (Exception e) {
                    logger.e("Failed to get color for attribute: 16844099", e);
                    color = 0;
                }
                gradientCircularProgressIndicator.setIndicatorColors(new int[]{color});
            }
        }
        ImageView imageView = floatingSetupProgressIndicatorMixin.progressIconView;
        if (imageView != null) {
            imageView.setVisibility(setupProgressUiData.getProgressIcon() != null ? 0 : 8);
            if (setupProgressUiData.getProgressIcon() != null) {
                imageView.setImageBitmap(setupProgressUiData.getProgressIcon());
            }
            int iOrdinal2 = setupProgressUiData.getProgressUiType().ordinal();
            if (iOrdinal2 == 1) {
                color2 = imageView.getContext().getColor(R.color.sud_color_primary);
            } else if (iOrdinal2 == 2) {
                color2 = imageView.getContext().getColor(R.color.sud_color_on_surface);
            } else if (iOrdinal2 == 3) {
                color2 = imageView.getContext().getColor(R.color.sud_color_tertiary);
            } else if (iOrdinal2 == 4) {
                try {
                    color2 = MaterialColors.getColor(android.R.attr.colorError, imageView);
                } catch (Exception e2) {
                    logger.e("Failed to get color for attribute: 16844099", e2);
                }
            }
            if (color2 == 0) {
                imageView.clearColorFilter();
            } else {
                imageView.setColorFilter(color2, PorterDuff.Mode.SRC_IN);
            }
        }
        SetupProgressViewModel setupProgressViewModel = floatingSetupProgressIndicatorMixin.setupProgressViewModel;
        if (((setupProgressViewModel == null || !setupProgressViewModel.getPersistToolTip()) && !setupProgressUiData.getToolTipVisible()) || (viewFindManagedViewById = floatingSetupProgressIndicatorMixin.templateLayout.findManagedViewById(R.id.sud_floating_setup_progress_indicator)) == null) {
            return;
        }
        if (floatingSetupProgressIndicatorMixin.featureHighlightPopup == null) {
            String toolTipTitle = setupProgressUiData.getToolTipTitle();
            String toolTipDescription = setupProgressUiData.getToolTipDescription();
            String toolTipButtonText = setupProgressUiData.getToolTipButtonText();
            FloatingSetupProgressIndicatorMixin$$ExternalSyntheticLambda1 floatingSetupProgressIndicatorMixin$$ExternalSyntheticLambda1 = new FloatingSetupProgressIndicatorMixin$$ExternalSyntheticLambda1(i);
            floatingSetupProgressIndicatorMixin$$ExternalSyntheticLambda1.f$0 = floatingSetupProgressIndicatorMixin;
            VarHandle.storeStoreFence();
            floatingSetupProgressIndicatorMixin.featureHighlightPopup = new FeatureHighlightPopup(viewFindManagedViewById, false, toolTipTitle, toolTipDescription, toolTipButtonText, floatingSetupProgressIndicatorMixin$$ExternalSyntheticLambda1);
        }
        FeatureHighlightPopup featureHighlightPopup = floatingSetupProgressIndicatorMixin.featureHighlightPopup;
        if (featureHighlightPopup == null || featureHighlightPopup.isToolTipVisible()) {
            return;
        }
        SetupProgressViewModel setupProgressViewModel2 = floatingSetupProgressIndicatorMixin.setupProgressViewModel;
        if (setupProgressViewModel2 != null) {
            setupProgressViewModel2.notifyTooltipShown();
        }
        FeatureHighlightPopup featureHighlightPopup2 = floatingSetupProgressIndicatorMixin.featureHighlightPopup;
        if (featureHighlightPopup2 != null) {
            featureHighlightPopup2.showPopup();
        }
    }

    private final View getIndicator() {
        View viewFindManagedViewById = this.templateLayout.findManagedViewById(R.id.sud_floating_setup_progress_indicator);
        if (viewFindManagedViewById != null) {
            return viewFindManagedViewById;
        }
        ViewStub viewStub = (ViewStub) this.templateLayout.findManagedViewById(R.id.sud_floating_setup_progress_indicator_stub);
        if (viewStub == null) {
            logger.w("ViewStub not found");
            return null;
        }
        try {
            viewStub.setLayoutInflater(LayoutInflater.from(this.context));
            viewStub.inflate();
            return this.templateLayout.findManagedViewById(R.id.sud_floating_setup_progress_indicator);
        } catch (InflateException e) {
            logger.w("Incorrect theme: " + e);
            return null;
        }
    }

    public final void onAttachedToWindow() {
        Logger logger2 = logger;
        logger2.atInfo("onAttachedToWindow");
        if (!this.showSetupProgressIndicator) {
            logger2.atInfo("Hiding indicator as showSetupProgressIndicator is false");
            return;
        }
        if (!((Boolean) this.isOneTapEnabled$delegate.getValue()).booleanValue()) {
            logger2.atInfo("Hiding indicator as One Tap is disabled");
            return;
        }
        SetupProgressViewModel viewModel = SetupProgressViewModel.Companion.getViewModel(this.context);
        this.setupProgressViewModel = viewModel;
        if (viewModel == null) {
            logger2.atInfo("Cannot get ViewModel, hiding indicator");
            return;
        }
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this.templateLayout);
        if (lifecycleOwner == null) {
            logger2.atInfo("Hiding indicator as viewLifecycleOwner is null");
        } else {
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new AnonymousClass1(lifecycleOwner, this, null), 3);
        }
    }

    public final void onDetachFromWindow() {
        FeatureHighlightPopup featureHighlightPopup = this.featureHighlightPopup;
        if (featureHighlightPopup != null) {
            featureHighlightPopup.dismissWithoutCallback();
        }
        this.featureHighlightPopup = null;
    }
}
