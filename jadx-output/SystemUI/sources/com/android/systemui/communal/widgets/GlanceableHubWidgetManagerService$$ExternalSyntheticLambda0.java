package com.android.systemui.communal.widgets;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                GlanceableHubWidgetManagerService.Companion companion = GlanceableHubWidgetManagerService.Companion;
                return "Error getting intent sender for configure activity";
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("Error configuring widget: ", logMessage.getStr1());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("Error pushing widget update: ", logMessage.getStr1());
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("Error updating app widget: ", logMessage.getStr1());
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("Error collecting widget event: ", logMessage.getStr1());
            case 5:
                return FileProvider$$ExternalSyntheticOutline0.m("Error pushing on update provider info: ", logMessage.getStr1());
            case 6:
                return FileProvider$$ExternalSyntheticOutline0.m("Error pushing on view data changed: ", logMessage.getStr1());
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("Error updating app widget deferred: ", logMessage.getStr1());
        }
    }
}
