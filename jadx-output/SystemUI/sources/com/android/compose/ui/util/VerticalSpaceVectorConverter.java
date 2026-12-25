package com.android.compose.ui.util;

import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VerticalSpaceVectorConverter implements SpaceVectorConverter {
    public static final VerticalSpaceVectorConverter INSTANCE = new VerticalSpaceVectorConverter();

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof VerticalSpaceVectorConverter);
    }

    public final int hashCode() {
        return 1171000903;
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* renamed from: toFloat-TH1AsA0$1 */
    public final float mo4866toFloatTH1AsA0$1(long j) {
        return Velocity.m4603getYimpl(j);
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* renamed from: toFloat-k-4lQ0M$1 */
    public final float mo4867toFloatk4lQ0M$1(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* renamed from: toIntOffset-Bjo55l4 */
    public final long mo4868toIntOffsetBjo55l4(int i) {
        return i & 4294967295L;
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* renamed from: toOffset-tuRUvjQ$1 */
    public final long mo4869toOffsettuRUvjQ$1(float f) {
        return (Float.floatToRawIntBits(f) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    public String toString() {
        return "VerticalSpaceVectorConverter";
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* renamed from: toVelocity-adjELrA$1 */
    public final long mo4870toVelocityadjELrA$1(float f) {
        return VelocityKt.Velocity(0.0f, f);
    }
}
