package com.android.keyguard.logging;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class TrustRepositoryLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("trustManagedModel emitted: userId: ", logMessage.getInt1(), ", isTrustManaged: ", logMessage.getBool1());
            case 1:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("isCurrentUserActiveUnlockRunning emitted: ", logMessage.getBool1());
            case 2:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("activeUnlockModel emitted: userId: ", logMessage.getInt1(), " isRunning: ", logMessage.getBool1());
            case 3:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("isCurrentUserTrusted emitted: ", logMessage.getBool1());
            case 4:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("isTrustManaged emitted: ", logMessage.getBool1());
            case 5:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("trustModel emitted: userId: ", logMessage.getInt1(), " isTrusted: ", logMessage.getBool1());
            case 6:
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                String str1 = logMessage.getStr1();
                StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("onTrustChanged enabled: ", ", newlyUnlocked: ", ", userId: ", bool1, bool2);
                RectList$$ExternalSyntheticOutline0.m(int1, int2, ", flags: ", ", grantMessages: ", sbM);
                sbM.append(str1);
                return sbM.toString();
            default:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onTrustManagedChanged isTrustManaged: ", logMessage.getBool1(), " for user: ", logMessage.getInt1());
        }
    }
}
