package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import android.content.Context;
import android.view.animation.PathInterpolator;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.volume.dialog.domain.interactor.ExpandedAudioTileDetailsFeatureInteractor;
import com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInputEventsInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogOverscrollViewModel {
    private final VolumeDialogSliderInputEventsInteractor inputEventsInteractor;
    public final float maxDeviation;
    private final PathInterpolator offsetInterpolator;
    private final Flow overscrollEvent;
    private final MutableStateFlow sliderValue;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OverscrollEventModel {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Animate implements OverscrollEventModel {
            public final float targetOffsetPx;

            public Animate(float f) {
                this.targetOffsetPx = f;
            }

            public final Animate copy(float f) {
                return new Animate(f);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Animate) && Float.compare(this.targetOffsetPx, ((Animate) obj).targetOffsetPx) == 0;
            }

            public final float getTargetOffsetPx() {
                return this.targetOffsetPx;
            }

            public final int hashCode() {
                return Float.hashCode(this.targetOffsetPx);
            }

            public String toString() {
                return ListPopupWindow$$ExternalSyntheticOutline0.m(this.targetOffsetPx, "Animate(targetOffsetPx=", ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Move implements OverscrollEventModel {
            public final float touchOffsetPx;

            public Move(float f) {
                this.touchOffsetPx = f;
            }

            public final Move copy(float f) {
                return new Move(f);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Move) && Float.compare(this.touchOffsetPx, ((Move) obj).touchOffsetPx) == 0;
            }

            public final float getTouchOffsetPx() {
                return this.touchOffsetPx;
            }

            public final int hashCode() {
                return Float.hashCode(this.touchOffsetPx);
            }

            public String toString() {
                return ListPopupWindow$$ExternalSyntheticOutline0.m(this.touchOffsetPx, "Move(touchOffsetPx=", ")");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Slider {
        public final float max;
        public final float min;
        public final float value;

        public Slider(float f, float f2, float f3) {
            this.value = f;
            this.min = f2;
            this.max = f3;
        }

        public final Slider copy(float f, float f2, float f3) {
            return new Slider(f, f2, f3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Slider)) {
                return false;
            }
            Slider slider = (Slider) obj;
            return Float.compare(this.value, slider.value) == 0 && Float.compare(this.min, slider.min) == 0 && Float.compare(this.max, slider.max) == 0;
        }

        public final float getMax() {
            return this.max;
        }

        public final float getMin() {
            return this.min;
        }

        public final float getValue() {
            return this.value;
        }

        public final int hashCode() {
            return Float.hashCode(this.max) + ChangeSize$$ExternalSyntheticOutline0.m(this.min, Float.hashCode(this.value) * 31, 31);
        }

        public String toString() {
            return DpCornerSize$$ExternalSyntheticOutline0.m(this.max, ")", MonoSpline$$ExternalSyntheticOutline0.m("Slider(value=", this.value, ", min=", this.min, ", max="));
        }
    }

    public VolumeDialogOverscrollViewModel(Context context, VolumeDialogSliderInputEventsInteractor volumeDialogSliderInputEventsInteractor, ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor) {
        this.inputEventsInteractor = volumeDialogSliderInputEventsInteractor;
        expandedAudioTileDetailsFeatureInteractor.getClass();
        this.maxDeviation = context.getResources().getDimensionPixelSize(R.dimen.volume_dialog_slider_max_deviation);
        this.offsetInterpolator = new PathInterpolator(0.15f, 0.0f, 0.2f, 1.0f);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.sliderValue = MutableStateFlow;
        Flow flowFilterNotNull = FlowKt.filterNotNull(MutableStateFlow);
        VolumeDialogOverscrollViewModel$special$$inlined$map$1 volumeDialogOverscrollViewModel$special$$inlined$map$1 = new VolumeDialogOverscrollViewModel$special$$inlined$map$1();
        volumeDialogOverscrollViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFilterNotNull;
        volumeDialogOverscrollViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.overscrollEvent = FlowKt.transformLatest(FlowKt.distinctUntilChanged(volumeDialogOverscrollViewModel$special$$inlined$map$1), new VolumeDialogOverscrollViewModel$special$$inlined$flatMapLatest$1(null, this));
    }

    public static final Flow access$overscrollEvents(VolumeDialogOverscrollViewModel volumeDialogOverscrollViewModel, float f) {
        volumeDialogOverscrollViewModel.getClass();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Flow event = volumeDialogOverscrollViewModel.inputEventsInteractor.getEvent();
        VolumeDialogOverscrollViewModel$overscrollEvents$$inlined$mapNotNull$1 volumeDialogOverscrollViewModel$overscrollEvents$$inlined$mapNotNull$1 = new VolumeDialogOverscrollViewModel$overscrollEvents$$inlined$mapNotNull$1();
        volumeDialogOverscrollViewModel$overscrollEvents$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = event;
        VarHandle.storeStoreFence();
        return FlowKt.flow(new VolumeDialogOverscrollViewModel$overscrollEvents$$inlined$transform$1(volumeDialogOverscrollViewModel$overscrollEvents$$inlined$mapNotNull$1, null, ref$ObjectRef, volumeDialogOverscrollViewModel, f));
    }

    public final Flow getOverscrollEvent() {
        return this.overscrollEvent;
    }

    public final void setSlider(float f, float f2, float f3) {
        this.sliderValue.setValue(new Slider(f, f2, f3));
    }
}
