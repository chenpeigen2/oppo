package com.android.systemui.volume.shared;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class VolumeLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("Volume map update: map=", logMessage.getStr1());
            case 1:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Audio sharing state update: state=", logMessage.getBool1());
            case 2:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Set device volume: volume=");
            case 3:
                return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(logMessage.getStr1(), ", fail to check audio sharing availability: e=", logMessage.getStr2());
            case 4:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Secondary group id in audio sharing update: groupId=");
            case 5:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Volume update received: stream=", logMessage.getStr1(), " volume=", logMessage.getInt1());
            default:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Set volume: stream=", logMessage.getStr1(), " volume=", logMessage.getInt1());
        }
    }
}
