package com.oplus.systemui.keyguard.smartlock;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.smartlock.ISmartLockInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSmartlockController$mConnection$1 implements ServiceConnection {
    public /* synthetic */ OplusSmartlockController this$0;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.this$0.mSmartlockService = ISmartLockInterface.Stub.asInterface(iBinder);
        KgdLogUtil.i("OplusSmartlockController", "onServiceConnected.");
        try {
            ISmartLockInterface iSmartLockInterface = this.this$0.mSmartlockService;
            if (iSmartLockInterface != null) {
                iSmartLockInterface.register(this.this$0.mSmartLockCallback);
            }
        } catch (Exception e) {
            KgdLogUtil.w("OplusSmartlockController", "onServiceConnected Exception = " + e.getMessage());
        }
        this.this$0.checkSmartLockActiveState();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.this$0.mSmartlockService = null;
        this.this$0.requestTrustAgent(OplusSmartlockController.CMD_REVOKE_TRUST);
        KgdLogUtil.i("OplusSmartlockController", "onServiceDisconnected.");
    }
}
