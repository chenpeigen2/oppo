package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity;

import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSelectAppActivity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLSelectAppActivity$initViewpager$1$1 extends ViewPager2.OnPageChangeCallback {
    public /* synthetic */ COUISegmentButtonLayout $segmentButton;
    public /* synthetic */ FpQLSelectAppActivity this$0;

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        FpQLSelectAppActivity.Companion companion = FpQLSelectAppActivity.Companion;
        COUISegmentButtonLayout cOUISegmentButtonLayout = this.$segmentButton;
        if (cOUISegmentButtonLayout == null || i < 0 || i >= cOUISegmentButtonLayout.mButtons.size() || i == cOUISegmentButtonLayout.mSelectedPosition) {
            return;
        }
        cOUISegmentButtonLayout.selectSegmentAt(i);
    }
}
