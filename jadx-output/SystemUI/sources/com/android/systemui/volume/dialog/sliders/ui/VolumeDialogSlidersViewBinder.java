package com.android.systemui.volume.dialog.sliders.ui;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.controls.management.StructureAdapter$StructureHolder$$ExternalSyntheticOutline0;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.android.systemui.volume.dialog.sliders.dagger.VolumeDialogSliderComponent;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderUiModel;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSlidersViewModel;
import com.android.systemui.volume.dialog.ui.binder.ViewBinder;
import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSlidersViewBinder implements ViewBinder {
    private final VolumeDialogViewModel dialogViewModel;
    private final VolumeDialogSlidersViewModel viewModel;
    private final WindowRootViewBlurInteractor windowRootViewBlurInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSlidersViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ViewGroup $floatingSlidersContainer;
        final /* synthetic */ View $mainSliderContainer;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, ViewGroup viewGroup, Continuation continuation) {
            super(2, continuation);
            this.$mainSliderContainer = view;
            this.$floatingSlidersContainer = viewGroup;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogSlidersViewBinder.this.new AnonymousClass1(this.$mainSliderContainer, this.$floatingSlidersContainer, continuation);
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
                VolumeDialogViewModel volumeDialogViewModel = VolumeDialogSlidersViewBinder.this.dialogViewModel;
                View[] viewArr = {this.$mainSliderContainer, this.$floatingSlidersContainer};
                this.label = 1;
                if (volumeDialogViewModel.addTouchableBounds(viewArr, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSlidersViewBinder$bind$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ View $background;
        final /* synthetic */ View $bottomSection;
        final /* synthetic */ ViewGroup $floatingSlidersContainer;
        final /* synthetic */ View $mainSliderContainer;
        final /* synthetic */ CoroutineScope $this_bind;
        final /* synthetic */ View $topSection;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(CoroutineScope coroutineScope, View view, View view2, View view3, View view4, ViewGroup viewGroup, Continuation continuation) {
            super(2, continuation);
            this.$this_bind = coroutineScope;
            this.$mainSliderContainer = view;
            this.$background = view2;
            this.$bottomSection = view3;
            this.$topSection = view4;
            this.$floatingSlidersContainer = viewGroup;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = VolumeDialogSlidersViewBinder.this.new AnonymousClass2(this.$this_bind, this.$mainSliderContainer, this.$background, this.$bottomSection, this.$topSection, this.$floatingSlidersContainer, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((VolumeDialogSliderUiModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VolumeDialogSliderUiModel volumeDialogSliderUiModel = (VolumeDialogSliderUiModel) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            VolumeDialogSlidersViewBinder volumeDialogSlidersViewBinder = VolumeDialogSlidersViewBinder.this;
            CoroutineScope coroutineScope = this.$this_bind;
            VolumeDialogSliderComponent sliderComponent = volumeDialogSliderUiModel.getSliderComponent();
            View view = this.$mainSliderContainer;
            View[] viewArr = {view, this.$background, this.$bottomSection, this.$topSection};
            volumeDialogSlidersViewBinder.getClass();
            sliderComponent.sliderViewBinder().bind(view);
            sliderComponent.overscrollViewBinder().bind(coroutineScope, view, viewArr);
            List<VolumeDialogSliderComponent> floatingSliderComponent = volumeDialogSliderUiModel.getFloatingSliderComponent();
            VolumeDialogSlidersViewBinder.this.viewModel.getClass();
            ViewGroup viewGroup = this.$floatingSlidersContainer;
            int childCount = viewGroup.getChildCount() - floatingSliderComponent.size();
            if (childCount > 0) {
                viewGroup.removeViews(0, childCount);
            } else if (childCount < 0) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                int i = -childCount;
                for (int i2 = 0; i2 < i; i2++) {
                    layoutInflaterFrom.inflate(R.layout.volume_dialog_slider_floating, viewGroup, true);
                }
            }
            ViewGroup viewGroup2 = this.$floatingSlidersContainer;
            VolumeDialogSlidersViewBinder volumeDialogSlidersViewBinder2 = VolumeDialogSlidersViewBinder.this;
            CoroutineScope coroutineScope2 = this.$this_bind;
            int size = floatingSliderComponent.size();
            for (int i3 = 0; i3 < size; i3++) {
                VolumeDialogSliderComponent volumeDialogSliderComponent = floatingSliderComponent.get(i3);
                View childAt = viewGroup2.getChildAt(i3);
                if (volumeDialogSlidersViewBinder2.viewModel.getShowBlur()) {
                    childAt.getClass();
                    VolumeDialogSlidersViewBinder.access$updateBackground(volumeDialogSlidersViewBinder2, childAt);
                }
                childAt.getClass();
                volumeDialogSliderComponent.sliderViewBinder().bind(childAt);
                volumeDialogSliderComponent.overscrollViewBinder().bind(coroutineScope2, childAt, new View[]{childAt});
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSlidersViewBinder$bind$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ ViewGroup $floatingSlidersContainer;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSlidersViewBinder$bind$3$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ ViewGroup $floatingSlidersContainer;
            public /* synthetic */ VolumeDialogSlidersViewBinder this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                for (View view : ConvenienceExtensionsKt.getChildren(this.$floatingSlidersContainer)) {
                    VolumeDialogSlidersViewBinder volumeDialogSlidersViewBinder = this.this$0;
                    view.getClass();
                    volumeDialogSlidersViewBinder.getClass();
                    VolumeDialogSlidersViewBinder.setIsBlurSupported$1(view, zBooleanValue);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ViewGroup viewGroup, Continuation continuation) {
            super(2, continuation);
            this.$floatingSlidersContainer = viewGroup;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogSlidersViewBinder.this.new AnonymousClass3(this.$floatingSlidersContainer, continuation);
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
                StateFlow stateFlowIsBlurCurrentlySupported = VolumeDialogSlidersViewBinder.this.windowRootViewBlurInteractor.isBlurCurrentlySupported();
                ViewGroup viewGroup = this.$floatingSlidersContainer;
                VolumeDialogSlidersViewBinder volumeDialogSlidersViewBinder = VolumeDialogSlidersViewBinder.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$floatingSlidersContainer = viewGroup;
                anonymousClass1.this$0 = volumeDialogSlidersViewBinder;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsBlurCurrentlySupported.collect(anonymousClass1, this) == coroutine_suspended) {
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

    public VolumeDialogSlidersViewBinder(VolumeDialogSlidersViewModel volumeDialogSlidersViewModel, VolumeDialogViewModel volumeDialogViewModel, WindowRootViewBlurInteractor windowRootViewBlurInteractor) {
        this.viewModel = volumeDialogSlidersViewModel;
        this.dialogViewModel = volumeDialogViewModel;
        this.windowRootViewBlurInteractor = windowRootViewBlurInteractor;
    }

    public static final void access$updateBackground(VolumeDialogSlidersViewBinder volumeDialogSlidersViewBinder, View view) {
        volumeDialogSlidersViewBinder.getClass();
        if (view.getBackground() instanceof LayerDrawable) {
            return;
        }
        GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
        Drawable drawableCreateBackgroundBlurDrawable = view.getViewRootImpl().createBackgroundBlurDrawable();
        drawableCreateBackgroundBlurDrawable.setCornerRadius(StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.volume_dialog_floating_slider_background_corner_radius, view));
        drawableCreateBackgroundBlurDrawable.setBlurRadius(0);
        view.setBackground(new LayerDrawable(new Drawable[]{drawableCreateBackgroundBlurDrawable, gradientDrawable}));
        setIsBlurSupported$1(view, ((Boolean) volumeDialogSlidersViewBinder.windowRootViewBlurInteractor.isBlurCurrentlySupported().getValue()).booleanValue());
    }

    public static void setIsBlurSupported$1(View view, boolean z) {
        LayerDrawable layerDrawable = (LayerDrawable) view.getBackground();
        layerDrawable.getDrawable(0).setBlurRadius(z ? StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.volume_dialog_background_surface_blur_radius, view) : 0);
        ((GradientDrawable) layerDrawable.getDrawable(1)).setColor(view.getContext().getColor(z ? R.color.volume_dialog_view_background_blur : R.color.volume_dialog_view_background_blur_fallback));
    }

    @Override // com.android.systemui.volume.dialog.ui.binder.ViewBinder
    public void bind(CoroutineScope coroutineScope, View view) {
        ViewGroup viewGroup = (ViewGroup) view.requireViewById(R.id.volume_dialog_floating_sliders_container);
        View viewRequireViewById = view.requireViewById(R.id.volume_dialog_main_slider_container);
        View viewRequireViewById2 = view.requireViewById(R.id.volume_dialog_background);
        View viewRequireViewById3 = view.requireViewById(R.id.volume_dialog_bottom_section_container);
        View viewRequireViewById4 = view.requireViewById(R.id.volume_dialog_top_section_container);
        CoroutineTracingKt.launchTraced$default(coroutineScope, "VDSVB#addTouchableBounds", null, null, new AnonymousClass1(viewRequireViewById, viewGroup, null), 6);
        CoroutineTracingKt.launchInTraced(FlowKt.onEach(this.viewModel.getSliders(), new AnonymousClass2(coroutineScope, viewRequireViewById, viewRequireViewById2, viewRequireViewById3, viewRequireViewById4, viewGroup, null)), "VDSVB#sliders", coroutineScope);
        if (this.viewModel.getShowBlur()) {
            CoroutineTracingKt.launchTraced$default(coroutineScope, "VDSVB#isBlurCurrentlySupported", null, null, new AnonymousClass3(viewGroup, null), 6);
        }
    }
}
