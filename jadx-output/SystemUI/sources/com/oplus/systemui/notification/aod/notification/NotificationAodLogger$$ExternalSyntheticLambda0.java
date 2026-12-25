package com.oplus.systemui.notification.aod.notification;

import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationAodLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ String f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                int i = this.f$0;
                String str = this.f$1;
                LogMessage logMessage = (LogMessage) obj;
                String str1 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "item aod start:k=", str1, ",t=", ",f=");
                sbM4621m.append(str);
                sbM4621m.append(",d=");
                sbM4621m.append(int1);
                return sbM4621m.toString();
            default:
                int i2 = this.f$0;
                String str2 = this.f$1;
                LogMessage logMessage2 = (LogMessage) obj;
                String str12 = logMessage2.getStr1();
                int int12 = logMessage2.getInt1();
                StringBuilder sbM4621m2 = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i2, "item aod end:k=", str12, ",t=", ",f=");
                sbM4621m2.append(str2);
                sbM4621m2.append(",d=");
                sbM4621m2.append(int12);
                return sbM4621m2.toString();
        }
    }
}
