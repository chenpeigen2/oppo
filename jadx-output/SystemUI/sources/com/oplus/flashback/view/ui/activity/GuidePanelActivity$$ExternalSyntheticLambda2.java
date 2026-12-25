package com.oplus.flashback.view.ui.activity;

import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.indicator.COUIPageIndicator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GuidePanelActivity$$ExternalSyntheticLambda2 implements COUIPageIndicator.OnIndicatorDotClickListener {
    public /* synthetic */ GuidePanelActivity f$0;

    @Override // com.coui.appcompat.indicator.COUIPageIndicator.OnIndicatorDotClickListener
    public final void onClick(int i) {
        ViewPager2 viewPager2 = this.f$0.guide_content_container;
        if (viewPager2 == null) {
            viewPager2 = null;
        }
        viewPager2.setCurrentItem(i);
    }
}
