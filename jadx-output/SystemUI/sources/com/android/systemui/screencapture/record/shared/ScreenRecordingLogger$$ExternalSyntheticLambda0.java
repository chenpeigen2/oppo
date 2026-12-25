package com.android.systemui.screencapture.record.shared;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenRecordingLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return Bundler$$ExternalSyntheticOutline0.m("cameraStateChanged [state=", logMessage.getStr1(), "]");
            case 1:
                return IconProvider$$ExternalSyntheticOutline0.m("cameraConnectedChanged [isConnected=", ",isSupported=", "]", logMessage.getBool1(), logMessage.getBool2());
            case 2:
                return MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "startCameraStream [surfaceHash=", ",size=", logMessage.getStr1(), "]");
            case 3:
                return "startingScreenRecording in " + logMessage.getLong1() + "ms [task=" + logMessage.getInt1() + ",audio=" + logMessage.getStr1() + ",display=" + logMessage.getInt2() + ",taps=" + logMessage.getBool1() + "]";
            case 4:
                return MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "cameraSurfaceReady [surfaceHash=", ",size=", logMessage.getStr1(), "]");
            case 5:
                return "stopCameraStream";
            case 6:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("cameraTapped canTap=", logMessage.getBool1());
            case 7:
                int int1 = logMessage.getInt1();
                String str1 = logMessage.getStr1();
                int int2 = logMessage.getInt2();
                boolean bool1 = logMessage.getBool1();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(int1, "startScreenRecording [task=", ",audio=", str1, ",display=");
                sbM.append(int2);
                sbM.append(",taps=");
                sbM.append(bool1);
                sbM.append("]");
                return sbM.toString();
            case 8:
                return ActionsConstraints$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "stopScreenRecording [reason=", "]");
            case 9:
                String str12 = logMessage.getStr1();
                return DebugInfo$$ExternalSyntheticOutline0.m(ConstraintSet$$ExternalSyntheticOutline0.m4621m(logMessage.getInt1(), "prepareCameraStream [display=", str12, ",rotation=", ",config="), logMessage.getStr2(), "]");
            default:
                return Bundler$$ExternalSyntheticOutline0.m("cameraBackgroundChanged [color=#", logMessage.getStr1(), "]");
        }
    }
}
