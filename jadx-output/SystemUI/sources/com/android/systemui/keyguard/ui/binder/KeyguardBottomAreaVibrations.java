package com.android.systemui.keyguard.ui.binder;

import android.os.VibrationEffect;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardBottomAreaVibrations {
    private static final VibrationEffect Activated;
    private static final VibrationEffect Deactivated;
    public static final KeyguardBottomAreaVibrations INSTANCE = new KeyguardBottomAreaVibrations();
    private static final VibrationEffect Shake;
    public static final float ShakeAnimationCycles;
    public static final long ShakeAnimationDuration;

    static {
        Duration.Companion companion = Duration.Companion;
        ShakeAnimationDuration = DurationKt.toDuration(285, DurationUnit.MILLISECONDS);
        ShakeAnimationCycles = 3.0f;
        VibrationEffect.Composition compositionStartComposition = VibrationEffect.startComposition();
        int iM11083getInWholeMillisecondsimpl = (int) (Duration.m11083getInWholeMillisecondsimpl(r0) / (2.0f * 3.0f));
        int i = ((int) 3.0f) * 2;
        for (int i2 = 0; i2 < i; i2++) {
            compositionStartComposition.addPrimitive(7, 0.3f, iM11083getInWholeMillisecondsimpl);
        }
        Shake = compositionStartComposition.compose();
        Activated = VibrationEffect.startComposition().addPrimitive(7, 0.6f, 0).addPrimitive(4, 0.1f, 0).compose();
        Deactivated = VibrationEffect.startComposition().addPrimitive(7, 0.6f, 0).addPrimitive(6, 0.1f, 0).compose();
    }

    public final VibrationEffect getActivated() {
        return Activated;
    }

    public final VibrationEffect getDeactivated() {
        return Deactivated;
    }

    public final VibrationEffect getShake() {
        return Shake;
    }

    public final float getShakeAnimationCycles() {
        return ShakeAnimationCycles;
    }

    /* renamed from: getShakeAnimationDuration-UwyO8pc, reason: not valid java name */
    public final long m6028getShakeAnimationDurationUwyO8pc() {
        return ShakeAnimationDuration;
    }
}
