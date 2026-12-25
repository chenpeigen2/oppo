package com.oplus.systemui.statusbar.notification.collection.inflation;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.collection.inflation.NotifUiAdjustmentEx;
import com.android.systemui.statusbar.notification.collection.inflation.NotifUiAdjustmentProviderEx;
import com.oplusos.systemui.notification.commercialize.CommercialBlackListManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotifUiAdjustmentProviderExImpl extends NotifUiAdjustmentProviderEx {
    private final Context context;

    public NotifUiAdjustmentProviderExImpl(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.statusbar.notification.collection.inflation.NotifUiAdjustmentProviderEx
    public NotifUiAdjustmentEx createAdjustmentEx(StatusBarNotification statusBarNotification) {
        boolean zIsInBlackList = CommercialBlackListManager.Companion.getInstance(this.context).isInBlackList(statusBarNotification);
        NotifUiAdjustmentExImpl notifUiAdjustmentExImpl = new NotifUiAdjustmentExImpl();
        notifUiAdjustmentExImpl.isInBlackList = zIsInBlackList;
        VarHandle.storeStoreFence();
        return notifUiAdjustmentExImpl;
    }

    public final Context getContext() {
        return this.context;
    }
}
