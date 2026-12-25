package com.android.launcher3.icons;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class HslColor implements ColorWrapper {
    private final float[] data;

    /* renamed from: constructor-impl, reason: not valid java name */
    public static float[] m5142constructorimpl(float[] fArr) {
        return fArr;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof HslColor) && Intrinsics.areEqual(this.data, ((HslColor) obj).data);
    }

    public final float[] getData() {
        return this.data;
    }

    @Override // com.android.launcher3.icons.ColorWrapper
    public double getLuminance() {
        return this.data[2];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.data);
    }

    @Override // com.android.launcher3.icons.ColorWrapper
    public void setLuminance(double d) {
        this.data[2] = (float) d;
    }

    public final String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("HslColor(data=", Arrays.toString(this.data), ")");
    }
}
