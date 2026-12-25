package com.android.systemui.application.impl;

import android.app.ActivityThread;
import android.app.Application;
import android.common.OplusFeatureCache;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.os.Process;
import android.os.Trace;
import android.util.Log;
import com.android.internal.os.BinderInternal;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.OplusSystemUiCrashAvoidDependencyEx;
import com.android.systemui.R;
import com.android.systemui.application.SystemUIApplication;
import com.android.systemui.common.manager.OplusSystemUiManagerEx;
import com.android.systemui.flashback.FlashBackHelper;
import com.android.systemui.flashback.FlashBackHelper.NetworkChangeCallback;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.uifirst.IOplusUIFirstManager;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ThreadManager;
import java.lang.Thread;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSystemUIApplicationUtils {
    public static final String ACTION = "oplus.intent.action.GESTURE_MONITOR_UNRESPONSIVE_ACTION";
    private static final String EGL_CONTEXT_PRIORITY_HIGH_IMG = "ro.oplus.systemUI.EGL_CONTEXT_PRIORITY_HIGH_IMG";
    public static final OplusSystemUIApplicationUtils INSTANCE = new OplusSystemUIApplicationUtils();
    public static final String KEY = "unresponsive_reason";
    public static final String TAG = "OplusSystemUIApplicationEx";
    public static final String VALUE = "OplusExInputReceiver";
    private static Thread.UncaughtExceptionHandler sDefaultUncaughtExceptionHandler;

    public static final void initSysUiCrashHandler(Application application) {
        ((OplusSystemUiCrashAvoidDependencyEx) DependencyEx.sDependency.getDependency(OplusSystemUiCrashAvoidDependencyEx.class)).getSysUiCrashHandler().initialize(application);
    }

    public static final boolean isMainSystemUiThread() {
        if (!Process.myUserHandle().isSystem()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "OplusSystemUIApplicationEx-->Cannot attempt connection, is not System user.");
            }
            return false;
        }
        String strCurrentProcessName = ActivityThread.currentProcessName();
        String strCurrentPackageName = ActivityThread.currentPackageName();
        if (strCurrentPackageName != null && strCurrentPackageName.equals(strCurrentProcessName)) {
            return true;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("Cannot attempt connection process:", strCurrentProcessName, " pkg:", strCurrentPackageName, "OplusSystemUIApplicationEx-->"));
        }
        return false;
    }

    public static final void onCreateStep1(Application application) {
        if (FeatureOption.INSTANCE.isBinderPoolExpand()) {
            BinderInternal.setMaxThreads(31);
        }
        OplusFeatureCache.getOrCreate(IOplusUIFirstManager.DEFAULT, new Object[0]).setProcessUxValue(-32768, Process.myUid());
    }

    public static final void onCreateStep2(Application application) {
        sDefaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        ThreadManager.Companion companion = ThreadManager.Companion;
        companion.getInstance().start();
        LogUtil.init(application.getApplicationContext(), companion.getInstance().getThreadHandler());
        ((OplusSystemUiManagerEx) DependencyEx.sDependency.getDependency(OplusSystemUiManagerEx.class)).onCommonComponentInit();
    }

    public static final void onCreateStep3(Application application) {
        FlashBackHelper flashBackHelper = new FlashBackHelper();
        Context applicationContext = application.getApplicationContext();
        flashBackHelper.mContext = applicationContext;
        flashBackHelper.mApplication = application;
        if (applicationContext != null) {
            flashBackHelper.mConnectivityManager = (ConnectivityManager) applicationContext.getSystemService("connectivity");
            if (flashBackHelper.hasNetConnection(null, application.getApplicationContext())) {
                flashBackHelper.initFlashback(application);
            } else {
                flashBackHelper.mConnectivityManager.registerDefaultNetworkCallback(flashBackHelper.new NetworkChangeCallback());
            }
        }
        Log.i("FlashBackHelper", "init end");
        OplusSystemUIApplicationUtils oplusSystemUIApplicationUtils = INSTANCE;
        Context applicationContext2 = application.getApplicationContext();
        oplusSystemUIApplicationUtils.getClass();
        Log.d(TAG, "sendBroadcastForInput: ");
        Intent intent = new Intent();
        intent.setAction(ACTION);
        intent.putExtra(KEY, VALUE);
        applicationContext2.sendBroadcast(intent);
    }

    public static final void onCreateStep5(SystemUIApplication systemUIApplication) {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.mPreventStartServices || !"com.android.systemui".equals(Application.getProcessName())) {
            return;
        }
        Log.i(TAG, "maybeStartSystemUserServicesIfNeeded");
        Trace.traceBegin(8L, "maybeStartSystemUserServicesIfNeededS");
        systemUIApplication.startSystemUserServicesIfNeeded();
        Trace.traceEnd(8L);
    }

    public static final void tryResetApplicationTheme(Configuration configuration, Application application) throws ClassNotFoundException {
        if (isMainSystemUiThread()) {
            COUIThemeOverlay.getInstance().getClass();
            long cOUITheme = COUIThemeOverlay.getCOUITheme(configuration);
            if ((2147483647L & cOUITheme) == 0 || (cOUITheme & 262144) != 0) {
                application.setTheme(((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockScreenWallpaperController().isWallpaperBrightColor() ? R.style.Theme_SystemUI_LightWallpaper : R.style.Theme_SystemUI);
            }
        }
    }

    public final Thread.UncaughtExceptionHandler getSDefaultUncaughtExceptionHandler() {
        return sDefaultUncaughtExceptionHandler;
    }

    public final void setSDefaultUncaughtExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        sDefaultUncaughtExceptionHandler = uncaughtExceptionHandler;
    }
}
