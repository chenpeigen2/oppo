package com.oplus.flashback.settings.guide;

import com.oplus.flashback.settings.guide.BaseGuideContentView;
import com.oplus.flashback.utils.LogUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BaseGuideContentView$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BaseGuideContentView.AnonymousClass1 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        BaseGuideContentView.AnonymousClass1 anonymousClass1 = this.f$0;
        LogUtils.v("BaseGuideContentView", "postDelayed playAnimation");
        if (BaseGuideContentView.this.mIsAttached && BaseGuideContentView.this.mIsPlaying) {
            BaseGuideContentView.this.mAnim.playAnimation();
        }
    }
}
