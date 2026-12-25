package com.oplus.systemui.media.qsdetail;

import android.content.res.Resources;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.VolumeDialogController;
import com.oplus.systemui.qs.media.VolumeSeekBarViewModel;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusExpMediaOutputAdapter$mVolumeCallback$1 implements VolumeSeekBarViewModel.VolumeControllerCallbackAdapter {
    public /* synthetic */ OplusExpMediaOutputAdapter this$0;

    @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
    public final void onCaptionEnabledStateChanged(Boolean bool, Boolean bool2) {
    }

    @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
    public final void onStateChanged(VolumeDialogController.State state, int i, boolean z) throws Resources.NotFoundException {
        OplusExpMediaOutputAdapter oplusExpMediaOutputAdapter = this.this$0;
        super.onStateChanged(state, i, z);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(state.states.get(i).level, "OplusMediaSwitchingDialog. level:", "OplusExpMediaOutputAdapter-->", "SystemUi--QuickSettings");
        }
        if (i == 3) {
            oplusExpMediaOutputAdapter.setCurrentVolumeLevel(state.states.get(i).level);
            if (state.states.get(i).level == 0) {
                oplusExpMediaOutputAdapter.refresh(false);
            }
        }
    }

    @Override // com.android.systemui.plugins.VolumeDialogController.Callbacks
    public final void onVolumeChangedFromKey() {
    }
}
