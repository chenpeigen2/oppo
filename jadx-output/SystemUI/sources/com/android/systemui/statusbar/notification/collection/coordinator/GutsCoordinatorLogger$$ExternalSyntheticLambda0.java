package com.android.systemui.statusbar.notification.collection.coordinator;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GutsCoordinatorLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str2 = logMessage.getStr2();
                boolean bool1 = logMessage.getBool1();
                String str1 = logMessage.getStr1();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("Guts of type ", str2, " (leave behind: ", bool1, ") opened for class ");
                sbM.append(str1);
                return sbM.toString();
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("Guts closed for class ", logMessage.getStr1());
        }
    }
}
