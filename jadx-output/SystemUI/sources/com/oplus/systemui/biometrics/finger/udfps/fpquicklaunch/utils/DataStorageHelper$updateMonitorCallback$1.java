package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.DataStorageHelper;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DataStorageHelper$updateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ DataStorageHelper this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        DataStorageHelper dataStorageHelper = this.this$0;
        DataStorageHelper.AnonymousClass1 anonymousClass1 = new DataStorageHelper.AnonymousClass1(1);
        anonymousClass1.this$0 = dataStorageHelper;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }
}
