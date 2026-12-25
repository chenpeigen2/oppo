package com.oplus.systemui.common;

import android.os.Handler;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplus.systemui.common.OplusSwitchCameraPreviewStartable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSwitchCameraPreviewStartable$keyguardCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusSwitchCameraPreviewStartable this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardGoingAway() {
        if (this.this$0.keyguardUpdateMonitor.mKeyguardGoingAway) {
            this.this$0.needSkipUpdateStatus = true;
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        OplusSwitchCameraPreviewStartable oplusSwitchCameraPreviewStartable = this.this$0;
        oplusSwitchCameraPreviewStartable._keyguardVisible.setValue(Boolean.valueOf(z));
        if (z) {
            return;
        }
        Handler handler = oplusSwitchCameraPreviewStartable.mainHandler;
        OplusSwitchCameraPreviewStartable.AnonymousClass2 anonymousClass2 = new OplusSwitchCameraPreviewStartable.AnonymousClass2(1);
        anonymousClass2.this$0 = oplusSwitchCameraPreviewStartable;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass2);
    }
}
