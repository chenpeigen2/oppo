package com.oplus.systemui.statusbar.phone;

import android.bluetooth.BluetoothProfile;
import android.os.Handler;
import com.oplus.systemui.statusbar.phone.OplusPhoneStatusBarPolicyExImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusPhoneStatusBarPolicyExImpl$bluetoothProfileServiceListener$1 implements BluetoothProfile.ServiceListener {
    public /* synthetic */ OplusPhoneStatusBarPolicyExImpl this$0;

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        Handler handler = this.this$0.bgHandler;
        OplusPhoneStatusBarPolicyExImpl oplusPhoneStatusBarPolicyExImpl = this.this$0;
        OplusPhoneStatusBarPolicyExImpl.RunnableC22741 runnableC22741 = new OplusPhoneStatusBarPolicyExImpl.RunnableC22741(1);
        runnableC22741.this$0 = oplusPhoneStatusBarPolicyExImpl;
        runnableC22741.$intent = bluetoothProfile;
        VarHandle.storeStoreFence();
        handler.post(runnableC22741);
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i) {
        Handler handler = this.this$0.bgHandler;
        OplusPhoneStatusBarPolicyExImpl oplusPhoneStatusBarPolicyExImpl = this.this$0;
        OplusPhoneStatusBarPolicyExImpl$initNFCIcon$1 oplusPhoneStatusBarPolicyExImpl$initNFCIcon$1 = new OplusPhoneStatusBarPolicyExImpl$initNFCIcon$1(1);
        oplusPhoneStatusBarPolicyExImpl$initNFCIcon$1.this$0 = oplusPhoneStatusBarPolicyExImpl;
        VarHandle.storeStoreFence();
        handler.post(oplusPhoneStatusBarPolicyExImpl$initNFCIcon$1);
    }
}
