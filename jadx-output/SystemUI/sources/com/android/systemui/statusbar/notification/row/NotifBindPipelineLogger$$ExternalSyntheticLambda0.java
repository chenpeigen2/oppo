package com.android.systemui.statusbar.notification.row;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotifBindPipelineLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("Row is not set so pipeline will not run. notif = ", logMessage.getStr1());
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("Row set for notif: ", logMessage.getStr1());
            case 2:
                return ConstraintSet$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Finished pipeline for notif ", logMessage.getStr1(), " with ", " callbacks");
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("Stage set: ", logMessage.getStr1());
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("Request pipeline run for notif: ", logMessage.getStr1());
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("Start pipeline for notif: ", logMessage.getStr1());
        }
    }
}
