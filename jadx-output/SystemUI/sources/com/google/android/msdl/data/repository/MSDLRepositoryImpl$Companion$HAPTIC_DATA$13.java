package com.google.android.msdl.data.repository;

import android.os.VibrationEffect;
import com.google.android.msdl.data.model.HapticComposition;
import com.google.android.msdl.data.model.HapticCompositionPrimitive;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MSDLRepositoryImpl$Companion$HAPTIC_DATA$13 implements MSDLHapticData {
    public static final MSDLRepositoryImpl$Companion$HAPTIC_DATA$13 INSTANCE = new MSDLRepositoryImpl$Companion$HAPTIC_DATA$13();

    @Override // com.google.android.msdl.data.repository.MSDLHapticData
    public final Object get() {
        ArrayList arrayList = new ArrayList(5);
        for (int i = 0; i < 5; i++) {
            arrayList.add(new HapticCompositionPrimitive(0.3f, 8, 0));
        }
        return new HapticComposition(arrayList, VibrationEffect.createWaveform(new long[]{10, 20, 20, 10}, new int[]{10, 30, 50, 10}, -1));
    }
}
