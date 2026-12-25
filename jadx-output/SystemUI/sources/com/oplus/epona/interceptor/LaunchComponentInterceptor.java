package com.oplus.epona.interceptor;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.Epona;
import com.oplus.epona.Interceptor;
import com.oplus.epona.Response;
import com.oplus.epona.internal.BinderCache;
import com.oplus.epona.internal.EponaProvider;
import com.oplus.epona.internal.RealInterceptorChain;
import com.oplus.epona.ipc.local.DefaultTransferController;
import com.oplus.utils.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LaunchComponentInterceptor implements Interceptor {
    @Override // com.oplus.epona.Interceptor
    public final void intercept(RealInterceptorChain realInterceptorChain) {
        ApplicationInfo applicationInfo;
        boolean z;
        String[] strArrSplit;
        String string;
        String string2;
        String componentName = realInterceptorChain.mRequest.getComponentName();
        if (((DefaultTransferController) Epona.getTransferController()).fetch(componentName) != null) {
            realInterceptorChain.proceed();
            return;
        }
        Call$Callback call$Callback = realInterceptorChain.mCallback;
        Context context = Epona.getContext();
        int i = 0;
        if (context != null) {
            try {
                strArrSplit = new String[0];
                Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle != null && (string2 = bundle.getString("epona_packages")) != null) {
                    strArrSplit = string2.split("\\|");
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Logger.e("Epona->AppFinder", "not find application info", new Object[0]);
                strArrSplit = new String[0];
            }
            int length = strArrSplit.length;
            int i2 = 0;
            while (i2 < length) {
                ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(Bundler$$ExternalSyntheticOutline0.m(strArrSplit[i2], ".oplus.epona"), 128);
                if (providerInfoResolveContentProvider != null) {
                    applicationInfo = providerInfoResolveContentProvider.applicationInfo;
                    String[] strArrSplit2 = new String[i];
                    Bundle bundle2 = applicationInfo.metaData;
                    if (bundle2 != null && (string = bundle2.getString("epona_components")) != null) {
                        strArrSplit2 = string.split("\\|");
                    }
                    int length2 = strArrSplit2.length;
                    int i3 = i;
                    while (true) {
                        if (i3 >= length2) {
                            applicationInfo = null;
                            break;
                        } else if (strArrSplit2[i3].trim().equals(componentName)) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    if (applicationInfo != null) {
                        break;
                    }
                }
                i2++;
                i = 0;
            }
            applicationInfo = null;
        } else {
            applicationInfo = null;
        }
        if (applicationInfo == null) {
            Logger.d("Epona->LaunchComponentInterceptor", "find component:%s failed", componentName);
            call$Callback.onReceive(Response.defaultErrorResponse());
            return;
        }
        Uri uri = Uri.parse("content://" + applicationInfo.packageName + ".oplus.epona");
        Context context2 = Epona.getContext();
        if (context2 == null) {
            z = false;
        } else {
            try {
                Bundle bundleCall = context2.getContentResolver().call(uri, EponaProvider.LAUNCH_METHOD, (String) null, (Bundle) null);
                boolean z2 = bundleCall.getBoolean(EponaProvider.KEY_LAUNCH_SUCCESS);
                IBinder binder = bundleCall.getBinder(EponaProvider.KEY_REMOTE_TRANSFER);
                if (z2 && binder != null) {
                    BinderCache.getInstance().put(componentName, binder);
                }
                z = z2;
            } catch (Exception unused2) {
            }
        }
        if (z) {
            realInterceptorChain.proceed();
        } else {
            Logger.d("Epona->LaunchComponentInterceptor", "launch component:%s failed", componentName);
            call$Callback.onReceive(Response.defaultErrorResponse());
        }
    }
}
