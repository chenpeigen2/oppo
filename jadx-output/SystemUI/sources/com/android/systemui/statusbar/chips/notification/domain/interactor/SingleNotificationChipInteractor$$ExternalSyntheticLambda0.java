package com.android.systemui.statusbar.chips.notification.domain.interactor;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SingleNotificationChipInteractor$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SingleNotificationChipInteractor$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str1;
        String str;
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                str1 = logMessage.getStr1();
                str = ": Starting model has promotedContent=null, which shouldn't happen";
                break;
            case 1:
                return SingleNotificationChipInteractor.setNotification$lambda$2(logMessage);
            case 2:
                return SingleNotificationChipInteractor.setNotification$lambda$4(logMessage);
            case 3:
                return SingleNotificationChipInteractor.setNotification$lambda$6(logMessage);
            default:
                str1 = logMessage.getStr1();
                str = ": Can't show chip because promotedContent=null, which shouldn't happen";
                break;
        }
        return Bundler$$ExternalSyntheticOutline0.m(str1, str);
    }
}
