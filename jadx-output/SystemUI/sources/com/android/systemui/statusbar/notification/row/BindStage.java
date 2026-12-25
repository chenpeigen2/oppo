package com.android.systemui.statusbar.notification.row;

import android.util.ArrayMap;
import android.util.Log;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class BindStage extends BindRequester {
    public Map mContentParams;

    public final Object getStageParams(NotificationEntry notificationEntry) {
        Object obj = ((ArrayMap) this.mContentParams).get(notificationEntry);
        if (obj != null) {
            return obj;
        }
        Log.wtf("BindStage", "Entry does not have any stage parameters. key: " + notificationEntry.getKey());
        RowContentBindParams rowContentBindParams = new RowContentBindParams();
        rowContentBindParams.mContentViews = 3;
        rowContentBindParams.mRedactionType = 0;
        rowContentBindParams.mDirtyContentViews = 3;
        return rowContentBindParams;
    }
}
