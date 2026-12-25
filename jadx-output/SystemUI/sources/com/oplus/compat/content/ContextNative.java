package com.oplus.compat.content;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.compat.utils.util.VersionUtils;
import com.oplus.epona.Epona;
import com.oplus.epona.Request;
import com.oplus.epona.Response;
import com.oplus.epona.ResponseCode;
import com.oplus.tingle.ipc.Slave;
import com.oplus.tingle.ipc.serviceproxy.CommonServiceProxy;
import com.oplus.tingle.ipc.serviceproxy.SystemServiceProxy;
import com.oplus.tingle.ipc.utils.Logger;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ContextNative {
    static {
        try {
            VersionUtils.isOsVersion11_3();
        } catch (Throwable th) {
            Log.e("ContextNative", th.toString());
        }
    }

    public static boolean bindServiceAsUser(Context context, Intent intent, ServiceConnection serviceConnection) {
        CommonServiceProxy commonServiceProxy;
        UserHandle userHandle = com.oplus.wrapper.os.UserHandle.CURRENT;
        int i = VersionUtils.$r8$clinit;
        IBinder iBinder = Slave.sMaster;
        if ((iBinder == null ? false : iBinder.pingBinder()) || Slave.getMaster(context)) {
            Iterator it = ((CopyOnWriteArrayList) Slave.sProxy).iterator();
            while (true) {
                if (!it.hasNext()) {
                    synchronized (Slave.class) {
                        commonServiceProxy = new CommonServiceProxy();
                        commonServiceProxy.mServiceName = "activity";
                        ((CopyOnWriteArrayList) Slave.sProxy).add(commonServiceProxy);
                    }
                    commonServiceProxy.cleanSystemService(context);
                    break;
                }
                SystemServiceProxy systemServiceProxy = (SystemServiceProxy) it.next();
                if (TextUtils.equals("activity", systemServiceProxy.mServiceName)) {
                    systemServiceProxy.cleanSystemService(context);
                    break;
                }
            }
        } else {
            Logger.e("Slave", "Error : Slave cannot connect master.", new Object[0]);
        }
        return context.bindServiceAsUser(intent, serviceConnection, 1, userHandle);
    }

    public static void startActivity(Intent intent) {
        int i = VersionUtils.$r8$clinit;
        Request.Builder builder = new Request.Builder();
        builder.mBundle = new Bundle();
        VarHandle.storeStoreFence();
        Request.Builder actionName = builder.setComponentName("android.content.Context").setActionName("startActivity");
        actionName.mBundle.putParcelable("intent", intent);
        String str = actionName.mComponentName;
        String str2 = actionName.mActionName;
        Bundle bundle = actionName.mBundle;
        Request request = new Request();
        request.mComponentName = str;
        request.mActionName = str2;
        request.mBundle = bundle;
        String packageName = Epona.getContext() == null ? "" : Epona.getContext().getPackageName();
        request.mCallerPackageName = packageName;
        bundle.putString("com.oplus.appplatform.CALLING_PACKAGE_NAME_KEY", packageName);
        Response responseExecute = Epona.newCall(request).execute();
        if (responseExecute.mCode == ResponseCode.SUCCESS.getCode()) {
            return;
        }
        Log.e("ContextNative", responseExecute.getMessage());
    }
}
