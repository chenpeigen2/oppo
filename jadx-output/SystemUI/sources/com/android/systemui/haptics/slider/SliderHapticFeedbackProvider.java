package com.android.systemui.haptics.slider;

import android.os.VibrationAttributes;
import android.view.animation.AccelerateInterpolator;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.InteractionProperties;
import com.google.android.msdl.domain.MSDLPlayer;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SliderHapticFeedbackProvider implements SliderStateListener {
    private static final Companion Companion = new Companion();
    private static final VibrationAttributes VIBRATION_ATTRIBUTES_PIPELINING = new VibrationAttributes.Builder().setUsage(18).setFlags(8).build();
    private final SystemClock clock;
    private final SliderHapticFeedbackConfig config;
    public float dragTextureLastProgress;
    public long dragTextureLastTime;
    public boolean hasVibratedAtLowerBookend;
    public boolean hasVibratedAtUpperBookend;
    private final MSDLPlayer msdlPlayer;
    private final AccelerateInterpolator positionAccelerateInterpolator;
    public final float thresholdUntilNextDragCallMillis;
    private final AccelerateInterpolator velocityAccelerateInterpolator;
    private final SliderDragVelocityProvider velocityProvider;
    private final VibratorHelper vibratorHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SliderHapticFeedbackProvider(VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, SliderDragVelocityProvider sliderDragVelocityProvider, SliderHapticFeedbackConfig sliderHapticFeedbackConfig, SystemClock systemClock) {
        this.vibratorHelper = vibratorHelper;
        this.msdlPlayer = mSDLPlayer;
        this.velocityProvider = sliderDragVelocityProvider;
        this.config = sliderHapticFeedbackConfig;
        this.clock = systemClock;
        this.velocityAccelerateInterpolator = new AccelerateInterpolator(sliderHapticFeedbackConfig.getVelocityInterpolatorFactor());
        this.positionAccelerateInterpolator = new AccelerateInterpolator(sliderHapticFeedbackConfig.getProgressInterpolatorFactor());
        ((SystemClockImpl) systemClock).getClass();
        this.dragTextureLastTime = android.os.SystemClock.elapsedRealtime();
        this.dragTextureLastProgress = -1.0f;
        this.thresholdUntilNextDragCallMillis = sliderHapticFeedbackConfig.getDeltaMillisForDragInterval() + (sliderHapticFeedbackConfig.getNumberOfLowTicks() * vibratorHelper.mVibrator.getPrimitiveDurations(8)[0]);
    }

    public final float getDragTextureLastProgress() {
        return this.dragTextureLastProgress;
    }

    public final void onLowerBookend() {
        if (this.hasVibratedAtLowerBookend || !this.config.getFilter().getVibrateOnLowerBookend()) {
            return;
        }
        this.msdlPlayer.playToken(MSDLToken.DRAG_THRESHOLD_INDICATOR_LIMIT, new InteractionProperties.DynamicVibrationScale(scaleOnEdgeCollision(Math.abs(this.velocityProvider.getTrackedVelocity())), VIBRATION_ATTRIBUTES_PIPELINING));
        this.hasVibratedAtLowerBookend = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onProgress(float r13) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.haptics.slider.SliderHapticFeedbackProvider.onProgress(float):void");
    }

    public final void onUpperBookend() {
        if (this.hasVibratedAtUpperBookend || !this.config.getFilter().getVibrateOnUpperBookend()) {
            return;
        }
        this.msdlPlayer.playToken(MSDLToken.DRAG_THRESHOLD_INDICATOR_LIMIT, new InteractionProperties.DynamicVibrationScale(scaleOnEdgeCollision(Math.abs(this.velocityProvider.getTrackedVelocity())), VIBRATION_ATTRIBUTES_PIPELINING));
        this.hasVibratedAtUpperBookend = true;
    }

    public final float scaleOnDragTexture(float f, float f2) {
        float interpolation = this.velocityAccelerateInterpolator.getInterpolation(Math.min(f / this.config.getMaxVelocityToScale(), 1.0f));
        return RangesKt___RangesKt.coerceIn((float) Math.pow((this.config.getAdditionalVelocityMaxBump() * interpolation) + this.config.getProgressBasedDragMinScale() + (this.positionAccelerateInterpolator.getInterpolation(f2) * (this.config.getProgressBasedDragMaxScale() - this.config.getProgressBasedDragMinScale())), this.config.getExponent()), 0.0f, 1.0f);
    }

    public final float scaleOnEdgeCollision(float f) {
        return RangesKt___RangesKt.coerceIn((float) Math.pow(this.config.getLowerBookendScale() + ((this.config.getUpperBookendScale() - this.config.getLowerBookendScale()) * this.velocityAccelerateInterpolator.getInterpolation(Math.min(f / this.config.getMaxVelocityToScale(), 1.0f))), this.config.getExponent()), 0.0f, 1.0f);
    }
}
