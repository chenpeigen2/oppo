package com.heytap.accessory.platform;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.heytap.accessory.BaseJobAgent;
import com.heytap.accessory.a;
import com.heytap.accessory.bean.GeneralException;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.utils.ClassUtils;
import com.heytap.accessory.utils.ConfigUtil;
import com.heytap.accessory.utils.PackageUtils;
import com.heytap.accessory.utils.SdkConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@TargetApi(26)
/* loaded from: classes4.dex */
public final class ServiceConnectionIndicationReceiver extends BroadcastReceiver {
    private static final String TAG = "ServiceConnectionIndicationReceiver";

    private void handleConnectionRequest(Context context, Intent intent, String str) {
        SdkLog.d(TAG, "handleConnectionRequest ");
        BaseJobAgent.requestAgent(context, str, new a(intent));
    }

    private synchronized boolean isValidImplClass(Context context, String str) {
        boolean z;
        try {
            ConfigUtil defaultInstance = ConfigUtil.getDefaultInstance(context);
            if (defaultInstance != null) {
                ServiceProfile serviceProfileFetchServicesDescription = defaultInstance.fetchServicesDescription(str);
                if (serviceProfileFetchServicesDescription != null) {
                    z = str.equalsIgnoreCase(serviceProfileFetchServicesDescription.getServiceImpl());
                } else {
                    SdkLog.e(TAG, "fetch service profile description failed !!");
                }
            } else {
                SdkLog.e(TAG, "config  util default instance  creation failed !!");
            }
        } finally {
        }
        return z;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws PackageManager.NameNotFoundException, ClassNotFoundException {
        String str = TAG;
        SdkLog.d(str, "onReceive");
        if (intent == null || intent.getAction() == null || !"com.heytap.accessory.action.SERVICE_CONNECTION_REQUESTED".equalsIgnoreCase(intent.getAction())) {
            return;
        }
        SdkLog.i(str, "Incoming service connection request received.");
        try {
            new SdkConfig(context);
            try {
                String stringExtra = intent.getStringExtra(AFConstants.EXTRA_AGENT_IMPL_CLASS);
                if (stringExtra == null) {
                    SdkLog.e(str, "Impl class not available in intent. Ignoring request");
                    return;
                }
                Class<?> cls = Class.forName(stringExtra);
                if (isValidImplClass(context, cls.getName())) {
                    boolean zIsChildClass = ClassUtils.isChildClass(cls);
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    int i = packageInfo.applicationInfo.targetSdkVersion;
                    boolean z = i >= 21;
                    boolean z2 = i >= 26;
                    intent.setClassName(context, stringExtra);
                    if (zIsChildClass && z) {
                        handleConnectionRequest(context.getApplicationContext(), intent, stringExtra);
                        SdkLog.i(str, "ServiceConnectionIndicationReceiver handle complete");
                        return;
                    }
                    if (!z2) {
                        SdkLog.d(str, "startService");
                        context.startService(intent);
                        return;
                    }
                    int uid = PackageUtils.getUid(context);
                    if (!"com.heytap.accessory".equals(packageInfo.packageName) && uid != 1000) {
                        SdkLog.d(str, "startForegroundService");
                        context.startForegroundService(intent);
                        return;
                    }
                    SdkLog.d(str, "startService directly in OAF APP or system app");
                    context.startService(intent);
                }
            } catch (ClassNotFoundException e) {
                SdkLog.e(TAG, "Agent Impl class not found!" + e);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } catch (GeneralException e3) {
            SdkLog.e(TAG, "SDK config init failed." + e3);
        }
    }
}
