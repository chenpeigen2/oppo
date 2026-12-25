package com.oplus.synergynotificationsdk.dbs;

import com.oplus.synergynotificationsdk.util.LogUtil;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DataBusManager$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ String f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        LogUtil.d("DataBusManager", "releasePublisher success, topic: " + this.f$0 + ", reason: publish error, result: " + ((Boolean) obj));
    }
}
