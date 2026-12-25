package com.oplus.systemui.notification.row;

import android.content.res.Resources;
import com.android.systemui.R;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationMenuRowItemViewParam$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationMenuRowItemViewParam f$0;

    public /* synthetic */ NotificationMenuRowItemViewParam$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Resources.NotFoundException {
        int dimensionPixelSize;
        int i = this.$r8$classId;
        NotificationMenuRowItemViewParam notificationMenuRowItemViewParam = this.f$0;
        switch (i) {
            case 0:
                dimensionPixelSize = notificationMenuRowItemViewParam.context.getResources().getDimensionPixelSize(R.dimen.notification_min_interaction_height);
                break;
            default:
                dimensionPixelSize = notificationMenuRowItemViewParam.context.getResources().getDimensionPixelSize(R.dimen.notification_menu_icon_scale_ref_parent_height);
                break;
        }
        return Integer.valueOf(dimensionPixelSize);
    }
}
