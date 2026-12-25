package com.android.systemui.privacy.logging;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class PrivacyLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "Start privacy dashboard from dialog";
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("Privacy dialog shown. Contents: ", logMessage.getStr1());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("Perm group usage: ", logMessage.getStr1());
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("Retrieved list to process: ", logMessage.getStr1());
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("Profiles changed: ", logMessage.getStr1());
            case 5:
                String str1 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int1, "Location Op: ", str1, "(", ") importance=");
                ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(int2, " isFg=", " isSystem=", sbM4621m, bool1);
                sbM4621m.append(bool2);
                return sbM4621m.toString();
            case 6:
                int int12 = logMessage.getInt1();
                String str12 = logMessage.getStr1();
                int int22 = logMessage.getInt2();
                boolean bool12 = logMessage.getBool1();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(int12, "App Op: ", " for ", str12, "(");
                sbM.append(int22);
                sbM.append("), active=");
                sbM.append(bool12);
                return sbM.toString();
            case 7:
                return FileProvider$$ExternalSyntheticOutline0.m("Label not found for: ", logMessage.getStr1());
            case 8:
                return ConstraintSet$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Start settings activity from dialog for packageName=", logMessage.getStr1(), ", userId=", " ");
            case 9:
                return "Trying to show an empty dialog";
            case 10:
                boolean bool13 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                StringBuilder sbM2 = TextFieldImplKt$$ExternalSyntheticOutline0.m("Status bar icons visible: camera=", ", microphone=", ", location=", bool13, bool22);
                sbM2.append(bool3);
                return sbM2.toString();
            case 11:
                return "Privacy dialog dismissed";
            case 12:
                return FileProvider$$ExternalSyntheticOutline0.m("Privacy dialog shown. Contents: ", logMessage.getStr1());
            case 13:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Close app from dialog for packageName=", logMessage.getStr1(), ", userId=", logMessage.getInt1());
            case 14:
                return FileProvider$$ExternalSyntheticOutline0.m("Updating items scheduled for ", logMessage.getStr1());
            case 15:
                return FileProvider$$ExternalSyntheticOutline0.m("Holding items: ", logMessage.getStr1());
            case 16:
                String str13 = logMessage.getStr1();
                int int13 = logMessage.getInt1();
                boolean bool14 = logMessage.getBool1();
                StringBuilder sbM4621m2 = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int13, "MediaProjection: ", str13, "(", "), active=");
                sbM4621m2.append(bool14);
                return sbM4621m2.toString();
            default:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Chip visible: ", logMessage.getBool1());
        }
    }
}
