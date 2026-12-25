package com.android.systemui.volume.dialog.sliders.ui;

import android.view.View;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.volume.dialog.domain.interactor.ExpandedAudioTileDetailsFeatureInteractor;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogOverscrollViewModel;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogOverscrollViewBinder {
    private final VolumeDialogOverscrollViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.sliders.ui.VolumeDialogOverscrollViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SpringAnimation $animation;
        final /* synthetic */ FloatValueHolder $animationValueHolder;
        final /* synthetic */ View[] $viewsToAnimate;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ VolumeDialogOverscrollViewBinder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SpringAnimation springAnimation, View[] viewArr, VolumeDialogOverscrollViewBinder volumeDialogOverscrollViewBinder, FloatValueHolder floatValueHolder, Continuation continuation) {
            super(2, continuation);
            this.$animation = springAnimation;
            this.$viewsToAnimate = viewArr;
            this.this$0 = volumeDialogOverscrollViewBinder;
            this.$animationValueHolder = floatValueHolder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$animation, this.$viewsToAnimate, this.this$0, this.$animationValueHolder, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((VolumeDialogOverscrollViewModel.OverscrollEventModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VolumeDialogOverscrollViewModel.OverscrollEventModel overscrollEventModel = (VolumeDialogOverscrollViewModel.OverscrollEventModel) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (overscrollEventModel instanceof VolumeDialogOverscrollViewModel.OverscrollEventModel.Animate) {
                this.$animation.animateToFinalPosition(((VolumeDialogOverscrollViewModel.OverscrollEventModel.Animate) overscrollEventModel).getTargetOffsetPx());
            } else {
                if (!(overscrollEventModel instanceof VolumeDialogOverscrollViewModel.OverscrollEventModel.Move)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                this.$animation.cancel();
                View[] viewArr = this.$viewsToAnimate;
                VolumeDialogOverscrollViewModel.OverscrollEventModel.Move move = (VolumeDialogOverscrollViewModel.OverscrollEventModel.Move) overscrollEventModel;
                float touchOffsetPx = move.getTouchOffsetPx();
                this.this$0.getClass();
                for (View view : viewArr) {
                    view.setTranslationY(touchOffsetPx);
                }
                this.$animationValueHolder.setValue(move.getTouchOffsetPx());
            }
            return Unit.INSTANCE;
        }
    }

    public VolumeDialogOverscrollViewBinder(VolumeDialogOverscrollViewModel volumeDialogOverscrollViewModel, ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor) {
        this.viewModel = volumeDialogOverscrollViewModel;
        expandedAudioTileDetailsFeatureInteractor.getClass();
    }

    public final void bind(CoroutineScope coroutineScope, View view, View[] viewArr) {
        FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
        SpringAnimation springAnimation = new SpringAnimation(floatValueHolder);
        SpringForce springForce = new SpringForce(0.0f);
        springForce.setStiffness(800.0f);
        springForce.setDampingRatio(0.6f);
        SpringAnimation spring = springAnimation.setSpring(springForce);
        VolumeDialogOverscrollViewBinder$bind$animation$2 volumeDialogOverscrollViewBinder$bind$animation$2 = new VolumeDialogOverscrollViewBinder$bind$animation$2();
        volumeDialogOverscrollViewBinder$bind$animation$2.$viewsToAnimate = viewArr;
        volumeDialogOverscrollViewBinder$bind$animation$2.this$0 = this;
        VarHandle.storeStoreFence();
        spring.addUpdateListener(volumeDialogOverscrollViewBinder$bind$animation$2);
        CoroutineTracingKt.launchInTraced(FlowKt.onEach(this.viewModel.getOverscrollEvent(), new AnonymousClass1(spring, viewArr, this, floatValueHolder, null)), "VDOVB#overscrollEvent", coroutineScope);
    }
}
