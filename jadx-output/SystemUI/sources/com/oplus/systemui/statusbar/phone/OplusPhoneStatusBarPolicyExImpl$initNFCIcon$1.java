package com.oplus.systemui.statusbar.phone;

import android.os.Handler;
import android.util.Log;
import com.oplus.systemui.statusbar.phone.OplusPhoneStatusBarPolicyExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPhoneStatusBarPolicyExImpl$initNFCIcon$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusPhoneStatusBarPolicyExImpl this$0;

    public /* synthetic */ OplusPhoneStatusBarPolicyExImpl$initNFCIcon$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                boolean nfcEnable = this.this$0.getNfcEnable();
                int i = 1;
                AtomicInteger atomicInteger = this.this$0.mNfcstate;
                if (nfcEnable) {
                    atomicInteger.set(3);
                } else {
                    atomicInteger.set(1);
                }
                Handler handler = this.this$0.handler;
                OplusPhoneStatusBarPolicyExImpl oplusPhoneStatusBarPolicyExImpl = this.this$0;
                OplusPhoneStatusBarPolicyExImpl.RunnableC22751 runnableC22751 = new OplusPhoneStatusBarPolicyExImpl.RunnableC22751(i);
                runnableC22751.this$0 = oplusPhoneStatusBarPolicyExImpl;
                runnableC22751.$emergencyOnly = nfcEnable;
                VarHandle.storeStoreFence();
                handler.post(runnableC22751);
                break;
            case 1:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    Log.d("SystemUi--Statusbar", "OplusPhoneStatusBarPolicyEx-->bluetoothProfile, onServiceDisconnected: ");
                }
                this.this$0.bluetoothHeadset = null;
                break;
            default:
                OplusPhoneStatusBarPolicyExImpl.access$initNFCIcon(this.this$0);
                break;
        }
    }
}
