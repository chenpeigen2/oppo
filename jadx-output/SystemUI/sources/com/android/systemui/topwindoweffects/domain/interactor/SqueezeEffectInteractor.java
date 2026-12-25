package com.android.systemui.topwindoweffects.domain.interactor;

import com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepository;
import java.io.PrintWriter;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SqueezeEffectInteractor {
    private final Flow gestureProgress;
    private final Flow isPowerButtonLongPressed;
    private final Flow powerButtonSemantics;
    private final SqueezeEffectRepository squeezeEffectRepository;

    public SqueezeEffectInteractor(SqueezeEffectRepository squeezeEffectRepository) {
        this.squeezeEffectRepository = squeezeEffectRepository;
        Flow flowIsPowerButtonLongPressed = squeezeEffectRepository.isPowerButtonLongPressed();
        this.isPowerButtonLongPressed = flowIsPowerButtonLongPressed;
        this.gestureProgress = squeezeEffectRepository.getGestureProgress();
        this.powerButtonSemantics = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(FlowKt.combine(squeezeEffectRepository.isEffectEnabled(), squeezeEffectRepository.isPowerButtonPressedAsSingleGesture(), flowIsPowerButtonLongPressed, new SqueezeEffectInteractor$powerButtonSemantics$1(4, null))));
    }

    public final void dump(PrintWriter printWriter, String[] strArr) {
        this.squeezeEffectRepository.dump(printWriter, strArr);
    }

    public final long getGestureInvocationEffectInAnimationDurationMillis() {
        return this.squeezeEffectRepository.getGestureInvocationEffectInAnimationDurationMillis();
    }

    public final Flow getGestureProgress() {
        return this.gestureProgress;
    }

    public final long getInvocationEffectOutAnimationDurationMillis() {
        return this.squeezeEffectRepository.getInvocationEffectOutAnimationDurationMillis();
    }

    public final long getLppInvocationEffectInAnimationDurationMillis() {
        return this.squeezeEffectRepository.getLppInvocationEffectInAnimationDurationMillis();
    }

    public final long getLppInvocationEffectInitialDelayMillis() {
        return this.squeezeEffectRepository.getLppInvocationEffectInitialDelayMillis();
    }

    public final Flow getPowerButtonSemantics() {
        return this.powerButtonSemantics;
    }

    public final Flow isPowerButtonLongPressed() {
        return this.isPowerButtonLongPressed;
    }
}
