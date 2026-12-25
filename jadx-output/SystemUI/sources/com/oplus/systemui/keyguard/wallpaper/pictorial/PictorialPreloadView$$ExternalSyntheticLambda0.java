package com.oplus.systemui.keyguard.wallpaper.pictorial;

import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PictorialPreloadView$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ PictorialPreloadView f$0;

    @Override // java.lang.Runnable
    public final void run() {
        PictorialPreloadView pictorialPreloadView = this.f$0;
        int i = PictorialPreloadView.$r8$clinit;
        KgdLogUtil.i("PictorialPreloadView", "resetStartedPictorialSlidePage");
        pictorialPreloadView.setStartingPictorialSlidePage(false);
    }
}
