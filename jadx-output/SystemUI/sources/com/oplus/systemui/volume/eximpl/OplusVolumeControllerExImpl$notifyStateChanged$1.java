package com.oplus.systemui.volume.eximpl;

import android.util.Log;
import com.android.systemui.plugins.VolumeDialogController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumeControllerExImpl$notifyStateChanged$1 implements Runnable {
    public /* synthetic */ OplusVolumeControllerExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "OplusVolumeControllerExImpl-->updateHeadsetPlug notifyStateChanged");
        }
        VolumeDialogController.Callbacks callbacks = this.this$0.mVolumeDialogControllerImpl.getCallbacks();
        if (callbacks != null) {
            callbacks.onStateChanged(this.this$0.mState);
        }
    }
}
