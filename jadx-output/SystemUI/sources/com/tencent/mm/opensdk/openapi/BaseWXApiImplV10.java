package com.tencent.mm.opensdk.openapi;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.channel.a.a;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram$Req;
import com.tencent.mm.opensdk.utils.ILog;
import com.tencent.mm.opensdk.utils.d;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public abstract class BaseWXApiImplV10 implements IWXAPI {
    public static String wxappPayEntryClassname;
    public String appId;
    public boolean checkSignature;
    public Context context;
    public int wxSdkVersion;

    /* renamed from: com.tencent.mm.opensdk.openapi.BaseWXApiImplV10$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ BaseWXApiImplV10 this$0;
        public /* synthetic */ CountDownLatch val$countDownWait;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                MMSharedPreferences mMSharedPreferences = new MMSharedPreferences(this.this$0.context);
                this.this$0.wxSdkVersion = mMSharedPreferences.getInt("_build_info_sdk_int_", 0);
            } catch (Exception e) {
                Log.w("MicroMsg.SDK.WXApiImplV10", e.getMessage());
            }
            this.val$countDownWait.countDown();
        }
    }

    public final String getTokenFromWX(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.tencent.mm.sdk.comm.provider/genTokenForOpenSdk"), null, null, new String[]{this.appId, "621086720"}, null);
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            return null;
        }
        String string = cursorQuery.getString(0);
        Log.i("MicroMsg.SDK.WXApiImplV10", "getTokenFromWX token is " + string);
        cursorQuery.close();
        return string;
    }

    @Override // com.tencent.mm.opensdk.openapi.IWXAPI
    public int getWXAppSupportAPI() throws InterruptedException {
        if (!isWXAppInstalled()) {
            Log.e("MicroMsg.SDK.WXApiImplV10", "open wx app failed, not installed or signature check failed");
            return 0;
        }
        this.wxSdkVersion = 0;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ThreadPoolExecutor threadPoolExecutor = d.H;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$countDownWait = countDownLatch;
        VarHandle.storeStoreFence();
        threadPoolExecutor.submit(anonymousClass1);
        try {
            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Log.w("MicroMsg.SDK.WXApiImplV10", e.getMessage());
        }
        Fragment$5$$ExternalSyntheticOutline0.m(this.wxSdkVersion, "MicroMsg.SDK.WXApiImplV10", new StringBuilder("wxSdkVersion = "));
        if (this.wxSdkVersion == 0) {
            try {
                this.wxSdkVersion = this.context.getPackageManager().getApplicationInfo("com.tencent.mm", 128).metaData.getInt("com.tencent.mm.BuildInfo.OPEN_SDK_VERSION", 0);
                Log.d("MicroMsg.SDK.WXApiImplV10", "OPEN_SDK_VERSION = " + this.wxSdkVersion);
            } catch (Exception e2) {
                IconProvider$$ExternalSyntheticOutline0.m(e2, new StringBuilder("get from metaData failed : "), "MicroMsg.SDK.WXApiImplV10");
            }
        }
        return this.wxSdkVersion;
    }

    public final boolean isWXAppInstalled() throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = this.context.getPackageManager().getPackageInfo("com.tencent.mm", 64);
            if (packageInfo == null) {
                return false;
            }
            return WXApiImplComm.validateAppSignature(packageInfo.signatures, this.checkSignature);
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public final void launchWXIfNeed() {
        Log.i("MicroMsg.SDK.WXApiImplV10", "openWXApp before api call");
        if (!isWXAppInstalled()) {
            Log.e("MicroMsg.SDK.WXApiImplV10", "open wx app failed, not installed or signature check failed");
            return;
        }
        try {
            Context context = this.context;
            context.startActivity(context.getPackageManager().getLaunchIntentForPackage("com.tencent.mm"));
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("startActivity fail, exception = "), "MicroMsg.SDK.WXApiImplV10");
        }
    }

    public final boolean registerApp(String str) {
        if (!WXApiImplComm.validateAppSignatureForPackage(this.context, this.checkSignature)) {
            Log.e("MicroMsg.SDK.WXApiImplV10", "register app failed for wechat app signature check failed");
            return false;
        }
        Fragment$5$$ExternalSyntheticOutline0.m("registerApp, appId = ", str, "MicroMsg.SDK.WXApiImplV10");
        if (str != null) {
            this.appId = str;
        }
        Fragment$5$$ExternalSyntheticOutline0.m("registerApp, appId = ", str, "MicroMsg.SDK.WXApiImplV10");
        if (str != null) {
            this.appId = str;
        }
        Log.d("MicroMsg.SDK.WXApiImplV10", "register app " + this.context.getPackageName());
        a.C1011a c1011a = new a.C1011a();
        c1011a.action = "com.tencent.mm.plugin.openapi.Intent.ACTION_HANDLE_APP_REGISTER";
        c1011a.content = "weixin://registerapp?appid=" + this.appId;
        return a.a(this.context, c1011a);
    }

    public final boolean sendReq(WXLaunchMiniProgram$Req wXLaunchMiniProgram$Req) {
        if (!WXApiImplComm.validateAppSignatureForPackage(this.context, this.checkSignature)) {
            Log.e("MicroMsg.SDK.WXApiImplV10", "sendReq failed for wechat app signature check failed");
            return false;
        }
        if (d.b(wXLaunchMiniProgram$Req.userName)) {
            Log.e("MicroMsg.SDK.WXLaunchMiniProgram.Req", "userName is null");
            Log.e("MicroMsg.SDK.WXApiImplV10", "sendReq checkArgs fail");
            return false;
        }
        Log.i("MicroMsg.SDK.WXApiImplV10", "sendReq, req type = " + wXLaunchMiniProgram$Req.getType());
        Bundle bundle = new Bundle();
        bundle.putInt("_wxapi_command_type", wXLaunchMiniProgram$Req.getType());
        bundle.putString("_wxapi_basereq_transaction", null);
        bundle.putString("_wxapi_basereq_openid", null);
        bundle.putString("_launch_wxminiprogram_username", wXLaunchMiniProgram$Req.userName);
        bundle.putString("_launch_wxminiprogram_path", wXLaunchMiniProgram$Req.path);
        bundle.putString("_launch_wxminiprogram_extData", wXLaunchMiniProgram$Req.extData);
        bundle.putInt("_launch_wxminiprogram_type", 0);
        if (wXLaunchMiniProgram$Req.getType() == 5 || wXLaunchMiniProgram$Req.getType() == 27) {
            Context context = this.context;
            if (wxappPayEntryClassname == null) {
                wxappPayEntryClassname = new MMSharedPreferences(context).getString("_wxapp_pay_entry_classname_", null);
                ExifInterface$$ExternalSyntheticOutline1.m(new StringBuilder("pay, set wxappPayEntryClassname = "), wxappPayEntryClassname, "MicroMsg.SDK.WXApiImplV10");
                if (wxappPayEntryClassname == null) {
                    try {
                        wxappPayEntryClassname = context.getPackageManager().getApplicationInfo("com.tencent.mm", 128).metaData.getString("com.tencent.mm.BuildInfo.OPEN_SDK_PAY_ENTRY_CLASSNAME", null);
                    } catch (Exception e) {
                        IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("get from metaData failed : "), "MicroMsg.SDK.WXApiImplV10");
                    }
                }
                if (wxappPayEntryClassname == null) {
                    Log.e("MicroMsg.SDK.WXApiImplV10", "pay fail, wxappPayEntryClassname is null");
                    return false;
                }
            }
            MMessageActV2.Args args = new MMessageActV2.Args();
            args.bundle = bundle;
            args.targetPkgName = "com.tencent.mm";
            args.targetClassName = wxappPayEntryClassname;
            return MMessageActV2.send(context, args);
        }
        if (wXLaunchMiniProgram$Req.getType() == 9) {
            Context context2 = this.context;
            launchWXIfNeed();
            Cursor cursorQuery = context2.getContentResolver().query(Uri.parse("content://com.tencent.mm.sdk.comm.provider/addCardToWX"), null, null, new String[]{this.appId, bundle.getString("_wxapi_add_card_to_wx_card_list"), bundle.getString("_wxapi_basereq_transaction")}, null);
            if (cursorQuery != null) {
                cursorQuery.close();
                return true;
            }
        } else if (wXLaunchMiniProgram$Req.getType() == 16) {
            Context context3 = this.context;
            launchWXIfNeed();
            Cursor cursorQuery2 = context3.getContentResolver().query(Uri.parse("content://com.tencent.mm.sdk.comm.provider/chooseCardFromWX"), null, null, new String[]{bundle.getString("_wxapi_choose_card_from_wx_card_app_id"), bundle.getString("_wxapi_choose_card_from_wx_card_location_id"), bundle.getString("_wxapi_choose_card_from_wx_card_sign_type"), bundle.getString("_wxapi_choose_card_from_wx_card_card_sign"), bundle.getString("_wxapi_choose_card_from_wx_card_time_stamp"), bundle.getString("_wxapi_choose_card_from_wx_card_nonce_str"), bundle.getString("_wxapi_choose_card_from_wx_card_card_id"), bundle.getString("_wxapi_choose_card_from_wx_card_card_type"), bundle.getString("_wxapi_choose_card_from_wx_card_can_multi_select"), bundle.getString("_wxapi_basereq_transaction")}, null);
            if (cursorQuery2 != null) {
                cursorQuery2.close();
                return true;
            }
        } else if (wXLaunchMiniProgram$Req.getType() == 11) {
            Context context4 = this.context;
            launchWXIfNeed();
            Cursor cursorQuery3 = context4.getContentResolver().query(Uri.parse("content://com.tencent.mm.sdk.comm.provider/openRankList"), null, null, new String[0], null);
            if (cursorQuery3 != null) {
                cursorQuery3.close();
                return true;
            }
        } else if (wXLaunchMiniProgram$Req.getType() == 12) {
            Context context5 = this.context;
            launchWXIfNeed();
            Cursor cursorQuery4 = context5.getContentResolver().query(Uri.parse("content://com.tencent.mm.sdk.comm.provider/openWebview"), null, null, new String[]{this.appId, bundle.getString("_wxapi_jump_to_webview_url"), bundle.getString("_wxapi_basereq_transaction")}, null);
            if (cursorQuery4 != null) {
                cursorQuery4.close();
                return true;
            }
        } else {
            if (wXLaunchMiniProgram$Req.getType() == 25) {
                launchWXIfNeed();
                Status$$ExternalSyntheticBUOutline0.m();
                return false;
            }
            if (wXLaunchMiniProgram$Req.getType() == 13) {
                Context context6 = this.context;
                launchWXIfNeed();
                Cursor cursorQuery5 = context6.getContentResolver().query(Uri.parse("content://com.tencent.mm.sdk.comm.provider/openBusiLuckyMoney"), null, null, new String[]{this.appId, bundle.getString("_wxapi_open_busi_lucky_money_timeStamp"), bundle.getString("_wxapi_open_busi_lucky_money_nonceStr"), bundle.getString("_wxapi_open_busi_lucky_money_signType"), bundle.getString("_wxapi_open_busi_lucky_money_signature"), bundle.getString("_wxapi_open_busi_lucky_money_package")}, null);
                if (cursorQuery5 != null) {
                    cursorQuery5.close();
                    return true;
                }
            } else if (wXLaunchMiniProgram$Req.getType() == 14) {
                Context context7 = this.context;
                launchWXIfNeed();
                Cursor cursorQuery6 = context7.getContentResolver().query(Uri.parse("content://com.tencent.mm.sdk.comm.provider/createChatroom"), null, null, new String[]{this.appId, bundle.getString("_wxapi_basereq_transaction", ""), bundle.getString("_wxapi_create_chatroom_group_id", ""), bundle.getString("_wxapi_create_chatroom_chatroom_name", ""), bundle.getString("_wxapi_create_chatroom_chatroom_nickname", ""), bundle.getString("_wxapi_create_chatroom_ext_msg", ""), bundle.getString("_wxapi_basereq_openid", "")}, null);
                if (cursorQuery6 != null) {
                    cursorQuery6.close();
                    return true;
                }
            } else if (wXLaunchMiniProgram$Req.getType() == 15) {
                Context context8 = this.context;
                launchWXIfNeed();
                Cursor cursorQuery7 = context8.getContentResolver().query(Uri.parse("content://com.tencent.mm.sdk.comm.provider/joinChatroom"), null, null, new String[]{this.appId, bundle.getString("_wxapi_basereq_transaction", ""), bundle.getString("_wxapi_join_chatroom_group_id", ""), bundle.getString("_wxapi_join_chatroom_chatroom_nickname", ""), bundle.getString("_wxapi_join_chatroom_ext_msg", ""), bundle.getString("_wxapi_basereq_openid", "")}, null);
                if (cursorQuery7 != null) {
                    cursorQuery7.close();
                    return true;
                }
            } else if (wXLaunchMiniProgram$Req.getType() == 17) {
                Context context9 = this.context;
                launchWXIfNeed();
                Cursor cursorQuery8 = context9.getContentResolver().query(Uri.parse("content://com.tencent.mm.sdk.comm.provider/handleScanResult"), null, null, new String[]{this.appId, bundle.getString("_wxapi_scan_qrcode_result")}, null);
                if (cursorQuery8 != null) {
                    cursorQuery8.close();
                    return true;
                }
            } else {
                if (wXLaunchMiniProgram$Req.getType() == 18) {
                    launchWXIfNeed();
                    Status$$ExternalSyntheticBUOutline0.m();
                    return false;
                }
                if (wXLaunchMiniProgram$Req.getType() == 28) {
                    Status$$ExternalSyntheticBUOutline0.m();
                    return false;
                }
                if (wXLaunchMiniProgram$Req.getType() == 29) {
                    launchWXIfNeed();
                    Status$$ExternalSyntheticBUOutline0.m();
                    return false;
                }
                if (wXLaunchMiniProgram$Req.getType() == 23) {
                    launchWXIfNeed();
                    Status$$ExternalSyntheticBUOutline0.m();
                    return false;
                }
                if (wXLaunchMiniProgram$Req.getType() == 19) {
                    Context context10 = this.context;
                    launchWXIfNeed();
                    Cursor cursorQuery9 = context10.getContentResolver().query(Uri.parse("content://com.tencent.mm.sdk.comm.provider/launchWXMiniprogram"), null, null, new String[]{this.appId, wXLaunchMiniProgram$Req.userName, wXLaunchMiniProgram$Req.path, "0", wXLaunchMiniProgram$Req.extData}, null);
                    if (cursorQuery9 != null) {
                        cursorQuery9.close();
                        return true;
                    }
                } else {
                    if (wXLaunchMiniProgram$Req.getType() == 26) {
                        launchWXIfNeed();
                        Status$$ExternalSyntheticBUOutline0.m();
                        return false;
                    }
                    if (wXLaunchMiniProgram$Req.getType() == 20) {
                        launchWXIfNeed();
                        Status$$ExternalSyntheticBUOutline0.m();
                        return false;
                    }
                    if (wXLaunchMiniProgram$Req.getType() == 21) {
                        launchWXIfNeed();
                        Status$$ExternalSyntheticBUOutline0.m();
                        return false;
                    }
                    if (wXLaunchMiniProgram$Req.getType() == 22) {
                        launchWXIfNeed();
                        Status$$ExternalSyntheticBUOutline0.m();
                        return false;
                    }
                    if (wXLaunchMiniProgram$Req.getType() != 24) {
                        if (wXLaunchMiniProgram$Req.getType() == 2) {
                            Status$$ExternalSyntheticBUOutline0.m();
                            return false;
                        }
                        MMessageActV2.Args args2 = new MMessageActV2.Args();
                        args2.bundle = bundle;
                        args2.content = "weixin://sendreq?appid=" + this.appId;
                        args2.targetPkgName = "com.tencent.mm";
                        args2.targetClassName = "com.tencent.mm.plugin.base.stub.WXEntryActivity";
                        if (wXLaunchMiniProgram$Req.getType() == 2) {
                            try {
                                args2.token = getTokenFromWX(this.context);
                            } catch (Exception e2) {
                                IconProvider$$ExternalSyntheticOutline0.m(e2, new StringBuilder("getTokenFromWX fail, exception = "), "MicroMsg.SDK.WXApiImplV10");
                            }
                        }
                        return MMessageActV2.send(this.context, args2);
                    }
                    Context context11 = this.context;
                    launchWXIfNeed();
                    Cursor cursorQuery10 = context11.getContentResolver().query(Uri.parse("content://com.tencent.mm.sdk.comm.provider/jumpToOfflinePay"), null, null, new String[]{this.appId}, null);
                    if (cursorQuery10 != null) {
                        cursorQuery10.close();
                    }
                }
            }
        }
        return true;
    }

    @Override // com.tencent.mm.opensdk.openapi.IWXAPI
    public void setLogImpl(ILog iLog) {
        com.tencent.mm.opensdk.utils.Log.setLogImpl(iLog);
    }

    public final void unregisterApp() {
        if (!WXApiImplComm.validateAppSignatureForPackage(this.context, this.checkSignature)) {
            Log.e("MicroMsg.SDK.WXApiImplV10", "unregister app failed for wechat app signature check failed");
            return;
        }
        ExifInterface$$ExternalSyntheticOutline1.m(new StringBuilder("unregisterApp, appId = "), this.appId, "MicroMsg.SDK.WXApiImplV10");
        String str = this.appId;
        if (str == null || str.length() == 0) {
            Log.e("MicroMsg.SDK.WXApiImplV10", "unregisterApp fail, appId is empty");
            return;
        }
        Log.d("MicroMsg.SDK.WXApiImplV10", "unregister app " + this.context.getPackageName());
        a.C1011a c1011a = new a.C1011a();
        c1011a.action = "com.tencent.mm.plugin.openapi.Intent.ACTION_HANDLE_APP_UNREGISTER";
        c1011a.content = "weixin://unregisterapp?appid=" + this.appId;
        a.a(this.context, c1011a);
    }
}
