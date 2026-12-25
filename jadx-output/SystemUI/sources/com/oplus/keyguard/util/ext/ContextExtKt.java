package com.oplus.keyguard.util.ext;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.keyguard.compat.CompatManifest$Permission;
import com.oplus.keyguard.compat.content.CompatContext;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ContextExtKt {
    private static final String TAG = "ContextExt";
    private static final ConcurrentHashMap<Context, Context> hostContextMap = new ConcurrentHashMap<>();

    public static final Context createApplicationAgentContext(Context context) {
        Context hostContext = getHostContext(context);
        if (hostContext == null) {
            return null;
        }
        return new ApplicationAgentContext(context, new ResourceAgentContext(hostContext, context));
    }

    public static final Context createPackageContextCompat(Context context, String str, int i) {
        try {
            return context.checkSelfPermission(CompatManifest$Permission.INTERACT_ACROSS_USERS_FULL) == 0 ? CompatContext.createPackageContextAsUser(context, str, 3, i) : context.createPackageContext(str, 3);
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM == null) {
                return null;
            }
            Log.e(TAG, "Failed to create context: " + str, thM);
            return null;
        }
    }

    public static final void decoratedPluginContext(Context context, Context context2) {
        Resources resources = context2.getResources();
        resources.getConfiguration().setTo(context.getResources().getConfiguration());
        resources.getDisplayMetrics().setTo(context.getResources().getDisplayMetrics());
        ExifInterface$$ExternalSyntheticOutline1.m(context2.getResources().getConfiguration().densityDpi, "plugin context densityDpi: ", TAG);
    }

    public static final Activity getActivity(Context context) {
        while (!(context instanceof Activity)) {
            context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            if (context == null) {
                Log.w(TAG, "getActivity: activity is null");
                return null;
            }
        }
        return (Activity) context;
    }

    public static final Application getApplication(Context context) {
        if (context instanceof Activity) {
            return ((Activity) context).getApplication();
        }
        Context applicationContext = context.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            return application;
        }
        Activity activity = getActivity(context);
        Application application2 = activity != null ? activity.getApplication() : null;
        if (application2 != null) {
            return application2;
        }
        Log.w(TAG, "getApplication: application is null");
        return null;
    }

    public static final Context getHostContext(Context context) {
        if (context instanceof ContextWrapper) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context == null) {
            return null;
        }
        return hostContextMap.get(context);
    }

    public static final ConcurrentHashMap<Context, Context> getHostContextMap() {
        return hostContextMap;
    }
}
