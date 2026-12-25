package com.oplus.flashback.view.ui.activity;

import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.indicator.COUIPageIndicator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GuidePanelActivity$initPager$1$1 extends ViewPager2.OnPageChangeCallback {
    public /* synthetic */ GuidePanelActivity this$0;

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i) {
        COUIPageIndicator cOUIPageIndicator = this.this$0.guide_content_indicator;
        if (cOUIPageIndicator == null) {
            cOUIPageIndicator = null;
        }
        cOUIPageIndicator.getClass();
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
        COUIPageIndicator cOUIPageIndicator = this.this$0.guide_content_indicator;
        if (cOUIPageIndicator == null) {
            cOUIPageIndicator = null;
        }
        cOUIPageIndicator.setCurrentPosition(f, i);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        COUIPageIndicator cOUIPageIndicator = this.this$0.guide_content_indicator;
        if (cOUIPageIndicator == null) {
            cOUIPageIndicator = null;
        }
        cOUIPageIndicator.mModel.mAccessCurrentIndex = i;
    }
}
