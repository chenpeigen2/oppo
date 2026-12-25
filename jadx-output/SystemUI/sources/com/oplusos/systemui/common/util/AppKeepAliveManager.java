package com.oplusos.systemui.common.util;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0;
import com.oplus.util.OplusCommonConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AppKeepAliveManager {
    public static final AppKeepAliveManager INSTANCE = new AppKeepAliveManager();
    private static final String KEEP_ALIVE = "keepAlive";
    private static final String KEY_KEEP_ALIVE = "hans_airview_keep_alive";
    private static final String PACKAGE_NAME = "pkgName";
    private static final String TAG = "AppKeepAliveManager";
    private static final Looper backgroundLooper;
    private static final Handler bgHandler;
    private static final Runnable keepAliveRunnable;
    private static final Map<String, Boolean> lastKeepAliveState;
    private static String pendingPackageName;
    private static final Runnable unKeepAliveRunnable;

    static {
        Looper looper = TileHandlerThread.Companion.getInstance().getLooper();
        backgroundLooper = looper;
        bgHandler = new Handler(looper);
        lastKeepAliveState = new LinkedHashMap();
        keepAliveRunnable = AppKeepAliveManager$keepAliveRunnable$1.INSTANCE;
        unKeepAliveRunnable = AppKeepAliveManager$unKeepAliveRunnable$1.INSTANCE;
        pendingPackageName = "";
    }

    public static final void access$executeKeepAlive(AppKeepAliveManager appKeepAliveManager) {
        appKeepAliveManager.getClass();
        String str = pendingPackageName;
        Bundle bundle = new Bundle();
        bundle.putString("pkgName", str);
        bundle.putBoolean(KEEP_ALIVE, true);
        boolean zPutConfigInfo = OplusCommonConfig.getInstance().putConfigInfo(KEY_KEEP_ALIVE, bundle, 1);
        lastKeepAliveState.put(str, Boolean.TRUE);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", KeyguardSettingProvider$$ExternalSyntheticOutline0.m("keepAlive packageName: ", str, ", isSuccess: ", zPutConfigInfo, "AppKeepAliveManager-->"));
        }
    }

    public static final void access$executeUnKeepAlive(AppKeepAliveManager appKeepAliveManager) {
        appKeepAliveManager.getClass();
        String str = pendingPackageName;
        Bundle bundle = new Bundle();
        bundle.putString("pkgName", str);
        bundle.putBoolean(KEEP_ALIVE, false);
        boolean zPutConfigInfo = OplusCommonConfig.getInstance().putConfigInfo(KEY_KEEP_ALIVE, bundle, 1);
        lastKeepAliveState.put(str, Boolean.FALSE);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", KeyguardSettingProvider$$ExternalSyntheticOutline0.m("unKeepAlive packageName: ", str, ", isSuccess: ", zPutConfigInfo, "AppKeepAliveManager-->"));
        }
    }

    public final void keepAlive(String str) {
        if (Intrinsics.areEqual(lastKeepAliveState.get(str), Boolean.TRUE)) {
            return;
        }
        pendingPackageName = str;
        Handler handler = bgHandler;
        handler.removeCallbacks(unKeepAliveRunnable);
        Runnable runnable = keepAliveRunnable;
        handler.removeCallbacks(runnable);
        handler.post(runnable);
    }

    public final void unKeepAlive(String str) {
        if (Intrinsics.areEqual(lastKeepAliveState.get(str), Boolean.FALSE)) {
            return;
        }
        pendingPackageName = str;
        Handler handler = bgHandler;
        handler.removeCallbacks(keepAliveRunnable);
        Runnable runnable = unKeepAliveRunnable;
        handler.removeCallbacks(runnable);
        handler.post(runnable);
    }
}
