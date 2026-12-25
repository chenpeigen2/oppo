package com.android.systemui.statusbar.notification.row;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class RowInflaterTaskLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return DebugInfo$$ExternalSyntheticOutline0.m(SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "finished ", logMessage.getBool1() ? "cancelled " : "", "row inflation in "), " ms for ", logMessage.getStr1());
            case 1:
                return "created row in " + logMessage.getLong1() + " ms for " + logMessage.getStr1();
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("started row inflation for ", logMessage.getStr1());
        }
    }
}
