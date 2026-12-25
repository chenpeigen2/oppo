package com.android.systemui.ambient.touch;

import com.android.systemui.ambient.touch.TouchHandler;
import com.android.systemui.log.core.LogMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TouchMonitor$3$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ TouchHandler f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ TouchHandler.TouchSession f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TouchHandler touchHandler = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        TouchHandler.TouchSession touchSession = this.f$3;
        LogMessage logMessage = (LogMessage) obj;
        logMessage.setStr1(touchHandler.getClass().getSimpleName());
        logMessage.setLong1(i);
        logMessage.setLong2(i2);
        logMessage.setInt1(touchSession.hashCode());
        return Unit.INSTANCE;
    }
}
