package com.android.systemui.media.controls.shared;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class MediaLoggerImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("Unsupported media3 command ", logMessage.getStr1());
            case 1:
                return ActionsConstraints$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "media carousel size: ", " ");
            case 2:
                return Bundler$$ExternalSyntheticOutline0.m("duplicate media notification ", logMessage.getStr1(), " posted");
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("loading media data is canceled, key: ", logMessage.getStr1());
            case 4:
                return CursorUtil$$ExternalSyntheticOutline0.m("removing media ", logMessage.getStr1(), ", reason: ", logMessage.getStr2());
            case 5:
                return CursorUtil$$ExternalSyntheticOutline0.m("media notification entered pipeline, packageName: ", logMessage.getStr1(), ", title: ", logMessage.getStr2());
            case 6:
                return CursorUtil$$ExternalSyntheticOutline0.m("media notification exited pipeline, packageName: ", logMessage.getStr1(), ", title: ", logMessage.getStr2());
            case 7:
                String str1 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                String str2 = logMessage.getStr2();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("add media ", str1, ", active: ", bool1, ", reason: ");
                sbM.append(str2);
                return sbM.toString();
            case 8:
                return CarZone$$ExternalSyntheticOutline0.m("Controller release failed for ", logMessage.getStr1(), " (", logMessage.getStr2(), ")");
            default:
                return CarZone$$ExternalSyntheticOutline0.m("Controller create failed for ", logMessage.getStr1(), " (", logMessage.getStr2(), ")");
        }
    }
}
