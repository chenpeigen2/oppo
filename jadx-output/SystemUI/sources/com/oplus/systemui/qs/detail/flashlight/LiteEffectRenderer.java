package com.oplus.systemui.qs.detail.flashlight;

import android.view.View;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LiteEffectRenderer implements FlashlightEffectRenderer {
    private final OplusFlashlightDashedArcView dashedArcView;
    private final OplusFlashlightFullEffectView fullEffectView;
    private final View iconAnchorView;
    private final OplusFlashlightLiteEffectView liteEffectView;

    public LiteEffectRenderer(OplusFlashlightLiteEffectView oplusFlashlightLiteEffectView, OplusFlashlightFullEffectView oplusFlashlightFullEffectView, OplusFlashlightDashedArcView oplusFlashlightDashedArcView, View view) {
        this.liteEffectView = oplusFlashlightLiteEffectView;
        this.fullEffectView = oplusFlashlightFullEffectView;
        this.dashedArcView = oplusFlashlightDashedArcView;
        this.iconAnchorView = view;
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.FlashlightEffectRenderer
    public final void attach() {
        OplusFlashlightLiteEffectView oplusFlashlightLiteEffectView = this.liteEffectView;
        if (oplusFlashlightLiteEffectView != null) {
            oplusFlashlightLiteEffectView.setIconAnchorView(this.iconAnchorView);
        }
        OplusFlashlightLiteEffectView oplusFlashlightLiteEffectView2 = this.liteEffectView;
        if (oplusFlashlightLiteEffectView2 != null) {
            oplusFlashlightLiteEffectView2.attach();
        }
        OplusFlashlightFullEffectView oplusFlashlightFullEffectView = this.fullEffectView;
        if (oplusFlashlightFullEffectView != null) {
            oplusFlashlightFullEffectView.bindDashedArcView(this.dashedArcView);
        }
        OplusFlashlightFullEffectView oplusFlashlightFullEffectView2 = this.fullEffectView;
        if (oplusFlashlightFullEffectView2 != null) {
            oplusFlashlightFullEffectView2.setIconAnchorView(this.iconAnchorView);
        }
        OplusFlashlightFullEffectView oplusFlashlightFullEffectView3 = this.fullEffectView;
        if (oplusFlashlightFullEffectView3 != null) {
            oplusFlashlightFullEffectView3.start();
            oplusFlashlightFullEffectView3.updateParameter("uFlashEnable", Float.valueOf(0.0f));
        }
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.FlashlightEffectRenderer
    public final void release() {
        OplusFlashlightLiteEffectView oplusFlashlightLiteEffectView = this.liteEffectView;
        if (oplusFlashlightLiteEffectView != null) {
            oplusFlashlightLiteEffectView.setIconAnchorView(null);
        }
        OplusFlashlightLiteEffectView oplusFlashlightLiteEffectView2 = this.liteEffectView;
        if (oplusFlashlightLiteEffectView2 != null) {
            oplusFlashlightLiteEffectView2.release();
        }
        OplusFlashlightFullEffectView oplusFlashlightFullEffectView = this.fullEffectView;
        if (oplusFlashlightFullEffectView != null) {
            oplusFlashlightFullEffectView.release();
        }
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.FlashlightEffectRenderer
    public final void updateProgress(float f, float f2) {
        OplusFlashlightLiteEffectView oplusFlashlightLiteEffectView = this.liteEffectView;
        if (oplusFlashlightLiteEffectView != null) {
            oplusFlashlightLiteEffectView.lastHorizontalProgress = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
            oplusFlashlightLiteEffectView.lastVerticalProgress = RangesKt___RangesKt.coerceIn(f2, 0.0f, 1.0f);
            oplusFlashlightLiteEffectView.applyScaleAndAlpha();
        }
        OplusFlashlightFullEffectView oplusFlashlightFullEffectView = this.fullEffectView;
        if (oplusFlashlightFullEffectView != null) {
            oplusFlashlightFullEffectView.updateEffectProgress(f, f2);
        }
    }
}
