package com.oplus.systemui.aod.controller;

import android.content.Context;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout;
import com.oplus.systemui.aod.aodclock.off.AodUpdateManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VipAodController extends BaseAodClockLayoutController {
    public VipAodController(Context context) {
        super(context);
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final boolean needUpdateClock() {
        AodClockLayout aodClockLayout;
        if (!super.needUpdateClock()) {
            return false;
        }
        boolean zNeedDisplayAodInSpecialRule = AodUpdateManager.getInstance(getContext()).needDisplayAodInSpecialRule();
        if (!zNeedDisplayAodInSpecialRule && (aodClockLayout = getAodClockLayout()) != null) {
            aodClockLayout.hideClock(15);
        }
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), KeyguardLogger$$ExternalSyntheticOutline0.m("needUpdateClock: display in stealth security mode? ", zNeedDisplayAodInSpecialRule), null, 8);
        return zNeedDisplayAodInSpecialRule;
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodClockLayoutController, com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodClockLayoutController, com.oplus.systemui.aod.utils.OplusOSAodManager.IAodDisplayStateChange
    public final void onEnergySavingNotifyHide() {
    }
}
