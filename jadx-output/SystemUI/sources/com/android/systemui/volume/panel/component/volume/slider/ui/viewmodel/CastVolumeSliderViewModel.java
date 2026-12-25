package com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.session.MediaController;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.haptics.slider.SliderHapticFeedbackFilter;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaDeviceSessionInteractor;
import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState;
import com.android.systemui.volume.panel.shared.VolumePanelLogger;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt__RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CastVolumeSliderViewModel implements SliderViewModel {
    private final Icon.Loaded castIcon;
    private final String castLabel;
    private final Context context;
    private final CoroutineScope coroutineScope;
    private final SliderHapticsViewModel.Factory hapticsViewModelFactory;
    private final MediaDeviceSessionInteractor mediaDeviceSessionInteractor;
    private final MediaDeviceSession session;
    private final StateFlow slider;
    private final CoroutineContext uiBackgroundContext;
    private final VolumePanelLogger volumePanelLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        CastVolumeSliderViewModel create(MediaDeviceSession mediaDeviceSession, CoroutineScope coroutineScope);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class State implements SliderState {
        private final Icon.Loaded icon;
        public final boolean isEnabled;
        private final String label;
        public final float step;
        public final float value;
        private final ClosedFloatingPointRange valueRange;

        public State(float f, ClosedFloatingPointRange closedFloatingPointRange, Icon.Loaded loaded, String str, boolean z, float f2) {
            this.value = f;
            this.valueRange = closedFloatingPointRange;
            this.icon = loaded;
            this.label = str;
            this.isEnabled = z;
            this.step = f2;
        }

        public final ClosedFloatingPointRange component2() {
            return this.valueRange;
        }

        public final Icon.Loaded component3() {
            return this.icon;
        }

        public final String component4() {
            return this.label;
        }

        public final State copy(float f, ClosedFloatingPointRange closedFloatingPointRange, Icon.Loaded loaded, String str, boolean z, float f2) {
            return new State(f, closedFloatingPointRange, loaded, str, z, f2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof State)) {
                return false;
            }
            State state = (State) obj;
            return Float.compare(this.value, state.value) == 0 && Intrinsics.areEqual(this.valueRange, state.valueRange) && Intrinsics.areEqual(this.icon, state.icon) && Intrinsics.areEqual(this.label, state.label) && this.isEnabled == state.isEnabled && Float.compare(this.step, state.step) == 0;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public String getA11yClickDescription() {
            return null;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public String getA11yContentDescription() {
            return getLabel();
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public String getA11yStateDescription() {
            return null;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public String getDisabledMessage() {
            return null;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public SliderHapticFeedbackFilter getHapticFilter() {
            return new SliderHapticFeedbackFilter(false, 3);
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public Icon.Loaded getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public String getLabel() {
            return this.label;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public float getStep() {
            return this.step;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public float getValue() {
            return this.value;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public ClosedFloatingPointRange getValueRange() {
            return this.valueRange;
        }

        public final int hashCode() {
            int iHashCode = (this.valueRange.hashCode() + (Float.hashCode(this.value) * 31)) * 31;
            Icon.Loaded loaded = this.icon;
            return Float.hashCode(this.step) + ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode + (loaded == null ? 0 : loaded.hashCode())) * 31, 31, this.label), 31, this.isEnabled);
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public final boolean isEnabled() {
            return this.isEnabled;
        }

        public String toString() {
            return "State(value=" + this.value + ", valueRange=" + this.valueRange + ", icon=" + this.icon + ", label=" + this.label + ", isEnabled=" + this.isEnabled + ", step=" + this.step + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.CastVolumeSliderViewModel$onValueChanged$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ float $newValue;
        int I$0;
        int label;
        final /* synthetic */ CastVolumeSliderViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(float f, CastVolumeSliderViewModel castVolumeSliderViewModel, Continuation continuation) {
            super(2, continuation);
            this.$newValue = f;
            this.this$0 = castVolumeSliderViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$newValue, this.this$0, continuation);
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
                int iRoundToInt = MathKt.roundToInt(this.$newValue);
                this.this$0.volumePanelLogger.onSetVolumeRequested(this.this$0.session.getSessionToken(), iRoundToInt);
                MediaDeviceSessionInteractor mediaDeviceSessionInteractor = this.this$0.mediaDeviceSessionInteractor;
                MediaDeviceSession mediaDeviceSession = this.this$0.session;
                this.I$0 = iRoundToInt;
                this.label = 1;
                if (mediaDeviceSessionInteractor.setSessionVolume(mediaDeviceSession, iRoundToInt, this) == coroutine_suspended) {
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

    public CastVolumeSliderViewModel(MediaDeviceSession mediaDeviceSession, CoroutineScope coroutineScope, CoroutineContext coroutineContext, Context context, MediaDeviceSessionInteractor mediaDeviceSessionInteractor, SliderHapticsViewModel.Factory factory, VolumePanelLogger volumePanelLogger) {
        this.session = mediaDeviceSession;
        this.coroutineScope = coroutineScope;
        this.uiBackgroundContext = coroutineContext;
        this.context = context;
        this.mediaDeviceSessionInteractor = mediaDeviceSessionInteractor;
        this.hapticsViewModelFactory = factory;
        this.volumePanelLogger = volumePanelLogger;
        this.castLabel = context.getString(R.string.media_device_cast);
        Drawable drawable = context.getDrawable(R.drawable.ic_cast);
        drawable.getClass();
        this.castIcon = new Icon.Loaded(drawable, (ContentDescription) null, Integer.valueOf(R.drawable.ic_cast), 8);
        Flow flowPlaybackInfo = mediaDeviceSessionInteractor.playbackInfo(mediaDeviceSession);
        CastVolumeSliderViewModel$special$$inlined$mapNotNull$1 castVolumeSliderViewModel$special$$inlined$mapNotNull$1 = new CastVolumeSliderViewModel$special$$inlined$mapNotNull$1();
        castVolumeSliderViewModel$special$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = flowPlaybackInfo;
        castVolumeSliderViewModel$special$$inlined$mapNotNull$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.slider = FlowKt.stateIn(castVolumeSliderViewModel$special$$inlined$mapNotNull$1, coroutineScope, SharingStarted.Companion.getEagerly(), SliderState.Empty.INSTANCE);
    }

    public static final State access$getCurrentState(CastVolumeSliderViewModel castVolumeSliderViewModel, MediaController.PlaybackInfo playbackInfo) {
        castVolumeSliderViewModel.getClass();
        IntRange intRange = new IntRange(0, playbackInfo.getMaxVolume(), 1);
        return new State(playbackInfo.getCurrentVolume(), RangesKt__RangesKt.rangeTo(intRange.getFirst(), intRange.getLast()), castVolumeSliderViewModel.castIcon, castVolumeSliderViewModel.castLabel, true, 1.0f);
    }

    @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel
    public StateFlow getSlider() {
        return this.slider;
    }

    @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel
    public SliderHapticsViewModel.Factory getSliderHapticsViewModelFactory() {
        if (Intrinsics.areEqual(getSlider().getValue(), SliderState.Empty.INSTANCE)) {
            return null;
        }
        return this.hapticsViewModelFactory;
    }

    @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel
    public final void onValueChangeFinished() {
    }

    @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel
    public void onValueChanged(SliderState sliderState, float f) {
        CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new AnonymousClass1(f, this, null), 7);
    }

    @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel
    public void toggleMuted(SliderState sliderState) {
    }
}
