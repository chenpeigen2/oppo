package com.android.systemui.statusbar.pipeline.mobile.data;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileInputLogger$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("fetchedSubscriptions : ", (String) obj2);
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("mobileConnectionRepository Broadcast Intent: action=", (String) obj2);
            default:
                return "onIconBlockCallbackChanged isSatelliteForbid:" + ((LogMessage) obj).getBool1() + " blockList:" + ((List) obj2);
        }
    }
}
