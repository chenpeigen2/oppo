package com.android.systemui.communal.util;

import android.view.IWindowManager;
import android.view.WindowManagerGlobal;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class DensityUtils {
    public static final Companion Companion = new Companion();
    private static final IWindowManager windowManagerService = WindowManagerGlobal.getWindowManagerService();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getAdjustedDp-u2uoSUM, reason: not valid java name */
        public final float m5671getAdjustedDpu2uoSUM(int i) {
            return Dp.m4514constructorimpl(getScalingAdjustment() * Dp.m4514constructorimpl(i));
        }

        public final float getScalingAdjustment() {
            if (DensityUtils.windowManagerService != null) {
                return r2.getInitialDisplayDensity(0) / r2.getBaseDisplayDensity(0);
            }
            return 1.0f;
        }
    }
}
