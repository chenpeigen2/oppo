package com.android.keyguard;

import android.util.MathUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BouncerPanelExpansionCalculator {
    public static final BouncerPanelExpansionCalculator INSTANCE = new BouncerPanelExpansionCalculator();

    public static final float aboutToShowBouncerProgress(float f) {
        return MathUtils.constrain((f - 0.9f) / 0.1f, 0.0f, 1.0f);
    }
}
