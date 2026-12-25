package com.android.systemui.volume.dialog.shared;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.shared.model.RingerMode;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.volume.Events;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeDialogLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ VolumeDialogLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                LogMessage logMessage = (LogMessage) obj;
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Showing streams: primary=", logMessage.getInt1(), " floating=", logMessage.getStr1());
            case 1:
                return String.valueOf(((Integer) obj).intValue());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("Ringer drawer available with modes: ", ((LogMessage) obj).getStr1());
            case 3:
                return String.valueOf(((RingerMode) obj).value);
            case 4:
                return ActionsConstraints$$ExternalSyntheticOutline0.m(((LogMessage) obj).getInt1(), "Current ringer mode: ", ", ringer mode is unsupported in ringer drawer options");
            case 5:
                LogMessage logMessage2 = (LogMessage) obj;
                String strM = (String) ArraysKt___ArraysKt.getOrNull(Events.SHOW_REASONS, logMessage2.getInt1());
                if (strM == null) {
                    strM = ActionsConstraints$$ExternalSyntheticOutline0.m(logMessage2.getInt1(), "unknown(", ")");
                }
                return "Show: ".concat(strM);
            case 6:
                return "Ringer drawer unavailable";
            case 7:
                LogMessage logMessage3 = (LogMessage) obj;
                String strM2 = (String) ArraysKt___ArraysKt.getOrNull(Events.DISMISS_REASONS, logMessage3.getInt1());
                if (strM2 == null) {
                    strM2 = ActionsConstraints$$ExternalSyntheticOutline0.m(logMessage3.getInt1(), "unknown(", ")");
                }
                return "Dismiss: ".concat(strM2);
            case 8:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(((LogMessage) obj).getInt1(), "Ringer mode changed to: ");
            default:
                LogMessage logMessage4 = (LogMessage) obj;
                return TextFieldBuffer$$ExternalSyntheticOutline0.m(logMessage4.getInt1(), logMessage4.getInt2(), "Volume adjusted: volume=", " stream=");
        }
    }
}
