package com.android.systemui.util;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PendingIntentCreatorImpl implements PendingIntentCreator {
    @Override // com.android.systemui.util.PendingIntentCreator
    public PendingIntent getBroadcast(Context context, int i, Intent intent, int i2) {
        return PendingIntent.getBroadcast(context, i, intent, i2);
    }
}
