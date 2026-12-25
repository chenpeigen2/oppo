package com.android.systemui.media.controls.domain.pipeline;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class MediaDeviceLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return logMessage.getStr1() + ", reason = " + logMessage.getInt1() + ", broadcastId = " + logMessage.getInt2();
            case 1:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Local device: ", str1, " or ", str2, " or ");
                sbM.append(str3);
                return sbM.toString();
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("New device name ", logMessage.getStr1());
            case 3:
                return CarZone$$ExternalSyntheticOutline0.m("Remote device: ", logMessage.getStr1(), " or ", logMessage.getStr2(), " or unknown");
            case 4:
                return logMessage.getStr1() + ", routingSession " + logMessage.getStr2() + " or selected route " + logMessage.getStr3();
            case 5:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onBroadcastMetadataChanged, broadcastId = ", logMessage.getInt1(), ", metadata = ", logMessage.getStr1());
            case 6:
                return PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(logMessage.getInt1(), logMessage.getStr1(), ", reason = ");
            default:
                return CursorUtil$$ExternalSyntheticOutline0.m("media notification entered MediaDeviceManager, packageName: ", logMessage.getStr1(), ", title: ", logMessage.getStr2());
        }
    }
}
