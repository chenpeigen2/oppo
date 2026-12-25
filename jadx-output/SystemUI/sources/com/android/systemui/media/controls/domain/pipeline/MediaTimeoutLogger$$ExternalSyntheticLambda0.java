package com.android.systemui.media.controls.domain.pipeline;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class MediaTimeoutLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("schedule timeout ", str1, ", playing=", bool1, " resumption=");
                sbM.append(bool2);
                return sbM.toString();
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("execute timeout for ", logMessage.getStr1());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("deliver delayed playback state for ", logMessage.getStr1());
            case 3:
                return CursorUtil$$ExternalSyntheticOutline0.m("state update: key=", logMessage.getStr1(), " state=", logMessage.getStr2());
            case 4:
                return CursorUtil$$ExternalSyntheticOutline0.m("timeout cancelled for ", logMessage.getStr1(), ", reason: ", logMessage.getStr2());
            case 5:
                return FileProvider$$ExternalSyntheticOutline0.m("reuse listener: ", logMessage.getStr1());
            case 6:
                String str12 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                boolean bool12 = logMessage.getBool1();
                StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("migrate from ", str12, " to ", str2, ", had listener? ");
                sbM2.append(bool12);
                return sbM2.toString();
            case 7:
                return FileProvider$$ExternalSyntheticOutline0.m("session destroyed ", logMessage.getStr1());
            case 8:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("updating ", logMessage.getStr1(), ", was playing? ", logMessage.getBool1());
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("cancellation already exists for ", logMessage.getStr1());
        }
    }
}
