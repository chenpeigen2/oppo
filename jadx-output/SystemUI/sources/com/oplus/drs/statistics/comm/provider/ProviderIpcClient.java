package com.oplus.drs.statistics.comm.provider;

import android.content.ContentProviderClient;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import com.oplus.drs.statistics.comm.sender.SendResult;
import com.oplus.drs.statistics.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.UUID;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ProviderIpcClient {
    public static volatile ProviderIpcClient sInstance;
    public Context context;

    public static ProviderIpcClient getInstance(Context context) {
        ProviderIpcClient providerIpcClient;
        ProviderIpcClient providerIpcClient2 = sInstance;
        if (providerIpcClient2 != null) {
            return providerIpcClient2;
        }
        synchronized (ProviderIpcClient.class) {
            try {
                providerIpcClient = sInstance;
                if (providerIpcClient == null) {
                    providerIpcClient = new ProviderIpcClient();
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    providerIpcClient.context = context;
                    VarHandle.storeStoreFence();
                    sInstance = providerIpcClient;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return providerIpcClient;
    }

    public static boolean isDeadObject(Throwable th) {
        for (int i = 0; th != null && i < 5; i++) {
            if (th instanceof DeadObjectException) {
                return true;
            }
            String name = th.getClass().getName();
            if (name.contains("DeadObject") || name.contains("DeadSystem")) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public final Bundle call(String str, String str2, Bundle bundle) {
        ContentProviderClient contentProviderClient = ContentProviderClientPool.getInstance(this.context).get();
        if (contentProviderClient == null) {
            LogUtil.w("DRS_SDK_COMM_ProviderIpcClient", "call: acquire client null, method=".concat(str));
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Bundle bundleCall = contentProviderClient.call(str, str2, bundle);
            StringBuilder sb = new StringBuilder("call ok: method=");
            sb.append(str);
            sb.append(", hasResult=");
            sb.append(bundleCall != null);
            sb.append(", costMs=");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            LogUtil.d("DRS_SDK_COMM_ProviderIpcClient", sb.toString());
            return bundleCall;
        } catch (Throwable th) {
            if (isDeadObject(th)) {
                ContentProviderClientPool.getInstance(this.context).evict();
            }
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("call ", str, " failed, costMs=");
            sbM.append(System.currentTimeMillis() - jCurrentTimeMillis);
            LogUtil.e("DRS_SDK_COMM_ProviderIpcClient", sbM.toString());
            return null;
        }
    }

    public final String getEventRulesSync(String str, int i, int i2, String str2, boolean z, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString("appId", str);
        bundle.putInt("eventVersion", i);
        bundle.putInt("sampleVersion", i2);
        if (str2 != null) {
            bundle.putString("duid", str2);
        }
        bundle.putBoolean("forceFull", z);
        if (str3 != null && !str3.isEmpty()) {
            bundle.putString("filterDigest", str3);
        }
        if (str4 != null && !str4.isEmpty()) {
            bundle.putString("rtDigest", str4);
        }
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "getEventRulesSync: appId=", str, ", evVer=", ", sampleVer=");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i2, ", forceFull=", ", hasDigest=", sbM4621m, z);
        sbM4621m.append((str3 == null || str4 == null) ? false : true);
        LogUtil.d("DRS_SDK_COMM_ProviderIpcClient", sbM4621m.toString());
        Bundle bundleCall = call("getEventRules", str, bundle);
        if (bundleCall == null) {
            LogUtil.w("DRS_SDK_COMM_ProviderIpcClient", "getEventRulesSync: null response, appId=" + str);
            return null;
        }
        String string = bundleCall.getString("response");
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("getEventRulesSync: appId=", str, ", rulesLen=");
        sbM.append(string != null ? string.length() : -1);
        LogUtil.i("DRS_SDK_COMM_ProviderIpcClient", sbM.toString());
        return string;
    }

    public Long getServerTimeSync() {
        Bundle bundleCall = call("getServerTime", null, null);
        if (bundleCall == null) {
            LogUtil.w("DRS_SDK_COMM_ProviderIpcClient", "getServerTimeSync: null response");
            return null;
        }
        String string = bundleCall.getString("response");
        if (string == null || string.isEmpty()) {
            LogUtil.w("DRS_SDK_COMM_ProviderIpcClient", "getServerTimeSync: empty response");
            return null;
        }
        try {
            long j = Long.parseLong(string.trim());
            if (j <= 0) {
                return null;
            }
            return Long.valueOf(j);
        } catch (Throwable unused) {
            LogUtil.w("DRS_SDK_COMM_ProviderIpcClient", "getServerTimeSync: parse failed, value=".concat(string));
            return null;
        }
    }

    public final Boolean getSwitchConfigDcsSync(String str) {
        LogUtil.d("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigDcsSync: pkg=" + str);
        Bundle bundleCall = call("getSwitchConfigDcs", str, null);
        if (bundleCall == null) {
            LogUtil.w("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigDcsSync: null response, pkg=" + str);
            return null;
        }
        String string = bundleCall.getString("response");
        if (string == null || string.isEmpty()) {
            LogUtil.w("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigDcsSync: empty response string, pkg=" + str);
            return null;
        }
        boolean z = Boolean.parseBoolean(string.trim());
        LogUtil.i("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigDcsSync: pkg=" + str + ", useDrs=" + z);
        return Boolean.valueOf(z);
    }

    public final Boolean getSwitchConfigSync(String str) {
        LogUtil.d("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigSync: pkg=" + str);
        Bundle bundleCall = call("getSwitchConfig", str, null);
        if (bundleCall == null) {
            LogUtil.w("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigSync: null response, pkg=" + str);
            return null;
        }
        String string = bundleCall.getString("response");
        if (string == null || string.isEmpty()) {
            LogUtil.w("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigSync: empty response string, pkg=" + str);
            return null;
        }
        boolean z = Boolean.parseBoolean(string.trim());
        LogUtil.i("DRS_SDK_COMM_ProviderIpcClient", "getSwitchConfigSync: pkg=" + str + ", useDrs=" + z);
        return Boolean.valueOf(z);
    }

    public final SendResult insertTrack(byte[] bArr, String str) {
        SendResult sendResult;
        if (bArr.length == 0) {
            LogUtil.w("DRS_SDK_COMM_ProviderIpcClient", "doInsert: empty body, path=track");
            return new SendResult(SendResult.Code.INTERNAL_ERROR, "empty_body");
        }
        ContentProviderClient contentProviderClient = ContentProviderClientPool.getInstance(this.context).get();
        SendResult.Code code = SendResult.Code.TRANSPORT_ERROR;
        if (contentProviderClient == null) {
            LogUtil.e("DRS_SDK_COMM_ProviderIpcClient", "doInsert: acquire client null, path=track, bodyLen=" + bArr.length);
            return new SendResult(code, "acquire_client_null");
        }
        Uri uri = Uri.parse("content://com.oplus.framework.network.drs.sdk.track/track");
        ContentValues contentValues = new ContentValues(2);
        contentValues.put("body", bArr);
        if (TextUtils.isEmpty(str)) {
            str = UUID.randomUUID().toString();
        }
        contentValues.put("requestId", str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Uri uriInsert = contentProviderClient.insert(uri, contentValues);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (uriInsert == null) {
                LogUtil.e("DRS_SDK_COMM_ProviderIpcClient", "doInsert: insert returned null, path=track, bodyLen=" + bArr.length + ", costMs=" + jCurrentTimeMillis2);
                return new SendResult(code, "insert_returned_null");
            }
            LogUtil.d("DRS_SDK_COMM_ProviderIpcClient", "doInsert ok: path=track, bodyLen=" + bArr.length + ", reqId=" + str + ", costMs=" + jCurrentTimeMillis2);
            return new SendResult(SendResult.Code.OK, null);
        } catch (IllegalStateException e) {
            String message = e.getMessage();
            if (message != null && (message.startsWith("DRS:BUSY:") || message.startsWith("DRS:QUOTA:"))) {
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("flow controlled, path=track, msg=", message, ", costMs=");
                sbM.append(System.currentTimeMillis() - jCurrentTimeMillis);
                LogUtil.w("DRS_SDK_COMM_ProviderIpcClient", sbM.toString());
                return new SendResult(SendResult.Code.FLOW_CONTROLLED, message);
            }
            StringBuilder sbM2 = ActivityResultRegistry$$ExternalSyntheticOutline0.m("insert ISE, path=track, msg=", message, IssueRecordingState.TAG_TITLE_DELIMITER);
            sbM2.append(e.getMessage());
            LogUtil.e("DRS_SDK_COMM_ProviderIpcClient", sbM2.toString());
            sendResult = new SendResult(code, "ise: " + message);
            return sendResult;
        } catch (Throwable th) {
            if (isDeadObject(th)) {
                LogUtil.e("DRS_SDK_COMM_ProviderIpcClient", "DeadObjectException, evict & failover, path=track, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                ContentProviderClientPool.getInstance(this.context).evict();
                return new SendResult(code, "dead_object");
            }
            LogUtil.e("DRS_SDK_COMM_ProviderIpcClient", "insert exception, path=track, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            sendResult = new SendResult(code, "insert_exception: ".concat(th.getClass().getSimpleName()));
            return sendResult;
        }
    }

    public final void reportException(byte[] bArr) {
        ContentProviderClient contentProviderClient;
        if (bArr.length == 0 || (contentProviderClient = ContentProviderClientPool.getInstance(this.context).get()) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putByteArray("body", bArr);
        try {
            Bundle bundleCall = contentProviderClient.call("reportException", null, bundle);
            if (bundleCall == null) {
                LogUtil.w("DRS_SDK_COMM_ProviderIpcClient", "reportException: provider returned null, fallback to legacy");
            } else {
                bundleCall.getBoolean("success", false);
            }
        } catch (Throwable th) {
            if (isDeadObject(th)) {
                ContentProviderClientPool.getInstance(this.context).evict();
            }
            LogUtil.e("DRS_SDK_COMM_ProviderIpcClient", "reportException failed: " + th.getMessage());
        }
    }
}
