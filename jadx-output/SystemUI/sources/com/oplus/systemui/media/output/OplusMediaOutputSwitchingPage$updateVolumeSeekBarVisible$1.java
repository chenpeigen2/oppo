package com.oplus.systemui.media.output;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputSwitchingPage$updateVolumeSeekBarVisible$1 implements Runnable {
    public /* synthetic */ boolean $isVisible;
    public /* synthetic */ OplusMediaOutputSwitchingPage this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage = this.this$0;
        boolean z = this.$isVisible;
        oplusMediaOutputSwitchingPage.isVisibleVolumeSeekBar = z;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("updateVolumeSeekBarVisible: isVisible:", "OplusMediaOutputSwitchingPage-->", "SystemUi--QuickSettings", z);
        }
        OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage2 = this.this$0;
        oplusMediaOutputSwitchingPage2.updateDevicesListLayout(oplusMediaOutputSwitchingPage2.getAudioSharingInteractor().inAudioSharing());
    }
}
