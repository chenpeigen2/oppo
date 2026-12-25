package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationListViewModel$$ExternalSyntheticLambda9 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        NotificationListViewModel.VisibilityChange visibilityChange = (NotificationListViewModel.VisibilityChange) obj;
        NotificationListViewModel.VisibilityChange visibilityChange2 = (NotificationListViewModel.VisibilityChange) obj2;
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(visibilityChange.getVisible() == visibilityChange2.getVisible());
            default:
                return Boolean.valueOf(visibilityChange.getVisible() == visibilityChange2.getVisible());
        }
    }
}
