package com.oplus.systemui.subdisplay.aod.fullscreen;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodSubFullscreenPolicy$mAodDisplayStateListener$1 implements OplusOSAodManager.IAodDisplayStateChange {
    public /* synthetic */ AodSubFullscreenPolicy this$0;

    @Override // com.oplus.systemui.aod.utils.OplusOSAodManager.IAodDisplayStateChange
    public final void onEnergySavingNotifyHide() {
    }

    @Override // com.oplus.systemui.aod.utils.OplusOSAodManager.IAodDisplayStateChange
    public final void onNearStateChange(int i) {
        AodSubFullscreenPolicy aodSubFullscreenPolicy = this.this$0;
        LogUtil.i$default(LogUtil.TAG_AOD, "AodSubFullscreenPolicy", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onNearStateChange: "), null, 8);
        if (i == 0) {
            AodSubFullscreenPolicy.access$hideAod(aodSubFullscreenPolicy);
        } else if (i == 1) {
            AodSubFullscreenPolicy.access$showAod(aodSubFullscreenPolicy);
        } else {
            if (i != 4) {
                return;
            }
            AodSubFullscreenPolicy.access$showAod(aodSubFullscreenPolicy);
        }
    }

    @Override // com.oplus.systemui.aod.utils.OplusOSAodManager.IAodDisplayStateChange
    public final void onOrientationUpsideDown(int i) {
    }
}
