package com.oplus.drs.statistics;

import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import com.oplus.drs.statistics.agent.AtomAgent;
import com.oplus.drs.statistics.agent.CommonAgent;
import com.oplus.drs.statistics.agent.DebugAgent;
import com.oplus.drs.statistics.agent.OnEventAgent;
import com.oplus.drs.statistics.agent.PageVisitAgent;
import com.oplus.drs.statistics.agent.StaticPeriodDataRecord;
import com.oplus.drs.statistics.data.CommonBatchBean;
import com.oplus.drs.statistics.data.CommonBean;
import com.oplus.drs.statistics.data.PeriodDataBean;
import com.oplus.drs.statistics.data.SettingKeyBean;
import com.oplus.drs.statistics.data.SettingKeyDataBean;
import com.oplus.drs.statistics.record.AppLifecycleCallbacks;
import com.oplus.drs.statistics.storage.PreferenceHandler;
import com.oplus.drs.statistics.strategy.ChattyEventTracker;
import com.oplus.drs.statistics.strategy.RequestFireWall;
import com.oplus.drs.statistics.strategy.WorkThread;
import com.oplus.drs.statistics.util.LogUtil;
import com.oplus.drs.statistics.util.VersionUtil;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusTrack {
    public static final int FLAG_SEND_TO_ATOM = 2;
    public static final int FLAG_SEND_TO_DCS = 1;
    public static final Map instanceCache;
    public static volatile long sDumpEventEnabledCheckTime;
    public static volatile StatisticsExceptionHandler sExceptionHandler;
    public static final RequestFireWall sFireWall;
    public String appCode;
    public static final Pattern EVENTID_PATTERN = Pattern.compile("^[a-zA-Z0-9\\_\\-]{1,64}$");
    public static volatile int sDumpEventEnabledState = -1;
    public static final PageVisitAgent sPageVisitAgent = new PageVisitAgent();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.OplusTrack$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusTrack this$0;
        public /* synthetic */ CommonBean val$commonBean;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    CommonAgent.recordCommon(this.val$commonBean.getContext(), this.this$0.appCode, this.val$commonBean);
                    break;
                default:
                    AtomAgent.recordAtomCommon(this.val$commonBean.getContext(), this.this$0.appCode, this.val$commonBean);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.OplusTrack$10, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass10 implements Runnable {
        public /* synthetic */ OplusTrack this$0;
        public /* synthetic */ Context val$context;
        public /* synthetic */ Map val$eventMap;
        public /* synthetic */ String val$remark;
        public /* synthetic */ String val$setId;
        public /* synthetic */ String val$setValue;
        public /* synthetic */ int val$statId;
        public /* synthetic */ int val$uploadMode;

        @Override // java.lang.Runnable
        public final void run() {
            OnEventAgent.onStaticEvent(this.val$context, this.this$0.appCode, this.val$uploadMode, this.val$statId, this.val$setId, this.val$setValue, this.val$remark, this.val$eventMap);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.OplusTrack$11, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass11 implements Runnable {
        public /* synthetic */ OplusTrack this$0;
        public /* synthetic */ Context val$context;
        public /* synthetic */ String val$eventID;
        public /* synthetic */ Map val$eventMap;
        public /* synthetic */ String val$eventTag;

        @Override // java.lang.Runnable
        public final void run() {
            OnEventAgent.onKVEventStart(this.val$context, this.this$0.appCode, this.val$eventID, this.val$eventMap, this.val$eventTag);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.OplusTrack$15, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass15 implements Runnable {
        public /* synthetic */ String val$appCode;
        public /* synthetic */ Context val$context;
        public /* synthetic */ boolean val$isDebug;

        @Override // java.lang.Runnable
        public final void run() {
            DebugAgent.setDebug(this.val$context, this.val$appCode, this.val$isDebug);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.OplusTrack$3, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass3 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusTrack this$0;
        public /* synthetic */ CommonBean val$bean;
        public /* synthetic */ Context val$context;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    StaticPeriodDataRecord.updateData(this.val$context, this.this$0.appCode, (PeriodDataBean) this.val$bean);
                    break;
                default:
                    StaticPeriodDataRecord.updateSettingKeyList(this.val$context, this.this$0.appCode, (SettingKeyDataBean) this.val$bean);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.OplusTrack$5, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass5 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusTrack this$0;
        public /* synthetic */ Context val$context;
        public /* synthetic */ String val$eventID;
        public /* synthetic */ Object val$eventTag;

        public /* synthetic */ AnonymousClass5(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    OnEventAgent.onEventStart(this.val$context, this.this$0.appCode, this.val$eventID, (String) this.val$eventTag);
                    break;
                case 1:
                    OnEventAgent.onKVEventEnd(this.val$context, this.this$0.appCode, this.val$eventID, (String) this.val$eventTag);
                    break;
                case 2:
                    OnEventAgent.onEventEnd(this.val$context, this.this$0.appCode, this.val$eventID, (String) this.val$eventTag);
                    break;
                default:
                    OnEventAgent.onKVEventStart(this.val$context, this.this$0.appCode, this.val$eventID, (Map) this.val$eventTag, "");
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.OplusTrack$6, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass6 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusTrack this$0;
        public /* synthetic */ Context val$context;
        public /* synthetic */ String val$eventID;

        public /* synthetic */ AnonymousClass6(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    OnEventAgent.onEventStart(this.val$context, this.this$0.appCode, this.val$eventID, "");
                    break;
                case 1:
                    OnEventAgent.onKVEventEnd(this.val$context, this.this$0.appCode, this.val$eventID, "");
                    break;
                default:
                    OnEventAgent.onEventEnd(this.val$context, this.this$0.appCode, this.val$eventID, "");
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.OplusTrack$9, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass9 implements Runnable {
        public /* synthetic */ OplusTrack this$0;
        public /* synthetic */ Context val$context;
        public /* synthetic */ Map val$eventMap;
        public /* synthetic */ Map val$infoMap;
        public /* synthetic */ int val$statId;
        public /* synthetic */ int val$uploadMode;

        @Override // java.lang.Runnable
        public final void run() {
            OnEventAgent.onDynamicEvent(this.val$context, this.this$0.appCode, this.val$uploadMode, this.val$statId, this.val$infoMap, this.val$eventMap);
        }
    }

    static {
        int iMax = Math.max(120, 0);
        long jMax = Math.max(120000L, 0L);
        RequestFireWall requestFireWall = new RequestFireWall();
        requestFireWall.mLimit = iMax;
        requestFireWall.mPeriod = jMax;
        requestFireWall.mRequestQueueMap = new LruCache(100);
        VarHandle.storeStoreFence();
        sFireWall = requestFireWall;
        instanceCache = new ConcurrentHashMap();
    }

    public static boolean formatCheck(String str, String str2) {
        if (str == null) {
            LogUtil.e("OplusTrack", "EventID is null!");
            return false;
        }
        if (!EVENTID_PATTERN.matcher(str).find()) {
            LogUtil.e("OplusTrack", "EventID format error!");
            return false;
        }
        if (str2 != null) {
            return true;
        }
        LogUtil.e("OplusTrack", "EventTag format error!");
        return false;
    }

    public static OplusTrack getInstance(String str) {
        OplusTrack oplusTrack;
        if (TextUtils.isEmpty(str)) {
            a$$ExternalSyntheticBUOutline0.m("appCode is empty.");
            return null;
        }
        Map map = instanceCache;
        OplusTrack oplusTrack2 = (OplusTrack) map.get(str);
        if (oplusTrack2 != null) {
            return oplusTrack2;
        }
        synchronized (OplusTrack.class) {
            try {
                oplusTrack = (OplusTrack) map.get(str);
                if (oplusTrack == null) {
                    oplusTrack = new OplusTrack();
                    oplusTrack.appCode = str;
                    map.put(str, oplusTrack);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oplusTrack;
    }

    public static String getLogMapForDump(CommonBean commonBean) {
        try {
            String logMap = commonBean.getLogMap();
            if (logMap != null) {
                return logMap;
            }
            LogUtil.w("OplusTrack", "read logMap for dump: logMap is null");
            return "null";
        } catch (Exception e) {
            LogUtil.w("OplusTrack", "read logMap for dump failed: " + e);
            return "<dump_err:" + e.getClass().getSimpleName() + ">";
        }
    }

    public static void logDumpInLines(String str, String str2) {
        try {
            String str3 = str + ", logMap=" + str2;
            if (str3.length() <= 3072) {
                Log.i("OplusTrack-OplusTrack", str3);
                return;
            }
            Log.i("OplusTrack-OplusTrack", str + ", logMapLen=" + str2.length());
            int length = (str2.length() + 3007) / 3008;
            int i = 0;
            while (i < length) {
                int i2 = i * 3008;
                int iMin = Math.min(i2 + 3008, str2.length());
                StringBuilder sb = new StringBuilder();
                sb.append("onCommon dump logMap[");
                i++;
                sb.append(i);
                sb.append("/");
                sb.append(length);
                sb.append("]: ");
                sb.append(str2.substring(i2, iMin));
                Log.i("OplusTrack-OplusTrack", sb.toString());
            }
        } catch (Exception e) {
            LogUtil.e("OplusTrack", "logDumpInLines failed: " + e);
        }
    }

    public static void onDebug(Context context, String str, boolean z) {
        try {
            LogUtil.setDebug(z);
            LogUtil.d("OplusTrack", "packageName:" + context.getPackageName() + ",isDebug:" + z);
            if (LogUtil.isDebug) {
                AnonymousClass15 anonymousClass15 = new AnonymousClass15();
                anonymousClass15.val$context = context;
                anonymousClass15.val$appCode = str;
                anonymousClass15.val$isDebug = z;
                VarHandle.storeStoreFence();
                WorkThread.execute(anonymousClass15);
            }
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    public static synchronized void onError(Context context, String str) {
        try {
            LogUtil.d("OplusTrack", "onError...");
            if (sExceptionHandler == null) {
                sExceptionHandler = new StatisticsExceptionHandler(context, str);
                sExceptionHandler.setStatisticsExceptionHandler();
            }
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    public static void removeSsoID(Context context) {
        try {
            LogUtil.d("OplusTrack", "removeSsoID");
            PreferenceHandler.setSsoID(context);
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    public static void setDebug(boolean z) {
        try {
            LogUtil.setDebug(z);
            LogUtil.d("OplusTrack", "onDebug (no context) sdk and dcs isDebug:" + z);
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    public static void setSessionTimeOut(Context context, int i) {
        LogUtil.d("OplusTrack", "setSession timeout is " + i);
        if (i > 0) {
            try {
                PreferenceHandler.sMemoryPref.mMemoryPref.put("session.timeout", String.valueOf(i));
            } catch (Exception e) {
                LogUtil.e("OplusTrack", e.toString());
            }
        }
    }

    public static void setSsoID(Context context, String str) {
        LogUtil.d("OplusTrack", "setSsoid ssoid is " + str);
        if (TextUtils.isEmpty(str) || str.equals("null")) {
            str = "0";
        }
        try {
            PreferenceHandler.sMemoryPref.setString("ssoid", str);
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    public final void dumpEventIfEnabled(CommonBean commonBean, int i) {
        Context context = commonBean.getContext();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = sDumpEventEnabledState;
        if (i2 == -1 || jCurrentTimeMillis - sDumpEventEnabledCheckTime >= 60000) {
            if (context != null) {
                try {
                    int i3 = Settings.Global.getInt(context.getContentResolver(), "drs_track_log", 0) == 1 ? 1 : 0;
                    sDumpEventEnabledState = i3;
                    sDumpEventEnabledCheckTime = jCurrentTimeMillis;
                    if (i3 != 1) {
                        return;
                    }
                } catch (Exception e) {
                    LogUtil.w("OplusTrack", "read dump switch failed: " + e);
                    sDumpEventEnabledState = 0;
                    sDumpEventEnabledCheckTime = jCurrentTimeMillis;
                    return;
                }
            } else {
                if (i2 == -1) {
                    LogUtil.w("OplusTrack", "read dump switch skipped: context is null, no cache");
                    return;
                }
                LogUtil.w("OplusTrack", "read dump switch skipped: context is null, use stale cache=" + i2);
                if (i2 != 1) {
                    return;
                }
            }
        } else if (i2 != 1) {
            return;
        }
        try {
            logDumpInLines("onCommon dump: appCode=" + this.appCode + ", logTag=" + commonBean.getLogTag() + ", eventID=" + commonBean.getEventID() + ", flagSendTo=" + i, getLogMapForDump(commonBean));
        } catch (Exception e2) {
            LogUtil.e("OplusTrack", "onCommon dump failed: " + e2);
        }
    }

    public void init(Context context, OTrackConfig oTrackConfig, boolean z) {
        Application application;
        if (context instanceof Application) {
            application = (Application) context;
        } else {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                applicationContext = context;
            }
            application = applicationContext instanceof Application ? (Application) applicationContext : null;
        }
        if (application != null) {
            AppLifecycleCallbacks appLifecycleCallbacks = AppLifecycleCallbacks.getInstance();
            synchronized (appLifecycleCallbacks) {
                if (!appLifecycleCallbacks.hasInit) {
                    application.registerActivityLifecycleCallbacks(appLifecycleCallbacks);
                    appLifecycleCallbacks.hasInit = true;
                }
            }
        }
        OTrackContext.createIfNeed(this.appCode, context, oTrackConfig);
        OTrackContext.setCatPassed(z);
        if (oTrackConfig != null) {
            LogUtil.setDebug(oTrackConfig.getEnv() == 1);
        }
        onError(context, this.appCode);
    }

    public boolean isSupportStaticData(Context context) {
        return VersionUtil.isSupportPeriodData(context);
    }

    public boolean onCommon(CommonBean commonBean, int i) {
        StringBuilder sb = new StringBuilder();
        String str = this.appCode;
        sb.append(str);
        sb.append("_");
        sb.append(commonBean.getLogTag());
        sb.append("_");
        sb.append(commonBean.getEventID());
        String string = sb.toString();
        RequestFireWall requestFireWall = sFireWall;
        long j = requestFireWall.mPeriod;
        Queue linkedList = (Queue) requestFireWall.mRequestQueueMap.get(string);
        if (linkedList == null) {
            linkedList = new LinkedList();
            requestFireWall.mRequestQueueMap.put(string, linkedList);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        linkedList.add(Long.valueOf(jElapsedRealtime));
        for (Long l = (Long) linkedList.peek(); l != null && l.longValue() < jElapsedRealtime - j; l = (Long) linkedList.peek()) {
            linkedList.poll();
        }
        long size = linkedList.size();
        long j2 = requestFireWall.mLimit;
        int i2 = 0;
        int i3 = 1;
        boolean z = size <= j2;
        if (!z && size % 10 == 1) {
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j2, "Chatty!!! Allow ", "/");
            sbM.append(j);
            sbM.append("ms, but ");
            sbM.append(string);
            sbM.append(" request ");
            sbM.append(size);
            sbM.append(" in the recent period.");
            LogUtil.w("FireWall", sbM.toString());
        }
        if (!z) {
            ChattyEventTracker chattyEventTracker = ChattyEventTracker.getInstance();
            chattyEventTracker.getClass();
            Context context = commonBean.getContext();
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ChattyEventTracker.AnonymousClass1 anonymousClass1 = new ChattyEventTracker.AnonymousClass1();
            anonymousClass1.this$0 = chattyEventTracker;
            anonymousClass1.val$finalContext = context;
            anonymousClass1.val$finalAppId = str;
            anonymousClass1.val$finalTrackInfo = commonBean;
            VarHandle.storeStoreFence();
            WorkThread.execute(anonymousClass1);
            return false;
        }
        try {
            commonBean.getLogTag();
            commonBean.getEventID();
            dumpEventIfEnabled(commonBean, i);
            if ((i & 1) == 1) {
                AnonymousClass1 anonymousClass12 = new AnonymousClass1(i2);
                anonymousClass12.this$0 = this;
                anonymousClass12.val$commonBean = commonBean;
                VarHandle.storeStoreFence();
                WorkThread.execute(anonymousClass12);
            }
            if ((i & 2) == 2) {
                AnonymousClass1 anonymousClass13 = new AnonymousClass1(i3);
                anonymousClass13.this$0 = this;
                anonymousClass13.val$commonBean = commonBean;
                VarHandle.storeStoreFence();
                WorkThread.execute(anonymousClass13);
            }
            return true;
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
            return false;
        }
    }

    public boolean onCommonBatch(Context context, String str, String str2, String str3, List<Map<String, String>> list, int i) {
        CommonBatchBean commonBatchBean = new CommonBatchBean(context);
        commonBatchBean.setAppId(str);
        commonBatchBean.setLogTag(str2);
        commonBatchBean.setEventID(str3);
        commonBatchBean.setLogMap(list);
        return onCommon(commonBatchBean, i);
    }

    @Deprecated
    public void onDynamicEvent(Context context, int i, int i2, Map<String, String> map, Map<String, String> map2) {
        try {
            LogUtil.d("OplusTrack", "onDynamicEvent uploadMode:" + i + ",statId:" + i2);
            AnonymousClass9 anonymousClass9 = new AnonymousClass9();
            anonymousClass9.this$0 = this;
            anonymousClass9.val$context = context;
            anonymousClass9.val$uploadMode = i;
            anonymousClass9.val$statId = i2;
            anonymousClass9.val$infoMap = map;
            anonymousClass9.val$eventMap = map2;
            VarHandle.storeStoreFence();
            WorkThread.execute(anonymousClass9);
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    @Deprecated
    public void onEventEnd(Context context, String str, String str2) {
        try {
            LogUtil.d("OplusTrack", "onEventEnd eventID:" + str + ",eventTag:" + str2);
            if (formatCheck(str, str2)) {
                AnonymousClass5 anonymousClass5 = new AnonymousClass5(2);
                anonymousClass5.this$0 = this;
                anonymousClass5.val$context = context;
                anonymousClass5.val$eventID = str;
                anonymousClass5.val$eventTag = str2;
                VarHandle.storeStoreFence();
                WorkThread.execute(anonymousClass5);
            }
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    @Deprecated
    public void onEventStart(Context context, String str, String str2) {
        try {
            LogUtil.d("OplusTrack", "onEventStart eventID:" + str + ",eventTag:" + str2);
            if (formatCheck(str, str2)) {
                AnonymousClass5 anonymousClass5 = new AnonymousClass5(0);
                anonymousClass5.this$0 = this;
                anonymousClass5.val$context = context;
                anonymousClass5.val$eventID = str;
                anonymousClass5.val$eventTag = str2;
                VarHandle.storeStoreFence();
                WorkThread.execute(anonymousClass5);
            }
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    public void onKVEventEnd(Context context, String str, String str2) {
        try {
            LogUtil.d("OplusTrack", "onKVEventEnd eventID:" + str + ",eventTag:" + str2);
            if (formatCheck(str, str2)) {
                AnonymousClass5 anonymousClass5 = new AnonymousClass5(1);
                anonymousClass5.this$0 = this;
                anonymousClass5.val$context = context;
                anonymousClass5.val$eventID = str;
                anonymousClass5.val$eventTag = str2;
                VarHandle.storeStoreFence();
                WorkThread.execute(anonymousClass5);
            }
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    public void onKVEventStart(Context context, String str, Map<String, String> map, String str2) {
        try {
            LogUtil.d("OplusTrack", "onKVEventStart eventID:" + str + ",eventTag:" + str2 + ",eventMap:" + map);
            if (formatCheck(str, str2)) {
                AnonymousClass11 anonymousClass11 = new AnonymousClass11();
                anonymousClass11.this$0 = this;
                anonymousClass11.val$context = context;
                anonymousClass11.val$eventID = str;
                anonymousClass11.val$eventMap = map;
                anonymousClass11.val$eventTag = str2;
                VarHandle.storeStoreFence();
                WorkThread.execute(anonymousClass11);
            }
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    public void onPause(Context context) {
        try {
            LogUtil.d("OplusTrack", "onPause...");
            sPageVisitAgent.onPause(context, this.appCode);
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    public void onResume(Context context) {
        try {
            LogUtil.d("OplusTrack", "onResume...");
            sPageVisitAgent.onResume(context, this.appCode);
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    public void onSettingKeyUpdate(Context context, SettingKeyDataBean settingKeyDataBean) {
        try {
            LogUtil.d("OplusTrack", "onSettingKeyUpdate logTag:" + settingKeyDataBean.getLogTag() + ", eventID:" + settingKeyDataBean.getEventID() + ", keys:" + settingKeyDataBean.getLogMap());
            if (TextUtils.isEmpty(settingKeyDataBean.getLogTag())) {
                LogUtil.e("OplusTrack", "Send data failed! logTag is null.");
                return;
            }
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(1);
            anonymousClass3.this$0 = this;
            anonymousClass3.val$context = context;
            anonymousClass3.val$bean = settingKeyDataBean;
            VarHandle.storeStoreFence();
            WorkThread.execute(anonymousClass3);
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    @Deprecated
    public boolean onSpecialAppStart(Context context) {
        LogUtil.d("OplusTrack", "onSpecialAppStart appCode:" + this.appCode);
        return onCommon(context, "ClientStart", "ClientStart", null);
    }

    public void onStaticDataUpdate(Context context, PeriodDataBean periodDataBean) {
        try {
            LogUtil.d("OplusTrack", "onStaticDataUpdate logTag:" + periodDataBean.getLogTag() + ", eventID:" + periodDataBean.getEventID());
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(0);
            anonymousClass3.this$0 = this;
            anonymousClass3.val$context = context;
            anonymousClass3.val$bean = periodDataBean;
            VarHandle.storeStoreFence();
            WorkThread.execute(anonymousClass3);
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    @Deprecated
    public void onStaticEvent(Context context, int i, int i2, String str, String str2, String str3, Map<String, String> map) {
        try {
            LogUtil.d("OplusTrack", "onStaticEvent uploadMode:" + i + ",statId:" + i2 + ",setId:" + str + ",setValue:" + str2 + ",remark:" + str3);
            AnonymousClass10 anonymousClass10 = new AnonymousClass10();
            anonymousClass10.this$0 = this;
            anonymousClass10.val$context = context;
            anonymousClass10.val$uploadMode = i;
            anonymousClass10.val$statId = i2;
            anonymousClass10.val$setId = str;
            anonymousClass10.val$setValue = str2;
            anonymousClass10.val$remark = str3;
            anonymousClass10.val$eventMap = map;
            VarHandle.storeStoreFence();
            WorkThread.execute(anonymousClass10);
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    public boolean onCommonBatch(Context context, String str, String str2, List<Map<String, String>> list, int i) {
        return onCommonBatch(context, "", str, str2, list, i);
    }

    public void onStaticDataUpdate(Context context, String str, String str2, Map<String, String> map) {
        PeriodDataBean periodDataBean = new PeriodDataBean(context);
        periodDataBean.setLogTag(str);
        periodDataBean.setEventID(str2);
        periodDataBean.setLogMap(map);
        onStaticDataUpdate(context, periodDataBean);
    }

    @Deprecated
    public void onEventEnd(Context context, String str) {
        try {
            LogUtil.d("OplusTrack", "onEventEnd eventID:" + str);
            if (formatCheck(str, "")) {
                AnonymousClass6 anonymousClass6 = new AnonymousClass6(2);
                anonymousClass6.this$0 = this;
                anonymousClass6.val$context = context;
                anonymousClass6.val$eventID = str;
                VarHandle.storeStoreFence();
                WorkThread.execute(anonymousClass6);
            }
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    @Deprecated
    public void onEventStart(Context context, String str) {
        try {
            LogUtil.d("OplusTrack", "onEventStart eventID:" + str);
            if (formatCheck(str, "")) {
                AnonymousClass6 anonymousClass6 = new AnonymousClass6(0);
                anonymousClass6.this$0 = this;
                anonymousClass6.val$context = context;
                anonymousClass6.val$eventID = str;
                VarHandle.storeStoreFence();
                WorkThread.execute(anonymousClass6);
            }
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    public void onKVEventEnd(Context context, String str) {
        try {
            LogUtil.d("OplusTrack", "onKVEventEnd eventID:" + str);
            if (formatCheck(str, "")) {
                AnonymousClass6 anonymousClass6 = new AnonymousClass6(1);
                anonymousClass6.this$0 = this;
                anonymousClass6.val$context = context;
                anonymousClass6.val$eventID = str;
                VarHandle.storeStoreFence();
                WorkThread.execute(anonymousClass6);
            }
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    public void onKVEventStart(Context context, String str, Map<String, String> map) {
        try {
            LogUtil.d("OplusTrack", "onKVEventStart eventID:" + str);
            if (formatCheck(str, "")) {
                AnonymousClass5 anonymousClass5 = new AnonymousClass5(3);
                anonymousClass5.this$0 = this;
                anonymousClass5.val$context = context;
                anonymousClass5.val$eventID = str;
                anonymousClass5.val$eventTag = map;
                VarHandle.storeStoreFence();
                WorkThread.execute(anonymousClass5);
            }
        } catch (Exception e) {
            LogUtil.e("OplusTrack", e.toString());
        }
    }

    public void init(Context context, boolean z) {
        init(context, null, z);
    }

    public void onSettingKeyUpdate(Context context, String str, String str2, List<SettingKeyBean> list) {
        SettingKeyDataBean settingKeyDataBean = new SettingKeyDataBean(context);
        settingKeyDataBean.setLogTag(str);
        settingKeyDataBean.setEventID(str2);
        settingKeyDataBean.setLogMap(list);
        onSettingKeyUpdate(context, settingKeyDataBean);
    }

    public boolean onCommon(Context context, String str, String str2, Map<String, String> map, int i) {
        CommonBean commonBean = new CommonBean(context);
        commonBean.setLogTag(str);
        commonBean.setEventID(str2);
        commonBean.setLogMap(map);
        return onCommon(commonBean, i);
    }

    public boolean onCommon(Context context, String str, String str2, Map<String, String> map, int i, int i2) {
        CommonBean commonBean = new CommonBean(context);
        commonBean.setLogTag(str);
        commonBean.setEventID(str2);
        commonBean.setLogMap(map);
        commonBean.setAppId(i);
        return onCommon(commonBean, i2);
    }

    public boolean onCommon(Context context, String str, String str2, String str3, Map<String, String> map) {
        CommonBean commonBean = new CommonBean(context);
        commonBean.setAppId(str);
        commonBean.setLogTag(str2);
        commonBean.setEventID(str3);
        commonBean.setLogMap(map);
        return onCommon(commonBean, 1);
    }

    public boolean onCommon(CommonBean commonBean) {
        return onCommon(commonBean, 1);
    }

    public boolean onCommon(Context context, String str, String str2, Map<String, String> map) {
        CommonBean commonBean = new CommonBean(context);
        commonBean.setLogTag(str);
        commonBean.setEventID(str2);
        commonBean.setLogMap(map);
        return onCommon(commonBean, 1);
    }
}
