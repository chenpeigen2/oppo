package com.oplus.systemui.notification.row;

import android.app.Notification;
import android.content.Context;
import com.android.systemui.R;
import kotlin.Pair;
import kotlin.TuplesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSingletonContentViewExtImpl implements OplusSingletonContentViewExt {
    @Override // com.oplus.systemui.notification.row.OplusSingletonContentViewExt
    public Pair<String, String> getEmptySingleLineViewTitleAndContent(Context context, Notification notification) {
        return TuplesKt.to(notification.loadHeaderAppName(context), context.getResources().getQuantityString(R.plurals.notification_child_count, 1, 1));
    }
}
