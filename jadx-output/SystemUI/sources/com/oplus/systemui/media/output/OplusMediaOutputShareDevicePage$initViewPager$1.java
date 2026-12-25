package com.oplus.systemui.media.output;

import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.oplus.systemui.media.output.data.BluetoothWrapper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputShareDevicePage$initViewPager$1 extends ViewPager2.OnPageChangeCallback {
    public /* synthetic */ OplusMediaOutputShareDevicePage this$0;

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i) {
        COUIPageIndicator unused = this.this$0.indicator;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
        COUIPageIndicator cOUIPageIndicator = this.this$0.indicator;
        if (cOUIPageIndicator != null) {
            cOUIPageIndicator.setCurrentPosition(f, i);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        OplusMediaOutputShareDevicePage oplusMediaOutputShareDevicePage = this.this$0;
        oplusMediaOutputShareDevicePage.bluetoothWrapper = (BluetoothWrapper) oplusMediaOutputShareDevicePage.deviceList.get(i);
        COUIPageIndicator cOUIPageIndicator = oplusMediaOutputShareDevicePage.indicator;
        if (cOUIPageIndicator != null) {
            cOUIPageIndicator.mModel.mAccessCurrentIndex = i;
        }
    }
}
