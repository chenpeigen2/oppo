package com.android.systemui.topwindoweffects.ui.viewmodel;

import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.util.Log;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SqueezeEffectHapticsBuilder {
    private static final String TAG = "SqueezeEffectHapticsBuilder";
    public static final SqueezeEffectHapticsBuilder INSTANCE = new SqueezeEffectHapticsBuilder();
    private static final VibrationAttributes VIBRATION_ATTRIBUTES = new VibrationAttributes.Builder().setUsage(50).build();

    public final SqueezeEffectHaptics createDefaultAssistantEffect(boolean z) {
        if (!z) {
            return new SqueezeEffectHaptics(VibrationEffect.get(5));
        }
        VibrationEffect.Composition compositionStartComposition = VibrationEffect.startComposition();
        compositionStartComposition.addPrimitive(4, 0.25f, 0);
        compositionStartComposition.addPrimitive(7, 1.0f, 50);
        return new SqueezeEffectHaptics(compositionStartComposition.compose());
    }

    public final SqueezeEffectHaptics createLppIndicatorEffect() {
        VibrationEffect.Composition compositionStartComposition = VibrationEffect.startComposition();
        compositionStartComposition.addPrimitive(1, 0.8f, 0);
        return new SqueezeEffectHaptics(compositionStartComposition.compose());
    }

    public final SqueezeEffectHaptics createRumbleEffect(int i, int i2) {
        if (i2 == 0) {
            Log.d(TAG, "The LOW_TICK, primitive is not supported. No rumble added");
            return null;
        }
        VibrationEffect.Composition compositionStartComposition = VibrationEffect.startComposition();
        int i3 = i / i2;
        if (i3 < 0) {
            i3 = 0;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            compositionStartComposition.addPrimitive(8, 0.09f, 0);
        }
        return new SqueezeEffectHaptics(compositionStartComposition.compose());
    }

    public final SqueezeEffectHaptics createZoomOutEffect(int i, int i2, int i3, int i4) {
        if (i == 0 || i2 == 0 || i3 == 0) {
            Log.d(TAG, "The LOW_TICK, TICK and/or QUICK_RISE primitives are not supported.\nUsing EFFECT_HEAVY_CLICK as a fallback.\"");
            return new SqueezeEffectHaptics(i4, VibrationEffect.get(5));
        }
        int i5 = i2 + 50 + i3;
        if (i4 < i5) {
            Log.d(TAG, StringsKt__IndentKt.trimIndent("\n                The rise effect(" + i5 + " ms) is longer than the total zoom-out effect\n                (" + i4 + " ms). Using EFFECT_HEAVY_CLICK as a fallback.\n                "));
            return new SqueezeEffectHaptics(i4, VibrationEffect.get(5));
        }
        VibrationEffect.Composition compositionStartComposition = VibrationEffect.startComposition();
        int i6 = (i4 - i5) / i;
        if (i6 < 0) {
            i6 = 0;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            compositionStartComposition.addPrimitive(8, 0.09f, 0);
        }
        compositionStartComposition.addPrimitive(4, 0.25f, 0);
        compositionStartComposition.addPrimitive(7, 1.0f, 50);
        return new SqueezeEffectHaptics(compositionStartComposition.compose());
    }

    public final VibrationAttributes getVIBRATION_ATTRIBUTES() {
        return VIBRATION_ATTRIBUTES;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SqueezeEffectHaptics {
        public final int initialDelay;
        private final VibrationEffect vibration;

        public SqueezeEffectHaptics(int i, VibrationEffect vibrationEffect) {
            this.initialDelay = i;
            this.vibration = vibrationEffect;
        }

        public final VibrationEffect component2() {
            return this.vibration;
        }

        public final SqueezeEffectHaptics copy(int i, VibrationEffect vibrationEffect) {
            return new SqueezeEffectHaptics(i, vibrationEffect);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SqueezeEffectHaptics)) {
                return false;
            }
            SqueezeEffectHaptics squeezeEffectHaptics = (SqueezeEffectHaptics) obj;
            return this.initialDelay == squeezeEffectHaptics.initialDelay && Intrinsics.areEqual(this.vibration, squeezeEffectHaptics.vibration);
        }

        public final int getInitialDelay() {
            return this.initialDelay;
        }

        public final VibrationEffect getVibration() {
            return this.vibration;
        }

        public final int hashCode() {
            return this.vibration.hashCode() + (Integer.hashCode(this.initialDelay) * 31);
        }

        public String toString() {
            return "SqueezeEffectHaptics(initialDelay=" + this.initialDelay + ", vibration=" + this.vibration + ")";
        }

        public SqueezeEffectHaptics(VibrationEffect vibrationEffect) {
            this(0, vibrationEffect);
        }
    }
}
