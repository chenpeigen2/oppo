package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.prod.WifiRepositoryImpl;
import com.android.wifitrackerlib.WifiEntry;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class WifiRepositoryImpl$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ WifiEntry f$0;
    public /* synthetic */ WifiRepositoryImpl f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WifiEntry wifiEntry = this.f$0;
        WifiRepositoryImpl wifiRepositoryImpl = this.f$1;
        WifiRepositoryImpl.Companion companion = WifiRepositoryImpl.Companion;
        return "onWifiEntriesChanged. ConnectedEntry=" + ((LogMessage) obj).getStr1() + " wifiNetworkModel:" + (wifiEntry != null ? wifiRepositoryImpl.toPrimaryWifiNetworkModel(wifiEntry) : null);
    }
}
