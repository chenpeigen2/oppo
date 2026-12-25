package com.android.systemui.statusbar.notification.row.wrapper;

import android.content.Context;
import com.oplusos.systemui.common.BaseBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusNotificationViewWrapperEx extends BaseBinder {
    void bindContext(Context context);

    @Override // com.oplusos.systemui.common.BaseBinder
    /* synthetic */ Object getBase();

    Context getBindContext();

    void onReinflated();

    @Override // com.oplusos.systemui.common.BaseBinder
    /* synthetic */ void setBase(Object obj);
}
