package com.android.systemui.statusbar.notification.interruption;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class HeadsUpViewBinderLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return Bundler$$ExternalSyntheticOutline0.m("aborted potential ongoing heads up entry binding ", logMessage.getStr1(), " ");
            case 1:
                return Bundler$$ExternalSyntheticOutline0.m("heads up entry bind stage params null on unbind ", logMessage.getStr1(), " ");
            case 2:
                return Bundler$$ExternalSyntheticOutline0.m("heads up entry bound successfully ", logMessage.getStr1(), " ");
            case 3:
                return Bundler$$ExternalSyntheticOutline0.m("start unbinding heads up entry ", logMessage.getStr1(), " ");
            case 4:
                return Bundler$$ExternalSyntheticOutline0.m("heads up entry unbound successfully ", logMessage.getStr1(), " ");
            default:
                return "start binding heads up entry " + logMessage.getStr1() + ". isFromUserOpenAction=" + logMessage.getBool1() + " ";
        }
    }
}
