package com.android.systemui.statusbar.window;

import com.android.systemui.log.core.LogMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StatusBarWindowControllerImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        boolean z = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        switch (i) {
            case 0:
                logMessage.setBool1(z);
                break;
            case 1:
                logMessage.setBool1(z);
                break;
            default:
                logMessage.setBool1(z);
                break;
        }
        return Unit.INSTANCE;
    }
}
