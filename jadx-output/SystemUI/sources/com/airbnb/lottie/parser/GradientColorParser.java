package com.airbnb.lottie.parser;

import android.graphics.Color;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.GammaEvaluator;
import com.airbnb.lottie.utils.MiscUtils;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class GradientColorParser implements ValueParser {
    public int colorPoints;

    @Override // com.airbnb.lottie.parser.ValueParser
    public final Object parse(JsonReader jsonReader, float f) {
        int i;
        char c;
        int iArgb;
        int iArgb2;
        float fLerp;
        int i2;
        ArrayList arrayList = new ArrayList();
        int i3 = 1;
        char c2 = 0;
        boolean z = jsonReader.peek() == JsonReader.Token.BEGIN_ARRAY;
        if (z) {
            jsonReader.beginArray();
        }
        while (jsonReader.hasNext()) {
            arrayList.add(Float.valueOf((float) jsonReader.nextDouble()));
        }
        int i4 = 2;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.colorPoints = 2;
        }
        if (z) {
            jsonReader.endArray();
        }
        if (this.colorPoints == -1) {
            this.colorPoints = arrayList.size() / 4;
        }
        int i5 = this.colorPoints;
        float[] fArr = new float[i5];
        int[] iArr = new int[i5];
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i = this.colorPoints * 4;
            if (i6 >= i) {
                break;
            }
            int i9 = i6 / 4;
            double dFloatValue = ((Float) arrayList.get(i6)).floatValue();
            int i10 = i6 % 4;
            if (i10 != 0) {
                if (i10 == i3) {
                    i7 = (int) (dFloatValue * 255.0d);
                } else if (i10 == 2) {
                    i8 = (int) (dFloatValue * 255.0d);
                } else if (i10 == 3) {
                    iArr[i9] = Color.argb(255, i7, i8, (int) (dFloatValue * 255.0d));
                }
                i2 = i3;
            } else {
                if (i9 > 0) {
                    i2 = i3;
                    float f2 = (float) dFloatValue;
                    if (fArr[i9 - 1] >= f2) {
                        fArr[i9] = f2 + 0.01f;
                    }
                } else {
                    i2 = i3;
                }
                fArr[i9] = (float) dFloatValue;
            }
            i6++;
            i3 = i2;
        }
        int i11 = i3;
        GradientColor gradientColor = new GradientColor(iArr, fArr);
        if (arrayList.size() <= i) {
            return gradientColor;
        }
        float[] positions = gradientColor.getPositions();
        int[] colors = gradientColor.getColors();
        int size = (arrayList.size() - i) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i12 = 0;
        while (i < arrayList.size()) {
            if (i % 2 == 0) {
                fArr2[i12] = ((Float) arrayList.get(i)).floatValue();
            } else {
                fArr3[i12] = ((Float) arrayList.get(i)).floatValue();
                i12++;
            }
            i++;
        }
        float[] positions2 = gradientColor.getPositions();
        if (positions2.length == 0) {
            positions2 = fArr2;
        } else if (size != 0) {
            int length = positions2.length + size;
            float[] fArr4 = new float[length];
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < length; i16++) {
                float f3 = i14 < positions2.length ? positions2[i14] : Float.NaN;
                float f4 = i15 < size ? fArr2[i15] : Float.NaN;
                if (Float.isNaN(f4) || f3 < f4) {
                    fArr4[i16] = f3;
                    i14++;
                } else if (Float.isNaN(f3) || f4 < f3) {
                    fArr4[i16] = f4;
                    i15++;
                } else {
                    fArr4[i16] = f3;
                    i14++;
                    i15++;
                    i13++;
                }
            }
            positions2 = i13 == 0 ? fArr4 : Arrays.copyOf(fArr4, length - i13);
        }
        int length2 = positions2.length;
        int[] iArr2 = new int[length2];
        int i17 = 0;
        while (i17 < length2) {
            float f5 = positions2[i17];
            int iBinarySearch = Arrays.binarySearch(positions, f5);
            int iBinarySearch2 = Arrays.binarySearch(fArr2, f5);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                c = c2;
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                float f6 = fArr3[iBinarySearch2];
                if (colors.length >= i4 && f5 != positions[c]) {
                    for (int i18 = i11; i18 < positions.length; i18++) {
                        float f7 = positions[i18];
                        if (f7 >= f5 || i18 == positions.length - 1) {
                            if (i18 != positions.length - 1 || f5 < f7) {
                                int i19 = i18 - 1;
                                float f8 = positions[i19];
                                int iEvaluate = GammaEvaluator.evaluate((f5 - f8) / (f7 - f8), colors[i19], colors[i18]);
                                iArgb = Color.argb((int) (f6 * 255.0f), Color.red(iEvaluate), Color.green(iEvaluate), Color.blue(iEvaluate));
                            } else {
                                iArgb = Color.argb((int) (f6 * 255.0f), Color.red(colors[i18]), Color.green(colors[i18]), Color.blue(colors[i18]));
                            }
                        }
                    }
                    Path$$ExternalSyntheticBUOutline0.m("Unreachable code.");
                    return null;
                }
                iArgb = colors[c];
                iArr2[i17] = iArgb;
            } else {
                int i20 = colors[iBinarySearch];
                if (size >= i4 && f5 > fArr2[c2]) {
                    int i21 = i11;
                    while (i21 < size) {
                        float f9 = fArr2[i21];
                        if (f9 < f5) {
                            c = c2;
                            if (i21 != size - 1) {
                                i21++;
                                c2 = c;
                            }
                        } else {
                            c = c2;
                        }
                        if (f9 <= f5) {
                            fLerp = fArr3[i21];
                        } else {
                            int i22 = i21 - 1;
                            float f10 = fArr2[i22];
                            fLerp = MiscUtils.lerp(fArr3[i22], fArr3[i21], (f5 - f10) / (f9 - f10));
                        }
                        iArgb2 = Color.argb((int) (fLerp * 255.0f), Color.red(i20), Color.green(i20), Color.blue(i20));
                    }
                    Path$$ExternalSyntheticBUOutline0.m("Unreachable code.");
                    return null;
                }
                c = c2;
                iArgb2 = Color.argb((int) (fArr3[c] * 255.0f), Color.red(i20), Color.green(i20), Color.blue(i20));
                iArr2[i17] = iArgb2;
            }
            i17++;
            c2 = c;
            i4 = 2;
        }
        return new GradientColor(iArr2, positions2);
    }
}
