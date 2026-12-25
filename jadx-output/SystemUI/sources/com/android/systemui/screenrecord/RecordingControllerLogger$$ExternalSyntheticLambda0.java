package com.android.systemui.screenrecord;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RecordingControllerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean bool1;
        String str;
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                bool1 = logMessage.getBool1();
                str = "Updating state. isRecording=";
                break;
            case 1:
                return "Pending intent was cancelled";
            case 2:
                return "Couldn't stop recording because stop intent was null";
            case 3:
                return "Couldn't stop recording";
            case 4:
                return "Stopping recording";
            case 5:
                return "Couldn't cancel countdown because timer was null";
            case 6:
                return "Record countdown cancelled";
            case 7:
                return "Received update intent with no state";
            case 8:
                return "Sent start intent";
            default:
                bool1 = logMessage.getBool1();
                str = "Update intent has state. isRecording=";
                break;
        }
        return KeyguardLogger$$ExternalSyntheticOutline0.m(str, bool1);
    }
}
