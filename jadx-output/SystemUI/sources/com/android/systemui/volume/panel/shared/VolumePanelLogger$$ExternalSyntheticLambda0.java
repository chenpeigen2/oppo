package com.android.systemui.volume.panel.shared;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class VolumePanelLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Set volume: stream=", logMessage.getStr1(), " volume=", logMessage.getInt1());
            case 1:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Volume update received: stream=", logMessage.getStr1(), " volume=", logMessage.getInt1());
            case 2:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Volume update received: token=", logMessage.getStr1(), " volume=", logMessage.getInt1());
            case 3:
                return logMessage.getStr1() + " isAvailable=" + logMessage.getBool1();
            case 4:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Volume update received: audio-sharing volume=");
            case 5:
                return FileProvider$$ExternalSyntheticOutline0.m("Unsupported device setting: ", logMessage.getStr1());
            case 6:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Global state changed: isVisible=", logMessage.getBool1());
            case 7:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Set volume: token=", logMessage.getStr1(), " volume=", logMessage.getInt1());
            case 8:
                return FileProvider$$ExternalSyntheticOutline0.m("State changed: ", logMessage.getStr1());
            default:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Set volume: audio-sharing volume=");
        }
    }
}
