package com.oplus.systemui.notification.lockscreen.notification;

import com.android.systemui.R;
import com.oplus.systemui.utils.OplusContrastColorUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CapsuleNotificationDataController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CapsuleNotificationDataController f$0;

    public /* synthetic */ CapsuleNotificationDataController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        CapsuleNotificationDataController capsuleNotificationDataController = this.f$0;
        switch (i) {
            case 0:
                return capsuleNotificationDataController.context.getDrawable(R.drawable.capsule_aggregate_icon);
            default:
                return OplusContrastColorUtil.getInstance(capsuleNotificationDataController.context);
        }
    }
}
