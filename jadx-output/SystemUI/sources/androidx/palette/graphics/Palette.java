package androidx.palette.graphics;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.SparseBooleanArray;
import androidx.collection.SimpleArrayMap;
import androidx.core.graphics.ColorUtils;
import androidx.palette.graphics.ColorCutQuantizer;
import androidx.palette.graphics.ColorCutQuantizer.Vbox;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class Palette {
    public static final AnonymousClass1 DEFAULT_FILTER = new AnonymousClass1();
    public Swatch mDominantSwatch;
    public SimpleArrayMap mSelectedSwatches;
    public List mSwatches;
    public List mTargets;
    public SparseBooleanArray mUsedColors;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.palette.graphics.Palette$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Builder {
        public Bitmap mBitmap;
        public List mFilters;
        public int mMaxColors;
        public int mResizeArea;
        public int mResizeMaxDimension;
        public List mTargets;

        public final Palette generate() {
            int iMax;
            AnonymousClass1[] anonymousClass1Arr;
            boolean z;
            char c;
            ColorCutQuantizer.Vbox vbox;
            int i;
            Bitmap bitmapCreateScaledBitmap = this.mBitmap;
            if (bitmapCreateScaledBitmap == null) {
                throw new AssertionError();
            }
            int i2 = this.mResizeMaxDimension;
            int i3 = this.mResizeArea;
            double dSqrt = -1.0d;
            if (i3 > 0) {
                int height = bitmapCreateScaledBitmap.getHeight() * bitmapCreateScaledBitmap.getWidth();
                if (height > i3) {
                    dSqrt = Math.sqrt(i3 / height);
                }
            } else if (i2 > 0 && (iMax = Math.max(bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight())) > i2) {
                dSqrt = i2 / iMax;
            }
            if (dSqrt > 0.0d) {
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, (int) Math.ceil(bitmapCreateScaledBitmap.getWidth() * dSqrt), (int) Math.ceil(bitmapCreateScaledBitmap.getHeight() * dSqrt), false);
            }
            Bitmap bitmap = bitmapCreateScaledBitmap;
            int width = bitmap.getWidth();
            int height2 = bitmap.getHeight();
            int i4 = width * height2;
            int[] iArr = new int[i4];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
            int i5 = this.mMaxColors;
            if (this.mFilters.isEmpty()) {
                anonymousClass1Arr = null;
            } else {
                List list = this.mFilters;
                anonymousClass1Arr = (AnonymousClass1[]) list.toArray(new AnonymousClass1[((ArrayList) list).size()]);
            }
            ColorCutQuantizer colorCutQuantizer = new ColorCutQuantizer();
            colorCutQuantizer.mTempHsl = new float[3];
            colorCutQuantizer.mFilters = anonymousClass1Arr;
            int[] iArr2 = new int[32768];
            colorCutQuantizer.mHistogram = iArr2;
            int i6 = 0;
            while (true) {
                z = true;
                if (i6 >= i4) {
                    break;
                }
                int i7 = iArr[i6];
                int iModifyWordWidth = (ColorCutQuantizer.modifyWordWidth(Color.green(i7), 8, 5) << 5) | (ColorCutQuantizer.modifyWordWidth(Color.red(i7), 8, 5) << 10) | ColorCutQuantizer.modifyWordWidth(Color.blue(i7), 8, 5);
                iArr[i6] = iModifyWordWidth;
                iArr2[iModifyWordWidth] = iArr2[iModifyWordWidth] + 1;
                i6++;
            }
            int i8 = 0;
            for (int i9 = 0; i9 < 32768; i9++) {
                if (iArr2[i9] > 0) {
                    int iRgb = Color.rgb(ColorCutQuantizer.modifyWordWidth((i9 >> 10) & 31, 5, 8), ColorCutQuantizer.modifyWordWidth((i9 >> 5) & 31, 5, 8), ColorCutQuantizer.modifyWordWidth(i9 & 31, 5, 8));
                    float[] fArr = colorCutQuantizer.mTempHsl;
                    ColorUtils.colorToHSL(iRgb, fArr);
                    if (colorCutQuantizer.shouldIgnoreColor(fArr)) {
                        iArr2[i9] = 0;
                    }
                }
                if (iArr2[i9] > 0) {
                    i8++;
                }
            }
            int[] iArr3 = new int[i8];
            colorCutQuantizer.mColors = iArr3;
            int i10 = 0;
            for (int i11 = 0; i11 < 32768; i11++) {
                if (iArr2[i11] > 0) {
                    iArr3[i10] = i11;
                    i10++;
                }
            }
            if (i8 <= i5) {
                colorCutQuantizer.mQuantizedColors = new ArrayList();
                int i12 = 0;
                while (i12 < i8) {
                    int i13 = iArr3[i12];
                    colorCutQuantizer.mQuantizedColors.add(new Swatch(Color.rgb(ColorCutQuantizer.modifyWordWidth((i13 >> 10) & 31, 5, 8), ColorCutQuantizer.modifyWordWidth((i13 >> 5) & 31, 5, 8), ColorCutQuantizer.modifyWordWidth(i13 & 31, 5, 8)), iArr2[i13]));
                    i12++;
                    z = z;
                }
                c = 2;
            } else {
                c = 2;
                PriorityQueue priorityQueue = new PriorityQueue(i5, ColorCutQuantizer.VBOX_COMPARATOR_VOLUME);
                priorityQueue.offer(colorCutQuantizer.new Vbox(0, colorCutQuantizer.mColors.length - 1));
                for (int i14 = 1; priorityQueue.size() < i5 && (vbox = (ColorCutQuantizer.Vbox) priorityQueue.poll()) != null && vbox.getColorCount() > (i = i14); i14 = 1) {
                    ColorCutQuantizer colorCutQuantizer2 = ColorCutQuantizer.this;
                    if (vbox.getColorCount() <= i) {
                        Path$$ExternalSyntheticBUOutline0.m$1("Can not split a box with only 1 color");
                        return null;
                    }
                    int longestColorDimension = vbox.getLongestColorDimension();
                    int[] iArr4 = colorCutQuantizer2.mColors;
                    int[] iArr5 = colorCutQuantizer2.mHistogram;
                    int iMin = vbox.mLowerIndex;
                    ColorCutQuantizer.modifySignificantOctet(iArr4, longestColorDimension, iMin, vbox.mUpperIndex);
                    Arrays.sort(iArr4, iMin, vbox.mUpperIndex + i);
                    ColorCutQuantizer.modifySignificantOctet(iArr4, longestColorDimension, iMin, vbox.mUpperIndex);
                    int i15 = vbox.mPopulation / 2;
                    int i16 = 0;
                    int i17 = iMin;
                    while (true) {
                        int i18 = vbox.mUpperIndex;
                        if (i17 > i18) {
                            break;
                        }
                        i16 += iArr5[iArr4[i17]];
                        if (i16 >= i15) {
                            iMin = Math.min(i18 - 1, i17);
                            break;
                        }
                        i17++;
                    }
                    ColorCutQuantizer.Vbox vbox2 = colorCutQuantizer2.new Vbox(iMin + 1, vbox.mUpperIndex);
                    vbox.mUpperIndex = iMin;
                    vbox.fitBox();
                    priorityQueue.offer(vbox2);
                    priorityQueue.offer(vbox);
                }
                ArrayList arrayList = new ArrayList(priorityQueue.size());
                Iterator it = priorityQueue.iterator();
                while (it.hasNext()) {
                    Swatch averageColor = ((ColorCutQuantizer.Vbox) it.next()).getAverageColor();
                    averageColor.getRgb();
                    if (!colorCutQuantizer.shouldIgnoreColor(averageColor.getHsl())) {
                        arrayList.add(averageColor);
                    }
                }
                colorCutQuantizer.mQuantizedColors = arrayList;
            }
            VarHandle.storeStoreFence();
            if (bitmap != this.mBitmap) {
                bitmap.recycle();
            }
            List<Swatch> quantizedColors = colorCutQuantizer.getQuantizedColors();
            List list2 = this.mTargets;
            Palette palette = new Palette();
            palette.mSwatches = quantizedColors;
            palette.mTargets = list2;
            palette.mUsedColors = new SparseBooleanArray();
            palette.mSelectedSwatches = new SimpleArrayMap(0);
            int size = quantizedColors.size();
            int population = Integer.MIN_VALUE;
            Swatch swatch = null;
            for (int i19 = 0; i19 < size; i19++) {
                Swatch swatch2 = (Swatch) palette.mSwatches.get(i19);
                if (swatch2.getPopulation() > population) {
                    population = swatch2.getPopulation();
                    swatch = swatch2;
                }
            }
            palette.mDominantSwatch = swatch;
            VarHandle.storeStoreFence();
            int size2 = ((ArrayList) palette.mTargets).size();
            for (int i20 = 0; i20 < size2; i20++) {
                Target target = (Target) ((ArrayList) palette.mTargets).get(i20);
                float[] fArr2 = target.mWeights;
                float f = 0.0f;
                for (float f2 : fArr2) {
                    if (f2 > 0.0f) {
                        f += f2;
                    }
                }
                if (f != 0.0f) {
                    int length = fArr2.length;
                    for (int i21 = 0; i21 < length; i21++) {
                        float f3 = fArr2[i21];
                        if (f3 > 0.0f) {
                            fArr2[i21] = f3 / f;
                        }
                    }
                }
                SimpleArrayMap simpleArrayMap = palette.mSelectedSwatches;
                int size3 = palette.mSwatches.size();
                float f4 = 0.0f;
                Swatch swatch3 = null;
                for (int i22 = 0; i22 < size3; i22++) {
                    Swatch swatch4 = (Swatch) palette.mSwatches.get(i22);
                    float[] hsl = swatch4.getHsl();
                    if (hsl[1] >= target.getMinimumSaturation() && hsl[1] <= target.getMaximumSaturation() && hsl[c] >= target.getMinimumLightness() && hsl[c] <= target.getMaximumLightness() && !palette.mUsedColors.get(swatch4.getRgb())) {
                        float[] hsl2 = swatch4.getHsl();
                        Swatch swatch5 = palette.mDominantSwatch;
                        float fAbs = (target.getSaturationWeight() > 0.0f ? (1.0f - Math.abs(hsl2[1] - target.getTargetSaturation())) * target.getSaturationWeight() : 0.0f) + (target.getLightnessWeight() > 0.0f ? (1.0f - Math.abs(hsl2[c] - target.getTargetLightness())) * target.getLightnessWeight() : 0.0f) + (target.getPopulationWeight() > 0.0f ? (swatch4.getPopulation() / (swatch5 != null ? swatch5.getPopulation() : 1)) * target.getPopulationWeight() : 0.0f);
                        if (swatch3 == null || fAbs > f4) {
                            swatch3 = swatch4;
                            f4 = fAbs;
                        }
                    }
                }
                if (swatch3 != null) {
                    palette.mUsedColors.append(swatch3.getRgb(), true);
                }
                simpleArrayMap.put(target, swatch3);
            }
            palette.mUsedColors.clear();
            return palette;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Swatch {
        public final int mBlue;
        public int mBodyTextColor;
        public boolean mGeneratedTextColors;
        public final int mGreen;
        public float[] mHsl;
        public final int mPopulation;
        public final int mRed;
        public final int mRgb;
        public int mTitleTextColor;

        public Swatch(int i, int i2) {
            this.mRed = Color.red(i);
            this.mGreen = Color.green(i);
            this.mBlue = Color.blue(i);
            this.mRgb = i;
            this.mPopulation = i2;
        }

        public final void ensureTextColorsGenerated() {
            if (this.mGeneratedTextColors) {
                return;
            }
            int i = this.mRgb;
            int iCalculateMinimumAlpha = ColorUtils.calculateMinimumAlpha(4.5f, -1, i);
            int iCalculateMinimumAlpha2 = ColorUtils.calculateMinimumAlpha(3.0f, -1, i);
            if (iCalculateMinimumAlpha != -1 && iCalculateMinimumAlpha2 != -1) {
                this.mBodyTextColor = ColorUtils.setAlphaComponent(-1, iCalculateMinimumAlpha);
                this.mTitleTextColor = ColorUtils.setAlphaComponent(-1, iCalculateMinimumAlpha2);
                this.mGeneratedTextColors = true;
                return;
            }
            int iCalculateMinimumAlpha3 = ColorUtils.calculateMinimumAlpha(4.5f, -16777216, i);
            int iCalculateMinimumAlpha4 = ColorUtils.calculateMinimumAlpha(3.0f, -16777216, i);
            if (iCalculateMinimumAlpha3 == -1 || iCalculateMinimumAlpha4 == -1) {
                this.mBodyTextColor = iCalculateMinimumAlpha != -1 ? ColorUtils.setAlphaComponent(-1, iCalculateMinimumAlpha) : ColorUtils.setAlphaComponent(-16777216, iCalculateMinimumAlpha3);
                this.mTitleTextColor = iCalculateMinimumAlpha2 != -1 ? ColorUtils.setAlphaComponent(-1, iCalculateMinimumAlpha2) : ColorUtils.setAlphaComponent(-16777216, iCalculateMinimumAlpha4);
                this.mGeneratedTextColors = true;
            } else {
                this.mBodyTextColor = ColorUtils.setAlphaComponent(-16777216, iCalculateMinimumAlpha3);
                this.mTitleTextColor = ColorUtils.setAlphaComponent(-16777216, iCalculateMinimumAlpha4);
                this.mGeneratedTextColors = true;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && Swatch.class == obj.getClass()) {
                Swatch swatch = (Swatch) obj;
                if (this.mPopulation == swatch.mPopulation && this.mRgb == swatch.mRgb) {
                    return true;
                }
            }
            return false;
        }

        public int getBodyTextColor() {
            ensureTextColorsGenerated();
            return this.mBodyTextColor;
        }

        public float[] getHsl() {
            if (this.mHsl == null) {
                this.mHsl = new float[3];
            }
            int i = this.mBlue;
            ColorUtils.RGBToHSL(this.mRed, this.mGreen, this.mHsl, i);
            return this.mHsl;
        }

        public int getPopulation() {
            return this.mPopulation;
        }

        public int getRgb() {
            return this.mRgb;
        }

        public int getTitleTextColor() {
            ensureTextColorsGenerated();
            return this.mTitleTextColor;
        }

        public final int hashCode() {
            return (this.mRgb * 31) + this.mPopulation;
        }

        public final String toString() {
            return Swatch.class.getSimpleName() + " [RGB: #" + Integer.toHexString(getRgb()) + "] [HSL: " + Arrays.toString(getHsl()) + "] [Population: " + this.mPopulation + "] [Title Text: #" + Integer.toHexString(getTitleTextColor()) + "] [Body Text: #" + Integer.toHexString(getBodyTextColor()) + ']';
        }
    }

    public static Builder from(Bitmap bitmap) {
        Builder builder = new Builder();
        ArrayList arrayList = new ArrayList();
        builder.mTargets = arrayList;
        builder.mMaxColors = 16;
        builder.mResizeArea = 12544;
        builder.mResizeMaxDimension = -1;
        ArrayList arrayList2 = new ArrayList();
        builder.mFilters = arrayList2;
        if (bitmap == null || bitmap.isRecycled()) {
            Path$$ExternalSyntheticBUOutline0.m("Bitmap is not valid");
            return null;
        }
        arrayList2.add(DEFAULT_FILTER);
        builder.mBitmap = bitmap;
        arrayList.add(Target.LIGHT_VIBRANT);
        arrayList.add(Target.VIBRANT);
        arrayList.add(Target.DARK_VIBRANT);
        arrayList.add(Target.LIGHT_MUTED);
        arrayList.add(Target.MUTED);
        arrayList.add(Target.DARK_MUTED);
        VarHandle.storeStoreFence();
        return builder;
    }

    public Swatch getDarkMutedSwatch() {
        return getSwatchForTarget(Target.DARK_MUTED);
    }

    public Swatch getDarkVibrantSwatch() {
        return getSwatchForTarget(Target.DARK_VIBRANT);
    }

    public Swatch getDominantSwatch() {
        return this.mDominantSwatch;
    }

    public Swatch getLightMutedSwatch() {
        return getSwatchForTarget(Target.LIGHT_MUTED);
    }

    public Swatch getLightVibrantSwatch() {
        return getSwatchForTarget(Target.LIGHT_VIBRANT);
    }

    public Swatch getMutedSwatch() {
        return getSwatchForTarget(Target.MUTED);
    }

    public final Swatch getSwatchForTarget(Target target) {
        return (Swatch) this.mSelectedSwatches.get(target);
    }

    public List<Swatch> getSwatches() {
        return Collections.unmodifiableList(this.mSwatches);
    }

    public List<Target> getTargets() {
        return Collections.unmodifiableList(this.mTargets);
    }

    public Swatch getVibrantSwatch() {
        return getSwatchForTarget(Target.VIBRANT);
    }
}
