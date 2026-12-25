package com.oplus.systemui.navigationbar.eximpl;

import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.NavigationBarEx;
import com.android.systemui.navigationbar.views.NavigationBar$$ExternalSyntheticLambda8;
import com.android.systemui.shared.navigationbar.RegionSamplingHelper;
import com.oplus.systemui.volume.manager.VolumeAnimStateManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NavigationBarExImpl$addVolumeAnimStateChangeListener$volumeListener$1 implements VolumeAnimStateManager.VolumeAnimStateChangeListener {
    public /* synthetic */ NavigationBarEx.OnVolumeAnimStateChangeListener $listener;

    public final void onVolumeAnimStateChanged(boolean z) {
        RegionSamplingHelper regionSamplingHelper = ((NavigationBar$$ExternalSyntheticLambda8) this.$listener).f$0.mRegionSamplingHelper;
        if (RegionSamplingHelper.IS_INVERT_COLOR_DISABLED) {
            regionSamplingHelper.mNeedRestrainInvertColorWhenAnimation = z;
            regionSamplingHelper.updateSamplingListener();
        } else {
            regionSamplingHelper.getClass();
        }
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("restrainNavigationBarInvertColor mVolumeStateListener, isPlay = ", LogUtil.TAG_NAVBAR, "NavigationBar", z);
        }
    }
}
