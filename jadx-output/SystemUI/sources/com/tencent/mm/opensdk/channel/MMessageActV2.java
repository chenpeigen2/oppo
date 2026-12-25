package com.tencent.mm.opensdk.channel;

import android.content.Context;
import android.content.Intent;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Bundle;
import android.util.Log;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.tencent.mm.opensdk.channel.a.b;
import com.tencent.mm.opensdk.utils.d;

/* loaded from: classes8.dex */
public abstract class MMessageActV2 {

    public final class Args {
        public Bundle bundle;
        public String content;
        public String targetClassName;
        public String targetPkgName;
        public String token;

        public final String toString() {
            return "targetPkgName:" + this.targetPkgName + ", targetClassName:" + this.targetClassName + ", content:" + this.content + ", flags:-1, bundle:" + this.bundle;
        }
    }

    public static boolean send(Context context, Args args) {
        if (context == null) {
            Log.e("MicroMsg.SDK.MMessageAct", "send fail, invalid argument");
            return false;
        }
        if (d.b(args.targetPkgName)) {
            Log.e("MicroMsg.SDK.MMessageAct", "send fail, invalid targetPkgName, targetPkgName = " + args.targetPkgName);
            return false;
        }
        if (d.b(args.targetClassName)) {
            args.targetClassName = DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), args.targetPkgName, ".wxapi.WXEntryActivity");
        }
        Log.d("MicroMsg.SDK.MMessageAct", "send, targetPkgName = " + args.targetPkgName + ", targetClassName = " + args.targetClassName);
        Intent intent = new Intent();
        intent.setClassName(args.targetPkgName, args.targetClassName);
        Bundle bundle = args.bundle;
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        String packageName = context.getPackageName();
        intent.putExtra("_mmessage_sdkVersion", 621086720);
        intent.putExtra("_mmessage_appPackage", packageName);
        intent.putExtra("_mmessage_content", args.content);
        intent.putExtra("_mmessage_checksum", b.a(args.content, packageName));
        intent.putExtra("_message_token", args.token);
        intent.addFlags(268435456).addFlags(134217728);
        try {
            context.startActivity(intent);
            Log.d("MicroMsg.SDK.MMessageAct", "send mm message, intent=" + intent);
            return true;
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("send fail, ex = "), "MicroMsg.SDK.MMessageAct");
            return false;
        }
    }
}
