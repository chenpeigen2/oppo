package com.oplus.systemui.notification.extbutton.mcs;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class McsExtButtonApiClient$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String message;
        String str;
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                message = ((Throwable) obj).getMessage();
                str = "phase=GroupNotificationApi.bind result=fail error=";
                break;
            case 1:
                message = ((Throwable) obj).getMessage();
                str = "phase=GroupNotificationApi.init result=fail error=";
                break;
            default:
                message = (String) obj;
                str = "phase=aar.callback.onGroupButtonRemove groupExtButtonKey=";
                break;
        }
        return FileProvider$$ExternalSyntheticOutline0.m(str, message);
    }
}
