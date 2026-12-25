package com.android.systemui.statusbar.phone;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class LSShadeTransitionLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "Pulse Expansion has started";
            case 1:
                return "Drag down amount animating to " + logMessage.getDouble1();
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("The drag down has started on ", logMessage.getStr1());
            case 3:
                return "Notified that the keyguard is being hidden";
            case 4:
                return "Showing bouncer when trying to go to the locked shade";
            case 5:
                return "Trying to go to locked shade ".concat(logMessage.getBool1() ? "from keyguard" : "not from keyguard");
            case 6:
                return "The shade was disabled when trying to go to the locked shade";
            case 7:
                return "Pulse height stuck and reset after shade was fully collapsed";
            case 8:
                return "Drag down amount stuck and reset after shade was fully collapsed";
            case 9:
                return "Going to the Locked Shade has been aborted";
            case 10:
                return FileProvider$$ExternalSyntheticOutline0.m("Drag down succeeded on ", logMessage.getStr1());
            case 11:
                return "The drag down amount has been reset to 0f.";
            case 12:
                return "Pulse Expansion is requested to cancel";
            case 13:
                return "Pulse Expansion is requested to finish";
            case 14:
                return FileProvider$$ExternalSyntheticOutline0.m("Dragged down in locked down shade on ", logMessage.getStr1());
            case 15:
                return MultiSelectionLayout$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "Default animation started to full shade with delay ");
            case 16:
                return FileProvider$$ExternalSyntheticOutline0.m("Tried to drag down but can't drag down on ", logMessage.getStr1());
            case 17:
                return "Pulse animation cancelled";
            case 18:
                return "drag down animation cancelled";
            default:
                return "The drag down was aborted and reset to 0f.";
        }
    }
}
