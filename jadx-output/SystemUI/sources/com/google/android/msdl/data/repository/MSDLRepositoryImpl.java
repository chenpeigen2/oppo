package com.google.android.msdl.data.repository;

import com.google.android.msdl.data.model.HapticToken;
import com.google.android.msdl.data.model.SoundToken;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MSDLRepositoryImpl implements MSDLRepository {
    public static final Companion Companion = new Companion();
    private static final Map<HapticToken, MSDLHapticData> HAPTIC_DATA = MapsKt__MapsKt.mapOf(TuplesKt.to(HapticToken.NEGATIVE_CONFIRMATION_HIGH_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$1.INSTANCE), TuplesKt.to(HapticToken.NEGATIVE_CONFIRMATION_MEDIUM_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$2.INSTANCE), TuplesKt.to(HapticToken.POSITIVE_CONFIRMATION_HIGH_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$3.INSTANCE), TuplesKt.to(HapticToken.POSITIVE_CONFIRMATION_MEDIUM_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$4.INSTANCE), TuplesKt.to(HapticToken.POSITIVE_CONFIRMATION_LOW_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$5.INSTANCE), TuplesKt.to(HapticToken.NEUTRAL_CONFIRMATION_HIGH_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$6.INSTANCE), TuplesKt.to(HapticToken.NEUTRAL_CONFIRMATION_MEDIUM_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$7.INSTANCE), TuplesKt.to(HapticToken.LONG_PRESS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$8.INSTANCE), TuplesKt.to(HapticToken.SWIPE_THRESHOLD_INDICATOR, MSDLRepositoryImpl$Companion$HAPTIC_DATA$9.INSTANCE), TuplesKt.to(HapticToken.TAP_HIGH_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$10.INSTANCE), TuplesKt.to(HapticToken.TAP_MEDIUM_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$11.INSTANCE), TuplesKt.to(HapticToken.DRAG_THRESHOLD_INDICATOR, MSDLRepositoryImpl$Companion$HAPTIC_DATA$12.INSTANCE), TuplesKt.to(HapticToken.DRAG_INDICATOR_CONTINUOUS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$13.INSTANCE), TuplesKt.to(HapticToken.DRAG_INDICATOR_DISCRETE, MSDLRepositoryImpl$Companion$HAPTIC_DATA$14.INSTANCE), TuplesKt.to(HapticToken.TAP_LOW_EMPHASIS, MSDLRepositoryImpl$Companion$HAPTIC_DATA$15.INSTANCE), TuplesKt.to(HapticToken.KEYPRESS_STANDARD, MSDLRepositoryImpl$Companion$HAPTIC_DATA$16.INSTANCE), TuplesKt.to(HapticToken.KEYPRESS_SPACEBAR, MSDLRepositoryImpl$Companion$HAPTIC_DATA$17.INSTANCE), TuplesKt.to(HapticToken.KEYPRESS_RETURN, MSDLRepositoryImpl$Companion$HAPTIC_DATA$18.INSTANCE), TuplesKt.to(HapticToken.KEYPRESS_DELETE, MSDLRepositoryImpl$Companion$HAPTIC_DATA$19.INSTANCE));
    private static final int[] SPIN_AMPLITUDES;
    private static final long[] SPIN_TIMINGS;
    private static final int[] SPIN_WAVEFORM_AMPLITUDES;
    private static final long[] SPIN_WAVEFORM_TIMINGS;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    static {
        long[] jArr = {20, 20, 3, 43, 20, 20, 3};
        SPIN_TIMINGS = jArr;
        int[] iArr = {40, 80, 40, 0, 40, 80, 40};
        SPIN_AMPLITUDES = iArr;
        SPIN_WAVEFORM_TIMINGS = ArraysKt___ArraysJvmKt.plus(ArraysKt___ArraysJvmKt.plus(ArraysKt___ArraysJvmKt.plus(ArraysKt___ArraysJvmKt.plus(jArr, 56L), jArr), 56L), jArr);
        SPIN_WAVEFORM_AMPLITUDES = ArraysKt___ArraysJvmKt.plus(ArraysKt___ArraysJvmKt.plus(ArraysKt___ArraysJvmKt.plus(ArraysKt___ArraysJvmKt.plus(iArr, 10), iArr), 10), iArr);
    }

    @Override // com.google.android.msdl.data.repository.MSDLRepository
    public MSDLSoundData getAudioData(SoundToken soundToken) {
        return null;
    }

    @Override // com.google.android.msdl.data.repository.MSDLRepository
    public MSDLHapticData getHapticData(HapticToken hapticToken) {
        return HAPTIC_DATA.get(hapticToken);
    }
}
