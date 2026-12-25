package com.oplus.systemui.qs.slider.detail.tile.volume;

import com.oplus.systemui.qs.slider.detail.data.EarphoneController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NoiseReductionDetailTile$callback$1 implements EarphoneController.Callback {
    public /* synthetic */ NoiseReductionDetailTile this$0;

    @Override // com.oplus.systemui.qs.slider.detail.data.EarphoneController.Callback
    public final void onActiveDeviceChanged() {
        this.this$0.refreshState(null);
    }

    @Override // com.oplus.systemui.qs.slider.detail.data.EarphoneController.Callback
    public final void onNoiseReductionTypeChanged() {
        this.this$0.refreshState(null);
    }
}
