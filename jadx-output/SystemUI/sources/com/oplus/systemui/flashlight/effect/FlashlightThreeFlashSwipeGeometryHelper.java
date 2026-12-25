package com.oplus.systemui.flashlight.effect;

import android.content.Context;
import com.oplus.systemui.qs.detail.flashlight.FlashlightSwipeGeometryHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlashlightThreeFlashSwipeGeometryHelper extends FlashlightSwipeGeometryHelper {
    public static final Companion Companion = new Companion();
    public volatile boolean effectScaleEnabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.FlashlightSwipeGeometryHelper
    public float resolveEffectScaleFactor(Context context, float f) {
        if (this.effectScaleEnabled) {
            return context.getResources().getConfiguration().orientation == 2 ? 0.7f : 0.85f;
        }
        return 1.0f;
    }
}
