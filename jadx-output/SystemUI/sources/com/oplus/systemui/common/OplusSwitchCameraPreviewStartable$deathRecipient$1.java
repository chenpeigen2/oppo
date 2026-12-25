package com.oplus.systemui.common;

import android.os.IBinder;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSwitchCameraPreviewStartable$deathRecipient$1 implements IBinder.DeathRecipient {
    public /* synthetic */ OplusSwitchCameraPreviewStartable this$0;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "OplusSwitchCameraPreviewStartable", "camera binder maybe died, so we should clear now", null, 8);
        this.this$0.cameraBinder = null;
    }
}
