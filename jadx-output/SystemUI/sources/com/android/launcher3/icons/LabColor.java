package com.android.launcher3.icons;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LabColor implements ColorWrapper {
    private final double[] data;

    /* renamed from: constructor-impl, reason: not valid java name */
    public static double[] m5143constructorimpl(double[] dArr) {
        return dArr;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof LabColor) && Intrinsics.areEqual(this.data, ((LabColor) obj).data);
    }

    public final double[] getData() {
        return this.data;
    }

    @Override // com.android.launcher3.icons.ColorWrapper
    public double getLuminance() {
        return this.data[0] / 100.0d;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.data);
    }

    @Override // com.android.launcher3.icons.ColorWrapper
    public void setLuminance(double d) {
        this.data[0] = d * 100.0d;
    }

    public final String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("LabColor(data=", Arrays.toString(this.data), ")");
    }
}
