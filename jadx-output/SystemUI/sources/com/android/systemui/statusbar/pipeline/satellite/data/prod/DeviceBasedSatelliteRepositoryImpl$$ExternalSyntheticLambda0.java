package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "Satellite manager is null";
            case 1:
                return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "Waiting ", " ms before checking for satellite support");
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("Checked for system support. support=", logMessage.getStr1());
            case 3:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onSatelliteModemStateChanged: state=");
            case 4:
                return "registerForCommunicationAccessStateChanged";
            case 5:
                return "unRegisterForCommunicationAccessStateChanged";
            case 6:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onSatelliteCommunicationAccessAllowedStateChanged: ", logMessage.getBool1());
            case 7:
                return "registerForSupportedStateChanged";
            case 8:
                return "unregisterForSupportedStateChanged";
            case 9:
                return "registerForProvisionStateChanged";
            case 10:
                return "unregisterForProvisionStateChanged";
            case 11:
                return "Registered for signal strength successfully";
            case 12:
                return "Unregistered for signal strength successfully";
            default:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onNtnSignalStrengthChanged: level=");
        }
    }
}
