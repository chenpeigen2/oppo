package com.heytap.accessory;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.car.app.model.Action;
import com.heytap.accessory.bean.GeneralException;
import com.heytap.accessory.bean.SdkUnsupportedException;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.utils.SdkConfig;
import com.heytap.accessory.utils.buffer.BufferPoolImpl;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.reflect.InvocationTargetException;
import java.util.TreeMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class Initializer {
    private static final String FW_SERVICE = "com.heytap.accessory.action.FRAMEWORK_MANAGER";
    private static final String INIT_CLASS = "com.heytap.accessory.platform.FrameworkInitializer";
    private static final String INIT_METHOD = "init";
    private static final int OAF_FEATURE_11_2_SUPPORT_WATCH_VERION = 20214;
    private static final int OAF_FEATURE_11_3_MIN_VERION = 20300;
    private static final int OAF_FEATURE_11_3_SUPPORT_WATCH_VERION = 20307;
    private static final int OAF_FEATURE_12_SUPPORT_WATCH_VERION = 20400;
    public static final int SDK_INTEGRATOR_ROLE_AF = 1;
    public static final int SDK_INTEGRATOR_ROLE_APP = 0;
    private static final String TAG = "Initializer";
    private static SdkConfig mSdkConfig = null;
    private static Context sContext = null;
    private static int sOAFSdkVersion = 0;
    private static boolean sUseOAFApp = true;

    private Initializer() {
    }

    public static void clearSdkConfig() {
        if (mSdkConfig != null) {
            mSdkConfig = null;
        }
    }

    public static Context getContext() {
        return sContext;
    }

    public static int getOAFVersion() {
        return sOAFSdkVersion;
    }

    public static int getSdkIntegratorRole() {
        if (sContext == null) {
            return 0;
        }
        return (!useOAFApp() || "com.heytap.accessory".equals(sContext.getPackageName())) ? 1 : 0;
    }

    public static void initAFMAccessory(Context context) throws SdkUnsupportedException, PackageManager.NameNotFoundException {
        if (!useOAFApp()) {
            SdkLog.w(TAG, "is not AppMode,ignore");
            return;
        }
        if (context == null) {
            Path$$ExternalSyntheticBUOutline0.m("Illegal argument: context");
            return;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.accessory", 0);
            int i = packageInfo == null ? -1 : packageInfo.versionCode;
            SdkLog.i(TAG, "AF version: " + i);
        } catch (PackageManager.NameNotFoundException unused) {
            SdkLog.e(TAG, "AF not installed");
            throw new SdkUnsupportedException("AF not installed", 2);
        }
    }

    public static void initBufferPool(Context context) throws SdkUnsupportedException {
        boolean zIsLowRamDevice;
        if (context == null) {
            Path$$ExternalSyntheticBUOutline0.m("Illegal argument: context");
            return;
        }
        if (mSdkConfig == null) {
            try {
                mSdkConfig = new SdkConfig(context);
                SdkLog.d(TAG, "Initializing AF");
                TreeMap treeMap = BufferPoolImpl.b;
                Context applicationContext = context.getApplicationContext();
                if (BufferPoolImpl.isInitialised()) {
                    SdkLog.i("BufferPoolImpl", "BufferPool already initialised!");
                    return;
                }
                synchronized (BufferPoolImpl.d) {
                    try {
                        BufferPoolImpl.i = 0;
                        ActivityManager activityManager = (ActivityManager) applicationContext.getSystemService("activity");
                        if (activityManager == null) {
                            Log.w("BufferPoolImpl", "isLowMemoryDevice(): ActivityManager is null!");
                            zIsLowRamDevice = true;
                        } else {
                            zIsLowRamDevice = activityManager.isLowRamDevice();
                        }
                        if (zIsLowRamDevice) {
                            BufferPoolImpl.e = 2097152;
                        } else {
                            BufferPoolImpl.e = 4194304;
                        }
                        BufferPoolImpl.f = 66560;
                        int i = BufferPoolImpl.e;
                        BufferPoolImpl.g = i / 4;
                        BufferPoolImpl.h = i / 2;
                        int i2 = 36;
                        int i3 = 24;
                        while (i3 <= 66560) {
                            BufferPoolImpl.b(i3);
                            if (i3 != 24 && i2 <= 66560) {
                                BufferPoolImpl.b(i2);
                            }
                            i3 *= 2;
                            i2 *= 2;
                        }
                        int[] iArr = {30731, 32779, 61451, Action.TYPE_COMPOSE_MESSAGE};
                        synchronized (BufferPoolImpl.d) {
                            for (int i4 = 0; i4 < 4; i4++) {
                                try {
                                    BufferPoolImpl.b(iArr[i4]);
                                } finally {
                                }
                            }
                        }
                        int i5 = BufferPoolImpl.f;
                        if (i5 > 66560) {
                            BufferPoolImpl.b(i5);
                        } else {
                            BufferPoolImpl.b(66560);
                        }
                        BufferPoolImpl.j = true;
                        Log.i("BufferPoolImpl", "BufferPool[v1.0.2] initialised with capacity " + (BufferPoolImpl.e / ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) + "MB");
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (GeneralException e) {
                throw new SdkUnsupportedException(e.getMessage(), e.getErrorCode());
            }
        }
    }

    public static void initContext(Context context) {
        sContext = context.getApplicationContext();
    }

    public static void initFramework(Context context, boolean z) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        SdkLog.i(TAG, context.getPackageName() + " is " + z);
        if (z) {
            return;
        }
        sContext = context.getApplicationContext();
        sUseOAFApp = z;
        try {
            Class<?> cls = Class.forName(INIT_CLASS);
            cls.getDeclaredMethod(INIT_METHOD, Context.class).invoke(cls, sContext);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }

    public static void setOAFSdkVersion(int i) {
        sOAFSdkVersion = i;
    }

    public static boolean useOAFApp() {
        return sUseOAFApp;
    }

    public static boolean useSystemOAF4Watch(Context context) {
        try {
            int i = context.getPackageManager().getPackageInfo("com.heytap.accessory", 0).versionCode;
            boolean z = (i > OAF_FEATURE_11_2_SUPPORT_WATCH_VERION && i < OAF_FEATURE_11_3_MIN_VERION) || i >= OAF_FEATURE_11_3_SUPPORT_WATCH_VERION;
            SdkLog.i(TAG, "useSystemOAF: versionCode=" + i + " support=" + z);
            return z;
        } catch (PackageManager.NameNotFoundException unused) {
            SdkLog.w(TAG, "useSystemOAF: not find OAF");
            return false;
        }
    }
}
