package com.google.android.msdl.domain;

import android.os.VibrationEffect;
import com.google.android.msdl.data.model.HapticComposition;
import com.google.android.msdl.data.model.HapticCompositionPrimitive;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class MSDLPlayerImplKt {
    public static final VibrationEffect composeIntoVibrationEffect(HapticComposition hapticComposition, Float f, Integer num) {
        VibrationEffect.Composition compositionStartComposition = VibrationEffect.startComposition();
        for (HapticCompositionPrimitive hapticCompositionPrimitive : hapticComposition.getPrimitives()) {
            compositionStartComposition.addPrimitive(hapticCompositionPrimitive.getPrimitiveId(), f != null ? f.floatValue() : hapticCompositionPrimitive.getScale(), num != null ? num.intValue() : hapticCompositionPrimitive.getDelayMillis());
        }
        return compositionStartComposition.compose();
    }
}
