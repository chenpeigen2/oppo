package com.oplus.systemui.statusbar.notification.stack;

import android.animation.TimeInterpolator;
import android.view.animation.Interpolator;
import com.oplus.systemui.statusbar.interpolator.ViscousFluidInterpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationStackScrollLayoutExtImpl$overScrollerInterpolator$1 implements Interpolator {
    public /* synthetic */ NotificationStackScrollLayoutExtImpl this$0;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        TimeInterpolator timeInterpolator = this.this$0.overScrollerInterpolatorOverride;
        return timeInterpolator != null ? timeInterpolator.getInterpolation(f) : ViscousFluidInterpolator.Companion.getInstance().getInterpolation(f);
    }
}
