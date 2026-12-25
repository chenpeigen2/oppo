package com.android.systemui.lowlightclock.dagger;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.lowlight.shared.model.LowLightActionEntry;
import com.android.systemui.lowlight.shared.model.LowLightDisplayBehavior;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class LowLightClockModule {
    public static final String ALPHA_ANIMATION_DURATION_MILLIS = "alpha_animation_duration_millis";
    public static final String ALPHA_ANIMATION_IN_START_DELAY_MILLIS = "alpha_animation_in_start_delay_millis";
    public static final Companion Companion = new Companion();
    public static final String LOW_LIGHT_CLOCK_ACTION = "low_light_clock_action";
    public static final String Y_TRANSLATION_ANIMATION_DURATION_MILLIS = "y_translation_animation_duration_millis";
    public static final String Y_TRANSLATION_ANIMATION_OFFSET = "y_translation_animation_offset";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final LogBuffer provideLowLightLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "LowLightLog", 250, false, null, 28);
        }

        public final long providesAlphaAnimationDurationMillis(Resources resources) {
            return resources.getInteger(R.integer.low_light_clock_alpha_animation_duration_ms);
        }

        public final long providesAlphaAnimationInStartDelayMillis(Resources resources) {
            return resources.getInteger(R.integer.low_light_clock_alpha_animation_in_start_delay_ms);
        }

        public final long providesAnimationDurationMillis(Resources resources) {
            return resources.getInteger(R.integer.low_light_clock_translate_animation_duration_ms);
        }

        public final int providesAnimationInOffset(Resources resources) {
            return resources.getDimensionPixelOffset(R.dimen.low_light_clock_translate_animation_offset);
        }

        public final LowLightActionEntry providesLowLightClockActionEntry(Provider provider) {
            LowLightDisplayBehavior lowLightDisplayBehavior = LowLightDisplayBehavior.LOW_LIGHT_DREAM;
            LowLightClockModule$Companion$providesLowLightClockActionEntry$1 lowLightClockModule$Companion$providesLowLightClockActionEntry$1 = new LowLightClockModule$Companion$providesLowLightClockActionEntry$1();
            lowLightClockModule$Companion$providesLowLightClockActionEntry$1.$lowLightClock = provider;
            VarHandle.storeStoreFence();
            return new LowLightActionEntry(lowLightDisplayBehavior, lowLightClockModule$Companion$providesLowLightClockActionEntry$1);
        }
    }

    public static final LogBuffer provideLowLightLogBuffer(LogBufferFactory logBufferFactory) {
        return Companion.provideLowLightLogBuffer(logBufferFactory);
    }

    public static final long providesAlphaAnimationDurationMillis(Resources resources) {
        return Companion.providesAlphaAnimationDurationMillis(resources);
    }

    public static final long providesAlphaAnimationInStartDelayMillis(Resources resources) {
        return Companion.providesAlphaAnimationInStartDelayMillis(resources);
    }

    public static final long providesAnimationDurationMillis(Resources resources) {
        return Companion.providesAnimationDurationMillis(resources);
    }

    public static final int providesAnimationInOffset(Resources resources) {
        return Companion.providesAnimationInOffset(resources);
    }
}
