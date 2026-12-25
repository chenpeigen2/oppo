package com.oplusos.systemui.keyguard.fpquicklaunch.setting.quickfunction;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXApiImplV10;
import com.tencent.mm.opensdk.utils.d;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WeChatTrafficQuickFunction extends AbsQuickFunction {
    private static final String APP_ID = "wx5cdb0bd064797e30";
    public static final Companion Companion = new Companion();
    private static final String DATA_MARK_SUB = "data";
    private static final String PATH_MARK_SUB = "path";
    public static final String QUICK_FUNCTION_FAKE_CLASSNAME_WECHAT_TRAFFIC = "qf.fake.className.wechat_traffic";
    private static final String TAG = "WeChatTrafficQuickFunction";
    private static final String WECHAT_TRAFFIC_URL = "wxmini://gh_3cf62f4f1d52/?path=pages%2fqrcode%2findex%3fnoback%3d1%26channel%3doppo_fuone%26attach%3d02_oppo_fuone";
    private static volatile WeChatTrafficQuickFunction sInstance;
    private final IWXAPI api;
    private final WeChatReceiver mReceiver;
    public boolean registered;
    private final Object registeredLock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String getAPP_ID() {
            return WeChatTrafficQuickFunction.APP_ID;
        }

        public final WeChatTrafficQuickFunction getInstance(Context context) {
            if (WeChatTrafficQuickFunction.sInstance == null) {
                synchronized (Reflection.getOrCreateKotlinClass(WeChatTrafficQuickFunction.class)) {
                    if (WeChatTrafficQuickFunction.sInstance == null && context != null) {
                        WeChatTrafficQuickFunction.sInstance = new WeChatTrafficQuickFunction(context.getApplicationContext());
                    }
                }
            }
            WeChatTrafficQuickFunction weChatTrafficQuickFunction = WeChatTrafficQuickFunction.sInstance;
            weChatTrafficQuickFunction.getClass();
            return weChatTrafficQuickFunction;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WeChatReceiver extends BroadcastReceiver {
        private final IWXAPI api;

        public WeChatReceiver(IWXAPI iwxapi) {
            this.api = iwxapi;
        }

        public final IWXAPI getApi() {
            return this.api;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "WeChatTrafficQuickFunction-->onReceive registerApp");
            }
            WxApiWrapper.INSTANCE.registerApp(this.api);
        }
    }

    public WeChatTrafficQuickFunction(Context context) {
        super(context);
        Context mContext = getMContext();
        String str = APP_ID;
        Log.d("MicroMsg.PaySdk.WXFactory", "createWXAPI, appId = " + str + ", checkSignature = true");
        WXApiImplV10 wXApiImplV10 = new WXApiImplV10();
        wXApiImplV10.checkSignature = false;
        BluetoothUtils$$ExternalSyntheticOutline0.m("<init>, appId = ", str, ", checkSignature = true", "MicroMsg.SDK.WXApiImplV10");
        wXApiImplV10.context = mContext;
        wXApiImplV10.appId = str;
        wXApiImplV10.checkSignature = true;
        mContext.getApplicationContext();
        ThreadPoolExecutor threadPoolExecutor = d.H;
        this.api = wXApiImplV10;
        this.mReceiver = new WeChatReceiver(wXApiImplV10);
        this.registeredLock = new Object();
        registerApiAndReceiverIfNeed();
    }

    public final IWXAPI getApi() {
        return this.api;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public Intent getHandleStartIntent() {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(WECHAT_TRAFFIC_URL));
        intent.setPackage("com.tencent.mm");
        intent.addFlags(335544320);
        return intent;
    }

    public final WeChatReceiver getMReceiver() {
        return this.mReceiver;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public String getQFClassName() {
        return QUICK_FUNCTION_FAKE_CLASSNAME_WECHAT_TRAFFIC;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public ComponentName getQFComponentName() {
        return new ComponentName("com.tencent.mm", QUICK_FUNCTION_FAKE_CLASSNAME_WECHAT_TRAFFIC);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public Drawable getQFIcon() {
        FpQLHelper.Companion companion = FpQLHelper.Companion;
        Context mContext = getMContext();
        mContext.getClass();
        return companion.getInstance(mContext).getUxIconDrawable(getQFPkgName(), R.drawable.fp_ql_setting_wechat_traffic, false);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public String getQFPkgName() {
        return "com.tencent.mm";
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public String getQFTitle() {
        Context mContext = getMContext();
        if (mContext != null) {
            return mContext.getString(R.string.fingerprint_ql_wechat_by_car_title);
        }
        return null;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public int getQKViewType() {
        return 4;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public Drawable getQkFAppIcon() {
        FpQLHelper.Companion companion = FpQLHelper.Companion;
        Context mContext = getMContext();
        mContext.getClass();
        return companion.getInstance(mContext).getAppIcon("com.tencent.mm");
    }

    public final boolean getRegistered() {
        return this.registered;
    }

    public final void go() {
        boolean z;
        String authority;
        String queryParameter;
        String queryParameter2;
        String tag = getTAG();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->go wxmini://gh_3cf62f4f1d52/?path=pages%2fqrcode%2findex%3fnoback%3d1%26channel%3doppo_fuone%26attach%3d02_oppo_fuone", "SystemUi--Keyguard");
        }
        registerApiAndReceiverIfNeed();
        synchronized (this.registeredLock) {
            z = this.registered;
        }
        if (!z) {
            String tag2 = getTAG();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag2, "-->go wxmini://gh_3cf62f4f1d52/?path=pages%2fqrcode%2findex%3fnoback%3d1%26channel%3doppo_fuone%26attach%3d02_oppo_fuone registered fail. call false", "SystemUi--Keyguard");
                return;
            }
            return;
        }
        Uri uri = Uri.parse(WECHAT_TRAFFIC_URL);
        if (uri == null || (authority = uri.getAuthority()) == null) {
            authority = "";
        }
        Uri uri2 = Uri.parse(WECHAT_TRAFFIC_URL);
        if (uri2 == null || (queryParameter = uri2.getQueryParameter(PATH_MARK_SUB)) == null) {
            queryParameter = "";
        }
        Uri uri3 = Uri.parse(WECHAT_TRAFFIC_URL);
        if (uri3 == null || (queryParameter2 = uri3.getQueryParameter("data")) == null) {
            queryParameter2 = "";
        }
        boolean zSendReq = WxApiWrapper.INSTANCE.sendReq(this.api, authority, queryParameter, queryParameter2);
        String tag3 = getTAG();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(tag3, LogUtil.SEPARATOR);
            sbM16m.append("go wxmini://gh_3cf62f4f1d52/?path=pages%2fqrcode%2findex%3fnoback%3d1%26channel%3doppo_fuone%26attach%3d02_oppo_fuone " + zSendReq + " " + queryParameter);
            Log.d("SystemUi--Keyguard", sbM16m.toString());
        }
    }

    public final void registerApiAndReceiverIfNeed() {
        synchronized (this.registeredLock) {
            try {
                String tag = getTAG();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(tag);
                    sb.append(LogUtil.SEPARATOR);
                    sb.append("registerApiAndReceiverIfNeed registered:" + this.registered);
                    Log.d("SystemUi--Keyguard", sb.toString());
                }
                if (!this.registered) {
                    WxApiWrapper wxApiWrapper = WxApiWrapper.INSTANCE;
                    wxApiWrapper.registerApp(this.api);
                    Context mContext = getMContext();
                    mContext.getClass();
                    wxApiWrapper.registerReceiver(mContext, this.mReceiver);
                    this.registered = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void release() {
        synchronized (this.registeredLock) {
            try {
                String tag = getTAG();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(tag);
                    sb.append(LogUtil.SEPARATOR);
                    sb.append("release registered:" + this.registered);
                    Log.d("SystemUi--Keyguard", sb.toString());
                }
                if (this.registered) {
                    WxApiWrapper wxApiWrapper = WxApiWrapper.INSTANCE;
                    Context mContext = getMContext();
                    mContext.getClass();
                    wxApiWrapper.unregisterReceiver(mContext, this.mReceiver);
                    wxApiWrapper.unregisterApp(this.api);
                    this.registered = false;
                }
                sInstance = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setRegistered(boolean z) {
        this.registered = z;
    }
}
