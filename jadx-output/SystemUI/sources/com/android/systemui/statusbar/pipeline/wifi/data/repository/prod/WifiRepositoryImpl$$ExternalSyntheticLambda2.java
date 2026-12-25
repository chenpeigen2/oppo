package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.prod.WifiRepositoryImpl;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class WifiRepositoryImpl$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                WifiRepositoryImpl.Companion companion = WifiRepositoryImpl.Companion;
                return "onScanResultsAvailable";
            case 1:
                WifiRepositoryImpl.Companion companion2 = WifiRepositoryImpl.Companion;
                return FileProvider$$ExternalSyntheticOutline0.m("onActivityChanged: ", logMessage.getStr1());
            default:
                WifiRepositoryImpl.Companion companion3 = WifiRepositoryImpl.Companion;
                return "onWifiStateChanged. State=" + (logMessage.getInt1() == -1 ? null : Integer.valueOf(logMessage.getInt1()));
        }
    }
}
