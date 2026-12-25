package com.tencent.mm.opensdk.channel.a;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.tencent.mm.opensdk.utils.d;

/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: com.tencent.mm.opensdk.channel.a.a$a, reason: collision with other inner class name */
    public final class C1011a {
        public String action;
        public String content;
    }

    public static boolean a(Context context, C1011a c1011a) {
        String str;
        if (context == null) {
            str = "send fail, invalid argument";
        } else {
            if (!d.b(c1011a.action)) {
                String str2 = !d.b("com.tencent.mm") ? "com.tencent.mm.permission.MM_MESSAGE" : null;
                Intent intent = new Intent(c1011a.action);
                String packageName = context.getPackageName();
                intent.putExtra("_mmessage_sdkVersion", 621086720);
                intent.putExtra("_mmessage_appPackage", packageName);
                intent.putExtra("_mmessage_content", c1011a.content);
                intent.putExtra("_mmessage_support_content_type", 0L);
                intent.putExtra("_mmessage_checksum", b.a(c1011a.content, packageName));
                context.sendBroadcast(intent, str2);
                Log.d("MicroMsg.SDK.MMessage", "send mm message, intent=" + intent + ", perm=" + str2);
                return true;
            }
            str = "send fail, action is null";
        }
        Log.e("MicroMsg.SDK.MMessage", str);
        return false;
    }
}
