package com.oplus.systemui.statusbar.pipeline.battery.ui.binder;

import android.animation.Animator;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BatteryViewBinder$startCoordinateTransition$lambda$6$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public /* synthetic */ View $changedView$inlined;
    public /* synthetic */ ViewGroup $container$inlined;
    public /* synthetic */ String $moduleTag$inlined;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int iIndexOfChild = this.$container$inlined.indexOfChild(this.$changedView$inlined) - 1;
        View childAt = iIndexOfChild >= 0 ? this.$container$inlined.getChildAt(iIndexOfChild) : null;
        this.$changedView$inlined.setTag(R.id.tag_status_bar_system_icons_coordinate_transition, null);
        BatteryViewBinder batteryViewBinder = BatteryViewBinder.INSTANCE;
        ViewGroup viewGroup = this.$container$inlined;
        BatteryViewBinder.access$updateChildrenPosition(batteryViewBinder, viewGroup, this.$changedView$inlined, viewGroup.isLayoutRtl());
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            String str = this.$moduleTag$inlined;
            int width = this.$container$inlined.getWidth();
            int measuredWidth = this.$container$inlined.getMeasuredWidth();
            View view = this.$changedView$inlined;
            Log.d("SystemUi--Statusbar", "BatteryViewBinder-->".concat(str + " coordinateTransition end! container.widhth: " + width + ", measuredWidth:" + measuredWidth + "; " + view + " " + view.getLeft() + " " + this.$changedView$inlined.getRight() + " " + (childAt != null ? Integer.valueOf(childAt.getLeft()) : null) + " " + (childAt != null ? Integer.valueOf(childAt.getRight()) : null)));
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
