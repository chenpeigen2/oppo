package com.android.systemui.dreams;

import android.os.Handler;
import android.util.MathUtils;
import com.android.systemui.doze.util.BurnInHelperKt;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamOverlayContainerViewController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DreamOverlayContainerViewController f$0;

    @Override // java.lang.Runnable
    public final void run() {
        DreamOverlayContainerViewController dreamOverlayContainerViewController = this.f$0;
        long jCurrentTimeMillis = System.currentTimeMillis() - dreamOverlayContainerViewController.mJitterStartTimeMillis;
        long j = dreamOverlayContainerViewController.mMillisUntilFullJitter;
        int iRound = dreamOverlayContainerViewController.mMaxBurnInOffset;
        if (jCurrentTimeMillis < j) {
            iRound = Math.round(MathUtils.lerp(0.0f, iRound, jCurrentTimeMillis / j));
        }
        int i = iRound / 2;
        int burnInOffset = BurnInHelperKt.getBurnInOffset(iRound, true) - i;
        int burnInOffset2 = BurnInHelperKt.getBurnInOffset(iRound, false) - i;
        ((DreamOverlayContainerView) dreamOverlayContainerViewController.mView).setTranslationX(burnInOffset);
        ((DreamOverlayContainerView) dreamOverlayContainerViewController.mView).setTranslationY(burnInOffset2);
        Handler handler = dreamOverlayContainerViewController.mHandler;
        DreamOverlayContainerViewController$$ExternalSyntheticLambda0 dreamOverlayContainerViewController$$ExternalSyntheticLambda0 = new DreamOverlayContainerViewController$$ExternalSyntheticLambda0();
        dreamOverlayContainerViewController$$ExternalSyntheticLambda0.f$0 = dreamOverlayContainerViewController;
        VarHandle.storeStoreFence();
        handler.postDelayed(dreamOverlayContainerViewController$$ExternalSyntheticLambda0, dreamOverlayContainerViewController.mBurnInProtectionUpdateInterval);
    }
}
