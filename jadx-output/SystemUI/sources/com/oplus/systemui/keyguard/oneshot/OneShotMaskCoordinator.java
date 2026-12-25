package com.oplus.systemui.keyguard.oneshot;

import android.content.Context;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OneShotMaskCoordinator {
    private final Context context;
    public volatile boolean isClockTimeViewInSc;
    private Function1 surfaceMaskAlphaApplier;

    public OneShotMaskCoordinator(Context context) {
        this.context = context;
    }

    public final boolean isSetBackgroundScMask() {
        return this.isClockTimeViewInSc && AodData.getInstance(this.context).isPanoramicAod();
    }

    public final void registerSurfaceMaskAlphaApplier(Function1 function1) {
        this.surfaceMaskAlphaApplier = function1;
    }

    public final void setClockBackGroundMaskAlpha(float f) {
        Function1 function1;
        if (!isSetBackgroundScMask() || (function1 = this.surfaceMaskAlphaApplier) == null) {
            return;
        }
        function1.invoke(Float.valueOf(f));
    }
}
