package com.oplus.systemui.qs;

import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController;
import com.oplus.systemui.qs.base.widget.QsViewBackgroundKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSTileMediaContainerController$mSuperPowerObserver$1$onChange$1 implements Runnable {
    public /* synthetic */ OplusQSTileMediaContainerController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusQsVolumeSliderController oplusQsVolumeSliderController = this.this$0.mVolumeSliderController;
        if (oplusQsVolumeSliderController != null) {
            OplusQsVolumeSliderController.updateSeekBarColor$default(oplusQsVolumeSliderController, QsViewBackgroundKt.isMixColorSupport(this.this$0.getContext(), GaussBlurUtils.isQSGaussBlurDisabled()), false, null, 6);
        }
    }
}
