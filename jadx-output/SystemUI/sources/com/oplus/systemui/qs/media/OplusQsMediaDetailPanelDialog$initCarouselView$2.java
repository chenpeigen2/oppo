package com.oplus.systemui.qs.media;

import android.content.res.Resources;
import androidx.viewpager2.widget.ViewPager2;
import com.oplus.systemui.qs.base.widget.OplusQSPageIndicator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQsMediaDetailPanelDialog$initCarouselView$2 extends ViewPager2.OnPageChangeCallback {
    public /* synthetic */ OplusQsMediaDetailPanelDialog this$0;

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i) throws Resources.NotFoundException {
        OplusQsMediaDetailPanelDialog oplusQsMediaDetailPanelDialog = this.this$0;
        OplusQSPageIndicator oplusQSPageIndicator = oplusQsMediaDetailPanelDialog.mediaPageIndicator;
        if (oplusQSPageIndicator == null) {
            oplusQSPageIndicator = null;
        }
        oplusQSPageIndicator.getClass();
        if (i == 0) {
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = oplusQsMediaDetailPanelDialog.adapter;
            (oplusMediaViewPagerAdapter != null ? oplusMediaViewPagerAdapter : null).setViewPagerScrolling(false);
            OplusQsMediaDetailPanelDialog.access$refreshCarouselClipOnScroll(oplusQsMediaDetailPanelDialog);
        } else if (i == 1) {
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter2 = oplusQsMediaDetailPanelDialog.adapter;
            (oplusMediaViewPagerAdapter2 != null ? oplusMediaViewPagerAdapter2 : null).setViewPagerScrolling(true);
            OplusQsMediaDetailPanelDialog.access$finishLaunchAnimationOnViewPagerDrag(oplusQsMediaDetailPanelDialog);
        } else {
            if (i != 2) {
                return;
            }
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter3 = oplusQsMediaDetailPanelDialog.adapter;
            (oplusMediaViewPagerAdapter3 != null ? oplusMediaViewPagerAdapter3 : null).setViewPagerScrolling(true);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
        OplusQsMediaDetailPanelDialog oplusQsMediaDetailPanelDialog = this.this$0;
        oplusQsMediaDetailPanelDialog.pageScrollPosition = i;
        oplusQsMediaDetailPanelDialog.pageScrollOffset = f;
        oplusQsMediaDetailPanelDialog.positionOffsetPixels = i2;
        OplusQSPageIndicator oplusQSPageIndicator = oplusQsMediaDetailPanelDialog.mediaPageIndicator;
        if (oplusQSPageIndicator == null) {
            oplusQSPageIndicator = null;
        }
        oplusQSPageIndicator.setCurrentPosition(f, i);
        if (f > 0.0f) {
            OplusQsMediaDetailPanelDialog.access$refreshCarouselClipOnScroll(oplusQsMediaDetailPanelDialog);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        OplusQsMediaDetailPanelDialog oplusQsMediaDetailPanelDialog = this.this$0;
        oplusQsMediaDetailPanelDialog.mCurrentPosition = i;
        OplusQSPageIndicator oplusQSPageIndicator = oplusQsMediaDetailPanelDialog.mediaPageIndicator;
        if (oplusQSPageIndicator == null) {
            oplusQSPageIndicator = null;
        }
        oplusQSPageIndicator.mModel.mAccessCurrentIndex = i;
    }
}
