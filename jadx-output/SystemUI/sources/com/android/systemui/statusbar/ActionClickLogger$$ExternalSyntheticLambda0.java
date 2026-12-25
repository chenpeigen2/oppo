package com.android.systemui.statusbar;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ActionClickLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return SurfaceContainer$$ExternalSyntheticOutline0.m(logMessage.getInt1(), ")", ExifInterface$$ExternalSyntheticOutline1.m("  [Action click] Launching intent ", logMessage.getStr2(), " via default handler (for ", logMessage.getStr1(), " at index "));
            case 1:
                String str1 = logMessage.getStr1();
                String str3 = logMessage.getStr3();
                int int1 = logMessage.getInt1();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ACTION CLICK ", str1, " for pending intent ", str3, " at index ");
                sbM.append(int1);
                return sbM.toString();
            case 2:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("  [Action click] Triggered remote input (for ", logMessage.getStr1(), ") at index ", logMessage.getInt1());
            case 3:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("  [Action click] Keyguard dismissed, calling default handler for intent ", logMessage.getStr1(), " at index ", logMessage.getInt1());
            default:
                return ConstraintSet$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "  [Action click] Intent ", logMessage.getStr1(), " at index ", " launches an activity, dismissing keyguard first...");
        }
    }
}
