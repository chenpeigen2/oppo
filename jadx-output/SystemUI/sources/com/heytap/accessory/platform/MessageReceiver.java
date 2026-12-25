package com.heytap.accessory.platform;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.heytap.accessory.BaseJobService;
import com.heytap.accessory.BaseMessage;
import com.heytap.accessory.bean.GeneralException;
import com.heytap.accessory.bean.PeerAgent;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.utils.ClassUtils;
import com.heytap.accessory.utils.ConfigUtil;
import com.heytap.accessory.utils.SdkConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@TargetApi(26)
/* loaded from: classes6.dex */
public final class MessageReceiver extends BroadcastReceiver {
    private static String TAG = "MessageReceiver";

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
    public void onReceive(Context context, Intent intent) throws ClassNotFoundException {
        if (intent == null || intent.getAction() == null) {
            SdkLog.d(TAG, "received null intent!");
            return;
        }
        if (BaseMessage.ACTION_ACCESSORY_MESSAGE_RECEIVED.equalsIgnoreCase(intent.getAction())) {
            SdkLog.d(TAG, "Incoming Data Received!!!");
            try {
                new SdkConfig(context);
                try {
                    String stringExtra = intent.getStringExtra(AFConstants.EXTRA_AGENT_IMPL_CLASS);
                    if (stringExtra == null) {
                        SdkLog.e(TAG, "Impl class not available in intent. ignoring message received");
                        return;
                    }
                    Class<?> cls = Class.forName(stringExtra);
                    if (!isValidImplClass(context, cls.getName())) {
                        SdkLog.w(TAG, "invalid impl class: ".concat(cls.getName()));
                        return;
                    }
                    boolean z = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.targetSdkVersion >= 26;
                    intent.setClassName(context, stringExtra);
                    if (ClassUtils.isChildClass(cls) && z) {
                        BaseJobService.scheduleMessageJob(context.getApplicationContext(), stringExtra, intent.getLongExtra("transactionId", 0L), intent.getStringExtra(AFConstants.EXTRA_AGENT_ID), (PeerAgent) intent.getParcelableExtra("peerAgent"));
                        return;
                    }
                    if ((z ? context.startForegroundService(intent) : context.startService(intent)) == null) {
                        SdkLog.e(TAG, "Agent " + stringExtra + " not found. Check Accessory Service XML for serviceImpl attribute");
                    }
                } catch (ClassNotFoundException e) {
                    SdkLog.e(TAG, "Agent Impl class not found!" + e);
                } catch (Exception e2) {
                    SdkLog.e(TAG, "", e2);
                }
            } catch (GeneralException e3) {
                SdkLog.e(TAG, "SDK config initialization failed." + e3);
            }
        }
    }
}
