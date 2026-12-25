package com.oplus.systemui.panelanimation.platformblur;

import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PlatformBlurManagerImpl$blurTimeOut$1 implements Runnable {
    public /* synthetic */ PlatformBlurManagerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.this$0.getStatusBarStateController().getState() != 0) {
            LogUtil.i$default(LogUtil.TAG_COMMON, "PlatformBlurManagerImpl", "state is not shade", null, 8);
            return;
        }
        this.this$0.timeoutNeedPauseBlur = true;
        LogUtil.i$default(LogUtil.TAG_COMMON, "PlatformBlurManagerImpl", "blurTimeOut run", null, 8);
        this.this$0.updatePlatformBlurState("blur timeout");
    }
}
