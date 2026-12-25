package com.oplus.systemui.aod.display;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusWakeUpController$hideByTimeoutReceiver$1 implements IReceiverListener {
    public /* synthetic */ OplusWakeUpController this$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        if (!this.this$0.motionMoving) {
            KgdLogUtil.i("OplusWakeUpController", "hideByTimeoutReceiver");
            OplusWakeUpController.Companion.getInstance(context).notifyHideCallback();
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusWakeUpController-->still moving");
        }
    }
}
