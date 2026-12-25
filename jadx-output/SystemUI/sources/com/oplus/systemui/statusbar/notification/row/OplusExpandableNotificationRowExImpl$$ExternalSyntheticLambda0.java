package com.oplus.systemui.statusbar.notification.row;

import com.android.systemui.R;
import com.android.systemui.statusbar.notification.NotificationUtils;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusExpandableNotificationRowExImpl f$0;

    public /* synthetic */ OplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int fontScaledHeight;
        int i = this.$r8$classId;
        OplusExpandableNotificationRowExImpl oplusExpandableNotificationRowExImpl = this.f$0;
        switch (i) {
            case 0:
                fontScaledHeight = NotificationUtils.getFontScaledHeight(R.dimen.notification_min_height_custom_view, oplusExpandableNotificationRowExImpl.context);
                break;
            default:
                fontScaledHeight = NotificationUtils.getFontScaledHeight(R.dimen.notification_max_height_custom_view, oplusExpandableNotificationRowExImpl.context);
                break;
        }
        return Integer.valueOf(fontScaledHeight);
    }
}
