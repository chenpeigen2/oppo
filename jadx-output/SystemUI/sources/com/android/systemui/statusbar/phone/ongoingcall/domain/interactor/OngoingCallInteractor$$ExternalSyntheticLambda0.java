package com.android.systemui.statusbar.phone.ongoingcall.domain.interactor;

import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class OngoingCallInteractor$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        return "Active call detected: uid=" + logMessage.getInt1() + " startTime=" + logMessage.getLong1() + " hasIcon=" + logMessage.getBool1() + " isAppVisible=" + logMessage.getBool2();
    }
}
