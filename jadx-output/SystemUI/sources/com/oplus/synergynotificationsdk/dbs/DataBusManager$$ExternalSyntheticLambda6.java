package com.oplus.synergynotificationsdk.dbs;

import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.oplus.synergynotificationsdk.util.LogUtil;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DataBusManager$$ExternalSyntheticLambda6 implements Function {
    public /* synthetic */ String f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("releasePublisher error, topic: ", this.f$0, ", reason: publish error, errorMsg: ");
        sbM.append(((Throwable) obj).getMessage());
        LogUtil.e("DataBusManager", sbM.toString());
        return null;
    }
}
