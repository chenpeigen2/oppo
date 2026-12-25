package com.android.systemui.inputdevice.tutorial;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InputDeviceTutorialLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ InputDeviceTutorialLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return CursorUtil$$ExternalSyntheticOutline0.m("Emitting new screen ", logMessage.getStr1(), " in ", logMessage.getStr2());
            case 1:
                return PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("Received connection state: touchpad connected: ", " keyboard connected: ", logMessage.getBool1(), logMessage.getBool2());
            case 2:
                return Bundler$$ExternalSyntheticOutline0.m("Launching ", logMessage.getStr1(), " tutorial");
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("Opening ", logMessage.getStr1());
            case 4:
                return Bundler$$ExternalSyntheticOutline0.m(logMessage.getStr1(), " has connected for the first time");
            case 5:
                return CarZone$$ExternalSyntheticOutline0.m("Moving from ", logMessage.getStr1(), " screen to ", logMessage.getStr2(), " screen");
            case 6:
                return FileProvider$$ExternalSyntheticOutline0.m("Closing ", logMessage.getStr1());
            case 7:
                return Bundler$$ExternalSyntheticOutline0.m("Going back to ", logMessage.getStr1(), " screen");
            case 8:
                return Bundler$$ExternalSyntheticOutline0.m("next screen should be ", logMessage.getStr1(), " but required hardware is missing");
            default:
                return Bundler$$ExternalSyntheticOutline0.m("going to ", logMessage.getStr1(), " screen");
        }
    }
}
