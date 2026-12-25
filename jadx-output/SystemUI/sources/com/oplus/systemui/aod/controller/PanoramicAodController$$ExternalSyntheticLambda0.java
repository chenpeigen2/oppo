package com.oplus.systemui.aod.controller;

import com.oplus.systemui.aod.anim.OplusAODMaskAnimController;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class PanoramicAodController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PanoramicAodController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PanoramicAodController panoramicAodController = this.f$0;
        if (panoramicAodController.getSmoothTransitionController().isSupportPanoramicAllDay && panoramicAodController.getAodData().mAodOptionsMgr.isCurrentAodEnableTimeOpen() && !CommonUtils.checkInDuration(panoramicAodController.getContext())) {
            LogUtil.i$default(LogUtil.TAG_AOD, panoramicAodController.getTAG(), "updateRootBgColor , set aod mask visible while in duration.", null, 8);
            OplusAODMaskAnimController.Companion.getInstance(panoramicAodController.getContext()).setAodMaskVisibleWhileNotInDuration();
        }
        return Unit.INSTANCE;
    }
}
