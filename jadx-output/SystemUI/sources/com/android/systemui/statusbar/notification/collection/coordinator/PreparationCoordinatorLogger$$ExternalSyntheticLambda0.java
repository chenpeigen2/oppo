package com.android.systemui.statusbar.notification.collection.coordinator;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class PreparationCoordinatorLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("Inflation completed for notif ", logMessage.getStr1());
            case 1:
                return Bundler$$ExternalSyntheticOutline0.m("Group inflation took too long for ", logMessage.getStr1(), ", releasing children early");
            case 2:
                return Bundler$$ExternalSyntheticOutline0.m("Bypassing group inflate wait for ", logMessage.getStr1(), " (prior attached member present), releasing group");
            case 3:
                return CarZone$$ExternalSyntheticOutline0.m("Delaying release of group ", logMessage.getStr1(), " because child ", logMessage.getStr2(), " is still inflating");
            case 4:
                return Bundler$$ExternalSyntheticOutline0.m("Finished inflating all members of group ", logMessage.getStr1(), ", releasing group");
            case 5:
                return CursorUtil$$ExternalSyntheticOutline0.m("Freeing content views for notif ", logMessage.getStr1(), " reason=", logMessage.getStr2());
            default:
                return CursorUtil$$ExternalSyntheticOutline0.m("Infation aborted for notif ", logMessage.getStr1(), " reason=", logMessage.getStr2());
        }
    }
}
