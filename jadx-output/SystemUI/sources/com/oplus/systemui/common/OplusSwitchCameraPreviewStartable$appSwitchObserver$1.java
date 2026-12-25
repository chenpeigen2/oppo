package com.oplus.systemui.common;

import com.oplus.app.OplusAppEnterInfo;
import com.oplus.app.OplusAppExitInfo;
import com.oplus.app.OplusAppSwitchManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSwitchCameraPreviewStartable$appSwitchObserver$1 implements OplusAppSwitchManager.OnAppSwitchObserver {
    public /* synthetic */ OplusSwitchCameraPreviewStartable this$0;

    public final void onActivityEnter(OplusAppEnterInfo oplusAppEnterInfo) {
        LogUtil.i$default(LogUtil.TAG_QS, "OplusSwitchCameraPreviewStartable", "onActivityEnter : Camera", null, 8);
        this.this$0._isCameraActivityTop.setValue(Boolean.TRUE);
    }

    public final void onActivityExit(OplusAppExitInfo oplusAppExitInfo) {
        LogUtil.i$default(LogUtil.TAG_QS, "OplusSwitchCameraPreviewStartable", "onActivityExit : Camera", null, 8);
        this.this$0._isCameraActivityTop.setValue(Boolean.FALSE);
        this.this$0.needSkipUpdateStatus = false;
    }

    public final void onAppEnter(OplusAppEnterInfo oplusAppEnterInfo) {
    }

    public final void onAppExit(OplusAppExitInfo oplusAppExitInfo) {
    }
}
