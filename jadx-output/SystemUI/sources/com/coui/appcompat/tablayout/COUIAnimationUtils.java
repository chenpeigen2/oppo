package com.coui.appcompat.tablayout;

import android.view.animation.DecelerateInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.coui.appcompat.animation.COUILinearInterpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class COUIAnimationUtils {
    public static final FastOutSlowInInterpolator FAST_OUT_SLOW_IN_INTERPOLATOR;

    static {
        new COUILinearInterpolator();
        FAST_OUT_SLOW_IN_INTERPOLATOR = new FastOutSlowInInterpolator();
        new DecelerateInterpolator();
    }
}
