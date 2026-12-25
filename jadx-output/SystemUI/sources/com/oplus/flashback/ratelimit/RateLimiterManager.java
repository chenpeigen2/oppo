package com.oplus.flashback.ratelimit;

import android.os.IBinder;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.oplus.flashback.base.Repository;
import com.oplus.flashback.manager.ConfigurationManager;
import com.oplus.flashback.manager.FlashBackManager;
import com.oplus.flashback.model.bean.RateLimitInfo;
import com.oplus.flashback.model.bean.RusItemInfo;
import com.oplus.flashback.model.data.FlashViewsImpl;
import com.oplus.flashback.utils.DumpHelper;
import com.oplus.flashback.utils.IDumper;
import com.oplus.flashback.utils.LogUtils;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RateLimiterManager implements IDumper {
    private static final String DEFAULT = "default";
    public static final RateLimiterManager INSTANCE;
    private static final String TAG = "RateLimiter";
    private static final ConcurrentHashMap<String, RateLimiter> mAddViewsLimiters;
    private static final ConcurrentHashMap<String, ConcurrentHashMap<String, RateLimitInfo>> mDefaultRateLimitInfos;
    public static boolean mFeatureEnable = true;
    private static final ConcurrentHashMap<IBinder, ConcurrentHashMap<String, RateLimiter>> mRateLimiters;

    static {
        RateLimiterManager rateLimiterManager = new RateLimiterManager();
        INSTANCE = rateLimiterManager;
        mAddViewsLimiters = new ConcurrentHashMap<>();
        mRateLimiters = new ConcurrentHashMap<>();
        ConcurrentHashMap<String, ConcurrentHashMap<String, RateLimitInfo>> concurrentHashMap = new ConcurrentHashMap<>();
        mDefaultRateLimitInfos = concurrentHashMap;
        ConcurrentHashMap<String, RateLimitInfo> concurrentHashMap2 = new ConcurrentHashMap<>();
        concurrentHashMap2.put(Repository.FUNC_ADDVIEWS, new RateLimitInfo(Repository.FUNC_ADDVIEWS, 1.0d, 1.0d));
        concurrentHashMap2.put(Repository.FUNC_SHOWVIEWS, new RateLimitInfo(Repository.FUNC_SHOWVIEWS, 0.5d, 1.0d));
        concurrentHashMap2.put(Repository.FUNC_HIDEVIEWS, new RateLimitInfo(Repository.FUNC_HIDEVIEWS, 0.5d, 1.0d));
        concurrentHashMap2.put("destroy", new RateLimitInfo("destroy", 1.0d, 1.0d));
        concurrentHashMap2.put("activity", new RateLimitInfo("activity", 1.0d, 5.0d));
        concurrentHashMap2.put("state", new RateLimitInfo("state", 1.0d, 5.0d));
        concurrentHashMap2.put(Repository.FUNC_REQUEST_FOCUS, new RateLimitInfo(Repository.FUNC_REQUEST_FOCUS, 0.34d, 3.0d));
        concurrentHashMap2.put("action", new RateLimitInfo("action", 12.0d, 3.0d));
        concurrentHashMap.put("default", concurrentHashMap2);
        DumpHelper.registerDumper("rate", rateLimiterManager);
    }

    public static RateLimiter createRateLimiter(String str, String str2) {
        return RateLimiter.Companion.create(getRateLimitInfo(str, str2).getPermitsPerSecond(), getRateLimitInfo(str, str2).getMaxBurstSeconds());
    }

    public static void dumpCur(PrintWriter printWriter) {
        String appName;
        printWriter.println("  Current rate limiter:");
        for (Map.Entry<IBinder, ConcurrentHashMap<String, RateLimiter>> entry : mRateLimiters.entrySet()) {
            IBinder key = entry.getKey();
            ConcurrentHashMap<String, RateLimiter> value = entry.getValue();
            FlashViewsImpl flashViewsImpl = (FlashViewsImpl) FlashBackManager.INSTANCE.getElement(key);
            if (flashViewsImpl == null || (appName = flashViewsImpl.getAppName()) == null) {
                appName = "";
            }
            printWriter.println("    " + appName + '@' + key + ':');
            ConcurrentHashMap<String, RateLimiter> concurrentHashMap = mAddViewsLimiters;
            if (concurrentHashMap.containsKey(appName)) {
                printWriter.println("      (addViews=" + concurrentHashMap.get(appName) + ')');
            }
            Iterator<Map.Entry<String, RateLimiter>> it = value.entrySet().iterator();
            while (it.hasNext()) {
                printWriter.println("      (" + it.next() + ')');
            }
        }
    }

    public static void dumpInfo(PrintWriter printWriter) {
        printWriter.println("  Default Rate limiter info:");
        for (Map.Entry<String, ConcurrentHashMap<String, RateLimitInfo>> entry : mDefaultRateLimitInfos.entrySet()) {
            String key = entry.getKey();
            ConcurrentHashMap<String, RateLimitInfo> value = entry.getValue();
            printWriter.println("    " + key + ':');
            for (Map.Entry<String, RateLimitInfo> entry2 : value.entrySet()) {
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
        printWriter.println("  Rate limiter info:");
        ConfigurationManager.INSTANCE.dumpRateLimitInfo(printWriter);
    }

    public static RateLimitInfo getRateLimitInfo(String str, String str2) {
        RusItemInfo forRateLimiter = ConfigurationManager.getForRateLimiter(str2);
        ConcurrentHashMap<String, RateLimitInfo> rateLimitInfos = forRateLimiter != null ? forRateLimiter.getRateLimitInfos() : null;
        if (rateLimitInfos != null && rateLimitInfos.containsKey(str)) {
            RateLimitInfo rateLimitInfo = rateLimitInfos.get(str);
            rateLimitInfo.getClass();
            return rateLimitInfo;
        }
        if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_CONFIG) {
            LogUtils.d(TAG, CarZone$$ExternalSyntheticOutline0.m("getRateLimitInfo ", str, ", ", str2, " for default"));
        }
        ConcurrentHashMap<String, RateLimitInfo> concurrentHashMap = mDefaultRateLimitInfos.get("default");
        RateLimitInfo rateLimitInfo2 = concurrentHashMap != null ? concurrentHashMap.get(str) : null;
        if (rateLimitInfo2 != null) {
            return rateLimitInfo2;
        }
        LogUtils.d(TAG, CarZone$$ExternalSyntheticOutline0.m("getRateLimitInfo ", str, ", ", str2, " but func is not valid!"));
        return new RateLimitInfo(str, 1.0d, 1.0d);
    }

    public final boolean canAcquire(IBinder iBinder, String str, String str2, int i) {
        if (!mFeatureEnable) {
            return true;
        }
        ConcurrentHashMap<IBinder, ConcurrentHashMap<String, RateLimiter>> concurrentHashMap = mRateLimiters;
        ConcurrentHashMap<String, RateLimiter> concurrentHashMap2 = concurrentHashMap.get(iBinder);
        if (concurrentHashMap2 == null || concurrentHashMap2.isEmpty()) {
            concurrentHashMap2 = new ConcurrentHashMap<>();
            concurrentHashMap.put(iBinder, concurrentHashMap2);
            concurrentHashMap2.put(str, createRateLimiter(str, str2));
        } else if (!concurrentHashMap2.containsKey(str)) {
            concurrentHashMap2.put(str, createRateLimiter(str, str2));
        }
        RateLimiter rateLimiter = concurrentHashMap2.get(str);
        if (rateLimiter != null) {
            return rateLimiter.tryAcquire(i, 0L, TimeUnit.MILLISECONDS);
        }
        return false;
    }

    public final boolean canAcquireForAddViews(String str) {
        if (!mFeatureEnable) {
            return true;
        }
        ConcurrentHashMap<String, RateLimiter> concurrentHashMap = mAddViewsLimiters;
        boolean zContainsKey = concurrentHashMap.containsKey(str);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (zContainsKey) {
            RateLimiter rateLimiter = concurrentHashMap.get(str);
            if (rateLimiter != null) {
                return rateLimiter.tryAcquire(1, 0L, timeUnit);
            }
            return false;
        }
        concurrentHashMap.put(str, createRateLimiter(Repository.FUNC_ADDVIEWS, str));
        RateLimiter rateLimiter2 = concurrentHashMap.get(str);
        rateLimiter2.getClass();
        return rateLimiter2.tryAcquire(1, 0L, timeUnit);
    }

    public final void clearRecord(IBinder iBinder) {
        mRateLimiters.remove(iBinder);
    }

    @Override // com.oplus.flashback.utils.IDumper
    public void dump(PrintWriter printWriter, String... strArr) {
        if (strArr.length == 0 || strArr.length == 1) {
            printWriter.println("RateLimiterManager: feature enable=" + mFeatureEnable);
            dumpCur(printWriter);
            dumpInfo(printWriter);
            return;
        }
        if (strArr.length == 2) {
            String str = strArr[1];
            int iHashCode = str.hashCode();
            if (iHashCode != 48) {
                if (iHashCode != 49) {
                    if (iHashCode == 98880) {
                        if (str.equals("cur")) {
                            dumpCur(printWriter);
                            return;
                        }
                        return;
                    } else {
                        if (iHashCode == 3237038 && str.equals("info")) {
                            dumpInfo(printWriter);
                            return;
                        }
                        return;
                    }
                }
                if (!str.equals("1")) {
                    return;
                }
            } else if (!str.equals("0")) {
                return;
            }
            mFeatureEnable = !Intrinsics.areEqual(strArr[1], "0");
        }
    }

    @Override // com.oplus.flashback.utils.IDumper
    public void help(PrintWriter printWriter) {
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "RateLimiter:", "1. adb shell dumpsys activity service FlashViewsService rate", "2. adb shell dumpsys activity service FlashViewsService rate 0/1", "3. adb shell dumpsys activity service FlashViewsService rate cur");
        printWriter.println("4. adb shell dumpsys activity service FlashViewsService rate info");
    }

    public final boolean canAcquire(IBinder iBinder, String str, String str2) {
        if (mFeatureEnable) {
            return canAcquire(iBinder, str, str2, 1);
        }
        return true;
    }
}
