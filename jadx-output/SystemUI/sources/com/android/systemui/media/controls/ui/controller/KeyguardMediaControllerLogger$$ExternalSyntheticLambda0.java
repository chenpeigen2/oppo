package com.android.systemui.media.controls.ui.controller;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.StatusBarState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class KeyguardMediaControllerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                String string = StatusBarState.toString(logMessage.getInt1());
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                boolean bool4 = logMessage.getBool4();
                boolean z = logMessage.getInt2() == 1;
                String str2 = logMessage.getStr2();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("refreshMediaPosition(reason=", str1, ", currentState=", string, ", visible=");
                KeyguardLogger$$ExternalSyntheticOutline0.m(", useSplitShade=", ", keyguardOrUserSwitcher=", sbM, bool1, bool2);
                KeyguardLogger$$ExternalSyntheticOutline0.m(", mediaHostVisible=", ", bypassNotEnabled=", sbM, bool3, bool4);
                sbM.append(z);
                sbM.append(", shouldBeVisibleForSplitShade=");
                sbM.append(str2);
                sbM.append(")");
                return sbM.toString();
            default:
                return CarZone$$ExternalSyntheticOutline0.m("activeMediaContainerVisibility(reason=", logMessage.getStr1(), ", activeContainer=", logMessage.getStr2(), ")");
        }
    }
}
