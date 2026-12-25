package com.android.systemui.dreams.homecontrols.service;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RemoteHomeControlsDataSourceDelegator$callback$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Service disconnected with reason ");
            default:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Remote service connection active: ", logMessage.getBool1());
        }
    }
}
