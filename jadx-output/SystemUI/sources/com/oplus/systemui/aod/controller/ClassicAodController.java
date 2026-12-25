package com.oplus.systemui.aod.controller;

import android.content.Context;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout;
import com.oplus.systemui.aod.aodclock.off.AodUpdateManager;
import com.oplus.systemui.aod.aodclock.off.BaseRootLayout;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.controller.BaseAodController;
import com.oplus.systemui.aod.receiver.AodUpdateReceiver;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ClassicAodController extends BaseAodClockLayoutController {
    public ClassicAodController(Context context) {
        super(context);
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final boolean needUpdateClock() {
        if (super.needUpdateClock()) {
            if (!getAodData().mAodOptionsMgr.isCurrentAodSwitchEnable()) {
                String tag = getTAG();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->needUpdateClock: no need to update aodbecause aod is closed", "SystemUi--Aod");
                }
                AodClockLayout aodClockLayout = getAodClockLayout();
                if (aodClockLayout != null) {
                    aodClockLayout.hideClock(105);
                    return false;
                }
            } else {
                if (getAodData().mAodOptionsMgr.isCurrentAodEnableTimeOpen() && !CommonUtils.checkInDuration(getContext())) {
                    AodUpdateManager.getInstance(getContext()).setWakeupAlarm();
                    AodClockLayout aodClockLayout2 = getAodClockLayout();
                    if (aodClockLayout2 != null) {
                        aodClockLayout2.hideClock(11);
                    }
                    AodClockLayout aodClockLayout3 = getAodClockLayout();
                    if (aodClockLayout3 != null) {
                        aodClockLayout3.mFirstShowFromSleep = true;
                    }
                    getAodSensorManager().unRegisterSensor();
                    BaseAodController.AodControllerUpdateReceiver updateReceiver = getUpdateReceiver();
                    if (updateReceiver != null) {
                        AodUpdateReceiver.getInstance().removeListener(updateReceiver);
                    }
                    LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "needUpdateClock: exceed aod time range!, no need to update aodclock", null, 8);
                    return false;
                }
                if (AodUpdateManager.getInstance(getContext()).isDisplayModeAllowUpdateClock()) {
                    return true;
                }
                LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "needUpdateClock: display mode not allow update, no need to update aodclock", null, 8);
                AodClockLayout aodClockLayout4 = getAodClockLayout();
                if (aodClockLayout4 != null) {
                    aodClockLayout4.hideClock(12);
                }
            }
        }
        return false;
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodClockLayoutController, com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.common.IDreamPolicy
    public final void shouldHideRootLayoutOrNot(boolean z) {
        BaseRootLayout rootLayout = getRootLayout();
        if (rootLayout != null) {
            rootLayout.hideAllViewOrNot(z);
        } else {
            LogUtil.e$default(LogUtil.TAG_AOD, getTAG(), "shouldHideRootLayoutOrNot rootLayout is null", null, 8);
        }
    }
}
