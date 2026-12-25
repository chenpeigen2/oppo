package com.oplus.systemui.statusbar.notification.row.wrapper;

import android.content.Context;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusNotificationViewWrapperExImpl implements OplusNotificationViewWrapperEx {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusNotificationViewWrapperExImpl";
    private NotificationViewWrapper base;
    public Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperEx
    public void bindContext(Context context) {
        setContext(context);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperEx
    public Context getBindContext() {
        return getContext();
    }

    public final Context getContext() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperEx
    public void onReinflated() {
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperEx, com.oplusos.systemui.common.BaseBinder
    public NotificationViewWrapper getBase() {
        return this.base;
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperEx, com.oplusos.systemui.common.BaseBinder
    public void setBase(NotificationViewWrapper notificationViewWrapper) {
        this.base = notificationViewWrapper;
    }
}
