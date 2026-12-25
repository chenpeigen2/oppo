package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpManagerLogger$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        return logMessage.getStr2() + " => remove entry " + logMessage.getStr1() + " isWaiting: " + z;
    }
}
