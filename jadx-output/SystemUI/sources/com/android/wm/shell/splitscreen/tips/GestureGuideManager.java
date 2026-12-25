package com.android.wm.shell.splitscreen.tips;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.splitscreen.tips.view.GestureGuideView;
import com.android.wm.shell.windowdecor.FullscreenTaskIndicatorManager;
import com.oplus.app.OplusAppEnterInfo;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.observer.DisplayFoldObserver;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.splitscreen.util.StackDividerSharedPreferenceHelper;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source.OplusKeyboardShortcutsDataSourceConstants;
import com.oplus.utrace.lib.PackageNames;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class GestureGuideManager {
    public static final String FOUR_DRAG_WINDOW_END_COUNTS = "four_drag_window_end_counts";
    private static final long ONE_MONTH = 2592000000L;
    public static final String SYSTEM_FOLDING_MODE_KEY = "oplus_system_folding_mode";
    private static final String TAG = "GestureGuideManager";
    public static final String TWO_SPLII_DOWN_COUNTS = "two_split_down_counts";
    private static final long TWO_WEAK = 1209600000;
    private static final int WINDOWING_MODE_COMPACTWINDOW = 120;
    private boolean isBigFoldDevice;
    private boolean isPadDevice;
    private Context mContext;
    private boolean mIsKeyGuardOrPowerOff;
    private Handler mMainHandler;
    private GestureGuideView mView;
    private Runnable showGuide;
    private static final ArrayList<String> UNGUIDE_PKG_LIST = new ArrayList<>(Arrays.asList("com.android.launcher", "com.coloros.bootreg", "com.coloros.smartsidebar", "com.oplus.wirelesssettings", "com.oplus.vip"));
    private static final ArrayList<String> SETTINGS_SUB_ACTIVITY_PKG_LIST = new ArrayList<>(Arrays.asList("com.oplus.safecenter", "com.oplus.securitypermission", "com.android.permissioncontroller", "com.oplus.multiapp", "com.oplus.apprecover", PackageNames.SCENE_SERVICE, "com.oplus.trafficmonitor", "com.oplus.synergy", "com.oplus.wallpapers", "com.oplus.notificationmanager", "com.oplus.battery", "com.oplus.uxdesign", FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS));
    private static final ArrayList<String> ZOOM_WINDOW_GUIDE_PKG_LIST = new ArrayList<>(Arrays.asList("com.tencent.mm", "com.tencent.mobileqq", "com.android.mms", "com.ss.android.ugc.aweme", "com.kuaishou.nebula", "com.smile.gifmaker", OplusKeyboardShortcutsDataSourceConstants.FILE_MANAGER_PACKAGE_NAME, "com.heytap.browser", "com.ss.android.ugc.aweme.lite", "com.dragon.read", "com.tencent.mtt", "com.chaoxing.mobile", "com.tencent.qqmusic", "com.tencent.tmgp.pubgmhd", "com.alibaba.android.rimet", "com.sina.weibo", "com.coloros.note", "com.xuexiaoyi.xxy", "com.xingin.xhs", "com.tencent.qqlive"));
    private static final ArrayList<String> SPLIT_SCREEN_GUIDE_PKG_LIST = new ArrayList<>(Arrays.asList("com.tencent.mm", "com.ss.android.ugc.aweme", "com.kuaishou.nebula", "com.smile.gifmaker", "com.ss.android.ugc.aweme.lite", "com.xunmeng.pinduoduo", "com.android.mms", "com.heytap.browser", "com.tencent.mobileqq", "com.taobao.taobao", "com.ss.android.article.news", "com.baidu.searchbox", "com.ss.android.ugc.live", "com.ss.android.article.lite", "com.qiyi.video", "com.alibaba.android.rimet", "com.tencent.mtt", OplusKeyboardShortcutsDataSourceConstants.CALCULATOR_PACKAGE_NAME, "com.dragon.read", "com.tencent.news"));
    private static volatile GestureGuideManager instance = null;
    private final String SPLIT_SCREEN_GUIDE = "splitScreen_gesture_guide";
    private final String SPLIT_SCREEN_GUIDE_COUNTS = "splitScreen_gesture_guide_counts";
    private final String SPLIT_SCREEN_GUIDE_LAST_TIME = "splitScreen_gesture_guide_last_time";
    private final String ZOOM_WINDOW_GUIDE = "zoom_window_guide";
    private final String ZOOM_WINDOW_GUIDE_COUNTS = "zoom_window_guide_counts";
    private final String ZOOM_WINDOW_GUIDE_LAST_TIME = "zoom_window_guide_last_time";
    private final String COLD_START_COUNTS = "cold_start_counts";

    private GestureGuideManager(Context context) {
        this.mContext = context;
        this.mMainHandler = new Handler(this.mContext.getMainLooper());
        this.mView = new GestureGuideView(this.mContext);
        this.isBigFoldDevice = SplitToggleHelper.getInstance().mIsFoldDevice && !SplitToggleHelper.getInstance().mIsFlipDevice;
        this.isPadDevice = SplitToggleHelper.getInstance().mIsTabletDevice;
        registerFoldModeChangeObserver();
    }

    private String getGuideType(OplusAppEnterInfo oplusAppEnterInfo) {
        long j;
        long j2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.d(TAG, "getGuideType curTime = " + dateFormat(jCurrentTimeMillis));
        if (isSupportSplitScreen(oplusAppEnterInfo.targetName)) {
            int counts = getCounts("splitScreen_gesture_guide_counts");
            ExifInterface$$ExternalSyntheticOutline1.m(ListPopupWindow$$ExternalSyntheticOutline0.m(counts, "getGuideType splitScreenGuideCounts = ", " pkg = "), oplusAppEnterInfo.targetName, TAG);
            if (counts == 0) {
                return "splitScreen_gesture_guide";
            }
            j = ONE_MONTH;
            j2 = TWO_WEAK;
            if (counts == 1) {
                int counts2 = getCounts(TWO_SPLII_DOWN_COUNTS);
                ExifInterface$$ExternalSyntheticOutline1.m(counts2, "getGuideType two_split_down_counts = ", TAG);
                if (counts2 < 3) {
                    long playedTime = getPlayedTime("splitScreen_gesture_guide_last_time");
                    Log.d(TAG, "getGuideType splitScreen_gesture_guide_last_time lastShowTime = " + dateFormat(playedTime));
                    if (jCurrentTimeMillis >= playedTime + TWO_WEAK) {
                        clearCounts(TWO_SPLII_DOWN_COUNTS);
                        return "splitScreen_gesture_guide";
                    }
                }
            } else if (counts == 2) {
                int counts3 = getCounts(TWO_SPLII_DOWN_COUNTS);
                ExifInterface$$ExternalSyntheticOutline1.m(counts3, "getGuideType two_split_down_counts = ", TAG);
                if (counts3 < 3) {
                    long playedTime2 = getPlayedTime("splitScreen_gesture_guide_last_time");
                    Log.d(TAG, "getGuideType splitScreen_gesture_guide_last_time lastShowTime = " + dateFormat(playedTime2));
                    if (jCurrentTimeMillis >= playedTime2 + ONE_MONTH) {
                        clearCounts(TWO_SPLII_DOWN_COUNTS);
                        return "splitScreen_gesture_guide";
                    }
                }
            }
        } else {
            j = ONE_MONTH;
            j2 = TWO_WEAK;
        }
        if (!isSupportZoomWindow(oplusAppEnterInfo.targetName)) {
            return null;
        }
        int counts4 = getCounts("zoom_window_guide_counts");
        ExifInterface$$ExternalSyntheticOutline1.m(ListPopupWindow$$ExternalSyntheticOutline0.m(counts4, "getGuideType zoomWindowGuideCounts = ", " pkg = "), oplusAppEnterInfo.targetName, TAG);
        if (counts4 == 0) {
            return "zoom_window_guide";
        }
        if (counts4 == 1) {
            int counts5 = getCounts(FOUR_DRAG_WINDOW_END_COUNTS);
            ExifInterface$$ExternalSyntheticOutline1.m(counts5, "getGuideType four_drag_window_end_counts = ", TAG);
            if (counts5 >= 3) {
                return null;
            }
            long playedTime3 = getPlayedTime("zoom_window_guide_last_time");
            Log.d(TAG, "getGuideType zoom_window_guide_last_time lastShowTime = " + dateFormat(playedTime3));
            if (jCurrentTimeMillis < playedTime3 + j2) {
                return null;
            }
            clearCounts(FOUR_DRAG_WINDOW_END_COUNTS);
            return "zoom_window_guide";
        }
        if (counts4 != 2) {
            return null;
        }
        int counts6 = getCounts(FOUR_DRAG_WINDOW_END_COUNTS);
        ExifInterface$$ExternalSyntheticOutline1.m(counts6, "getGuideType four_drag_window_end_counts = ", TAG);
        if (counts6 >= 3) {
            return null;
        }
        long playedTime4 = getPlayedTime("zoom_window_guide_last_time");
        Log.d(TAG, "getGuideType zoom_window_guide_last_time lastShowTime = " + dateFormat(playedTime4));
        if (jCurrentTimeMillis < playedTime4 + j) {
            return null;
        }
        clearCounts(FOUR_DRAG_WINDOW_END_COUNTS);
        return "zoom_window_guide";
    }

    public static GestureGuideManager getInstance(Context context) {
        if (instance == null) {
            synchronized (GestureGuideManager.class) {
                try {
                    if (instance == null) {
                        instance = new GestureGuideManager(context);
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    private boolean isFullScreenWindowMode(int i) {
        return i == 1 || i == 120;
    }

    private boolean isSupportSplitScreen(String str) {
        return SPLIT_SCREEN_GUIDE_PKG_LIST.contains(str) && FlexibleUtils.isSplitScreenEnabled(this.mContext);
    }

    private boolean isSupportZoomWindow(String str) {
        return ZOOM_WINDOW_GUIDE_PKG_LIST.contains(str) && FlexibleUtils.isZoomWindowEnabled(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeGestureGuideIfNeed$0() {
        this.mView.hide();
    }

    private boolean onSettingsCompactWindow(OplusAppEnterInfo oplusAppEnterInfo) {
        return oplusAppEnterInfo != null && SETTINGS_SUB_ACTIVITY_PKG_LIST.contains(oplusAppEnterInfo.targetName) && oplusAppEnterInfo.windowMode == 120;
    }

    private void registerFoldModeChangeObserver() {
        this.mContext.getContentResolver().registerContentObserver(Settings.Global.getUriFor("oplus_system_folding_mode"), false, new ContentObserver(this.mMainHandler) { // from class: com.android.wm.shell.splitscreen.tips.GestureGuideManager.2
            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri) {
                if (GestureGuideManager.this.mView != null && GestureGuideManager.this.mView.isShown()) {
                    GestureGuideManager.this.mView.hide();
                } else if (GestureGuideManager.this.showGuide != null) {
                    GestureGuideManager.this.mMainHandler.removeCallbacks(GestureGuideManager.this.showGuide);
                }
                super.onChange(z, uri);
            }
        });
    }

    private boolean shouldShowGuide(OplusAppEnterInfo oplusAppEnterInfo, String str) {
        if ("zoom_window_guide".equals(str) && FullscreenTaskIndicatorManager.isPanoramaWorkBranchEnable()) {
            Log.d(TAG, " don't show zoom guide while panorama work branch enable.");
            return false;
        }
        if (this.isPadDevice || (this.isBigFoldDevice && !DisplayFoldObserver.getInstance().mDisplayFolded)) {
            if (this.isPadDevice && "splitScreen_gesture_guide".equals(str) && this.mContext.getResources().getConfiguration().orientation != 2) {
                Log.d(TAG, " don't show split screen guide while pad device not in landscape.");
                return false;
            }
            if (!this.mView.isShown() && oplusAppEnterInfo.firstStart && !UNGUIDE_PKG_LIST.contains(oplusAppEnterInfo.targetName) && !onSettingsCompactWindow(oplusAppEnterInfo) && isFullScreenWindowMode(oplusAppEnterInfo.windowMode)) {
                boolean zIsSupportSplitScreen = isSupportSplitScreen(oplusAppEnterInfo.targetName);
                boolean zIsSupportZoomWindow = isSupportZoomWindow(oplusAppEnterInfo.targetName);
                if (!zIsSupportSplitScreen && !zIsSupportZoomWindow) {
                    Log.d(TAG, " pkg = " + oplusAppEnterInfo.targetName + " does not support split-screen or zoom-window.");
                    return false;
                }
                boolean zFlexibleWindowManager_isInPocketStudio = ReflectionHelper.FlexibleWindowManager_isInPocketStudio();
                String str2 = oplusAppEnterInfo.targetName;
                if (zFlexibleWindowManager_isInPocketStudio) {
                    LogUtil.debugD(TAG, "pkg = " + str2 + "does not show guide in pocket studio");
                    return false;
                }
                recordCounts(str2 + "_coldStart");
                int counts = getCounts(oplusAppEnterInfo.targetName + "_coldStart");
                if (counts >= 3) {
                    return true;
                }
                ExifInterface$$ExternalSyntheticOutline1.m(ListPopupWindow$$ExternalSyntheticOutline0.m(counts, "coldStartCounts = ", " less than 3. pkg = "), oplusAppEnterInfo.targetName, TAG);
                return false;
            }
        }
        return false;
    }

    public void clearCounts(String str) {
        Fragment$5$$ExternalSyntheticOutline0.m("clearCounts key = ", str, TAG);
        StackDividerSharedPreferenceHelper.getInstance(this.mContext).mSharedPreference.edit().putInt(str, 0).apply();
    }

    public String dateFormat(long j) {
        return MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "");
    }

    public int getCounts(String str) {
        return StackDividerSharedPreferenceHelper.getInstance(this.mContext).mSharedPreference.getInt(str, 0);
    }

    public long getPlayedTime(String str) {
        return StackDividerSharedPreferenceHelper.getInstance(this.mContext).mSharedPreference.getLong(str, 0L);
    }

    public boolean isKeyGuardOrPowerOff() {
        return this.mIsKeyGuardOrPowerOff;
    }

    public void recordCounts(String str) {
        if (this.isBigFoldDevice || this.isPadDevice) {
            int i = StackDividerSharedPreferenceHelper.getInstance(this.mContext).mSharedPreference.getInt(str, 0);
            if (i < 3) {
                i++;
                StackDividerSharedPreferenceHelper.getInstance(this.mContext).mSharedPreference.edit().putInt(str, i).apply();
            }
            Log.d(TAG, "recordCounts key = " + str + " counts = " + i);
        }
    }

    public void recordPlayedTime(String str, long j) {
        StackDividerSharedPreferenceHelper.getInstance(this.mContext).mSharedPreference.edit().putLong(str, j).apply();
        Log.d(TAG, "recordPlayedTime key = " + str + " time = " + dateFormat(j));
    }

    public void removeGestureGuideIfNeed() {
        if (this.mMainHandler.hasCallbacks(this.showGuide)) {
            this.mMainHandler.removeCallbacks(this.showGuide);
        }
        GestureGuideView gestureGuideView = this.mView;
        if (gestureGuideView == null || !gestureGuideView.isShown()) {
            return;
        }
        Log.d(TAG, "removeGestureGuide");
        Handler handler = this.mMainHandler;
        GestureGuideManager$$ExternalSyntheticLambda0 gestureGuideManager$$ExternalSyntheticLambda0 = new GestureGuideManager$$ExternalSyntheticLambda0();
        gestureGuideManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(gestureGuideManager$$ExternalSyntheticLambda0);
    }

    public void setIsKeyGuardOrPowerOff(boolean z) {
        this.mIsKeyGuardOrPowerOff = z;
    }

    public void showGestureGuideIfNeed(final OplusAppEnterInfo oplusAppEnterInfo) {
        int i;
        int i2;
        String str;
        String str2;
        if (oplusAppEnterInfo == null) {
            Log.d(TAG, " don't showGestureGuide for null OplusAppEnterInfo .");
            return;
        }
        final String guideType = getGuideType(oplusAppEnterInfo);
        if (guideType == null) {
            Log.d(TAG, " don't showGestureGuide for null showGuideType .");
            return;
        }
        if (shouldShowGuide(oplusAppEnterInfo, guideType) && !this.mIsKeyGuardOrPowerOff) {
            if ("splitScreen_gesture_guide".equals(guideType)) {
                if (this.isBigFoldDevice) {
                    i = R.raw.split_screen_gesture_guide_animation;
                    i2 = R.string.split_screen_double_finger_gesture_guide_tip;
                } else {
                    if (!this.isPadDevice || this.mContext.getResources().getConfiguration().orientation != 2) {
                        return;
                    }
                    i = R.raw.split_screen_gesture_guide_animation_tablet;
                    i2 = R.string.split_screen_double_finger_gesture_guide_tip;
                }
                str = "splitScreen_gesture_guide_last_time";
                str2 = "splitScreen_gesture_guide_counts";
            } else {
                if (!"zoom_window_guide".equals(guideType)) {
                    Log.d(TAG, " don't showGestureGuide for type = ".concat(guideType));
                    return;
                }
                i = R.raw.zoom_gesture_guide_animation;
                i2 = R.string.zoom_gesture_guide_tip;
                str = "zoom_window_guide_last_time";
                str2 = "zoom_window_guide_counts";
            }
            final String str3 = str;
            final String str4 = str2;
            final int i3 = i;
            final int i4 = i2;
            Log.d(TAG, " showGestureGuide for pkg = " + oplusAppEnterInfo.targetName + ", type = " + guideType);
            Runnable runnable = new Runnable() { // from class: com.android.wm.shell.splitscreen.tips.GestureGuideManager.1
                @Override // java.lang.Runnable
                public void run() {
                    if (GestureGuideManager.this.isPadDevice && GestureGuideManager.this.mContext.getResources().getConfiguration().orientation == 1 && "splitScreen_gesture_guide".equals(guideType)) {
                        return;
                    }
                    boolean z = GestureGuideManager.this.mIsKeyGuardOrPowerOff;
                    GestureGuideManager gestureGuideManager = GestureGuideManager.this;
                    if (z) {
                        gestureGuideManager.removeGestureGuideIfNeed();
                        return;
                    }
                    gestureGuideManager.mView.initView(i3, i4);
                    GestureGuideManager.this.mView.setShowForSpecialPkg(oplusAppEnterInfo.targetName);
                    if (GestureGuideManager.this.mView.show()) {
                        GestureGuideManager.this.recordPlayedTime(str3, System.currentTimeMillis());
                        GestureGuideManager.this.recordCounts(str4);
                    }
                }
            };
            this.showGuide = runnable;
            this.mMainHandler.postDelayed(runnable, 3000L);
        }
    }
}
