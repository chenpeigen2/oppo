package com.oplus.systemui.volume;

import android.content.Intent;
import android.view.View;
import com.android.systemui.volume.Events;
import com.oplus.systemui.volume.OplusVolumeDialogImpl;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.Util;
import java.time.LocalDate;
import java.time.LocalTime;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusVolumeDialogImpl$$ExternalSyntheticLambda12 implements View.OnClickListener {
    public /* synthetic */ OplusVolumeDialogImpl f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OplusVolumeDialogImpl oplusVolumeDialogImpl = this.f$0;
        OplusVolumeDialogImpl.H h = oplusVolumeDialogImpl.mHandler;
        OplusVolumeDialogImpl.AnonymousClass1 anonymousClass1 = oplusVolumeDialogImpl.mLaunchSoundSettingsAfterDismissDelay;
        boolean z = oplusVolumeDialogImpl.mExpanded && oplusVolumeDialogImpl.mContext.getResources().getConfiguration().orientation == 2;
        oplusVolumeDialogImpl.dismissH$1(5);
        Events.writeEvent(8, new Object[0]);
        if (Util.isActivityAtTop(oplusVolumeDialogImpl.mSoundSettingsActivity)) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "top activity name: " + Util.getCurrentTopActivityNameInActivityStack());
            }
            oplusVolumeDialogImpl.mPendingLandscapeExpandedSettingsLaunch = false;
            h.removeCallbacks(anonymousClass1);
            return;
        }
        if (z) {
            oplusVolumeDialogImpl.mPendingLandscapeExpandedSettingsLaunch = true;
            h.removeCallbacks(anonymousClass1);
            h.postDelayed(anonymousClass1, 200L);
        } else {
            oplusVolumeDialogImpl.mPendingLandscapeExpandedSettingsLaunch = false;
            h.removeCallbacks(anonymousClass1);
            oplusVolumeDialogImpl.mactivityStarter.startActivity(new Intent("android.settings.SOUND_SETTINGS"), true);
        }
        if (oplusVolumeDialogImpl.mSettingsButtonClickTime.isEmpty()) {
            oplusVolumeDialogImpl.mSettingsButtonClickTime = LocalDate.now().toString();
        }
        oplusVolumeDialogImpl.mSettingsButtonClickTime += ";" + LocalTime.now().getHour();
        oplusVolumeDialogImpl.mSettingsButtonClickCount++;
    }
}
