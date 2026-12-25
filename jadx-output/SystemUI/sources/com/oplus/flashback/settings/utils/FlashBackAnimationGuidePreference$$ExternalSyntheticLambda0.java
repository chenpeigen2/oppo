package com.oplus.flashback.settings.utils;

import android.view.View;
import com.android.systemui.R;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.flashback.utils.LogUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashBackAnimationGuidePreference$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ FlashBackAnimationGuidePreference f$0;

    @Override // java.lang.Runnable
    public final void run() {
        View item;
        FlashBackAnimationGuidePreference flashBackAnimationGuidePreference = this.f$0;
        LogUtils.d("FlashBackAnimationGuidePreference", "playAnimation()");
        FlashBackGuideAdapter flashBackGuideAdapter = flashBackAnimationGuidePreference.mPageAdapter;
        if (flashBackGuideAdapter == null || (item = flashBackGuideAdapter.getItem(0)) == null) {
            return;
        }
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) item.findViewById(R.id.GuidePicture);
        if (effectiveAnimationView.effectiveDrawable.isAnimating()) {
            return;
        }
        effectiveAnimationView.playAnimation();
    }
}
