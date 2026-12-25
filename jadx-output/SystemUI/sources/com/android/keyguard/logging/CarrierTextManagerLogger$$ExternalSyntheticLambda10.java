package com.android.keyguard.logging;

import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CarrierTextManagerLogger$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        CarrierTextManagerLogger.Companion.getClass();
        String str = i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "unknown" : "SATELLITE_CHANGED" : "ACTIVE_DATA_SUB_CHANGED" : "SIM_ERROR_STATE_CHANGED" : "ON_TELEPHONY_CAPABLE" : "REFRESH_CARRIER_INFO";
        String str1 = logMessage.getStr1();
        if (str1 == null) {
            str1 = "(unknown)";
        }
        return CursorUtil$$ExternalSyntheticOutline0.m("refreshing carrier info for reason: ", str, " location=", str1);
    }
}
