package com.oplus.flashback.manager;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.provider.Settings;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import com.oplus.flashback.FlashBackModule;
import com.oplus.flashback.base.BgHandlerThread;
import com.oplus.flashback.model.bean.RateLimitInfo;
import com.oplus.flashback.model.bean.RusItemInfo;
import com.oplus.flashback.model.data.FlashViewsImpl;
import com.oplus.flashback.settings.utils.SettingsUtils;
import com.oplus.flashback.utils.DumpHelper;
import com.oplus.flashback.utils.IDumper;
import com.oplus.flashback.utils.LogUtils;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ConfigurationManager implements IDumper {
    private static final String APP_FEATURE_AIR_VIEW_DISABLE = "com.oplus.floatassistant.air_view_disable";
    private static final String DEFAULT = "default";
    private static final String KEY_HAS_SHOW_GUIDE_VIEWS = "has_show_guide_views";
    public static final String KEY_UPLOAD_DATE = "track_set_upload_date";
    public static final String KEY_UPLOAD_TIME = "track_set_upload_time";
    public static final String NAME_PREFERENCE_FILE = "data_flash_views";
    public static final String PACKAGENAME_AIRVIEW = "com.coloros.floatassistant";
    public static final String PACKAGENAME_MEITUAN = "com.sankuai.meituan";
    public static final String PACKAGENAME_MINIMAP = "com.autonavi.minimap";
    public static final String PACKAGENAME_SWIGGY = "in.swiggy.android";
    public static final String PACKAGENAME_SYSTEMUI = "com.android.systemui";
    public static final String PACKAGENAME_ZOMATO = "com.application.zomato";
    private static final String TAG = "ConfigurationManager";
    public static boolean mDebugShowInForeground = false;
    public static boolean mDebugSupportAll = false;
    public static boolean mFeatureEnable = true;
    public static final ConfigurationManager INSTANCE = new ConfigurationManager();
    private static final HashMap<String, RusItemInfo> mSupportAppMap = new HashMap<>();

    public static void dumpAll(PrintWriter printWriter) {
        FlavorsHelper.INSTANCE.dump(printWriter);
        printWriter.println("ConfigurationManager:");
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  FeatureEnable: "), mFeatureEnable, printWriter, "  SupportAll: "), mDebugSupportAll, printWriter, "  ShowInForeground: ");
        sbM.append(mDebugShowInForeground);
        printWriter.println(sbM.toString());
        printWriter.println("  Support App:");
        HashMap<String, RusItemInfo> map = mSupportAppMap;
        synchronized (map) {
            Iterator<Map.Entry<String, RusItemInfo>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                printWriter.println("    " + it.next());
            }
        }
    }

    public static final ArrayList<String> getCheckedAppList(Context context) throws PackageManager.NameNotFoundException {
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> supportInstalledAppList = getSupportInstalledAppList(context);
        int size = supportInstalledAppList.size();
        int i = 0;
        while (i < size) {
            String str = supportInstalledAppList.get(i);
            i++;
            String str2 = str;
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str2, 0);
                RusItemInfo infoMayNull = getInfoMayNull(str2);
                if (infoMayNull != null && infoMayNull.isSupport(String.valueOf(packageInfo.getLongVersionCode()))) {
                    arrayList.add(str2);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return arrayList;
    }

    public static final RusItemInfo getForRateLimiter(String str) {
        HashMap<String, RusItemInfo> map = mSupportAppMap;
        synchronized (map) {
            RusItemInfo rusItemInfo = map.get(str);
            if (rusItemInfo == null) {
                return map.get("default");
            }
            ConcurrentHashMap<String, RateLimitInfo> rateLimitInfos = rusItemInfo.getRateLimitInfos();
            if (rateLimitInfos != null && !rateLimitInfos.isEmpty()) {
                return map.get(str);
            }
            return map.get("default");
        }
    }

    public static final RusItemInfo getInfoMayNull(String str) {
        RusItemInfo rusItemInfo;
        HashMap<String, RusItemInfo> map = mSupportAppMap;
        synchronized (map) {
            rusItemInfo = map.get(str);
        }
        return rusItemInfo;
    }

    public static final ArrayList<String> getSupportInstalledAppList(Context context) {
        RusItemInfo rusItemInfo;
        ArrayList<String> arrayList = new ArrayList<>();
        HashMap<String, RusItemInfo> map = mSupportAppMap;
        synchronized (map) {
            for (String str : map.keySet()) {
                try {
                    if (context.getPackageManager().getPackageInfo(str, 0) != null && (rusItemInfo = mSupportAppMap.get(str)) != null && rusItemInfo.regionCheck()) {
                        arrayList.add(str);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
        }
        return arrayList;
    }

    public static final boolean getUserEnableFromSharedPreferences(Context context, String str) {
        return SettingsUtils.getToggleState(context, str) == 1;
    }

    public static final boolean isFirstTimeShowFlashViews(Context context) {
        INSTANCE.getClass();
        return context.getSharedPreferences(NAME_PREFERENCE_FILE, 0).getInt(KEY_HAS_SHOW_GUIDE_VIEWS, 0) != 3;
    }

    public static final boolean isSupportFlashViews(Context context, int i) throws PackageManager.NameNotFoundException {
        if (mDebugSupportAll) {
            return true;
        }
        String[] packagesForUid = context.getPackageManager().getPackagesForUid(i);
        if (packagesForUid != null) {
            for (String str : packagesForUid) {
                if (isSupportFlashViews(str)) {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
                    RusItemInfo infoMayNull = getInfoMayNull(str);
                    if (infoMayNull != null && infoMayNull.isSupport(String.valueOf(packageInfo.getLongVersionCode()))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean isSupportMultiViews(String str) {
        boolean z;
        HashMap<String, RusItemInfo> map = mSupportAppMap;
        synchronized (map) {
            RusItemInfo rusItemInfo = map.get(str);
            z = rusItemInfo != null ? rusItemInfo.supportMultiViews : false;
        }
        return z;
    }

    public static final void setCheckedOnClick(Context context, String str) {
        if (context == null) {
            return;
        }
        synchronized (mSupportAppMap) {
            try {
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
                    RusItemInfo infoMayNull = getInfoMayNull(str);
                    if (infoMayNull == null || !infoMayNull.isSupport(String.valueOf(packageInfo.getLongVersionCode()))) {
                        if (LogUtils.DEBUG_ALL) {
                            LogUtils.d(TAG, "set package " + str + " true");
                        }
                        RusItemInfo infoMayNull2 = getInfoMayNull(str);
                        if (infoMayNull2 != null) {
                            infoMayNull2.setUserEnable(true);
                        }
                        INSTANCE.getClass();
                        Settings.Secure.putInt(context.getContentResolver(), str, 1);
                    } else {
                        if (LogUtils.DEBUG_ALL) {
                            LogUtils.d(TAG, "set package " + str + " false");
                        }
                        RusItemInfo infoMayNull3 = getInfoMayNull(str);
                        if (infoMayNull3 != null) {
                            infoMayNull3.setUserEnable(false);
                        }
                        INSTANCE.getClass();
                        Settings.Secure.putInt(context.getContentResolver(), str, 0);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    LogUtils.d(TAG, "Throw NameNotFoundException: " + e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        FlashBackManager flashBackManager = FlashBackManager.INSTANCE;
        ConfigurationManager$$ExternalSyntheticLambda1 configurationManager$$ExternalSyntheticLambda1 = new ConfigurationManager$$ExternalSyntheticLambda1();
        configurationManager$$ExternalSyntheticLambda1.f$0 = str;
        VarHandle.storeStoreFence();
        flashBackManager.forAllElementsWithRemove(configurationManager$$ExternalSyntheticLambda1);
    }

    public static final void setFeatureEnable(Context context, boolean z) {
        mFeatureEnable = z;
        Settings.Secure.putInt(context.getContentResolver(), "air_view_toggle", z ? 1 : 0);
        if (z) {
            return;
        }
        FlashBackManager.INSTANCE.forAllElementsWithRemove(new ConfigurationManager$$ExternalSyntheticLambda2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean setFeatureEnable$lambda$0(FlashViewsImpl flashViewsImpl) {
        flashViewsImpl.destroy(FlashViewsImpl.REASON_SETTINGS, true);
        return Boolean.TRUE;
    }

    public static final void update(HashMap<String, RusItemInfo> map) {
        HashMap<String, RusItemInfo> map2 = mSupportAppMap;
        synchronized (map2) {
            map2.clear();
            map2.putAll(map);
        }
    }

    public static void updateMultiViewApp(String str, boolean z) {
        HashMap<String, RusItemInfo> map = mSupportAppMap;
        synchronized (map) {
            try {
                RusItemInfo rusItemInfo = map.get(str);
                if (rusItemInfo != null) {
                    rusItemInfo.supportMultiViews = z;
                } else {
                    map.put(str, new RusItemInfo(str, z, false, false));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b9  */
    @Override // com.oplus.flashback.utils.IDumper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dump(java.io.PrintWriter r6, java.lang.String... r7) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.manager.ConfigurationManager.dump(java.io.PrintWriter, java.lang.String[]):void");
    }

    public final void dumpRateLimitInfo(PrintWriter printWriter) {
        for (Map.Entry<String, RusItemInfo> entry : mSupportAppMap.entrySet()) {
            String key = entry.getKey();
            RusItemInfo value = entry.getValue();
            printWriter.println("    " + key + ':');
            for (Map.Entry<String, RateLimitInfo> entry2 : value.getRateLimitInfos().entrySet()) {
                String key2 = entry2.getKey();
                RateLimitInfo value2 = entry2.getValue();
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("      ", key2, ":(");
                sbM.append(value2.getPermitsPerSecond());
                sbM.append(", ");
                sbM.append(value2.getMaxBurstSeconds());
                sbM.append(')');
                printWriter.println(sbM.toString());
            }
        }
    }

    public final void hasShowGuide(Context context) {
        setFlagOfShowFlashViews(context, 1);
    }

    public final void hasShowHideTips(Context context) {
        setFlagOfShowFlashViews(context, 3);
    }

    public final void hasShowReturnTips(Context context) {
        setFlagOfShowFlashViews(context, 2);
    }

    @Override // com.oplus.flashback.utils.IDumper
    public void help(PrintWriter printWriter) {
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "ConfigurationManager:", "1. adb shell dumpsys activity service FlashViewsService config", "2. adb shell dumpsys activity service FlashViewsService config all", "4. adb shell dumpsys activity service FlashViewsService config check PACKAGE");
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "3. adb shell dumpsys activity service FlashViewsService config +/- PACKAGE", "4. adb shell dumpsys activity service FlashViewsService config mv +/- PACKAGE", "5. adb shell dumpsys activity service FlashViewsService config supportAll 0/1", "6. adb shell dumpsys activity service FlashViewsService config showfore 0/1");
        printWriter.println("7. adb shell dumpsys activity service FlashViewsService config flavor 0/1/2");
        printWriter.println("8. adb shell dumpsys activity service FlashViewsService config region 0/1");
        printWriter.println("8. adb shell dumpsys activity service FlashViewsService config regionMark CN");
    }

    public final void initEnv(Context context) {
        StringBuilder sb = new StringBuilder("initEnv isExpRegion : ");
        FlavorsHelper.INSTANCE.getClass();
        sb.append(FlavorsHelper.isExpRegion);
        LogUtils.d(TAG, sb.toString());
        setFeatureEnable(context, true);
        DumpHelper.registerDumper(FantasyWindowDBConstants.ClientField.CONFIG, this);
    }

    public final boolean isAirViewFeatureDisable(Context context) {
        boolean zIsFeatureSupport = AppFeatureProviderUtils.isFeatureSupport(context.getContentResolver(), AppFeatureProviderUtils.FeatureID.STATIC_COMPONENT, APP_FEATURE_AIR_VIEW_DISABLE);
        if (LogUtils.DEBUG_ALL) {
            ConfigurationManager$$ExternalSyntheticOutline0.m("checkAppFeature com.oplus.floatassistant.air_view_disable : ", FlashBackModule.TAG, zIsFeatureSupport);
        }
        return zIsFeatureSupport;
    }

    public final void setFlagOfShowFlashViews(Context context, int i) {
        Handler handler = BgHandlerThread.getInstance().getHandler();
        ConfigurationManager$$ExternalSyntheticLambda3 configurationManager$$ExternalSyntheticLambda3 = new ConfigurationManager$$ExternalSyntheticLambda3();
        configurationManager$$ExternalSyntheticLambda3.f$0 = i;
        configurationManager$$ExternalSyntheticLambda3.f$1 = context;
        VarHandle.storeStoreFence();
        handler.post(configurationManager$$ExternalSyntheticLambda3);
    }

    public final boolean shouldShowGuide(Context context) {
        return context.getSharedPreferences(NAME_PREFERENCE_FILE, 0).getInt(KEY_HAS_SHOW_GUIDE_VIEWS, 0) < 1;
    }

    public final boolean shouldShowHideTips(Context context) {
        return context.getSharedPreferences(NAME_PREFERENCE_FILE, 0).getInt(KEY_HAS_SHOW_GUIDE_VIEWS, 0) < 3;
    }

    public final boolean shouldShowReturnTips(Context context) {
        return context.getSharedPreferences(NAME_PREFERENCE_FILE, 0).getInt(KEY_HAS_SHOW_GUIDE_VIEWS, 0) < 2;
    }

    public static final boolean isSupportFlashViews(String str) {
        RusItemInfo infoMayNull;
        if (mDebugSupportAll) {
            return true;
        }
        RusItemInfo infoMayNull2 = getInfoMayNull(str);
        return infoMayNull2 != null && infoMayNull2.userEnable && (infoMayNull = getInfoMayNull(str)) != null && infoMayNull.regionCheck();
    }
}
