package com.oplus.systemui.keyguard.helper;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LauncherMessenger$replyHandler$1 implements Handler.Callback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LauncherMessenger this$0;

    public /* synthetic */ LauncherMessenger$replyHandler$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.$r8$classId) {
            case 0:
                int i = message.what;
                String strConvertMessageToContentString = this.this$0.convertMessageToContentString(i);
                if (strConvertMessageToContentString != null) {
                    KeyguardOneshotControllerDebugger.logFlow(ConstraintSet$$ExternalSyntheticOutline0.m(i, "main receive message: ", strConvertMessageToContentString, "[", "]"), message.getData());
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "LauncherMessenger-->".concat("receiveOneShotMessage main what=" + i + ", message = " + strConvertMessageToContentString));
                }
                LauncherMessenger.OneShotReplyListener oneShotReplyListener = this.this$0.oneShotReplyListener;
                if (oneShotReplyListener != null) {
                    oneShotReplyListener.onReplyReceived(message.what, message.getData());
                    break;
                }
                break;
            default:
                int i2 = message.what;
                String strConvertMessageToContentString2 = this.this$0.convertMessageToContentString(i2);
                if (strConvertMessageToContentString2 != null) {
                    KeyguardOneshotControllerDebugger.logFlow(ConstraintSet$$ExternalSyntheticOutline0.m(i2, "worker receive message: ", strConvertMessageToContentString2, "[", "]"), message.getData());
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "LauncherMessenger-->".concat("receiveOneShotMessage worker what=" + i2 + ", message = " + strConvertMessageToContentString2));
                }
                LauncherMessenger.OneShotReplyListener oneShotReplyListener2 = this.this$0.oneShotReplyListener;
                if (oneShotReplyListener2 != null) {
                    oneShotReplyListener2.onReplyReceived(message.what, message.getData());
                    break;
                }
                break;
        }
        return true;
    }
}
