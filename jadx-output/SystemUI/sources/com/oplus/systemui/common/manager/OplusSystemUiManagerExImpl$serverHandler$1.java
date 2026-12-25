package com.oplus.systemui.common.manager;

import android.os.Handler;
import android.os.Message;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSystemUiManagerExImpl$serverHandler$1 implements Handler.Callback {
    public /* synthetic */ OplusSystemUiManagerExImpl this$0;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            KeyguardService$$ExternalSyntheticOutline0.m(message.what, "receive message that come from client ", "OplusSystemUiManagerExImpl-->", "SystemUi--Statusbar");
        }
        this.this$0.securePaymentRepository.updateDetectionState(message.what);
        return true;
    }
}
