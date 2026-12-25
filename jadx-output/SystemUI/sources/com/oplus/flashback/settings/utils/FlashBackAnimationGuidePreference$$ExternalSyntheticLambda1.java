package com.oplus.flashback.settings.utils;

import com.coui.appcompat.indicator.COUIPageIndicator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashBackAnimationGuidePreference$$ExternalSyntheticLambda1 implements COUIPageIndicator.OnIndicatorDotClickListener {
    public /* synthetic */ FlashBackAnimationGuidePreference f$0;

    @Override // com.coui.appcompat.indicator.COUIPageIndicator.OnIndicatorDotClickListener
    public final void onClick(int i) {
        this.f$0.mViewPager.setCurrentItem(i);
    }
}
