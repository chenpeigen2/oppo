package com.oplus.systemui.notification.framerate;

import android.os.Bundle;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.View;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.dynamicframerate.DynamicFrameRateManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BoostFrameRateManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BoostRefreshRateManagerImpl";
    public final int dynamicFrameRateType = DynamicFrameRateManager.getDynamicFrameRateType();
    private final Bundle bundle = MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0.m("frtc_diff_description", true);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public final void boostFrameRate(View view, boolean z) {
        if (view == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "BoostRefreshRateManagerImpl-->view is null do nothing");
                return;
            }
            return;
        }
        boolean normalDebug = LogUtil.getNormalDebug();
        int i = this.dynamicFrameRateType;
        if (normalDebug && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(view.hashCode(), "BoostRefreshRateManagerImpl-->", "SystemUi--Notification", OplusLockIconView$$ExternalSyntheticOutline0.m("boost = ", i, ", FrameRate = ", ", view.hashCode() = ", z));
        }
        if (i == 1 || i == 2) {
            DynamicFrameRateManager.setFrameRateNoContext(view, (SurfaceControl.Transaction) null, 20301, z ? -1 : -2, this.bundle);
        }
    }
}
