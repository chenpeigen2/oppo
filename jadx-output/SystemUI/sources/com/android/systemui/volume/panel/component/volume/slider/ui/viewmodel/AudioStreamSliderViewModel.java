package com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.room.BaseRoomConnectionManager$$ExternalSyntheticBUOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.settingslib.volume.shared.model.AudioStreamModel;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.haptics.slider.SliderHapticFeedbackFilter;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractor;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState;
import com.android.systemui.volume.panel.shared.VolumePanelLogger;
import com.android.systemui.volume.panel.ui.VolumePanelUiEvent;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AudioStreamSliderViewModel implements SliderViewModel {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "AudioStreamSliderViewModel";
    public final int audioStream;
    private final FactoryAudioStreamWrapper audioStreamWrapper;
    private final AudioVolumeInteractor audioVolumeInteractor;
    private final Context context;
    private final CoroutineScope coroutineScope;
    private final SliderHapticsViewModel.Factory hapticsViewModelFactory;
    private final Map<AudioStream, Integer> labelsByStream;
    private final StateFlow slider;
    private final CoroutineContext uiBackgroundContext;
    private final Map<AudioStream, VolumePanelUiEvent> uiEventByStream;
    private final UiEventLogger uiEventLogger;
    private final MutableStateFlow volumeChanges;
    private final VolumePanelLogger volumePanelLogger;
    private final ZenModeInteractor zenModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ int I$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = AudioStreamSliderViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.I$0 = ((Number) obj).intValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                AudioStreamSliderViewModel.this.volumePanelLogger.m6961onSetVolumeRequestedVrMivd8(AudioStreamSliderViewModel.this.audioStream, i);
                AudioVolumeInteractor audioVolumeInteractor = AudioStreamSliderViewModel.this.audioVolumeInteractor;
                int i3 = AudioStreamSliderViewModel.this.audioStream;
                this.I$0 = i;
                this.label = 1;
                if (audioVolumeInteractor.m5389setVolumeZdW0WiI(i3, i, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        AudioStreamSliderViewModel create(FactoryAudioStreamWrapper factoryAudioStreamWrapper, CoroutineScope coroutineScope);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FactoryAudioStreamWrapper {
        public final int audioStream;

        public FactoryAudioStreamWrapper(int i) {
            this.audioStream = i;
        }

        /* renamed from: getAudioStream-2ffMKO0, reason: not valid java name */
        public final int m6952getAudioStream2ffMKO0() {
            return this.audioStream;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class State implements SliderState {
        private final String a11yClickDescription;
        private final String a11yContentDescription;
        private final String a11yStateDescription;
        private final AudioStreamModel audioStreamModel;
        private final String disabledMessage;
        private final SliderHapticFeedbackFilter hapticFilter;
        private final Icon.Loaded icon;
        public final boolean isEnabled;
        public final boolean isMutable;
        private final String label;
        public final float step;
        public final float value;
        private final ClosedFloatingPointRange valueRange;

        public State(float f, ClosedFloatingPointRange closedFloatingPointRange, float f2, SliderHapticFeedbackFilter sliderHapticFeedbackFilter, Icon.Loaded loaded, String str, String str2, boolean z, String str3, String str4, String str5, boolean z2, AudioStreamModel audioStreamModel) {
            this.value = f;
            this.valueRange = closedFloatingPointRange;
            this.step = f2;
            this.hapticFilter = sliderHapticFeedbackFilter;
            this.icon = loaded;
            this.label = str;
            this.disabledMessage = str2;
            this.isEnabled = z;
            this.a11yClickDescription = str3;
            this.a11yStateDescription = str4;
            this.a11yContentDescription = str5;
            this.isMutable = z2;
            this.audioStreamModel = audioStreamModel;
        }

        public final String component10() {
            return this.a11yStateDescription;
        }

        public final String component11() {
            return this.a11yContentDescription;
        }

        public final AudioStreamModel component13() {
            return this.audioStreamModel;
        }

        public final ClosedFloatingPointRange component2() {
            return this.valueRange;
        }

        public final SliderHapticFeedbackFilter component4() {
            return this.hapticFilter;
        }

        public final Icon.Loaded component5() {
            return this.icon;
        }

        public final String component6() {
            return this.label;
        }

        public final String component7() {
            return this.disabledMessage;
        }

        public final String component9() {
            return this.a11yClickDescription;
        }

        public final State copy(float f, ClosedFloatingPointRange closedFloatingPointRange, float f2, SliderHapticFeedbackFilter sliderHapticFeedbackFilter, Icon.Loaded loaded, String str, String str2, boolean z, String str3, String str4, String str5, boolean z2, AudioStreamModel audioStreamModel) {
            return new State(f, closedFloatingPointRange, f2, sliderHapticFeedbackFilter, loaded, str, str2, z, str3, str4, str5, z2, audioStreamModel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof State)) {
                return false;
            }
            State state = (State) obj;
            return Float.compare(this.value, state.value) == 0 && Intrinsics.areEqual(this.valueRange, state.valueRange) && Float.compare(this.step, state.step) == 0 && Intrinsics.areEqual(this.hapticFilter, state.hapticFilter) && Intrinsics.areEqual(this.icon, state.icon) && Intrinsics.areEqual(this.label, state.label) && Intrinsics.areEqual(this.disabledMessage, state.disabledMessage) && this.isEnabled == state.isEnabled && Intrinsics.areEqual(this.a11yClickDescription, state.a11yClickDescription) && Intrinsics.areEqual(this.a11yStateDescription, state.a11yStateDescription) && Intrinsics.areEqual(this.a11yContentDescription, state.a11yContentDescription) && this.isMutable == state.isMutable && Intrinsics.areEqual(this.audioStreamModel, state.audioStreamModel);
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public String getA11yClickDescription() {
            return this.a11yClickDescription;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public String getA11yContentDescription() {
            return this.a11yContentDescription;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public String getA11yStateDescription() {
            return this.a11yStateDescription;
        }

        public final AudioStreamModel getAudioStreamModel() {
            return this.audioStreamModel;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public String getDisabledMessage() {
            return this.disabledMessage;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public SliderHapticFeedbackFilter getHapticFilter() {
            return this.hapticFilter;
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
            int iHashCode = (this.hapticFilter.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.step, (this.valueRange.hashCode() + (Float.hashCode(this.value) * 31)) * 31, 31)) * 31;
            Icon.Loaded loaded = this.icon;
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode + (loaded == null ? 0 : loaded.hashCode())) * 31, 31, this.label);
            String str = this.disabledMessage;
            int iM2 = ChangeSize$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.isEnabled);
            String str2 = this.a11yClickDescription;
            int iHashCode2 = (iM2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.a11yStateDescription;
            return this.audioStreamModel.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.a11yContentDescription), 31, this.isMutable);
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public final boolean isEnabled() {
            return this.isEnabled;
        }

        public String toString() {
            ClosedFloatingPointRange closedFloatingPointRange = this.valueRange;
            SliderHapticFeedbackFilter sliderHapticFeedbackFilter = this.hapticFilter;
            Icon.Loaded loaded = this.icon;
            String str = this.label;
            String str2 = this.disabledMessage;
            String str3 = this.a11yClickDescription;
            String str4 = this.a11yStateDescription;
            String str5 = this.a11yContentDescription;
            AudioStreamModel audioStreamModel = this.audioStreamModel;
            StringBuilder sb = new StringBuilder("State(value=");
            sb.append(this.value);
            sb.append(", valueRange=");
            sb.append(closedFloatingPointRange);
            sb.append(", step=");
            sb.append(this.step);
            sb.append(", hapticFilter=");
            sb.append(sliderHapticFeedbackFilter);
            sb.append(", icon=");
            sb.append(loaded);
            sb.append(", label=");
            sb.append(str);
            sb.append(", disabledMessage=");
            DeviceSettingItem$$ExternalSyntheticOutline0.m(str2, ", isEnabled=", ", a11yClickDescription=", sb, this.isEnabled);
            ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str3, ", a11yStateDescription=", str4, ", a11yContentDescription=");
            DeviceSettingItem$$ExternalSyntheticOutline0.m(str5, ", isMutable=", ", audioStreamModel=", sb, this.isMutable);
            sb.append(audioStreamModel);
            sb.append(")");
            return sb.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel$toggleMuted$1, reason: invalid class name and case insensitive filesystem */
    final class C17741 extends SuspendLambda implements Function2 {
        final /* synthetic */ State $audioViewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17741(State state, Continuation continuation) {
            super(2, continuation);
            this.$audioViewModel = state;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioStreamSliderViewModel.this.new C17741(this.$audioViewModel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17741) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AudioVolumeInteractor audioVolumeInteractor = AudioStreamSliderViewModel.this.audioVolumeInteractor;
                int i2 = AudioStreamSliderViewModel.this.audioStream;
                boolean z = !this.$audioViewModel.getAudioStreamModel().isMuted;
                this.label = 1;
                if (audioVolumeInteractor.m5388setMutedZdW0WiI(i2, z, this) == coroutine_suspended) {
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

    public AudioStreamSliderViewModel(FactoryAudioStreamWrapper factoryAudioStreamWrapper, CoroutineScope coroutineScope, CoroutineContext coroutineContext, Context context, AudioVolumeInteractor audioVolumeInteractor, ZenModeInteractor zenModeInteractor, AudioSharingInteractor audioSharingInteractor, UiEventLogger uiEventLogger, VolumePanelLogger volumePanelLogger, SliderHapticsViewModel.Factory factory) {
        Flow flowFlowOf;
        this.audioStreamWrapper = factoryAudioStreamWrapper;
        this.coroutineScope = coroutineScope;
        this.uiBackgroundContext = coroutineContext;
        this.context = context;
        this.audioVolumeInteractor = audioVolumeInteractor;
        this.zenModeInteractor = zenModeInteractor;
        this.uiEventLogger = uiEventLogger;
        this.volumePanelLogger = volumePanelLogger;
        this.hapticsViewModelFactory = factory;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.volumeChanges = MutableStateFlow;
        int iM6952getAudioStream2ffMKO0 = factoryAudioStreamWrapper.m6952getAudioStream2ffMKO0();
        this.audioStream = iM6952getAudioStream2ffMKO0;
        AudioStream.m5395constructorimpl(3);
        Pair pair = TuplesKt.to(AudioStream.m5394boximpl(3), Integer.valueOf(R.string.stream_music));
        int i = 0;
        AudioStream.m5395constructorimpl(0);
        Pair pair2 = TuplesKt.to(AudioStream.m5394boximpl(0), Integer.valueOf(R.string.stream_voice_call));
        AudioStream.m5395constructorimpl(2);
        Pair pair3 = TuplesKt.to(AudioStream.m5394boximpl(2), Integer.valueOf(R.string.stream_ring));
        AudioStream.m5395constructorimpl(5);
        Pair pair4 = TuplesKt.to(AudioStream.m5394boximpl(5), Integer.valueOf(R.string.stream_notification));
        AudioStream.m5395constructorimpl(4);
        Pair pair5 = TuplesKt.to(AudioStream.m5394boximpl(4), Integer.valueOf(R.string.stream_alarm));
        AudioStream.m5395constructorimpl(10);
        this.labelsByStream = MapsKt__MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, TuplesKt.to(AudioStream.m5394boximpl(10), Integer.valueOf(R.string.stream_accessibility)));
        AudioStream.m5395constructorimpl(3);
        Pair pair6 = TuplesKt.to(AudioStream.m5394boximpl(3), VolumePanelUiEvent.VOLUME_PANEL_MUSIC_SLIDER_TOUCHED);
        AudioStream.m5395constructorimpl(0);
        Pair pair7 = TuplesKt.to(AudioStream.m5394boximpl(0), VolumePanelUiEvent.VOLUME_PANEL_VOICE_CALL_SLIDER_TOUCHED);
        AudioStream.m5395constructorimpl(2);
        Pair pair8 = TuplesKt.to(AudioStream.m5394boximpl(2), VolumePanelUiEvent.VOLUME_PANEL_RING_SLIDER_TOUCHED);
        AudioStream.m5395constructorimpl(5);
        Pair pair9 = TuplesKt.to(AudioStream.m5394boximpl(5), VolumePanelUiEvent.VOLUME_PANEL_NOTIFICATION_SLIDER_TOUCHED);
        AudioStream.m5395constructorimpl(4);
        Pair pair10 = TuplesKt.to(AudioStream.m5394boximpl(4), VolumePanelUiEvent.VOLUME_PANEL_ALARM_SLIDER_TOUCHED);
        AudioStream.m5395constructorimpl(10);
        this.uiEventByStream = MapsKt__MapsKt.mapOf(pair6, pair7, pair8, pair9, pair10, TuplesKt.to(AudioStream.m5394boximpl(10), VolumePanelUiEvent.VOLUME_PANEL_ACCESSIBILITY_SLIDER_TOUCHED));
        Flow flowM5387getAudioStreamtLTdkI8 = audioVolumeInteractor.m5387getAudioStreamtLTdkI8(iM6952getAudioStream2ffMKO0);
        Flow flowM5386canChangeVolumetLTdkI8 = audioVolumeInteractor.m5386canChangeVolumetLTdkI8(iM6952getAudioStream2ffMKO0);
        StateFlow ringerMode = audioVolumeInteractor.getRingerMode();
        if (iM6952getAudioStream2ffMKO0 == 5) {
            flowFlowOf = FlowKt.flowOf(context.getString(R.string.stream_notification_unavailable));
        } else if (zenModeInteractor.m6862canBeBlockedByZenModetLTdkI8(iM6952getAudioStream2ffMKO0)) {
            Flow flowM6861activeModesBlockingStreamtLTdkI8 = zenModeInteractor.m6861activeModesBlockingStreamtLTdkI8(iM6952getAudioStream2ffMKO0);
            AudioStreamSliderViewModel$special$$inlined$combine$1 audioStreamSliderViewModel$special$$inlined$combine$1 = new AudioStreamSliderViewModel$special$$inlined$combine$1(1);
            audioStreamSliderViewModel$special$$inlined$combine$1.$flows$inlined = flowM6861activeModesBlockingStreamtLTdkI8;
            audioStreamSliderViewModel$special$$inlined$combine$1.this$0 = this;
            VarHandle.storeStoreFence();
            flowFlowOf = FlowKt.distinctUntilChanged(audioStreamSliderViewModel$special$$inlined$combine$1);
        } else {
            flowFlowOf = FlowKt.flowOf(context.getString(R.string.stream_unavailable_by_unknown));
        }
        Flow[] flowArr = {flowM5387getAudioStreamtLTdkI8, flowM5386canChangeVolumetLTdkI8, ringerMode, flowFlowOf, audioSharingInteractor.isInAudioSharing(), audioSharingInteractor.getPrimaryDevice()};
        AudioStreamSliderViewModel$special$$inlined$combine$1 audioStreamSliderViewModel$special$$inlined$combine$12 = new AudioStreamSliderViewModel$special$$inlined$combine$1(i);
        audioStreamSliderViewModel$special$$inlined$combine$12.$flows$inlined = flowArr;
        audioStreamSliderViewModel$special$$inlined$combine$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.slider = FlowKt.stateIn(audioStreamSliderViewModel$special$$inlined$combine$12, coroutineScope, SharingStarted.Companion.getEagerly(), SliderState.Empty.INSTANCE);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.filterNotNull(MutableStateFlow), new AnonymousClass1(null)), coroutineScope);
    }

    /* renamed from: access$getIcon-aMifk4g, reason: not valid java name */
    public static final Icon.Loaded m6950access$getIconaMifk4g(AudioStreamSliderViewModel audioStreamSliderViewModel, AudioStreamModel audioStreamModel, int i, boolean z) {
        int i2;
        int i3;
        audioStreamSliderViewModel.getClass();
        if (audioStreamModel.isMuted) {
            boolean z2 = audioStreamModel.isAffectedByRingerMode;
            i3 = R.drawable.ic_volume_off;
            if (z2) {
                if (i == 1) {
                    i3 = R.drawable.ic_volume_ringer_vibrate;
                }
            } else if (audioStreamModel.m5398getAudioStream2ffMKO0() == 3 && z) {
                i3 = R.drawable.ic_volume_media_bt_mute;
            }
        } else {
            int iM5398getAudioStream2ffMKO0 = audioStreamModel.m5398getAudioStream2ffMKO0();
            if (iM5398getAudioStream2ffMKO0 == 0) {
                i2 = R.drawable.ic_call;
            } else if (iM5398getAudioStream2ffMKO0 == 10) {
                i2 = R.drawable.ic_volume_accessibility;
            } else if (iM5398getAudioStream2ffMKO0 == 2) {
                i2 = R.drawable.ic_ring_volume;
            } else if (iM5398getAudioStream2ffMKO0 == 3) {
                if (z) {
                    i2 = R.drawable.ic_volume_media_bt;
                }
                i3 = R.drawable.ic_music_note;
            } else if (iM5398getAudioStream2ffMKO0 == 4) {
                i2 = R.drawable.ic_volume_alarm;
            } else if (iM5398getAudioStream2ffMKO0 != 5) {
                Log.wtf(TAG, "No icon for the stream: " + AudioStream.m5396toStringimpl(iM5398getAudioStream2ffMKO0));
                i3 = R.drawable.ic_music_note;
            } else {
                i2 = R.drawable.ic_volume_ringer;
            }
            i3 = i2;
        }
        Drawable drawable = audioStreamSliderViewModel.context.getDrawable(i3);
        drawable.getClass();
        return new Icon.Loaded(drawable, (ContentDescription) null, Integer.valueOf(i3), 8);
    }

    public static final String access$getLabel(AudioStreamSliderViewModel audioStreamSliderViewModel, AudioStreamModel audioStreamModel, boolean z, CachedBluetoothDevice cachedBluetoothDevice) {
        String string;
        String name;
        audioStreamSliderViewModel.getClass();
        if (audioStreamModel.m5398getAudioStream2ffMKO0() == 3 && z) {
            return (cachedBluetoothDevice == null || (name = cachedBluetoothDevice.getName()) == null) ? audioStreamSliderViewModel.context.getString(R.string.stream_music) : name;
        }
        Integer num = audioStreamSliderViewModel.labelsByStream.get(AudioStream.m5394boximpl(audioStreamModel.m5398getAudioStream2ffMKO0()));
        if (num != null && (string = audioStreamSliderViewModel.context.getString(num.intValue())) != null) {
            return string;
        }
        BaseRoomConnectionManager$$ExternalSyntheticBUOutline0.m(AudioStream.m5396toStringimpl(audioStreamModel.m5398getAudioStream2ffMKO0()), "No label for the stream: ");
        return null;
    }

    @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel
    public StateFlow getSlider() {
        return this.slider;
    }

    @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel
    public SliderHapticsViewModel.Factory getSliderHapticsViewModelFactory() {
        return this.hapticsViewModelFactory;
    }

    @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel
    public final void onValueChangeFinished() {
        VolumePanelUiEvent volumePanelUiEvent = this.uiEventByStream.get(AudioStream.m5394boximpl(this.audioStream));
        if (volumePanelUiEvent != null) {
            this.uiEventLogger.log(volumePanelUiEvent);
        }
    }

    @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel
    public void onValueChanged(SliderState sliderState, float f) {
        if ((sliderState instanceof State ? (State) sliderState : null) == null) {
            return;
        }
        ((StateFlowImpl) this.volumeChanges).setValue(Integer.valueOf(MathKt.roundToInt(f)));
    }

    @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel
    public void toggleMuted(SliderState sliderState) {
        State state = sliderState instanceof State ? (State) sliderState : null;
        if (state == null) {
            return;
        }
        CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new C17741(state, null), 7);
    }
}
