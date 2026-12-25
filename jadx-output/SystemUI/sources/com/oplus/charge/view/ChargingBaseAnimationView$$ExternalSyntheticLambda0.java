package com.oplus.charge.view;

import android.view.ViewParent;
import com.oplus.charge.util.ChargeLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ChargingBaseAnimationView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ChargingBaseAnimationView f$0;

    public /* synthetic */ ChargingBaseAnimationView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ChargingBaseAnimationView chargingBaseAnimationView = this.f$0;
        switch (i) {
            case 0:
                int i2 = ChargingBaseAnimationView.$r8$clinit;
                ViewParent parent = chargingBaseAnimationView.getParent();
                if (parent instanceof ChargingSiphonAnimLayout) {
                    ChargingSiphonAnimLayout chargingSiphonAnimLayout = (ChargingSiphonAnimLayout) parent;
                    chargingSiphonAnimLayout.mHandler.removeCallbacks(chargingSiphonAnimLayout.mStopAnimationRunnable);
                    chargingSiphonAnimLayout.mStopAnimationRunnable.run();
                    break;
                }
                break;
            default:
                ChargeLogUtil.i(chargingBaseAnimationView.TAG, "force end fade out animation");
                chargingBaseAnimationView.onFadeoutAnimationEnd();
                break;
        }
    }
}
