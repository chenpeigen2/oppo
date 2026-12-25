package com.airbnb.lottie.parser;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.L;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.utils.Utils;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class KeyframeParser {
    public static SparseArrayCompat pathInterpolatorCache;
    public static final Interpolator LINEAR_INTERPOLATOR = new LinearInterpolator();
    public static final JsonReader.Options NAMES = JsonReader.Options.of(HangViewsConstants.JSON_ITEM_TOTAL_AMOUNT, "s", "e", HangViewsConstants.JSON_ITEM_OTHER, "i", "h", "to", "ti");
    public static final JsonReader.Options INTERPOLATOR_NAMES = JsonReader.Options.of(SurfaceAnimValueHolder.PROPERTY_X, SurfaceAnimValueHolder.PROPERTY_Y);

    public static Interpolator interpolatorFor(PointF pointF, PointF pointF2) {
        WeakReference weakReference;
        Interpolator pathInterpolator;
        pointF.x = MiscUtils.clamp(pointF.x, -1.0f, 1.0f);
        pointF.y = MiscUtils.clamp(pointF.y, -100.0f, 100.0f);
        pointF2.x = MiscUtils.clamp(pointF2.x, -1.0f, 1.0f);
        float fClamp = MiscUtils.clamp(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fClamp;
        float f = pointF.x;
        float f2 = pointF.y;
        float f3 = pointF2.x;
        Utils.AnonymousClass1 anonymousClass1 = Utils.threadLocalPathMeasure;
        int i = f != 0.0f ? (int) (527.0f * f) : 17;
        if (f2 != 0.0f) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        if (fClamp != 0.0f) {
            i = (int) (i * 31 * fClamp);
        }
        if (L.getDisablePathInterpolatorCache()) {
            weakReference = null;
        } else {
            synchronized (KeyframeParser.class) {
                if (pathInterpolatorCache == null) {
                    pathInterpolatorCache = new SparseArrayCompat(0);
                }
                weakReference = (WeakReference) pathInterpolatorCache.get(i);
            }
        }
        Interpolator interpolator = weakReference != null ? (Interpolator) weakReference.get() : null;
        if (weakReference != null && interpolator != null) {
            return interpolator;
        }
        try {
            pathInterpolator = new PathInterpolator(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e) {
            pathInterpolator = "The Path cannot loop back on itself.".equals(e.getMessage()) ? new PathInterpolator(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        if (!L.getDisablePathInterpolatorCache()) {
            try {
                WeakReference weakReference2 = new WeakReference(pathInterpolator);
                synchronized (KeyframeParser.class) {
                    pathInterpolatorCache.put(i, weakReference2);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return pathInterpolator;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0223  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.airbnb.lottie.value.Keyframe parse(com.airbnb.lottie.parser.moshi.JsonReader r22, com.airbnb.lottie.LottieComposition r23, float r24, com.airbnb.lottie.parser.ValueParser r25, boolean r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.KeyframeParser.parse(com.airbnb.lottie.parser.moshi.JsonReader, com.airbnb.lottie.LottieComposition, float, com.airbnb.lottie.parser.ValueParser, boolean, boolean):com.airbnb.lottie.value.Keyframe");
    }
}
