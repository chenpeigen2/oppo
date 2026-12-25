package com.android.launcher3.icons;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.core.graphics.ColorUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LuminanceComputer {
    public static final Factory Factory = new Factory();
    public static final String TAG = "LuminanceComputer";
    private final LuminanceColorSpace colorSpace;
    private final ComputationType computationType;
    private final Options options;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Options {
        public final boolean absoluteLuminanceDelta;
        public final boolean ensureMinContrast;

        public Options(boolean z, boolean z2) {
            this.ensureMinContrast = z;
            this.absoluteLuminanceDelta = z2;
        }

        public final Options copy(boolean z, boolean z2) {
            return new Options(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Options)) {
                return false;
            }
            Options options = (Options) obj;
            return this.ensureMinContrast == options.ensureMinContrast && this.absoluteLuminanceDelta == options.absoluteLuminanceDelta;
        }

        public final boolean getAbsoluteLuminanceDelta() {
            return this.absoluteLuminanceDelta;
        }

        public final boolean getEnsureMinContrast() {
            return this.ensureMinContrast;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.absoluteLuminanceDelta) + (Boolean.hashCode(this.ensureMinContrast) * 31);
        }

        public String toString() {
            return IconProvider$$ExternalSyntheticOutline0.m("Options(ensureMinContrast=", ", absoluteLuminanceDelta=", ")", this.ensureMinContrast, this.absoluteLuminanceDelta);
        }
    }

    public LuminanceComputer(LuminanceColorSpace luminanceColorSpace, ComputationType computationType, Options options) {
        this.colorSpace = luminanceColorSpace;
        this.computationType = computationType;
        this.options = options;
    }

    public static final LuminanceComputer createDefaultLuminanceComputer() {
        return Factory.createDefaultLuminanceComputer();
    }

    public final double computeLuminance(Bitmap bitmap, boolean z) {
        ColorWrapper hslColor;
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        if (height == 0 || width == 0) {
            Log.e(TAG, "Bitmap is null");
            return Double.NaN;
        }
        if (z) {
            bitmap = Bitmap.createScaledBitmap(bitmap, 64, 64, true);
        }
        Bitmap bitmap2 = bitmap;
        bitmap2.getClass();
        int width2 = bitmap2.getWidth();
        int height2 = bitmap2.getHeight();
        int i = width2 * height2;
        int[] iArr = new int[i];
        bitmap2.getPixels(iArr, 0, width2, 0, 0, width2, height2);
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            int iOrdinal = this.colorSpace.ordinal();
            if (iOrdinal == 0) {
                float[] fArr = new float[3];
                ColorUtils.colorToHSL(i3, fArr);
                hslColor = new HslColor(HslColor.m5142constructorimpl(fArr));
            } else {
                if (iOrdinal != 1) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return 0.0d;
                }
                double[] dArr = new double[3];
                ColorUtils.colorToLAB(dArr, i3);
                hslColor = new LabColor(LabColor.m5143constructorimpl(dArr));
            }
            arrayList.add(Double.valueOf(hslColor.getLuminance()));
        }
        int iOrdinal2 = this.computationType.ordinal();
        if (iOrdinal2 == 0) {
            List listSorted = CollectionsKt___CollectionsKt.sorted(arrayList);
            if (!listSorted.isEmpty()) {
                int size = listSorted.size();
                if (size % 2 != 0) {
                    return ((Number) listSorted.get(size / 2)).doubleValue();
                }
                int i4 = size / 2;
                return (((Number) listSorted.get(i4)).doubleValue() + ((Number) listSorted.get(i4 - 1)).doubleValue()) / 2.0d;
            }
        } else {
            if (iOrdinal2 != 1) {
                if (iOrdinal2 == 2) {
                    return CollectionsKt___CollectionsKt.maxOrThrow((Iterable<Double>) arrayList) - CollectionsKt___CollectionsKt.minOrThrow((Iterable<Double>) arrayList);
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return 0.0d;
            }
            if (!arrayList.isEmpty()) {
                return CollectionsKt___CollectionsKt.sumOfDouble(arrayList) / arrayList.size();
            }
        }
        return Double.NaN;
    }

    public final LuminanceColorSpace getColorSpace() {
        return this.colorSpace;
    }

    public final ComputationType getComputationType() {
        return this.computationType;
    }

    public static final LuminanceComputer createDefaultLuminanceComputer(ComputationType computationType) {
        return Factory.createDefaultLuminanceComputer(computationType);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory {
        public final LuminanceComputer createDefaultLuminanceComputer(ComputationType computationType) {
            return new LuminanceComputer(LuminanceColorSpace.LAB, computationType, new Options(true, true));
        }

        public final LuminanceComputer createDefaultLuminanceComputer() {
            return createDefaultLuminanceComputer(ComputationType.AVERAGE);
        }
    }

    public final double computeLuminance(Bitmap bitmap) {
        return computeLuminance(bitmap, true);
    }
}
