package com.oplus.charge.viewmodel;

import android.content.res.Resources;
import com.oplus.charge.view.CircleView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusChargeAnimImpl$delayStopVfxAnimRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusChargeAnimImpl this$0;

    public /* synthetic */ OplusChargeAnimImpl$delayStopVfxAnimRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.notifyWaterWaveStop();
                break;
            case 1:
                CircleView circleView = this.this$0.circleView;
                if (circleView != null) {
                    OplusChargeAnimImpl.access$notifyWaterWaveStart(this.this$0, circleView.getCircleRadius());
                    break;
                }
                break;
            default:
                this.this$0.updateChargeAnimState(4, "time out");
                break;
        }
    }
}
