package com.android.mechanics.spec;

import androidx.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LinearMappings {
    public static final LinearMappings INSTANCE = new LinearMappings();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.mechanics.spec.LinearMappings$linearMappingWithPivot$1, reason: invalid class name */
    public final class AnonymousClass1 implements Mapping {
        public /* synthetic */ float $in0;
        public /* synthetic */ float $in1;
        public /* synthetic */ float $in2;
        public /* synthetic */ float $out0;
        public /* synthetic */ float $out1;
        public /* synthetic */ float $out2;

        @Override // com.android.mechanics.spec.Mapping
        public final float map(float f) {
            float f2 = this.$out1;
            float f3 = this.$in1;
            if (f > f3) {
                return MathHelpersKt.lerp(f2, this.$out2, (f - f3) / (this.$in2 - f3));
            }
            float f4 = this.$in0;
            return MathHelpersKt.lerp(this.$out0, f2, (f - f4) / (f3 - f4));
        }
    }

    public final Mapping linearMappingWithPivot(float f, float f2, float f3, float f4, float f5, float f6) {
        if (f >= f3 || f3 >= f5) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$in1 = f3;
        anonymousClass1.$in0 = f;
        anonymousClass1.$out0 = f2;
        anonymousClass1.$out1 = f4;
        anonymousClass1.$in2 = f5;
        anonymousClass1.$out2 = f6;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
