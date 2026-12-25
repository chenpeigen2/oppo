package com.oplus.systemui.qs.base.res.util;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class QSFontUtilsKt {
    private static final Lazy minScaleRatio$delegate;
    private static final Lazy stableDensityScale$delegate;

    static {
        final int i = 0;
        stableDensityScale$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.qs.base.res.util.QSFontUtilsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return Float.valueOf(DisplayMetrics.DENSITY_DEVICE_STABLE / 160.0f);
                    default:
                        return Float.valueOf(DisplayMetrics.DENSITY_DEVICE_STABLE < 480 ? 0.8f : 0.9f);
                }
            }
        });
        final int i2 = 1;
        minScaleRatio$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.qs.base.res.util.QSFontUtilsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return Float.valueOf(DisplayMetrics.DENSITY_DEVICE_STABLE / 160.0f);
                    default:
                        return Float.valueOf(DisplayMetrics.DENSITY_DEVICE_STABLE < 480 ? 0.8f : 0.9f);
                }
            }
        });
    }

    public static final float getMinScaleRatio() {
        return ((Number) minScaleRatio$delegate.getValue()).floatValue();
    }

    public static final float getStableDensityScale() {
        return ((Number) stableDensityScale$delegate.getValue()).floatValue();
    }

    public static final float lockDpiToPx(Resources resources, int i, float f, float f2) {
        float stableDensityScale = f / getStableDensityScale();
        float fCoerceIn = RangesKt___RangesKt.coerceIn(stableDensityScale * f2, getMinScaleRatio(), 1.15f) * (resources.getDimension(i) / stableDensityScale);
        LogUtil.i$default(LogUtil.TAG_QS, "shuxing", Protection$$ExternalSyntheticOutline0.m(fCoerceIn, "lockDpiToPx="), null, 8);
        return fCoerceIn;
    }
}
