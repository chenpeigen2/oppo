package com.android.systemui.statusbar.policy;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CastControllerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("onRouteChanged: ", logMessage.getStr1());
            case 1:
                return "stopCasting is selecting fallback route in MediaRouter";
            case 2:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onRouteUnselected(", logMessage.getInt1(), "): ", logMessage.getStr1());
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("stopCasting failed because projection is no longer active: ", logMessage.getStr1());
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("startCasting: ", logMessage.getStr1());
            case 5:
                return FileProvider$$ExternalSyntheticOutline0.m("onRouteRemoved: ", logMessage.getStr1());
            case 6:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onRouteSelected(", logMessage.getInt1(), "): ", logMessage.getStr1());
            case 7:
                return CursorUtil$$ExternalSyntheticOutline0.m("setProjection: ", logMessage.getStr1(), " -> ", logMessage.getStr2());
            case 8:
                return FileProvider$$ExternalSyntheticOutline0.m("onRouteAdded: ", logMessage.getStr1());
            case 9:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("setDiscovering: ", logMessage.getBool1());
            default:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("stopCasting. isProjection=", logMessage.getBool1());
        }
    }
}
