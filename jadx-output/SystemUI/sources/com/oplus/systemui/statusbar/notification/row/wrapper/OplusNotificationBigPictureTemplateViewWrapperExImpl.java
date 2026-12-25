package com.oplus.systemui.statusbar.notification.row.wrapper;

import android.content.res.Resources;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationBigPictureTemplateViewWrapperEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusNotificationBigPictureTemplateViewWrapperExImpl extends OplusNotificationTemplateViewWrapperExImpl implements OplusNotificationBigPictureTemplateViewWrapperEx {
    @Override // com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperExImpl, com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    public void setIsChildInGroup(boolean z) throws Resources.NotFoundException {
        resolveChildInGroup(z);
    }
}
