package com.oplus.materialsdk.uxcolor.m3color;

import android.app.Activity;
import android.graphics.Bitmap;
import com.oplus.materialsdk.uxcolor.color.Material3ColorManager;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.Hct;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.QuantizerCelebi;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.Score$ScoredComparator;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.Score$ScoredHCT;
import com.oplus.materialsdk.uxcolor.m3color.m3.utils.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DynamicColorsOptions {
    public static final AnonymousClass1 ALWAYS_ALLOW = new AnonymousClass1();
    public static final AnonymousClass1 NO_OP_CALLBACK = new AnonymousClass1();
    public Integer contentBasedSeedColor;
    public Material3ColorManager.OnAppliedCallback onAppliedCallback;
    public Material3ColorManager.Precondition precondition;
    public int themeOverlay;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.materialsdk.uxcolor.m3color.DynamicColorsOptions$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Material3ColorManager.Precondition, Material3ColorManager.OnAppliedCallback {
        @Override // com.oplus.materialsdk.uxcolor.color.Material3ColorManager.OnAppliedCallback
        public void onApplied(Activity activity) {
        }

        @Override // com.oplus.materialsdk.uxcolor.color.Material3ColorManager.Precondition
        public boolean shouldApplyDynamicColors(Activity activity, int i) {
            return true;
        }
    }

    public Integer getContentBasedSeedColor() {
        return this.contentBasedSeedColor;
    }

    public Material3ColorManager.OnAppliedCallback getOnAppliedCallback() {
        return this.onAppliedCallback;
    }

    public Material3ColorManager.Precondition getPrecondition() {
        return this.precondition;
    }

    public int getThemeOverlay() {
        return this.themeOverlay;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public Bitmap contentBasedSourceBitmap;
        public Integer contentBasedSourceColor;
        public int themeOverlay;
        public Material3ColorManager.Precondition precondition = DynamicColorsOptions.ALWAYS_ALLOW;
        public Material3ColorManager.OnAppliedCallback onAppliedCallback = DynamicColorsOptions.NO_OP_CALLBACK;

        public final DynamicColorsOptions build() {
            DynamicColorsOptions dynamicColorsOptions = new DynamicColorsOptions();
            dynamicColorsOptions.themeOverlay = this.themeOverlay;
            dynamicColorsOptions.precondition = this.precondition;
            dynamicColorsOptions.onAppliedCallback = this.onAppliedCallback;
            Integer num = this.contentBasedSourceColor;
            if (num != null) {
                dynamicColorsOptions.contentBasedSeedColor = num;
            } else {
                Bitmap bitmap = this.contentBasedSourceBitmap;
                if (bitmap == null) {
                    VarHandle.storeStoreFence();
                    return dynamicColorsOptions;
                }
                LogUtil.i("DynamicColorsOptions", "extractSeedColorFromImage() extractSeedColorFromImage start");
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int[] iArr = new int[width * height];
                bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
                Map mapQuantize = QuantizerCelebi.quantize(iArr);
                ArrayList arrayList = new ArrayList();
                int[] iArr2 = new int[360];
                double d = 0.0d;
                for (Map.Entry entry : mapQuantize.entrySet()) {
                    Hct hct = new Hct(((Integer) entry.getKey()).intValue());
                    arrayList.add(hct);
                    int iFloor = (int) Math.floor(hct.getHue());
                    int iIntValue = ((Integer) entry.getValue()).intValue();
                    iArr2[iFloor] = iArr2[iFloor] + iIntValue;
                    d += iIntValue;
                }
                double[] dArr = new double[360];
                for (int i = 0; i < 360; i++) {
                    double d2 = iArr2[i] / d;
                    for (int i2 = i - 14; i2 < i + 16; i2++) {
                        int i3 = i2 % 360;
                        if (i3 < 0) {
                            i3 += 360;
                        }
                        dArr[i3] = dArr[i3] + d2;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    Hct hct2 = (Hct) obj;
                    int iRound = ((int) Math.round(hct2.getHue())) % 360;
                    if (iRound < 0) {
                        iRound += 360;
                    }
                    double d3 = dArr[iRound];
                    if (hct2.getChroma() >= 5.0d && d3 > 0.01d) {
                        double chroma = (d3 * 100.0d * 0.7d) + ((hct2.getChroma() - 48.0d) * (hct2.getChroma() < 48.0d ? 0.1d : 0.3d));
                        Score$ScoredHCT score$ScoredHCT = new Score$ScoredHCT();
                        score$ScoredHCT.hct = hct2;
                        score$ScoredHCT.score = chroma;
                        VarHandle.storeStoreFence();
                        arrayList2.add(score$ScoredHCT);
                    }
                }
                Collections.sort(arrayList2, new Score$ScoredComparator());
                ArrayList arrayList3 = new ArrayList();
                for (int i5 = 90; i5 >= 15; i5--) {
                    arrayList3.clear();
                    int size2 = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList2.get(i6);
                        i6++;
                        Hct hct3 = ((Score$ScoredHCT) obj2).hct;
                        int size3 = arrayList3.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size3) {
                                arrayList3.add(hct3);
                                break;
                            }
                            Object obj3 = arrayList3.get(i7);
                            i7++;
                            if (180.0d - Math.abs(Math.abs(hct3.getHue() - ((Hct) obj3).getHue()) - 180.0d) < i5) {
                                break;
                            }
                        }
                        if (arrayList3.size() >= 4) {
                            break;
                        }
                    }
                    if (arrayList3.size() >= 4) {
                        break;
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                if (arrayList3.isEmpty()) {
                    arrayList4.add(-12417548);
                } else {
                    int size4 = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj4 = arrayList3.get(i8);
                        i8++;
                        arrayList4.add(Integer.valueOf(((Hct) obj4).argb));
                    }
                }
                Integer num2 = (Integer) arrayList4.get(0);
                num2.getClass();
                dynamicColorsOptions.contentBasedSeedColor = num2;
            }
            VarHandle.storeStoreFence();
            return dynamicColorsOptions;
        }

        public Builder setContentBasedSource(Bitmap bitmap) {
            this.contentBasedSourceBitmap = bitmap;
            this.contentBasedSourceColor = null;
            LogUtil.i("DynamicColorsOptions", "setContentBasedSource() setContentBasedSource");
            return this;
        }

        public Builder setOnAppliedCallback(Material3ColorManager.OnAppliedCallback onAppliedCallback) {
            this.onAppliedCallback = onAppliedCallback;
            return this;
        }

        public Builder setPrecondition(Material3ColorManager.Precondition precondition) {
            this.precondition = precondition;
            return this;
        }

        public Builder setThemeOverlay(int i) {
            this.themeOverlay = i;
            return this;
        }

        public Builder setContentBasedSource(int i) {
            this.contentBasedSourceBitmap = null;
            this.contentBasedSourceColor = Integer.valueOf(i);
            return this;
        }
    }
}
