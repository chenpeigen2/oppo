package com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel;

import android.content.Context;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.volume.shared.model.AudioStreamModel;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.haptics.slider.SliderHapticFeedbackFilter;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt__RangesKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class AudioStreamSliderViewModel$toState$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $disabledMessage;
    final /* synthetic */ boolean $inAudioSharing;
    final /* synthetic */ boolean $isEnabled;
    final /* synthetic */ CachedBluetoothDevice $primaryDevice;
    final /* synthetic */ int $ringerMode;
    final /* synthetic */ AudioStreamModel $this_toState;
    int label;
    final /* synthetic */ AudioStreamSliderViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioStreamSliderViewModel$toState$2(AudioStreamSliderViewModel audioStreamSliderViewModel, AudioStreamModel audioStreamModel, boolean z, CachedBluetoothDevice cachedBluetoothDevice, int i, boolean z2, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioStreamSliderViewModel;
        this.$this_toState = audioStreamModel;
        this.$inAudioSharing = z;
        this.$primaryDevice = cachedBluetoothDevice;
        this.$ringerMode = i;
        this.$isEnabled = z2;
        this.$disabledMessage = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AudioStreamSliderViewModel$toState$2(this.this$0, this.$this_toState, this.$inAudioSharing, this.$primaryDevice, this.$ringerMode, this.$isEnabled, this.$disabledMessage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioStreamSliderViewModel$toState$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SliderHapticFeedbackFilter sliderHapticFeedbackFilter;
        String string;
        String str;
        String string2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String string3 = null;
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        String strAccess$getLabel = AudioStreamSliderViewModel.access$getLabel(this.this$0, this.$this_toState, this.$inAudioSharing, this.$primaryDevice);
        float volume = this.$this_toState.getVolume();
        AudioStreamSliderViewModel audioStreamSliderViewModel = this.this$0;
        AudioStreamModel audioStreamModel = this.$this_toState;
        audioStreamSliderViewModel.getClass();
        float first = new IntRange(audioStreamModel.getMinVolume(), audioStreamModel.getMaxVolume(), 1).getFirst();
        AudioStreamSliderViewModel audioStreamSliderViewModel2 = this.this$0;
        AudioStreamModel audioStreamModel2 = this.$this_toState;
        audioStreamSliderViewModel2.getClass();
        ClosedFloatingPointRange closedFloatingPointRangeRangeTo = RangesKt__RangesKt.rangeTo(first, new IntRange(audioStreamModel2.getMinVolume(), audioStreamModel2.getMaxVolume(), 1).getLast());
        AudioStreamSliderViewModel audioStreamSliderViewModel3 = this.this$0;
        AudioStreamModel audioStreamModel3 = this.$this_toState;
        int i = this.$ringerMode;
        audioStreamSliderViewModel3.getClass();
        int iM5398getAudioStream2ffMKO0 = audioStreamModel3.m5398getAudioStream2ffMKO0();
        if (iM5398getAudioStream2ffMKO0 == 2) {
            sliderHapticFeedbackFilter = new SliderHapticFeedbackFilter(false, 1);
        } else if (iM5398getAudioStream2ffMKO0 != 5) {
            sliderHapticFeedbackFilter = new SliderHapticFeedbackFilter(false, 3);
        } else {
            sliderHapticFeedbackFilter = new SliderHapticFeedbackFilter(i != 1, 1);
        }
        SliderHapticFeedbackFilter sliderHapticFeedbackFilter2 = sliderHapticFeedbackFilter;
        Icon.Loaded loadedM6950access$getIconaMifk4g = AudioStreamSliderViewModel.m6950access$getIconaMifk4g(this.this$0, this.$this_toState, this.$ringerMode, this.$inAudioSharing);
        AudioStreamSliderViewModel audioStreamSliderViewModel4 = this.this$0;
        AudioStreamModel audioStreamModel4 = this.$this_toState;
        audioStreamSliderViewModel4.getClass();
        float step = new IntRange(audioStreamModel4.getMinVolume(), audioStreamModel4.getMaxVolume(), 1).getStep();
        String str2 = (this.$isEnabled || (str = this.$disabledMessage) == null || (string2 = this.this$0.context.getString(R.string.volume_slider_disabled_message_template, strAccess$getLabel, str)) == null) ? strAccess$getLabel : string2;
        if (this.$this_toState.isAffectedByMute) {
            string = this.this$0.context.getString(this.$this_toState.isMuted ? R.string.volume_panel_hint_unmute : R.string.volume_panel_hint_mute, strAccess$getLabel);
        } else {
            string = null;
        }
        if (this.$this_toState.isMuted) {
            Context context = this.this$0.context;
            boolean z = this.$this_toState.isAffectedByRingerMode;
            int i2 = R.string.volume_panel_hint_muted;
            if (z && this.$ringerMode == 1) {
                i2 = R.string.volume_panel_hint_vibrate;
            }
            string3 = context.getString(i2);
        }
        String str3 = string3;
        AudioStreamModel audioStreamModel5 = this.$this_toState;
        return new AudioStreamSliderViewModel.State(volume, closedFloatingPointRangeRangeTo, step, sliderHapticFeedbackFilter2, loadedM6950access$getIconaMifk4g, strAccess$getLabel, this.$disabledMessage, this.$isEnabled, string, str3, str2, audioStreamModel5.isAffectedByMute, audioStreamModel5);
    }
}
