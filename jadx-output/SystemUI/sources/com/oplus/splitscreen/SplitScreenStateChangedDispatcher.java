package com.oplus.splitscreen;

import android.app.AppGlobals;
import android.app.Application;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import android.util.Log;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.oplus.app.OplusAppInfo;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.splitscreen.util.SplitScreenUtils;
import com.oplus.splitscreen.util.StackDividerStatisticUtils;
import com.oplus.util.OplusTrackProxyUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SplitScreenStateChangedDispatcher {
    public static final SplitScreenStateChangedDispatcher sInstance;
    public ArrayList mListeners;
    public Object mListenersLock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SplitStatusListener {
    }

    static {
        SplitScreenStateChangedDispatcher splitScreenStateChangedDispatcher = new SplitScreenStateChangedDispatcher();
        splitScreenStateChangedDispatcher.mListenersLock = new Object();
        splitScreenStateChangedDispatcher.mListeners = new ArrayList();
        VarHandle.storeStoreFence();
        sInstance = splitScreenStateChangedDispatcher;
    }

    public static SplitScreenStateChangedDispatcher getInstance() {
        return sInstance;
    }

    public static void notifySplitScreenEnteringMinimized(boolean z) {
        LogUtil.debugD("SplitScreenStateChangedDispatcher", "notifySplitScreenEnteringMinimized isEnteringMinimized: " + z);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isEnteringMinimized", z);
        notifySplitScreenManager("isEnteringMinimized", bundle, Boolean.FALSE);
    }

    public static void notifySplitScreenManager(String str, Bundle bundle, Boolean bool) {
        try {
            OplusSplitScreenManager.getInstance().notifySplitScreenStateChanged(str, bundle, bool.booleanValue());
        } catch (Error | Exception e) {
            Log.e("SplitScreenStateChangedDispatcher", "notifySplitScreenModeChanged error: " + e);
        }
    }

    public static void notifySplitScreenModeChanged(float f, boolean z) {
        ApplicationInfo applicationInfo;
        String str;
        LogUtil.debugD("SplitScreenStateChangedDispatcher", "notifySplitScreenModeChanged isInSplitScreenMode: " + z);
        SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
        Bundle bundleM = MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0.m("isInSplitScreenMode", z);
        if (z) {
            bundleM.putFloat("splitRatio", f);
        }
        notifySplitScreenManager("splitScreenModeChange", bundleM, Boolean.TRUE);
        Application initialApplication = AppGlobals.getInitialApplication();
        StackDividerStatisticUtils.SplitScreenUsagesInfo splitScreenUsagesInfo = StackDividerStatisticUtils.sSplitScreenUsagesInfo;
        if (z) {
            if (!splitScreenUsagesInfo.mInit) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
                splitScreenUsagesInfo.setSplitWindowStartTime(jElapsedRealtime);
                List<OplusAppInfo> allTopAppInfo = SplitScreenUtils.getAllTopAppInfo();
                if (allTopAppInfo != null) {
                    for (OplusAppInfo oplusAppInfo : allTopAppInfo) {
                        if (oplusAppInfo.windowingMode == 3 && (applicationInfo = oplusAppInfo.appInfo) != null && (str = applicationInfo.packageName) != null) {
                            splitScreenUsagesInfo.setUpAppUsageStartTimeAndPkgName(jElapsedRealtime, str);
                        }
                    }
                }
            }
        } else if (splitScreenUsagesInfo.mInit) {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() / 1000;
            splitScreenUsagesInfo.setUpAppUsagesInfo(jElapsedRealtime2);
            splitScreenUsagesInfo.setBottomAppUsagesInfo(jElapsedRealtime2);
            splitScreenUsagesInfo.setSplitWindowTotalDuration(jElapsedRealtime2);
            HashMap map = new HashMap();
            String upAppUsagesInfo = splitScreenUsagesInfo.getUpAppUsagesInfo();
            String bottomAppUsagesInfo = splitScreenUsagesInfo.getBottomAppUsagesInfo();
            long j = splitScreenUsagesInfo.mSplitWindowTotalDuration;
            if (j != 0 || !upAppUsagesInfo.equals("") || !bottomAppUsagesInfo.equals("")) {
                map.put("up_window_usage", upAppUsagesInfo);
                map.put("bottom_window_usage", bottomAppUsagesInfo);
                map.put("split_window_total_duration", MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(j, "", new StringBuilder()));
                LogUtil.debugD("SplitScreeenStaticsUtils", "onSplitScreenUsagesInfo(), eventID:split_screen_usages_info,logMap" + map);
                try {
                    OplusTrackProxyUtil.onCommonSplitScreen(initialApplication, "split_screen_usages_info", map);
                } catch (NoSuchMethodError unused) {
                    Log.e("StackDividerStatisticUtils", "OplusTrack no method onCommon!!");
                }
                splitScreenUsagesInfo.mInit = false;
                splitScreenUsagesInfo.mUpAppUsagesInfoMap.clear();
                splitScreenUsagesInfo.mBottomAppUsagesInfoMap.clear();
                splitScreenUsagesInfo.mSplitWindowTotalDuration = 0L;
                splitScreenUsagesInfo.mSplitWindowStartTime = 0L;
                splitScreenUsagesInfo.mUpAppUsageStartTime = 0L;
                splitScreenUsagesInfo.mBottomUsageStartTime = 0L;
                splitScreenUsagesInfo.mUpAppUsagePkgName = "";
                splitScreenUsagesInfo.mBottomUsagePkgName = "";
            }
            HashMap map2 = new HashMap();
            int exitType = SplitToggleHelper.getInstance().getExitType();
            map2.put("exit_style", exitType != 1 ? exitType != 2 ? exitType != 3 ? exitType != 5 ? exitType != 8 ? "5" : "4" : "3" : "2" : "1" : "0");
            LogUtil.debugD("SplitScreeenStaticsUtils", "onSplitScreenExited(), eventID:split_screen_exit,logMap:" + map2);
            try {
                OplusTrackProxyUtil.onCommonSplitScreen(initialApplication, "split_screen_exit", map2);
            } catch (NoSuchMethodError unused2) {
                Log.e("StackDividerStatisticUtils", "OplusTrack no method onCommon!!");
            }
            SplitToggleHelper.getInstance().setExitType(0);
        }
        if (z) {
            splitToggleHelper.getClass();
            return;
        }
        SplitScreenController splitScreenController = splitToggleHelper.mDivider;
        if (splitScreenController == null || splitScreenController.getExtImpl() == null) {
            return;
        }
        splitToggleHelper.mDivider.getExtImpl().prepareEnterNormal(false);
    }

    public static void notifySplitScreenModeMinimizedChanged(boolean z) {
        LogUtil.debugD("SplitScreenStateChangedDispatcher", "notifySplitScreenModeChanged isInMinimized: " + z);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isMinimized", z);
        notifySplitScreenManager("splitScreenMinimizedChange", bundle, Boolean.TRUE);
    }

    public final void addListener(SplitStatusListener splitStatusListener) {
        synchronized (this.mListenersLock) {
            try {
                if (this.mListeners.contains(splitStatusListener)) {
                    return;
                }
                this.mListeners.add(splitStatusListener);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
