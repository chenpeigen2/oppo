package com.oplus.systemui.statusbar.notification.collection.inflation;

import com.android.systemui.statusbar.notification.collection.inflation.NotifUiAdjustmentEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotifUiAdjustmentExImpl extends NotifUiAdjustmentEx {
    public boolean isInBlackList;

    @Override // com.android.systemui.statusbar.notification.collection.inflation.NotifUiAdjustmentEx
    public boolean isDiffTo(NotifUiAdjustmentEx notifUiAdjustmentEx) {
        return notifUiAdjustmentEx instanceof NotifUiAdjustmentExImpl ? this.isInBlackList != ((NotifUiAdjustmentExImpl) notifUiAdjustmentEx).isInBlackList : super.isDiffTo(notifUiAdjustmentEx);
    }
}
