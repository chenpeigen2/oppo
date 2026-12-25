package com.android.systemui.media.nearby;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NearbyMediaDevicesLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NearbyMediaDevicesLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int int1;
        String str;
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                int1 = logMessage.getInt1();
                str = "Provider binder died; total providers = ";
                break;
            case 1:
                int1 = logMessage.getInt1();
                str = "Provider unregistered; total providers = ";
                break;
            default:
                int1 = logMessage.getInt1();
                str = "Provider registered; total providers = ";
                break;
        }
        return ListPopupWindow$$ExternalSyntheticOutline0.m(int1, str);
    }
}
