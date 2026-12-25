package com.coui.appcompat.card;

import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.indicator.COUIPageIndicator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUICardInstructionPreference$setPagerCallback$1 extends ViewPager2.OnPageChangeCallback {
    public /* synthetic */ COUIPageIndicator $indicator;
    public /* synthetic */ COUICardInstructionPreference this$0;

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
        this.$indicator.setCurrentPosition(f, i);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        this.$indicator.mModel.mAccessCurrentIndex = i;
        this.this$0.lastPagerItem = i;
    }
}
