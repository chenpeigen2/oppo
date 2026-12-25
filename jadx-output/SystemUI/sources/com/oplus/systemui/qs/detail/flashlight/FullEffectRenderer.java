package com.oplus.systemui.qs.detail.flashlight;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FullEffectRenderer implements FlashlightEffectRenderer {
    private final OplusFlashlightDashedArcView dashedArcView;
    private final OplusFlashlightFullEffectView effectView;
    private final View iconAnchorView;

    public FullEffectRenderer(OplusFlashlightFullEffectView oplusFlashlightFullEffectView, OplusFlashlightDashedArcView oplusFlashlightDashedArcView, View view) {
        this.effectView = oplusFlashlightFullEffectView;
        this.dashedArcView = oplusFlashlightDashedArcView;
        this.iconAnchorView = view;
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.FlashlightEffectRenderer
    public final void attach() {
        OplusFlashlightFullEffectView oplusFlashlightFullEffectView = this.effectView;
        if (oplusFlashlightFullEffectView != null) {
            oplusFlashlightFullEffectView.bindDashedArcView(this.dashedArcView);
        }
        OplusFlashlightFullEffectView oplusFlashlightFullEffectView2 = this.effectView;
        if (oplusFlashlightFullEffectView2 != null) {
            oplusFlashlightFullEffectView2.setIconAnchorView(this.iconAnchorView);
        }
        OplusFlashlightFullEffectView oplusFlashlightFullEffectView3 = this.effectView;
        if (oplusFlashlightFullEffectView3 != null) {
            oplusFlashlightFullEffectView3.start();
        }
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.FlashlightEffectRenderer
    public final void release() {
        OplusFlashlightFullEffectView oplusFlashlightFullEffectView = this.effectView;
        if (oplusFlashlightFullEffectView != null) {
            oplusFlashlightFullEffectView.release();
        }
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.FlashlightEffectRenderer
    public final void updateProgress(float f, float f2) {
        OplusFlashlightFullEffectView oplusFlashlightFullEffectView = this.effectView;
        if (oplusFlashlightFullEffectView != null) {
            oplusFlashlightFullEffectView.updateEffectProgress(f, f2);
        }
    }
}
