package com.android.mechanics.spring;

import com.android.mechanics.spring.SpringParameters;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SpringParametersKt {
    public static final long SpringParameters(float f, float f2) {
        if (f <= 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Spring stiffness constant must be positive.");
            return 0L;
        }
        if (f2 < 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Spring damping constant must be positive.");
            return 0L;
        }
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        SpringParameters.Companion companion = SpringParameters.Companion;
        return jFloatToRawIntBits;
    }
}
