package com.oplus.systemui.keyguard.clockstyle;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardStyleClockControllerImpl$userSwitchReceiver$1 extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("android.intent.extra.user_handle", -10000);
        OplusLockIconView$$ExternalSyntheticOutline0.m(intExtra, "onReceive userId: ", "KeyguardStyleClockController");
        Handler workHandler = KeyguardThreadUtil.Companion.getWorkHandler();
        KeyguardStyleClockControllerImpl.RunnableC20632 runnableC20632 = new KeyguardStyleClockControllerImpl.RunnableC20632(1);
        runnableC20632.this$0 = context;
        runnableC20632.$curUserId = intExtra;
        VarHandle.storeStoreFence();
        workHandler.post(runnableC20632);
    }
}
