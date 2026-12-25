package com.android.systemui.haptics.slider;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.util.time.SystemClock;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HapticSliderPlugin {
    public static final Companion Companion = new Companion();
    private final SliderDragVelocityProvider dragVelocityProvider;
    private Job keyUpJob;
    private CoroutineScope pluginScope;
    private final HapticSlider slider;
    private final SliderStateProducer sliderEventProducer;
    private final SliderHapticFeedbackProvider sliderHapticFeedbackProvider;
    private SliderStateTracker sliderTracker;
    private final SeekableSliderTrackerConfig sliderTrackerConfig;
    public final VelocityTracker velocityTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public HapticSliderPlugin(VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, SystemClock systemClock, HapticSlider hapticSlider, SliderHapticFeedbackConfig sliderHapticFeedbackConfig, SeekableSliderTrackerConfig seekableSliderTrackerConfig) {
        this.slider = hapticSlider;
        this.sliderTrackerConfig = seekableSliderTrackerConfig;
        this.velocityTracker = VelocityTracker.obtain();
        HapticSliderPlugin$dragVelocityProvider$1 hapticSliderPlugin$dragVelocityProvider$1 = new HapticSliderPlugin$dragVelocityProvider$1();
        hapticSliderPlugin$dragVelocityProvider$1.this$0 = this;
        hapticSliderPlugin$dragVelocityProvider$1.$sliderHapticFeedbackConfig = sliderHapticFeedbackConfig;
        VarHandle.storeStoreFence();
        this.dragVelocityProvider = hapticSliderPlugin$dragVelocityProvider$1;
        this.sliderEventProducer = new SliderStateProducer();
        this.sliderHapticFeedbackProvider = new SliderHapticFeedbackProvider(vibratorHelper, mSDLPlayer, hapticSliderPlugin$dragVelocityProvider$1, sliderHapticFeedbackConfig, systemClock);
    }

    public static /* synthetic */ void isKeyUpTimerWaiting$annotations() {
    }

    public static float normalizeProgress(HapticSlider hapticSlider, int i) {
        if (hapticSlider.getMax() == hapticSlider.getMin()) {
            return 1.0f;
        }
        return (i - hapticSlider.getMin()) / (hapticSlider.getMax() - hapticSlider.getMin());
    }

    public final SliderState getTrackerState() {
        SliderStateTracker sliderStateTracker = this.sliderTracker;
        if (sliderStateTracker != null) {
            return sliderStateTracker.getCurrentState();
        }
        return null;
    }

    public final void onProgressChanged(int i, boolean z) {
        SliderStateTracker sliderStateTracker = this.sliderTracker;
        if (sliderStateTracker == null || !sliderStateTracker.isTracking()) {
            return;
        }
        SliderStateTracker sliderStateTracker2 = this.sliderTracker;
        if ((sliderStateTracker2 != null ? sliderStateTracker2.getCurrentState() : null) != SliderState.IDLE || z) {
            this.sliderEventProducer.onProgressChanged(normalizeProgress(this.slider, i), z);
        } else {
            this.sliderEventProducer.resetWithProgress(normalizeProgress(this.slider, i));
            this.sliderEventProducer.onStartTracking(false);
        }
    }

    public final void onStartTrackingTouch() {
        SliderStateTracker sliderStateTracker = this.sliderTracker;
        if (sliderStateTracker == null || !sliderStateTracker.isTracking()) {
            return;
        }
        this.sliderEventProducer.onStartTracking(true);
    }

    public final void onStopTrackingTouch() {
        SliderStateTracker sliderStateTracker = this.sliderTracker;
        if (sliderStateTracker == null || !sliderStateTracker.isTracking()) {
            return;
        }
        this.sliderEventProducer.onStopTracking(true);
    }

    public final void onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getActionMasked()) : null;
        if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 3)) {
            this.velocityTracker.clear();
        } else if ((numValueOf != null && numValueOf.intValue() == 0) || (numValueOf != null && numValueOf.intValue() == 2)) {
            this.velocityTracker.addMovement(motionEvent);
        }
    }

    public final void startInScope(CoroutineScope coroutineScope) {
        if (this.sliderTracker != null) {
            stop();
        }
        SliderStateTracker sliderStateTracker = new SliderStateTracker(this.sliderHapticFeedbackProvider, this.sliderEventProducer, coroutineScope, this.sliderTrackerConfig);
        this.sliderTracker = sliderStateTracker;
        this.pluginScope = coroutineScope;
        sliderStateTracker.startTracking();
    }

    public final Unit stop() {
        SliderStateTracker sliderStateTracker = this.sliderTracker;
        if (sliderStateTracker == null) {
            return null;
        }
        sliderStateTracker.stopTracking();
        return Unit.INSTANCE;
    }

    public HapticSliderPlugin(VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, SystemClock systemClock, HapticSlider hapticSlider, SliderHapticFeedbackConfig sliderHapticFeedbackConfig) {
        this(vibratorHelper, mSDLPlayer, systemClock, hapticSlider, sliderHapticFeedbackConfig, 32);
    }

    public HapticSliderPlugin(VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, SystemClock systemClock, HapticSlider hapticSlider) {
        this(vibratorHelper, mSDLPlayer, systemClock, hapticSlider, (SliderHapticFeedbackConfig) null, 48);
    }

    public /* synthetic */ HapticSliderPlugin(VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, SystemClock systemClock, HapticSlider hapticSlider, SliderHapticFeedbackConfig sliderHapticFeedbackConfig, int i) {
        this(vibratorHelper, mSDLPlayer, systemClock, hapticSlider, (i & 16) != 0 ? new SliderHapticFeedbackConfig(0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0.0f, null, 32767) : sliderHapticFeedbackConfig, new SeekableSliderTrackerConfig(0.0f, 0.0f, 15));
    }
}
