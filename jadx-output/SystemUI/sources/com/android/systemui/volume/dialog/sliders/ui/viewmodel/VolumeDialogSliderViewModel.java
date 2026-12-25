package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import android.content.Context;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.PointerInputChange;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.systemui.volume.Events;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor;
import com.android.systemui.volume.dialog.shared.VolumeDialogLogger;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel;
import com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInputEventsInteractor;
import com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor;
import com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType;
import com.android.systemui.volume.dialog.sliders.shared.model.SliderInputEvent;
import com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSliderViewModel {
    private final Context context;
    private final CoroutineScope coroutineScope;
    private final VolumeDialogSliderInputEventsInteractor inputEventsInteractor;
    private final VolumeDialogSliderInteractor interactor;
    private final VolumeDialogLogger logger;
    private final Flow model;
    private final VolumeDialogSliderType sliderType;
    private final Flow state;
    private final SystemClock systemClock;
    private final UiEventLogger uiEventLogger;
    private final MutableStateFlow userVolumeUpdates;
    private final VolumeDialogVisibilityInteractor visibilityInteractor;
    private final VolumeDialogSliderIconProvider volumeDialogSliderIconProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = VolumeDialogSliderViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.I$0 = ((Number) obj).intValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object[] objArr;
            int i;
            int i2;
            Object[] objArr2;
            int i3 = this.I$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = this.label;
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                VolumeDialogSliderInteractor volumeDialogSliderInteractor = VolumeDialogSliderViewModel.this.interactor;
                this.I$0 = i3;
                this.label = 1;
                if (volumeDialogSliderInteractor.setStreamVolume(i3, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = this.I$2;
                i = this.I$1;
                objArr = (Object[]) this.L$1;
                objArr2 = (Object[]) this.L$0;
                ResultKt.throwOnFailure(obj);
                objArr[i2] = Boxing.boxInt(((VolumeDialogStreamModel) obj).getStream());
                objArr2[1] = Boxing.boxInt(i3);
                Events.writeEvent(i, objArr2);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            Object[] objArr3 = new Object[2];
            Flow flow = VolumeDialogSliderViewModel.this.model;
            this.L$0 = objArr3;
            this.L$1 = objArr3;
            this.I$0 = i3;
            this.I$1 = 9;
            this.I$2 = 0;
            this.label = 2;
            Object objFirst = FlowKt.first(flow, this);
            if (objFirst != coroutine_suspended) {
                objArr = objArr3;
                i = 9;
                i2 = 0;
                obj = objFirst;
                objArr2 = objArr;
                objArr[i2] = Boxing.boxInt(((VolumeDialogStreamModel) obj).getStream());
                objArr2[1] = Boxing.boxInt(i3);
                Events.writeEvent(i, objArr2);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class VolumeUpdate {
        public final long timestampMillis;
        public final float volume;

        public VolumeUpdate(float f, long j) {
            this.volume = f;
            this.timestampMillis = j;
        }

        public final VolumeUpdate copy(float f, long j) {
            return new VolumeUpdate(f, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VolumeUpdate)) {
                return false;
            }
            VolumeUpdate volumeUpdate = (VolumeUpdate) obj;
            return Float.compare(this.volume, volumeUpdate.volume) == 0 && this.timestampMillis == volumeUpdate.timestampMillis;
        }

        public final int getLevel() {
            return MathKt.roundToInt(this.volume);
        }

        public final long getTimestampMillis() {
            return this.timestampMillis;
        }

        public final float getVolume() {
            return this.volume;
        }

        public final int hashCode() {
            return Long.hashCode(this.timestampMillis) + (Float.hashCode(this.volume) * 31);
        }

        public String toString() {
            return "VolumeUpdate(volume=" + this.volume + ", timestampMillis=" + this.timestampMillis + ")";
        }
    }

    public VolumeDialogSliderViewModel(Context context, VolumeDialogSliderType volumeDialogSliderType, VolumeDialogSliderInteractor volumeDialogSliderInteractor, VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor, CoroutineScope coroutineScope, VolumeDialogSliderIconProvider volumeDialogSliderIconProvider, VolumeDialogSliderInputEventsInteractor volumeDialogSliderInputEventsInteractor, SystemClock systemClock, VolumeDialogLogger volumeDialogLogger, UiEventLogger uiEventLogger) {
        this.context = context;
        this.sliderType = volumeDialogSliderType;
        this.interactor = volumeDialogSliderInteractor;
        this.visibilityInteractor = volumeDialogVisibilityInteractor;
        this.coroutineScope = coroutineScope;
        this.volumeDialogSliderIconProvider = volumeDialogSliderIconProvider;
        this.inputEventsInteractor = volumeDialogSliderInputEventsInteractor;
        this.systemClock = systemClock;
        this.logger = volumeDialogLogger;
        this.uiEventLogger = uiEventLogger;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.userVolumeUpdates = MutableStateFlow;
        Flow slider = volumeDialogSliderInteractor.getSlider();
        this.model = slider;
        this.state = FlowKt.filterNotNull(FlowKt.stateIn(FlowKt.combine(volumeDialogSliderInteractor.isDisabledByZenMode(), slider, FlowKt.transformLatest(slider, new VolumeDialogSliderViewModel$special$$inlined$flatMapLatest$1(this, null)), MutableStateFlow, new VolumeDialogSliderViewModel$state$2(this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), null));
        VolumeDialogSliderViewModel$special$$inlined$mapNotNull$1 volumeDialogSliderViewModel$special$$inlined$mapNotNull$1 = new VolumeDialogSliderViewModel$special$$inlined$mapNotNull$1();
        volumeDialogSliderViewModel$special$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = MutableStateFlow;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(volumeDialogSliderViewModel$special$$inlined$mapNotNull$1), new AnonymousClass2(null)), coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getTimestampMillis() {
        ((SystemClockImpl) this.systemClock).getClass();
        return android.os.SystemClock.uptimeMillis();
    }

    public final Flow getState() {
        return this.state;
    }

    public final void onSliderChangeFinished(float f) {
        this.logger.onVolumeSliderAdjustmentFinished(MathKt.roundToInt(f), this.sliderType.getAudioStream());
    }

    public final void onSliderDragFinished() {
        this.uiEventLogger.log(VolumeDialogUiEvent.VOLUME_DIALOG_SLIDER_STOPPED_TRACKING_TOUCH);
    }

    public final void onSliderDragStarted() {
        this.uiEventLogger.log(VolumeDialogUiEvent.VOLUME_DIALOG_SLIDER_STARTED_TRACKING_TOUCH);
    }

    public final void onTouchEvent(PointerEvent pointerEvent) {
        long jM3776getPositionF1C5BW0 = ((PointerInputChange) CollectionsKt___CollectionsKt.first((List) pointerEvent.getChanges())).m3776getPositionF1C5BW0();
        int iM3745getType7fucELk = pointerEvent.m3745getType7fucELk();
        PointerEventType.Companion companion = PointerEventType.Companion;
        if (iM3745getType7fucELk == companion.m3756getPress7fucELk()) {
            this.inputEventsInteractor.onTouchEvent(new SliderInputEvent.Touch.Start(Float.intBitsToFloat((int) (jM3776getPositionF1C5BW0 >> 32)), Float.intBitsToFloat((int) (jM3776getPositionF1C5BW0 & 4294967295L))));
            return;
        }
        if (iM3745getType7fucELk == companion.m3752getMove7fucELk()) {
            this.inputEventsInteractor.onTouchEvent(new SliderInputEvent.Touch.Move(Float.intBitsToFloat((int) (jM3776getPositionF1C5BW0 >> 32)), Float.intBitsToFloat((int) (jM3776getPositionF1C5BW0 & 4294967295L))));
        } else if (iM3745getType7fucELk == companion.m3761getScroll7fucELk()) {
            this.inputEventsInteractor.onTouchEvent(new SliderInputEvent.Touch.Move(Float.intBitsToFloat((int) (jM3776getPositionF1C5BW0 >> 32)), Float.intBitsToFloat((int) (jM3776getPositionF1C5BW0 & 4294967295L))));
        } else if (iM3745getType7fucELk == companion.m3757getRelease7fucELk()) {
            this.inputEventsInteractor.onTouchEvent(new SliderInputEvent.Touch.End(Float.intBitsToFloat((int) (jM3776getPositionF1C5BW0 >> 32)), Float.intBitsToFloat((int) (jM3776getPositionF1C5BW0 & 4294967295L))));
        }
    }

    public final void setStreamVolume(float f) {
        this.visibilityInteractor.resetDismissTimeout();
        this.userVolumeUpdates.setValue(new VolumeUpdate(f, getTimestampMillis()));
    }
}
