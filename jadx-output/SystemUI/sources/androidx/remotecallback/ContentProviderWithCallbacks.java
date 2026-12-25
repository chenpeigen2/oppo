package androidx.remotecallback;

import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.remotecallback.CallbackHandlerRegistry;
import androidx.remotecallback.ContentProviderWithCallbacks;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ContentProviderWithCallbacks<T extends ContentProviderWithCallbacks> extends ContentProvider {
    String mAuthority;

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        this.mAuthority = providerInfo.authority;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        if (!"androidx.remotecallback.method.PROVIDER_CALLBACK".equals(str)) {
            return super.call(str, str2, bundle);
        }
        CallbackHandlerRegistry callbackHandlerRegistry = CallbackHandlerRegistry.sInstance;
        getContext();
        callbackHandlerRegistry.getClass();
        Class<?> cls = getClass();
        synchronized (callbackHandlerRegistry) {
            try {
                if (!callbackHandlerRegistry.mClsLookup.containsKey(cls)) {
                    callbackHandlerRegistry.runInit(cls);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        CallbackHandlerRegistry.ClsHandler clsHandlerFindMap = callbackHandlerRegistry.findMap(cls);
        if (clsHandlerFindMap == null) {
            Log.e("CallbackHandlerRegistry", "No map found for ".concat(cls.getName()));
        } else {
            String string = bundle.getString("remotecallback.method");
            if (clsHandlerFindMap.mHandlers.get(string) != null) {
                Status$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("No handler found for ", string, " on ");
            sbM.append(cls.getName());
            Log.e("CallbackHandlerRegistry", sbM.toString());
        }
        return null;
    }

    /* renamed from: createRemoteCallback, reason: merged with bridge method [inline-methods] */
    public T m4694createRemoteCallback(Context context) {
        CallbackHandlerRegistry callbackHandlerRegistry = CallbackHandlerRegistry.sInstance;
        Class<?> cls = getClass();
        String str = this.mAuthority;
        synchronized (callbackHandlerRegistry) {
            try {
                if (!callbackHandlerRegistry.mClsLookup.containsKey(cls)) {
                    callbackHandlerRegistry.runInit(cls);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        CallbackHandlerRegistry.ClsHandler clsHandlerFindMap = callbackHandlerRegistry.findMap(cls);
        ContentProviderWithCallbacks contentProviderWithCallbacks = clsHandlerFindMap.mCallStub;
        callbackHandlerRegistry.findMap(cls).getClass();
        if (contentProviderWithCallbacks != null && str == null) {
            try {
                String str2 = context.getPackageManager().getProviderInfo(new ComponentName(context.getPackageName(), cls.getName()), 0).authority;
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("CallbackHandlerRegistry", "Couldn't find provider " + cls, e);
            }
        }
        return (T) clsHandlerFindMap.mCallStub;
    }

    public RemoteCallback toRemoteCallback(Class<T> cls, Context context, String str, Bundle bundle, String str2) {
        Intent intent = new Intent("androidx.remotecallback.action.PROVIDER_RELAY");
        intent.setComponent(new ComponentName(context.getPackageName(), ProviderRelayReceiver.class.getName()));
        bundle.putString("remotecallback.method", str2);
        bundle.putString("androidx.remotecallback.extra.AUTHORITY", str);
        intent.putExtras(bundle);
        String name = cls.getName();
        RemoteCallback remoteCallback = new RemoteCallback();
        remoteCallback.mContext = context;
        remoteCallback.mIntent = intent;
        remoteCallback.mReceiverClass = name;
        remoteCallback.mArguments = bundle;
        VarHandle.storeStoreFence();
        return remoteCallback;
    }
}
