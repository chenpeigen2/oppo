package com.android.systemui.common.data.repository;

import android.os.UserHandle;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class PackageUpdateLogger$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        UserHandle userHandleForUid = UserHandle.getUserHandleForUid(logMessage.getInt1());
        String str1 = logMessage.getStr1();
        int int1 = logMessage.getInt1();
        String str2 = logMessage.getStr2();
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int1, "Package ", str1, " (", ") ");
        sbM4621m.append(str2);
        sbM4621m.append(" on user ");
        sbM4621m.append(userHandleForUid);
        return sbM4621m.toString();
    }
}
