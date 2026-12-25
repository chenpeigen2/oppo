package com.android.systemui.statusbar.notification;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationClickerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return Bundler$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; children are expanded");
            case 1:
                return Bundler$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; menu is visible");
            case 2:
                return Bundler$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; guts are exposed");
            case 3:
                return Bundler$$ExternalSyntheticOutline0.m("Ignoring click on ", logMessage.getStr1(), "; parent menu is visible");
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("CLICK ", logMessage.getStr1());
        }
    }
}
