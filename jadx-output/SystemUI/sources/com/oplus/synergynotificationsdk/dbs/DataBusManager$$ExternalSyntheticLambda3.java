package com.oplus.synergynotificationsdk.dbs;

import com.oplus.synergynotificationsdk.util.LogUtil;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DataBusManager$$ExternalSyntheticLambda3 implements Function {
    public /* synthetic */ DataBusManager f$0;
    public /* synthetic */ String f$1;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        DataBusManager dataBusManager = this.f$0;
        String str = this.f$1;
        dataBusManager.getClass();
        LogUtil.e("DataBusManager", "createPublisher error, topic: " + str + ", message: " + ((Throwable) obj).getMessage());
        ((ConcurrentHashMap.KeySetView) dataBusManager.mCreatingTopics).remove(str);
        return null;
    }
}
