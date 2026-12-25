package com.android.systemui.statusbar.policy;

import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class BatteryControllerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ BatteryControllerLogger f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        int int1 = logMessage.getInt1();
        String strValueOf = int1 == -11 ? "(missing)" : String.valueOf(int1);
        int int2 = logMessage.getInt2();
        return CursorUtil$$ExternalSyntheticOutline0.m("Processing BATTERY_CHANGED intent. level=", strValueOf, " scale=", int2 != -11 ? String.valueOf(int2) : "(missing)");
    }
}
