package com.oplus.systemui.media.qsdetail;

import android.animation.ValueAnimator;
import com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy mediaDeviceViewHolderLegacy = this.f$0;
        mediaDeviceViewHolderLegacy.mSeekBar.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
