package com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import java.util.List;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationTopCoordinator$notificationTopIconRefreshListener$1 implements OnBeforeRenderListListener {
    public /* synthetic */ NotificationTopCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
    public final void onBeforeRenderList(List list) {
        int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault());
        NotificationTopCoordinator notificationTopCoordinator = this.this$0;
        int i = notificationTopCoordinator.oldLayoutDirection;
        if (i != layoutDirectionFromLocale) {
            ExifInterface$$ExternalSyntheticOutline1.m("oldLayoutDirection: ", i, layoutDirectionFromLocale, ", currentLayoutDirection: ", "NotificationTopCoordinator");
            notificationTopCoordinator.oldLayoutDirection = layoutDirectionFromLocale;
            NotificationTopListManage notificationTopListManage = notificationTopCoordinator.notificationTopListManage;
            NotificationTopCoordinator.access$resolveNotificationTopIcon(notificationTopCoordinator, notificationTopListManage != null ? ((NotificationTopListManageImpl) notificationTopListManage).getNotificationTopList() : null);
        }
    }
}
