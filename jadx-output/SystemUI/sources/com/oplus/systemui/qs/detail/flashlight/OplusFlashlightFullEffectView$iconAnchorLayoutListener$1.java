package com.oplus.systemui.qs.detail.flashlight;

import android.view.View;
import com.oplus.systemui.qs.detail.flashlight.OplusFlashlightFullEffectView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusFlashlightFullEffectView$iconAnchorLayoutListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ OplusFlashlightFullEffectView this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        OplusFlashlightFullEffectView oplusFlashlightFullEffectView = this.this$0;
        OplusFlashlightFullEffectView.Companion companion = OplusFlashlightFullEffectView.Companion;
        oplusFlashlightFullEffectView.updateEffectAndArcPosition();
    }
}
