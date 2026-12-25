package com.oplus.systemui.qs.media;

import androidx.viewpager2.widget.ViewPager2;
import com.oplus.systemui.qs.base.spotlight.SharedSpotLightEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsMediaCarouselSpotLightLayout$pageScrollCallback$1 extends ViewPager2.OnPageChangeCallback {
    public /* synthetic */ OplusQsMediaCarouselSpotLightLayout this$0;

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
        OplusQsMediaCarouselSpotLightLayout oplusQsMediaCarouselSpotLightLayout = this.this$0;
        if (oplusQsMediaCarouselSpotLightLayout.getWidth() <= 0 || oplusQsMediaCarouselSpotLightLayout.getHeight() <= 0) {
            return;
        }
        SharedSpotLightEffect.updateBounds(oplusQsMediaCarouselSpotLightLayout, oplusQsMediaCarouselSpotLightLayout.getWidth(), oplusQsMediaCarouselSpotLightLayout.getHeight());
    }
}
