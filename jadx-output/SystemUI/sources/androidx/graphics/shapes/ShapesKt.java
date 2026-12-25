package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import androidx.graphics.shapes.RoundedPolygon;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ShapesKt {
    public static final RoundedPolygon circle(RoundedPolygon.Companion companion, int i, float f, float f2, float f3) {
        if (i >= 3) {
            return RoundedPolygonKt.RoundedPolygon$default(i, f / ((float) Math.cos(Utils.getFloatPi() / i)), f2, f3, new CornerRounding(f, 2), null, 32);
        }
        Path$$ExternalSyntheticBUOutline0.m("Circle must have at least three vertices");
        return null;
    }

    public static /* synthetic */ RoundedPolygon circle$default(RoundedPolygon.Companion companion, int i, float f, float f2, int i2) {
        if ((i2 & 1) != 0) {
            i = 8;
        }
        if ((i2 & 2) != 0) {
            f = 1.0f;
        }
        if ((i2 & 4) != 0) {
            f2 = 0.0f;
        }
        return circle(companion, i, f, f2, 0.0f);
    }

    public static final RoundedPolygon pill(RoundedPolygon.Companion companion, float f, float f2, float f3, float f4, float f5) {
        if (f <= 0.0f || f2 <= 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Pill shapes must have positive width and height");
            return null;
        }
        float f6 = f / 2.0f;
        float f7 = f2 / 2.0f;
        float f8 = f6 + f4;
        float f9 = f7 + f5;
        float f10 = (-f6) + f4;
        float f11 = (-f7) + f5;
        return RoundedPolygonKt.RoundedPolygon$default(new float[]{f8, f9, f10, f9, f10, f11, f8, f11}, new CornerRounding(Math.min(f6, f7), f3), null, f4, f5, 4);
    }

    public static /* synthetic */ RoundedPolygon pill$default(RoundedPolygon.Companion companion, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 2.0f;
        }
        float f5 = f;
        if ((i & 2) != 0) {
            f2 = 1.0f;
        }
        return pill(companion, f5, f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4, 0.0f);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f2, int i, float f3, CornerRounding cornerRounding, CornerRounding cornerRounding2, List<CornerRounding> list, float f4, float f5, float f6, float f7) {
        List<CornerRounding> arrayList;
        int i2;
        float f8;
        float f9;
        int i3;
        long jM25constructorimpl;
        if (f <= 0.0f || f2 <= 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Pill shapes must have positive width and height");
            return null;
        }
        if (f3 <= 0.0f || f3 > 1.0f) {
            Path$$ExternalSyntheticBUOutline0.m("innerRadius must be between 0 and 1");
            return null;
        }
        if (list != null || cornerRounding2 == null) {
            arrayList = list;
        } else {
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, i);
            arrayList = new ArrayList<>();
            IntIterator it = intRangeUntil.iterator();
            while (it.hasNext()) {
                it.nextInt();
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, CollectionsKt__CollectionsKt.listOf((Object[]) new CornerRounding[]{cornerRounding, cornerRounding2}));
            }
        }
        float fMin = Math.min(f, f2);
        float f10 = f2 - f;
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        float f11 = f - f2;
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        float f12 = f10 / 2.0f;
        float f13 = f11 / 2.0f;
        float fInterpolate = Utils.interpolate(f3, 1.0f, f4) * Utils.getTwoPi() * fMin;
        float f14 = (2.0f * f10) + (2.0f * f11) + fInterpolate;
        float f15 = fInterpolate / 4.0f;
        float f16 = f12 + f15;
        float f17 = f16 + f11;
        float f18 = f17 + f15;
        float f19 = f18 + f10;
        float f20 = f19 + f15;
        float f21 = f20 + f11;
        float f22 = f21 + f15;
        float[] fArr = {0.0f, f12, f16, f17, f18, f19, f20, f21, f22, f22 + f12, f14};
        int i4 = i * 2;
        float f23 = f14 / i4;
        float[] fArr2 = new float[i * 4];
        long jM25constructorimpl2 = FloatFloatPair.m25constructorimpl(f13, f12);
        float f24 = -f13;
        float f25 = f10;
        float f26 = f11;
        long jM25constructorimpl3 = FloatFloatPair.m25constructorimpl(f24, f12);
        float f27 = -f12;
        long jM25constructorimpl4 = FloatFloatPair.m25constructorimpl(f24, f27);
        long jM25constructorimpl5 = FloatFloatPair.m25constructorimpl(f13, f27);
        float f28 = f5 * f14;
        float f29 = f12;
        int i5 = 0;
        boolean z = false;
        int i6 = 0;
        int i7 = 0;
        float f30 = 0.0f;
        while (i5 < i4) {
            float f31 = f28 % f14;
            if (f31 < f30) {
                i6 = 0;
            }
            while (true) {
                int i8 = (i6 + 1) % 11;
                float f32 = fArr[i8];
                if (f31 >= f32) {
                    f29 = fArr[(i8 + 1) % 11];
                    i6 = i8;
                    f30 = f32;
                } else {
                    float f33 = (f31 - f30) / (f29 - f30);
                    if (z) {
                        i2 = i5;
                        f8 = fMin * f3;
                    } else {
                        i2 = i5;
                        f8 = fMin;
                    }
                    switch (i6) {
                        case 0:
                            f9 = f23;
                            i3 = i4;
                            jM25constructorimpl = FloatFloatPair.m25constructorimpl(f8, f33 * f12);
                            break;
                        case 1:
                            f9 = f23;
                            i3 = i4;
                            jM25constructorimpl = PointKt.m4648plusybeJwSQ(Utils.m4661radialToCartesianL6JJ3z0$default(f8, (Utils.getFloatPi() * f33) / 2.0f), jM25constructorimpl2);
                            break;
                        case 2:
                            f9 = f23;
                            i3 = i4;
                            jM25constructorimpl = FloatFloatPair.m25constructorimpl(f13 - (f33 * f26), f8);
                            break;
                        case 3:
                            f9 = f23;
                            i3 = i4;
                            jM25constructorimpl = PointKt.m4648plusybeJwSQ(Utils.m4661radialToCartesianL6JJ3z0$default(f8, ((Utils.getFloatPi() * f33) / 2.0f) + (Utils.getFloatPi() / 2.0f)), jM25constructorimpl3);
                            break;
                        case 4:
                            f9 = f23;
                            i3 = i4;
                            jM25constructorimpl = FloatFloatPair.m25constructorimpl(-f8, f12 - (f33 * f25));
                            break;
                        case 5:
                            f9 = f23;
                            i3 = i4;
                            jM25constructorimpl = PointKt.m4648plusybeJwSQ(Utils.m4661radialToCartesianL6JJ3z0$default(f8, ((Utils.getFloatPi() * f33) / 2.0f) + Utils.getFloatPi()), jM25constructorimpl4);
                            break;
                        case 6:
                            f9 = f23;
                            i3 = i4;
                            jM25constructorimpl = FloatFloatPair.m25constructorimpl((f33 * f26) + f24, -f8);
                            break;
                        case 7:
                            f9 = f23;
                            i3 = i4;
                            jM25constructorimpl = PointKt.m4648plusybeJwSQ(Utils.m4661radialToCartesianL6JJ3z0$default(f8, ((Utils.getFloatPi() * f33) / 2.0f) + (Utils.getFloatPi() * 1.5f)), jM25constructorimpl5);
                            break;
                        default:
                            f9 = f23;
                            i3 = i4;
                            jM25constructorimpl = FloatFloatPair.m25constructorimpl(f8, (f33 * f12) + f27);
                            break;
                    }
                    int i9 = i7 + 1;
                    fArr2[i7] = PointKt.m4645getXDnnuFBc(jM25constructorimpl) + f6;
                    i7 += 2;
                    fArr2[i9] = PointKt.m4646getYDnnuFBc(jM25constructorimpl) + f7;
                    f28 += f9;
                    z = !z;
                    i5 = i2 + 1;
                    f23 = f9;
                    i4 = i3;
                }
            }
        }
        return RoundedPolygonKt.RoundedPolygon(fArr2, cornerRounding, arrayList, f6, f7);
    }

    public static /* synthetic */ RoundedPolygon pillStar$default(RoundedPolygon.Companion companion, float f, float f2, int i, float f3, CornerRounding cornerRounding, CornerRounding cornerRounding2, List list, float f4, float f5, float f6, int i2) {
        if ((i2 & 1) != 0) {
            f = 2.0f;
        }
        return pillStar(companion, f, (i2 & 2) != 0 ? 1.0f : f2, (i2 & 4) != 0 ? 8 : i, (i2 & 8) != 0 ? 0.5f : f3, (i2 & 16) != 0 ? CornerRounding.Unrounded : cornerRounding, (i2 & 32) != 0 ? null : cornerRounding2, (i2 & 64) == 0 ? list : null, (i2 & 128) != 0 ? 0.5f : f4, (i2 & 256) != 0 ? 0.0f : f5, (i2 & 512) != 0 ? 0.0f : f6, 0.0f);
    }

    public static final RoundedPolygon rectangle(RoundedPolygon.Companion companion, float f, float f2, CornerRounding cornerRounding, List<CornerRounding> list, float f3, float f4) {
        float f5 = f / 2.0f;
        float f6 = f3 - f5;
        float f7 = f2 / 2.0f;
        float f8 = f4 - f7;
        float f9 = f5 + f3;
        float f10 = f7 + f4;
        return RoundedPolygonKt.RoundedPolygon(new float[]{f9, f10, f6, f10, f6, f8, f9, f8}, cornerRounding, list, f3, f4);
    }

    public static /* synthetic */ RoundedPolygon rectangle$default(RoundedPolygon.Companion companion, float f, CornerRounding cornerRounding, List list, int i) {
        if ((i & 4) != 0) {
            cornerRounding = CornerRounding.Unrounded;
        }
        CornerRounding cornerRounding2 = cornerRounding;
        if ((i & 8) != 0) {
            list = null;
        }
        return rectangle(companion, f, 1.0f, cornerRounding2, list, 0.0f, 0.0f);
    }

    public static final RoundedPolygon star(RoundedPolygon.Companion companion, int i, float f, float f2, CornerRounding cornerRounding, CornerRounding cornerRounding2, List<CornerRounding> list, float f3, float f4) {
        if (f <= 0.0f || f2 <= 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Star radii must both be greater than 0");
            return null;
        }
        if (f2 >= f) {
            Path$$ExternalSyntheticBUOutline0.m("innerRadius must be less than radius");
            return null;
        }
        if (list == null && cornerRounding2 != null) {
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, i);
            ArrayList arrayList = new ArrayList();
            IntIterator it = intRangeUntil.iterator();
            while (it.hasNext()) {
                it.nextInt();
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, CollectionsKt__CollectionsKt.listOf((Object[]) new CornerRounding[]{cornerRounding, cornerRounding2}));
            }
            list = arrayList;
        }
        float[] fArr = new float[i * 4];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f5 = i;
            long jM4661radialToCartesianL6JJ3z0$default = Utils.m4661radialToCartesianL6JJ3z0$default(f, (Utils.getFloatPi() / f5) * 2.0f * i3);
            fArr[i2] = PointKt.m4645getXDnnuFBc(jM4661radialToCartesianL6JJ3z0$default) + f3;
            fArr[i2 + 1] = PointKt.m4646getYDnnuFBc(jM4661radialToCartesianL6JJ3z0$default) + f4;
            long jM4661radialToCartesianL6JJ3z0$default2 = Utils.m4661radialToCartesianL6JJ3z0$default(f2, (Utils.getFloatPi() / f5) * ((i3 * 2) + 1));
            int i4 = i2 + 3;
            fArr[i2 + 2] = PointKt.m4645getXDnnuFBc(jM4661radialToCartesianL6JJ3z0$default2) + f3;
            i2 += 4;
            fArr[i4] = PointKt.m4646getYDnnuFBc(jM4661radialToCartesianL6JJ3z0$default2) + f4;
        }
        return RoundedPolygonKt.RoundedPolygon(fArr, cornerRounding, list, f3, f4);
    }

    public static /* synthetic */ RoundedPolygon star$default(RoundedPolygon.Companion companion, int i, float f, float f2, CornerRounding cornerRounding, CornerRounding cornerRounding2, List list, float f3, int i2) {
        if ((i2 & 2) != 0) {
            f = 1.0f;
        }
        float f4 = f;
        if ((i2 & 4) != 0) {
            f2 = 0.5f;
        }
        float f5 = f2;
        if ((i2 & 8) != 0) {
            cornerRounding = CornerRounding.Unrounded;
        }
        return star(companion, i, f4, f5, cornerRounding, (i2 & 16) != 0 ? null : cornerRounding2, (i2 & 32) != 0 ? null : list, (i2 & 64) != 0 ? 0.0f : f3, 0.0f);
    }

    public static final RoundedPolygon circle(RoundedPolygon.Companion companion, int i) {
        return circle$default(companion, i, 0.0f, 0.0f, 14);
    }

    public static final RoundedPolygon circle(RoundedPolygon.Companion companion, int i, float f) {
        return circle$default(companion, i, f, 0.0f, 12);
    }

    public static final RoundedPolygon circle(RoundedPolygon.Companion companion, int i, float f, float f2) {
        return circle$default(companion, i, f, f2, 8);
    }

    public static final RoundedPolygon circle(RoundedPolygon.Companion companion) {
        return circle$default(companion, 0, 0.0f, 0.0f, 15);
    }

    public static final RoundedPolygon pill(RoundedPolygon.Companion companion, float f) {
        return pill$default(companion, f, 0.0f, 0.0f, 0.0f, 30);
    }

    public static final RoundedPolygon pill(RoundedPolygon.Companion companion, float f, float f2) {
        return pill$default(companion, f, f2, 0.0f, 0.0f, 28);
    }

    public static final RoundedPolygon pill(RoundedPolygon.Companion companion, float f, float f2, float f3) {
        return pill$default(companion, f, f2, f3, 0.0f, 24);
    }

    public static final RoundedPolygon pill(RoundedPolygon.Companion companion, float f, float f2, float f3, float f4) {
        return pill$default(companion, f, f2, f3, f4, 16);
    }

    public static final RoundedPolygon pill(RoundedPolygon.Companion companion) {
        return pill$default(companion, 0.0f, 0.0f, 0.0f, 0.0f, 31);
    }

    public static final RoundedPolygon star(RoundedPolygon.Companion companion, int i, float f) {
        return star$default(companion, i, f, 0.0f, null, null, null, 0.0f, 252);
    }

    public static final RoundedPolygon star(RoundedPolygon.Companion companion, int i, float f, float f2) {
        return star$default(companion, i, f, f2, null, null, null, 0.0f, 248);
    }

    public static final RoundedPolygon star(RoundedPolygon.Companion companion, int i, float f, float f2, CornerRounding cornerRounding) {
        return star$default(companion, i, f, f2, cornerRounding, null, null, 0.0f, 240);
    }

    public static final RoundedPolygon star(RoundedPolygon.Companion companion, int i, float f, float f2, CornerRounding cornerRounding, CornerRounding cornerRounding2) {
        return star$default(companion, i, f, f2, cornerRounding, cornerRounding2, null, 0.0f, 224);
    }

    public static final RoundedPolygon star(RoundedPolygon.Companion companion, int i, float f, float f2, CornerRounding cornerRounding, CornerRounding cornerRounding2, List<CornerRounding> list) {
        return star$default(companion, i, f, f2, cornerRounding, cornerRounding2, list, 0.0f, 192);
    }

    public static final RoundedPolygon star(RoundedPolygon.Companion companion, int i, float f, float f2, CornerRounding cornerRounding, CornerRounding cornerRounding2, List<CornerRounding> list, float f3) {
        return star$default(companion, i, f, f2, cornerRounding, cornerRounding2, list, f3, 128);
    }

    public static final RoundedPolygon star(RoundedPolygon.Companion companion, int i) {
        return star$default(companion, i, 0.0f, 0.0f, null, null, null, 0.0f, 254);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f) {
        return pillStar$default(companion, f, 0.0f, 0, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 2046);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f2) {
        return pillStar$default(companion, f, f2, 0, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 2044);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f2, int i) {
        return pillStar$default(companion, f, f2, i, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 2040);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f2, int i, float f3) {
        return pillStar$default(companion, f, f2, i, f3, null, null, null, 0.0f, 0.0f, 0.0f, 2032);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f2, int i, float f3, CornerRounding cornerRounding) {
        return pillStar$default(companion, f, f2, i, f3, cornerRounding, null, null, 0.0f, 0.0f, 0.0f, FlexibleUtils.FLEXIBLE_TASK_FULLSCREEN_TO_FLEXIBLE_END_EVENT);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f2, int i, float f3, CornerRounding cornerRounding, CornerRounding cornerRounding2) {
        return pillStar$default(companion, f, f2, i, f3, cornerRounding, cornerRounding2, null, 0.0f, 0.0f, 0.0f, 1984);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f2, int i, float f3, CornerRounding cornerRounding, CornerRounding cornerRounding2, List<CornerRounding> list) {
        return pillStar$default(companion, f, f2, i, f3, cornerRounding, cornerRounding2, list, 0.0f, 0.0f, 0.0f, 1920);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f2, int i, float f3, CornerRounding cornerRounding, CornerRounding cornerRounding2, List<CornerRounding> list, float f4) {
        return pillStar$default(companion, f, f2, i, f3, cornerRounding, cornerRounding2, list, f4, 0.0f, 0.0f, 1792);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f2, int i, float f3, CornerRounding cornerRounding, CornerRounding cornerRounding2, List<CornerRounding> list, float f4, float f5) {
        return pillStar$default(companion, f, f2, i, f3, cornerRounding, cornerRounding2, list, f4, f5, 0.0f, 1536);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f2, int i, float f3, CornerRounding cornerRounding, CornerRounding cornerRounding2, List<CornerRounding> list, float f4, float f5, float f6) {
        return pillStar$default(companion, f, f2, i, f3, cornerRounding, cornerRounding2, list, f4, f5, f6, 1024);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion) {
        return pillStar$default(companion, 0.0f, 0.0f, 0, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 2047);
    }
}
