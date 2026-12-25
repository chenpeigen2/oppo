package com.oplus.systemui.statusbar.pipeline.battery.ui.binder;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BatteryViewBinder$startCoordinateTransition$coordinateTransitionAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ View $changedView;
    public /* synthetic */ ViewGroup $container;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        BatteryViewBinder batteryViewBinder = BatteryViewBinder.INSTANCE;
        ViewGroup viewGroup = this.$container;
        BatteryViewBinder.access$updateChildrenPosition(batteryViewBinder, viewGroup, this.$changedView, viewGroup.isLayoutRtl());
    }
}
