package com.oplus.systemui.qs.utils;

import android.content.Context;
import com.oplus.keyguard.utils.KeyguardUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSDisplayModeUtils {
    public static final OplusQSDisplayModeUtils INSTANCE = new OplusQSDisplayModeUtils();

    public static final float getScaleAmount(Context context) {
        int initialDisplayDensity = KeyguardUtils.Companion.getInitialDisplayDensity();
        if (initialDisplayDensity == 0) {
            return 1.0f;
        }
        return (context.getResources().getDisplayMetrics().densityDpi * 1.0f) / initialDisplayDensity;
    }

    public static final boolean isBigDisplayMode(Context context) {
        return KeyguardUtils.Companion.getInitialDisplayDensity() < context.getResources().getDisplayMetrics().densityDpi;
    }

    public static final boolean isSmallDisplayMode(Context context) {
        return KeyguardUtils.Companion.getInitialDisplayDensity() > context.getResources().getDisplayMetrics().densityDpi;
    }

    public static final boolean isStandardDisplayMode(Context context) {
        return KeyguardUtils.Companion.getInitialDisplayDensity() == context.getResources().getDisplayMetrics().densityDpi;
    }
}
