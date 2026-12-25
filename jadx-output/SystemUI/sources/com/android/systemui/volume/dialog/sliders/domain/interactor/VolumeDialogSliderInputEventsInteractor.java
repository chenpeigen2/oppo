package com.android.systemui.volume.dialog.sliders.domain.interactor;

import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor;
import com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel;
import com.android.systemui.volume.dialog.sliders.data.repository.VolumeDialogSliderTouchEventsRepository;
import com.android.systemui.volume.dialog.sliders.shared.model.SliderInputEvent;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSliderInputEventsInteractor {
    private final Flow event;
    private final VolumeDialogSliderTouchEventsRepository repository;
    private final VolumeDialogVisibilityInteractor visibilityInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInputEventsInteractor$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogSliderInputEventsInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SliderInputEvent) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            VolumeDialogSliderInputEventsInteractor.this.visibilityInteractor.resetDismissTimeout();
            return Unit.INSTANCE;
        }
    }

    public VolumeDialogSliderInputEventsInteractor(CoroutineScope coroutineScope, VolumeDialogCallbacksInteractor volumeDialogCallbacksInteractor, VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor, VolumeDialogSliderTouchEventsRepository volumeDialogSliderTouchEventsRepository) {
        this.visibilityInteractor = volumeDialogVisibilityInteractor;
        this.repository = volumeDialogSliderTouchEventsRepository;
        Flow sliderTouchEvent = volumeDialogSliderTouchEventsRepository.getSliderTouchEvent();
        Flow flowFilterIsInstance = FlowKt.filterIsInstance(volumeDialogCallbacksInteractor.getEvent(), Reflection.getOrCreateKotlinClass(VolumeDialogEventModel.VolumeChangedFromKey.class));
        VolumeDialogSliderInputEventsInteractor$special$$inlined$map$1 volumeDialogSliderInputEventsInteractor$special$$inlined$map$1 = new VolumeDialogSliderInputEventsInteractor$special$$inlined$map$1();
        volumeDialogSliderInputEventsInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFilterIsInstance;
        VarHandle.storeStoreFence();
        Flow flowMerge = FlowKt.merge(sliderTouchEvent, volumeDialogSliderInputEventsInteractor$special$$inlined$map$1);
        this.event = flowMerge;
        FlowKt.launchIn(FlowKt.onEach(flowMerge, new AnonymousClass1(null)), coroutineScope);
    }

    public final Flow getEvent() {
        return this.event;
    }

    public final void onTouchEvent(SliderInputEvent.Touch touch) {
        this.repository.update(touch);
    }
}
