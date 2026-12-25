package com.android.systemui.notifications.ui.composable;

import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsKt$$ExternalSyntheticLambda17 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationsPlaceholderViewModel f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.f$0;
        Float f = (Float) obj;
        switch (i) {
            case 0:
                float fFloatValue = f.floatValue();
                ((Float) obj2).getClass();
                return Boolean.valueOf(fFloatValue < 0.0f && notificationsPlaceholderViewModel.isCurrentGestureExpandingNotification());
            default:
                f.getClass();
                ((Float) obj2).getClass();
                return Boolean.valueOf(notificationsPlaceholderViewModel.isCurrentGestureExpandingNotification());
        }
    }
}
