package com.android.systemui.statusbar.notification.collection.listbuilder;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import androidx.remotecallback.CallbackHandlerRegistry$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ShadeListBuilderLogger$$ExternalSyntheticLambda15 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        String str = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        switch (i) {
            case 0:
                String str2 = str + "[" + logMessage.getInt1() + "] " + logMessage.getStr1();
                return logMessage.getBool1() ? CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str2, " rank=", logMessage.getStr2()) : str2;
            case 1:
                String strM = CallbackHandlerRegistry$$ExternalSyntheticOutline0.m(str, "  [*] ", logMessage.getStr1(), " (summary)");
                return logMessage.getBool1() ? PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(logMessage.getInt2(), strM, " rank=") : strM;
            default:
                String str3 = str + "  [" + logMessage.getInt1() + "] " + logMessage.getStr1();
                return logMessage.getBool1() ? PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(logMessage.getInt2(), str3, " rank=") : str3;
        }
    }
}
