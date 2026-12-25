package com.oplus.splitscreen.util;

import android.content.Context;
import android.util.Log;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import androidx.compose.ui.node.LayoutNode$$ExternalSyntheticOutline0;
import com.oplus.splitscreen.OplusAmEncryptionUtils;
import com.oplus.splitscreen.observer.SplitScreenFingersObserver;
import com.oplus.util.OplusTrackProxyUtil;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class StackDividerStatisticUtils {
    public static final SplitScreenMenuOperationInfo sSplitScreenMenuOperationInfo;
    public static final SplitScreenUsagesInfo sSplitScreenUsagesInfo;
    public static SplitTrack sSplitTrack;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SplitScreenMenuOperationInfo {
        public int mDragSplitLine;
        public int mOpenSplitMenu;
        public String mPrimaryPkg;
        public int mSaveSplitCombination;
        public String mSecondaryPkg;
        public int mSwitchSplitScreen;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SplitScreenUsagesInfo {
        public Map mBottomAppUsagesInfoMap;
        public String mBottomUsagePkgName;
        public long mBottomUsageStartTime;
        public boolean mInit;
        public long mSplitWindowStartTime;
        public long mSplitWindowTotalDuration;
        public String mUpAppUsagePkgName;
        public long mUpAppUsageStartTime;
        public Map mUpAppUsagesInfoMap;

        public String getBottomAppUsagesInfo() {
            String strConcat = "";
            for (Map.Entry entry : ((HashMap) this.mBottomAppUsagesInfoMap).entrySet()) {
                long jLongValue = ((Long) entry.getValue()).longValue();
                if (jLongValue >= 1) {
                    StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(strConcat);
                    sbM.append((String) entry.getKey());
                    strConcat = (sbM.toString() + "##" + jLongValue).concat("&&");
                }
            }
            return strConcat.length() > 0 ? LayoutNode$$ExternalSyntheticOutline0.m(2, 0, strConcat) : strConcat;
        }

        public String getUpAppUsagesInfo() {
            String strConcat = "";
            for (Map.Entry entry : ((HashMap) this.mUpAppUsagesInfoMap).entrySet()) {
                long jLongValue = ((Long) entry.getValue()).longValue();
                if (jLongValue >= 1) {
                    StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(strConcat);
                    sbM.append((String) entry.getKey());
                    strConcat = (sbM.toString() + "##" + jLongValue).concat("&&");
                }
            }
            return strConcat.length() > 0 ? LayoutNode$$ExternalSyntheticOutline0.m(2, 0, strConcat) : strConcat;
        }

        public void setBottomAppUsagesInfo(long j) {
            if (this.mBottomUsageStartTime == 0 || !this.mBottomAppUsagesInfoMap.containsKey(this.mBottomUsagePkgName)) {
                return;
            }
            Map map = this.mBottomAppUsagesInfoMap;
            String str = this.mBottomUsagePkgName;
            map.put(str, Long.valueOf((((Long) map.get(str)).longValue() + j) - this.mBottomUsageStartTime));
            this.mBottomUsageStartTime = 0L;
        }

        public final void setBottomAppUsagesStartTimeAndPkgName(long j, String str) {
            if (this.mBottomAppUsagesInfoMap.isEmpty()) {
                this.mBottomUsageStartTime = j;
            }
            if (!this.mBottomAppUsagesInfoMap.containsKey(str)) {
                this.mBottomAppUsagesInfoMap.put(str, 0L);
            }
            this.mBottomUsagePkgName = str;
        }

        public void setSplitWindowStartTime(long j) {
            this.mInit = true;
            this.mSplitWindowStartTime = j;
        }

        public void setSplitWindowTotalDuration(long j) {
            long j2 = this.mSplitWindowStartTime;
            if (j2 == 0) {
                return;
            }
            this.mSplitWindowTotalDuration = j - j2;
        }

        public final void setUpAppUsageStartTimeAndPkgName(long j, String str) {
            if (this.mUpAppUsagesInfoMap.isEmpty()) {
                this.mUpAppUsageStartTime = j;
            }
            if (!this.mUpAppUsagesInfoMap.containsKey(str)) {
                this.mUpAppUsagesInfoMap.put(str, 0L);
            }
            this.mUpAppUsagePkgName = str;
        }

        public void setUpAppUsagesInfo(long j) {
            if (this.mUpAppUsageStartTime == 0 || !this.mUpAppUsagesInfoMap.containsKey(this.mUpAppUsagePkgName)) {
                return;
            }
            Map map = this.mUpAppUsagesInfoMap;
            String str = this.mUpAppUsagePkgName;
            map.put(str, Long.valueOf((((Long) map.get(str)).longValue() + j) - this.mUpAppUsageStartTime));
            this.mUpAppUsageStartTime = 0L;
        }
    }

    static {
        SplitScreenMenuOperationInfo splitScreenMenuOperationInfo = new SplitScreenMenuOperationInfo();
        splitScreenMenuOperationInfo.mOpenSplitMenu = 0;
        splitScreenMenuOperationInfo.mSwitchSplitScreen = 0;
        splitScreenMenuOperationInfo.mDragSplitLine = 0;
        splitScreenMenuOperationInfo.mSaveSplitCombination = 0;
        sSplitScreenMenuOperationInfo = splitScreenMenuOperationInfo;
        SplitScreenUsagesInfo splitScreenUsagesInfo = new SplitScreenUsagesInfo();
        splitScreenUsagesInfo.mUpAppUsagesInfoMap = new HashMap();
        splitScreenUsagesInfo.mBottomAppUsagesInfoMap = new HashMap();
        splitScreenUsagesInfo.mSplitWindowTotalDuration = 0L;
        splitScreenUsagesInfo.mSplitWindowStartTime = 0L;
        splitScreenUsagesInfo.mUpAppUsageStartTime = 0L;
        splitScreenUsagesInfo.mBottomUsageStartTime = 0L;
        splitScreenUsagesInfo.mUpAppUsagePkgName = "";
        splitScreenUsagesInfo.mBottomUsagePkgName = "";
        splitScreenUsagesInfo.mInit = false;
        sSplitScreenUsagesInfo = splitScreenUsagesInfo;
    }

    public static SplitScreenMenuOperationInfo getSplitScreenMenuOperationInfo() {
        return sSplitScreenMenuOperationInfo;
    }

    public static SplitScreenUsagesInfo getSplitScreenUsagesInfo() {
        return sSplitScreenUsagesInfo;
    }

    public static void onSplitScreenControlBar(Context context, String str, String str2) {
        HashMap map = new HashMap();
        map.put("action", str);
        map.put("pkg", OplusAmEncryptionUtils.getPackageNameHash(str2));
        LogUtil.debugD("SplitScreeenStaticsUtils", "onSplitScreenControlBar(), eventID:split_screen_bar,logMap" + map);
        try {
            OplusTrackProxyUtil.onCommonSplitScreen(context, "split_screen_bar", map);
        } catch (NoSuchMethodError unused) {
            Log.e("StackDividerStatisticUtils", "onSplitScreenControlBar no method onCommon!!");
        }
    }

    public static void onSplitScreenLaunched(int i, Context context) {
        HashMap map = new HashMap();
        map.put("start_style", i != 1 ? i != 2 ? i != 3 ? i != 5 ? "-1" : "4" : "3" : "2" : "1");
        LogUtil.debugD("SplitScreeenStaticsUtils", "onSplitScreenLaunched(), eventID:split_screen_launch,logMap:" + map);
        try {
            OplusTrackProxyUtil.onCommonSplitScreen(context, "split_screen_launch", map);
        } catch (NoSuchMethodError unused) {
            Log.e("StackDividerStatisticUtils", "OplusTrack no method onCommon!!");
        }
    }

    public static void onSplitScreenUndockInfo(Context context, int i, String str) {
        HashMap map = new HashMap();
        map.put("pkg_name", str);
        map.put("start_style", i + "");
        LogUtil.debugD("SplitScreeenStaticsUtils", "onSplitScreenUndockInfo(), eventID:split_screen_undock_info,logMap" + map);
        try {
            OplusTrackProxyUtil.onCommonSplitScreen(context, "split_screen_undock_info", map);
        } catch (NoSuchMethodError unused) {
            Log.e("StackDividerStatisticUtils", "OplusTrack no method onCommon!!");
        }
    }

    public static void updateSplitSwitchStatus() {
        boolean z = SplitScreenFingersObserver.getInstance().mIsSplitScreenFingersEnabled;
        HashMap map = new HashMap();
        map.put("split_screen_setting", z ? "1" : "0");
        SplitTrack splitTrack = sSplitTrack;
        if (splitTrack != null) {
            splitTrack.setTrackEvent("20232", "20232001", "split_screen_setting", map);
        }
        LogUtil.debugD("SplitScreeenStaticsUtils", "updateSplitSwitchStatus(), eventID:split_screen_setting logMap:" + map);
    }
}
