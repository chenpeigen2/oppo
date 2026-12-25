package com.android.systemui.scene.shared.logger;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.gesture.NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SceneLogger$$ExternalSyntheticLambda12 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SceneLogger$$ExternalSyntheticLambda12(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                LogMessage logMessage = (LogMessage) obj;
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("VISIBILITY CHANGED: ", str1, " → ", str2, ", reason: ");
                sbM.append(str3);
                return sbM.toString();
            case 1:
                LogMessage logMessage2 = (LogMessage) obj;
                return CursorUtil$$ExternalSyntheticOutline0.m("User interaction finished during: ", logMessage2.getStr1(), " → ", logMessage2.getStr2());
            case 2:
                LogMessage logMessage3 = (LogMessage) obj;
                return CarZone$$ExternalSyntheticOutline0.m("User interaction finished on: ", logMessage3.getStr1(), ", overlays: [", logMessage3.getStr2(), "]");
            case 3:
                return ((OverlayKey) obj).getDebugName();
            case 4:
                LogMessage logMessage4 = (LogMessage) obj;
                StringBuilder sb = new StringBuilder("Overlay change requested: ");
                if (logMessage4.getStr1() != null) {
                    sb.append(logMessage4.getStr1());
                    sb.append(logMessage4.getStr2() == null ? " (hidden)" : FileProvider$$ExternalSyntheticOutline0.m(" → ", logMessage4.getStr2()));
                } else {
                    sb.append(logMessage4.getStr2() + " (shown)");
                }
                sb.append(", reason: " + logMessage4.getStr3());
                return sb.toString();
            case 5:
                LogMessage logMessage5 = (LogMessage) obj;
                return CursorUtil$$ExternalSyntheticOutline0.m("CANCELED scene change. scene: ", logMessage5.getStr1(), ", keyguardState: ", logMessage5.getStr2());
            case 6:
                LogMessage logMessage6 = (LogMessage) obj;
                StringBuilder sb2 = new StringBuilder();
                if (logMessage6.getBool2()) {
                    sb2.append("Falsing allows (don't REJECT) ");
                } else {
                    sb2.append("Falsing does not allow (should REJECT in the future) ");
                }
                sb2.append(logMessage6.getBool1() ? "overlay " : "scene ");
                sb2.append("change " + logMessage6.getStr1());
                return sb2.toString();
            case 7:
                LogMessage logMessage7 = (LogMessage) obj;
                return CursorUtil$$ExternalSyntheticOutline0.m("Scene transition started: ", logMessage7.getStr1(), " → ", logMessage7.getStr2());
            case 8:
                LogMessage logMessage8 = (LogMessage) obj;
                return CarZone$$ExternalSyntheticOutline0.m("Scene transition idle on: ", logMessage8.getStr1(), ", overlays: [", logMessage8.getStr2(), "]");
            case 9:
                return ((OverlayKey) obj).getDebugName();
            case 10:
                return FileProvider$$ExternalSyntheticOutline0.m("remote user interaction started, reason: ", ((LogMessage) obj).getStr1());
            case 11:
                LogMessage logMessage9 = (LogMessage) obj;
                StringBuilder sb3 = new StringBuilder("REJECTED ");
                sb3.append(logMessage9.getBool1() ? "overlay " : "scene ");
                sb3.append(CarZone$$ExternalSyntheticOutline0.m("change ", logMessage9.getStr1(), " because \"", logMessage9.getStr2(), "\""));
                if (logMessage9.getStr3() != null) {
                    NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0.m(" (original change reason: \"", logMessage9.getStr3(), "\")", sb3);
                }
                return sb3.toString();
            case 12:
                LogMessage logMessage10 = (LogMessage) obj;
                return CursorUtil$$ExternalSyntheticOutline0.m("VISIBILITY UNCHANGED: still ", logMessage10.getStr1(), ", new reason: ", logMessage10.getStr2());
            case 13:
                LogMessage logMessage11 = (LogMessage) obj;
                return CursorUtil$$ExternalSyntheticOutline0.m("back stack: ", logMessage11.getStr1(), ", reason: ", logMessage11.getStr2());
            case 14:
                return String.valueOf(((LogMessage) obj).getStr1());
            default:
                return "Scene framework is ".concat(((LogMessage) obj).getBool1() ? FrameLayoutTouchPassthrough.COL_CLIP_ENABLED : "disabled");
        }
    }
}
