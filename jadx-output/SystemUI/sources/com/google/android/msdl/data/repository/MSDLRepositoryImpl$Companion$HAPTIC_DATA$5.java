package com.google.android.msdl.data.repository;

import android.os.VibrationEffect;
import com.google.android.msdl.data.model.HapticComposition;
import com.google.android.msdl.data.model.HapticCompositionPrimitive;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MSDLRepositoryImpl$Companion$HAPTIC_DATA$5 implements MSDLHapticData {
    public static final MSDLRepositoryImpl$Companion$HAPTIC_DATA$5 INSTANCE = new MSDLRepositoryImpl$Companion$HAPTIC_DATA$5();

    @Override // com.google.android.msdl.data.repository.MSDLHapticData
    public final Object get() {
        return new HapticComposition(CollectionsKt__CollectionsKt.listOf((Object[]) new HapticCompositionPrimitive[]{new HapticCompositionPrimitive(1.0f, 7, 0), new HapticCompositionPrimitive(1.0f, 1, 52)}), VibrationEffect.createWaveform(new long[]{5, 52, 10, 10, 10}, new int[]{100, 0, 10, 255, 20}, -1));
    }
}
