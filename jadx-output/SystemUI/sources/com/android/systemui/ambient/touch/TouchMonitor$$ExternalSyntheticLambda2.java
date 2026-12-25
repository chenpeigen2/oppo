package com.android.systemui.ambient.touch;

import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TouchMonitor$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ TouchMonitor$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "stopMonitoring(): waiting for sessions to end: " + logMessage.getStr1();
            case 1:
                return TouchMonitor.AnonymousClass2.lambda$onSystemGestureExclusionChanged$0(logMessage);
            case 2:
                return "Session popped, hashCode: " + logMessage.getInt1();
            default:
                return "Session start, handler: " + logMessage.getStr1() + ", x: " + logMessage.getLong1() + ", y: " + logMessage.getLong2() + ", hashCode: " + logMessage.getInt1();
        }
    }
}
