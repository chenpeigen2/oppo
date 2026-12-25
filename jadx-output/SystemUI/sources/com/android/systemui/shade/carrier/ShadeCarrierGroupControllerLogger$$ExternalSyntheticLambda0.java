package com.android.systemui.shade.carrier;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeCarrierGroupControllerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", KeyguardLogger$$ExternalSyntheticOutline0.m("handleUpdateCarrierInfo: result=(carrierText=", str1, ", anySimReady=", bool1, ", airplaneMode="), logMessage.getBool2());
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("┗ updating No SIM view with satellite text=", logMessage.getStr1());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("┗ updating No SIM view with text=", logMessage.getStr1());
            case 3:
                return TextFieldBuffer$$ExternalSyntheticOutline0.m(logMessage.getInt1(), logMessage.getInt2(), "┗ carriers.length != subIds.length. carriers.length=", " subs.length=");
            default:
                return "┗ updating SIM views";
        }
    }
}
