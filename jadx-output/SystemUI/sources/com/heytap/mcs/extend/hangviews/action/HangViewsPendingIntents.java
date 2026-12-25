package com.heytap.mcs.extend.hangviews.action;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.heytap.mcs.extend.hangviews.GroupNotificationApi;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class HangViewsPendingIntents {
    public static GroupNotificationApi.ButtonInfo button(Context context, String str, String str2, String str3, String str4, String str5) {
        Intent intent = new Intent(str);
        intent.setClass(context, HangViewsActionReceiver.class);
        intent.setPackage(context.getPackageName());
        intent.putExtra("pkg", str3);
        intent.putExtra("group_key", str4);
        intent.putExtra("channel_id", str5);
        return new GroupNotificationApi.ButtonInfo(str2, PendingIntent.getBroadcast(context, (str + "|" + str4).hashCode(), intent, 201326592));
    }
}
