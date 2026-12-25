package com.google.android.msdl.data.repository;

import android.os.VibrationEffect;
import com.google.android.msdl.data.model.HapticComposition;
import com.google.android.msdl.data.model.HapticCompositionPrimitive;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MSDLRepositoryImpl$Companion$HAPTIC_DATA$11 implements MSDLHapticData {
    public static final MSDLRepositoryImpl$Companion$HAPTIC_DATA$11 INSTANCE = new MSDLRepositoryImpl$Companion$HAPTIC_DATA$11();

    @Override // com.google.android.msdl.data.repository.MSDLHapticData
    public final Object get() {
        return new HapticComposition(CollectionsKt__CollectionsJVMKt.listOf(new HapticCompositionPrimitive(0.5f, 1, 0)), VibrationEffect.createPredefined(0));
    }
}
