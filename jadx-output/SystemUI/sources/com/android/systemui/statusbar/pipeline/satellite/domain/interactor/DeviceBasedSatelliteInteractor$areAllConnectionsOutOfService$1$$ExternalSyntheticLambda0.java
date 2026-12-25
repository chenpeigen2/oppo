package com.android.systemui.statusbar.pipeline.satellite.domain.interactor;

import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeviceBasedSatelliteInteractor$areAllConnectionsOutOfService$1$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        return PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("Updating OOS status. allConnectionsOOs=", " deviceEmergencyOnly=", logMessage.getBool1(), logMessage.getBool2());
    }
}
