package com.oplus.systemui.qs.detail.flashlight;

import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.flashlight.effect.FlashlightEffectAnchorHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FullFlashlightEffectHost extends BaseFlashlightEffectHost {
    @Override // com.oplus.systemui.qs.detail.flashlight.BaseFlashlightEffectHost
    public FlashlightEffectRenderer createRenderer(View view) {
        return new FullEffectRenderer((OplusFlashlightFullEffectView) view.findViewById(R.id.qs_flashlight_full_effect), (OplusFlashlightDashedArcView) view.findViewById(R.id.qs_flashlight_dashed_arc), FlashlightEffectAnchorHelper.INSTANCE.resolveIconAnchor(view));
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.BaseFlashlightEffectHost
    public void prepareRoot(View view) {
        OplusFlashlightLiteEffectView oplusFlashlightLiteEffectView = (OplusFlashlightLiteEffectView) view.findViewById(R.id.qs_flashlight_lite_effect);
        if (oplusFlashlightLiteEffectView != null) {
            oplusFlashlightLiteEffectView.setVisibility(8);
        }
        OplusFlashlightDashedArcView oplusFlashlightDashedArcView = (OplusFlashlightDashedArcView) view.findViewById(R.id.qs_flashlight_dashed_arc);
        if (oplusFlashlightDashedArcView != null) {
            oplusFlashlightDashedArcView.setVisibility(0);
        }
        OplusFlashlightFullEffectView oplusFlashlightFullEffectView = (OplusFlashlightFullEffectView) view.findViewById(R.id.qs_flashlight_full_effect);
        if (oplusFlashlightFullEffectView != null) {
            oplusFlashlightFullEffectView.setVisibility(0);
        }
    }
}
