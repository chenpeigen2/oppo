package com.oplusos.systemui.keyguard.fpquicklaunch.setting.quickfunction;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram$Req;
import com.tencent.mm.opensdk.openapi.BaseWXApiImplV10;
import com.tencent.mm.opensdk.openapi.IWXAPI;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WxApiWrapper {
    public static final WxApiWrapper INSTANCE = new WxApiWrapper();

    public final boolean miniProgramSupported(IWXAPI iwxapi) {
        try {
            boolean z = ((BaseWXApiImplV10) iwxapi).getWXAppSupportAPI() >= 620757000;
            Log.i("WxApiWrapper", "miniProgramSupported isSupported " + z);
            return z;
        } catch (Throwable th) {
            Log.e("WxApiWrapper", "miniProgramSupported error " + th.getMessage());
            return false;
        }
    }

    public final void registerApp(IWXAPI iwxapi) {
        Log.i("WxApiWrapper", "registerApp");
        try {
            ((BaseWXApiImplV10) iwxapi).registerApp(WeChatTrafficQuickFunction.Companion.getAPP_ID());
        } catch (Throwable th) {
            Log.e("WxApiWrapper", "registerApp error " + th.getMessage());
        }
    }

    public final void registerReceiver(Context context, BroadcastReceiver broadcastReceiver) {
        Log.i("WxApiWrapper", "registerReceiver " + broadcastReceiver);
        try {
            context.getApplicationContext().registerReceiver(broadcastReceiver, new IntentFilter("com.tencent.mm.plugin.openapi.Intent.ACTION_REFRESH_WXAPP"), 2);
        } catch (Throwable th) {
            Log.e("WxApiWrapper", "registerReceiver error " + th.getMessage());
        }
    }

    public final boolean sendReq(IWXAPI iwxapi, String str, String str2, String str3) {
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("sendReq userName:", str, " path:", str2, " data:");
        sbM.append(str3);
        sbM.append(" ");
        Log.i("WxApiWrapper", sbM.toString());
        try {
            WXLaunchMiniProgram$Req wXLaunchMiniProgram$Req = new WXLaunchMiniProgram$Req();
            wXLaunchMiniProgram$Req.userName = str;
            wXLaunchMiniProgram$Req.path = str2;
            wXLaunchMiniProgram$Req.extData = str3;
            return ((BaseWXApiImplV10) iwxapi).sendReq(wXLaunchMiniProgram$Req);
        } catch (Throwable th) {
            Log.e("WxApiWrapper", "sendReq error " + th.getMessage());
            return false;
        }
    }

    public final void unregisterApp(IWXAPI iwxapi) {
        Log.i("WxApiWrapper", "unregisterApp");
        try {
            ((BaseWXApiImplV10) iwxapi).unregisterApp();
        } catch (Throwable th) {
            Log.e("WxApiWrapper", "unregisterApp error " + th.getMessage());
        }
    }

    public final void unregisterReceiver(Context context, BroadcastReceiver broadcastReceiver) {
        Log.i("WxApiWrapper", "unregisterReceiver " + broadcastReceiver);
        try {
            context.getApplicationContext().unregisterReceiver(broadcastReceiver);
        } catch (Throwable th) {
            Log.e("WxApiWrapper", "unregisterReceiver error " + th.getMessage());
        }
    }
}
