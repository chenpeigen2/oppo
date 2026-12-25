package com.android.systemui.media.taptotransfer.receiver;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaTttReceiverLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int int1;
        String str1;
        String str;
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                int1 = logMessage.getInt1();
                str1 = logMessage.getStr1();
                str = " is started, animation type=";
                break;
            default:
                int1 = logMessage.getInt1();
                str1 = logMessage.getStr1();
                str = " is ended, animation type=";
                break;
        }
        return KeyguardLogger$$ExternalSyntheticOutline0.m("ripple animation for view with id=", int1, str, str1);
    }
}
