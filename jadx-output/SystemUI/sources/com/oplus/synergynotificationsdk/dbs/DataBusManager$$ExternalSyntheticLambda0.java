package com.oplus.synergynotificationsdk.dbs;

import com.oplus.pantaconnect.sdk.extensions.DataBusPublisher;
import com.oplus.synergynotificationsdk.util.LogUtil;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DataBusManager$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ DataBusPublisher f$0;
    public /* synthetic */ DataBusMessageWrapper f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        LogUtil.d("DataBusManager", "publish success topic: " + this.f$0.getTopic() + ", message: " + DataBusManager.GSON.toJson(this.f$1.getDbsMessage()));
    }
}
