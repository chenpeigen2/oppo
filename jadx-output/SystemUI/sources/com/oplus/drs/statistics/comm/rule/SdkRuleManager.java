package com.oplus.drs.statistics.comm.rule;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.oplus.drs.core.model.ExceptionInfo;
import com.oplus.drs.core.rule.PrefilterDigestUtil;
import com.oplus.drs.statistics.comm.AppCxt;
import com.oplus.drs.statistics.comm.provider.ProviderIpcClient;
import com.oplus.drs.statistics.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SdkRuleManager {
    public static final ScheduledExecutorService EXECUTOR = Executors.newSingleThreadScheduledExecutor(new AnonymousClass1());
    public AtomicBoolean filterReportScheduled;
    public volatile long periodicSyncIntervalMs;
    public AtomicBoolean receiverRegistered;
    public AnonymousClass2 ruleUpdateReceiver;
    public ConcurrentHashMap states;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.comm.rule.SdkRuleManager$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "drs-sdk-rule-sync");
            thread.setDaemon(true);
            return thread;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.comm.rule.SdkRuleManager$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SdkRuleManager this$0;
        public /* synthetic */ AppRuleState val$state;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                r5 = this;
                int r0 = r5.$r8$classId
                java.lang.String r1 = "periodic"
                r2 = 0
                switch(r0) {
                    case 0: goto L21;
                    case 1: goto L15;
                    default: goto L9;
                }
            L9:
                com.oplus.drs.statistics.comm.rule.SdkRuleManager r0 = r5.this$0
                com.oplus.drs.statistics.comm.rule.SdkRuleManager$AppRuleState r5 = r5.val$state
                java.lang.String r3 = com.oplus.drs.statistics.comm.rule.SdkRuleManager.access$300(r0, r5)
                r0.requestRules(r5, r3, r2, r1)
                return
            L15:
                com.oplus.drs.statistics.comm.rule.SdkRuleManager r0 = r5.this$0
                com.oplus.drs.statistics.comm.rule.SdkRuleManager$AppRuleState r5 = r5.val$state
                java.lang.String r3 = com.oplus.drs.statistics.comm.rule.SdkRuleManager.access$300(r0, r5)
                r0.requestRules(r5, r3, r2, r1)
                return
            L21:
                com.oplus.drs.statistics.comm.rule.SdkRuleManager r0 = r5.this$0
                com.oplus.drs.statistics.comm.rule.SdkRuleManager$AppRuleState r1 = r5.val$state
                java.lang.String r0 = com.oplus.drs.statistics.comm.rule.SdkRuleManager.access$300(r0, r1)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = "initialSync requesting, appId="
                r1.<init>(r3)
                com.oplus.drs.statistics.comm.rule.SdkRuleManager$AppRuleState r3 = r5.val$state
                java.lang.String r3 = r3.appId
                r1.append(r3)
                java.lang.String r3 = ", duidValid="
                r1.append(r3)
                boolean r3 = com.oplus.drs.statistics.comm.rule.SdkRuleManager.isValidDuid(r0)
                r1.append(r3)
                java.lang.String r3 = ", duidSource="
                r1.append(r3)
                com.oplus.drs.statistics.comm.rule.SdkRuleManager r3 = r5.this$0
                com.oplus.drs.statistics.comm.rule.SdkRuleManager$AppRuleState r4 = r5.val$state
                r3.getClass()
                boolean r3 = android.text.TextUtils.isEmpty(r0)
                if (r3 == 0) goto L56
                goto L7c
            L56:
                java.lang.String r3 = r4.latestObservedDuid
                boolean r3 = android.text.TextUtils.isEmpty(r3)
                if (r3 != 0) goto L69
                java.lang.String r3 = r4.latestObservedDuid
                boolean r3 = r0.equals(r3)
                if (r3 == 0) goto L69
                java.lang.String r3 = "latestObservedDuid"
                goto L7e
            L69:
                java.lang.String r3 = r4.lastSyncedDuid
                boolean r3 = android.text.TextUtils.isEmpty(r3)
                if (r3 != 0) goto L7c
                java.lang.String r3 = r4.lastSyncedDuid
                boolean r3 = r0.equals(r3)
                if (r3 == 0) goto L7c
                java.lang.String r3 = "lastSyncedDuid"
                goto L7e
            L7c:
                java.lang.String r3 = "none"
            L7e:
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                java.lang.String r3 = "DRS_SDK_COMMON_SdkRuleManager"
                com.oplus.drs.statistics.util.LogUtil.i(r3, r1)
                com.oplus.drs.statistics.comm.rule.SdkRuleManager r1 = r5.this$0
                com.oplus.drs.statistics.comm.rule.SdkRuleManager$AppRuleState r5 = r5.val$state
                java.lang.String r3 = "init"
                r1.requestRules(r5, r0, r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.drs.statistics.comm.rule.SdkRuleManager.AnonymousClass3.run():void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.comm.rule.SdkRuleManager$6, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass6 implements Runnable {
        public /* synthetic */ SdkRuleManager this$0;
        public /* synthetic */ String val$duid;
        public /* synthetic */ boolean val$forceFull;
        public /* synthetic */ String val$reason;
        public /* synthetic */ AppRuleState val$state;

        /* JADX WARN: Removed duplicated region for block: B:50:0x0144 A[Catch: all -> 0x0142, TryCatch #1 {all -> 0x0142, blocks: (B:53:0x0163, B:47:0x0122, B:50:0x0144), top: B:62:0x0076 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 413
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.drs.statistics.comm.rule.SdkRuleManager.AnonymousClass6.run():void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.comm.rule.SdkRuleManager$7, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass7 implements Runnable {
        public /* synthetic */ SdkRuleManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            for (AppRuleState appRuleState : this.this$0.states.values()) {
                if (appRuleState != null) {
                    String str = appRuleState.appId;
                    int andSet = appRuleState.droppedByStatusCount.getAndSet(0);
                    int andSet2 = appRuleState.droppedBySamplingCount.getAndSet(0);
                    if (andSet > 0) {
                        SdkRuleManager.reportFilteredToServer(andSet, str, "client_prefilter_status_drop");
                    }
                    if (andSet2 > 0) {
                        SdkRuleManager.reportFilteredToServer(andSet2, str, "client_prefilter_sample_drop");
                    }
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class AppRuleState {
        public String appId;
        public volatile boolean debugMode;
        public AtomicInteger droppedBySamplingCount;
        public AtomicInteger droppedByStatusCount;
        public int duidChangeFullSyncCount;
        public long duidChangeWindowStartMs;
        public volatile int eventVersion;
        public volatile String filterDigest;
        public AtomicBoolean initialScheduled;
        public AtomicBoolean initialized;
        public volatile String lastSyncedDuid;
        public volatile String latestObservedDuid;
        public volatile String pendingDuid;
        public volatile boolean pendingForceFull;
        public volatile String pendingReason;
        public volatile ScheduledFuture periodicFuture;
        public volatile boolean prefilterEnabled;
        public volatile boolean refreshPending;
        public volatile boolean requestQueuedOrRunning;
        public volatile String rtDigest;
        public volatile Map rules;
        public volatile int sampleVersion;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class Holder {
        public static final SdkRuleManager INSTANCE;

        /* JADX WARN: Type inference failed for: r1v4, types: [com.oplus.drs.statistics.comm.rule.SdkRuleManager$2] */
        static {
            final SdkRuleManager sdkRuleManager = new SdkRuleManager();
            sdkRuleManager.states = new ConcurrentHashMap();
            sdkRuleManager.receiverRegistered = new AtomicBoolean(false);
            sdkRuleManager.filterReportScheduled = new AtomicBoolean(false);
            sdkRuleManager.periodicSyncIntervalMs = 3600000L;
            sdkRuleManager.ruleUpdateReceiver = new BroadcastReceiver() { // from class: com.oplus.drs.statistics.comm.rule.SdkRuleManager.2
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    AppRuleState appRuleState;
                    if (intent != null && "com.oplus.framework.network.drs.action.DEBUG_MODE_CHANGED".equals(intent.getAction())) {
                        SdkRuleManager sdkRuleManager2 = SdkRuleManager.this;
                        String stringExtra = intent.getStringExtra("extra_debug_mode_app_id");
                        boolean booleanExtra = intent.getBooleanExtra("extra_debug_mode_active", false);
                        LogUtil.i("DRS_SDK_COMMON_SdkRuleManager", "debugMode broadcast received, targetAppId=" + stringExtra + ", active=" + booleanExtra);
                        if (!TextUtils.isEmpty(stringExtra) && (appRuleState = (AppRuleState) sdkRuleManager2.states.get(stringExtra)) != null) {
                            appRuleState.debugMode = booleanExtra;
                            LogUtil.i("DRS_SDK_COMMON_SdkRuleManager", "debugMode updated immediately, appId=" + stringExtra + ", active=" + booleanExtra);
                            return;
                        }
                        for (AppRuleState appRuleState2 : sdkRuleManager2.states.values()) {
                            appRuleState2.debugMode = booleanExtra;
                            LogUtil.i("DRS_SDK_COMMON_SdkRuleManager", "debugMode updated (fallback), appId=" + appRuleState2.appId + ", active=" + booleanExtra);
                        }
                    }
                }
            };
            VarHandle.storeStoreFence();
            INSTANCE = sdkRuleManager;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Rule {
        public boolean dropBySampling;
        public boolean dropByStatus;
        public int uploadType;
    }

    public static String access$300(SdkRuleManager sdkRuleManager, AppRuleState appRuleState) {
        sdkRuleManager.getClass();
        if (appRuleState == null) {
            return null;
        }
        if (isValidDuid(appRuleState.latestObservedDuid)) {
            return appRuleState.latestObservedDuid;
        }
        if (isValidDuid(appRuleState.lastSyncedDuid)) {
            return appRuleState.lastSyncedDuid;
        }
        return null;
    }

    public static SdkRuleManager getInstance() {
        return Holder.INSTANCE;
    }

    public static boolean isValidDuid(String str) {
        return (TextUtils.isEmpty(str) || "0000".equals(str)) ? false : true;
    }

    public static void refreshDigestsFromState(AppRuleState appRuleState) {
        ArrayList arrayList = new ArrayList(Math.max(appRuleState.rules != null ? appRuleState.rules.size() : 0, 0));
        ArrayList arrayList2 = new ArrayList(Math.max(appRuleState.rules != null ? appRuleState.rules.size() : 0, 0));
        if (appRuleState.rules != null) {
            for (Map.Entry entry : appRuleState.rules.entrySet()) {
                if (entry != null && entry.getValue() != null && !TextUtils.isEmpty((CharSequence) entry.getKey())) {
                    Rule rule = (Rule) entry.getValue();
                    boolean z = rule.dropByStatus;
                    int i = !z ? 1 : 0;
                    boolean z2 = rule.dropBySampling;
                    int i2 = !z2 ? 1 : 0;
                    if (z || z2) {
                        StringBuilder sb = new StringBuilder();
                        ConstraintWidget$$ExternalSyntheticOutline0.m(i, (String) entry.getKey(), "|", "|", sb);
                        sb.append(i2);
                        arrayList.add(sb.toString());
                    }
                    if (rule.uploadType == 2) {
                        arrayList2.add((String) entry.getKey());
                    }
                }
            }
        }
        appRuleState.filterDigest = PrefilterDigestUtil.digestOfMutableLines(arrayList);
        appRuleState.rtDigest = PrefilterDigestUtil.digestOfMutableLines(arrayList2);
    }

    public static void reportFilteredToServer(int i, String str, String str2) {
        String json;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ExceptionInfo exceptionInfo = new ExceptionInfo();
            exceptionInfo.appId = str;
            exceptionInfo.eventGroup = "sdk_prefilter";
            exceptionInfo.eventId = str2;
            exceptionInfo.eventTime = jCurrentTimeMillis;
            exceptionInfo.reason = str2 + "|" + i;
            Context orNull = AppCxt.getOrNull();
            if (orNull != null && (json = exceptionInfo.toJson()) != null && !json.isEmpty()) {
                ProviderIpcClient.getInstance(orNull).reportException(json.getBytes(StandardCharsets.UTF_8));
            }
            LogUtil.i("DRS_SDK_COMMON_SdkRuleManager", "reportFiltered: appId=" + str + ", reason=" + str2 + ", count=" + i);
        } catch (Throwable th) {
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("reportFiltered failed: appId=", str, ", reason=", str2, ", error=");
            sbM.append(th.getMessage());
            LogUtil.w("DRS_SDK_COMMON_SdkRuleManager", sbM.toString());
        }
    }

    public final void applySnapshot(AppRuleState appRuleState, String str, String str2) {
        JSONObject jSONObject = new JSONObject(str2);
        appRuleState.prefilterEnabled = jSONObject.optBoolean("prefilterEnabled", true);
        int i = 0;
        appRuleState.debugMode = jSONObject.optBoolean("debugMode", false);
        appRuleState.eventVersion = jSONObject.optInt("eventVersion", 0);
        appRuleState.sampleVersion = jSONObject.optInt("sampleVersion", 0);
        if (jSONObject.has("ruleSyncIntervalMs")) {
            long jOptLong = jSONObject.optLong("ruleSyncIntervalMs", 0L);
            if (jOptLong > 0) {
                long jMax = Math.max(1800000L, jOptLong);
                if (jMax != this.periodicSyncIntervalMs) {
                    long j = this.periodicSyncIntervalMs;
                    this.periodicSyncIntervalMs = jMax;
                    StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "ruleSyncIntervalMs updated: old=", ", new=");
                    sbM.append(jMax);
                    LogUtil.i("DRS_SDK_COMMON_SdkRuleManager", sbM.toString());
                    long j2 = this.periodicSyncIntervalMs;
                    for (AppRuleState appRuleState2 : this.states.values()) {
                        if (appRuleState2 != null) {
                            synchronized (appRuleState2) {
                                try {
                                    if (appRuleState2.periodicFuture != null) {
                                        appRuleState2.periodicFuture.cancel(false);
                                        appRuleState2.periodicFuture = null;
                                    }
                                    ScheduledExecutorService scheduledExecutorService = EXECUTOR;
                                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(2);
                                    anonymousClass3.this$0 = this;
                                    anonymousClass3.val$state = appRuleState2;
                                    VarHandle.storeStoreFence();
                                    appRuleState2.periodicFuture = scheduledExecutorService.scheduleWithFixedDelay(anonymousClass3, j2, j2, TimeUnit.MILLISECONDS);
                                } finally {
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!appRuleState.prefilterEnabled) {
            appRuleState.rules = Collections.EMPTY_MAP;
            boolean zIsEmpty = TextUtils.isEmpty(str);
            boolean z = !zIsEmpty;
            if (!zIsEmpty) {
                appRuleState.lastSyncedDuid = str;
            }
            refreshDigestsFromState(appRuleState);
            LogUtil.d("DRS_SDK_COMMON_SdkRuleManager", "applySnapshot: prefilter disabled, appId=" + appRuleState.appId + ", duidUpdated=" + z);
            return;
        }
        if (jSONObject.optBoolean("notModified", false)) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str);
            boolean z2 = !zIsEmpty2;
            if (!zIsEmpty2) {
                appRuleState.lastSyncedDuid = str;
            }
            StringBuilder sb = new StringBuilder("applySnapshot: notModified, appId=");
            DeviceSettingItem$$ExternalSyntheticOutline0.m(appRuleState.appId, ", duidUpdated=", ", lastSyncedDuidValid=", sb, z2);
            sb.append(isValidDuid(appRuleState.lastSyncedDuid));
            LogUtil.d("DRS_SDK_COMMON_SdkRuleManager", sb.toString());
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rules");
        int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
        HashMap map = new HashMap(length);
        if (jSONArrayOptJSONArray != null) {
            int i2 = 0;
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("eventGroup", "");
                    String strOptString2 = jSONObjectOptJSONObject.optString("eventId", "");
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        int iOptInt = jSONObjectOptJSONObject.optInt("statusDecision", 1);
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("samplingDecision", 1);
                        int iOptInt3 = jSONObjectOptJSONObject.optInt("uploadType", -1);
                        if (iOptInt == 1 && iOptInt2 == 1 && iOptInt3 < 0) {
                            i2++;
                        } else {
                            Rule rule = new Rule();
                            rule.uploadType = -1;
                            rule.dropByStatus = iOptInt == 0;
                            rule.dropBySampling = iOptInt2 == 0;
                            rule.uploadType = iOptInt3;
                            StringBuilder sb2 = new StringBuilder();
                            if (strOptString == null) {
                                strOptString = "";
                            }
                            sb2.append(strOptString);
                            sb2.append("#");
                            if (strOptString2 == null) {
                                strOptString2 = "";
                            }
                            sb2.append(strOptString2);
                            map.put(sb2.toString(), rule);
                        }
                    }
                }
            }
            i = i2;
        }
        appRuleState.rules = map.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(map);
        boolean zIsEmpty3 = TextUtils.isEmpty(str);
        boolean z3 = !zIsEmpty3;
        if (!zIsEmpty3) {
            appRuleState.lastSyncedDuid = str;
        }
        refreshDigestsFromState(appRuleState);
        StringBuilder sb3 = new StringBuilder("applySnapshot: appId=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(length, appRuleState.appId, ", totalFromServer=", ", loadedRules=", sb3);
        sb3.append(map.size());
        sb3.append(", skippedAllAllow=");
        sb3.append(i);
        sb3.append(", requestDuidValid=");
        sb3.append(isValidDuid(str));
        sb3.append(", duidUpdated=");
        sb3.append(z3);
        sb3.append(", lastSyncedDuidValid=");
        sb3.append(isValidDuid(appRuleState.lastSyncedDuid));
        LogUtil.i("DRS_SDK_COMMON_SdkRuleManager", sb3.toString());
    }

    public final AppRuleState getOrCreateState(String str) {
        AppRuleState appRuleState = (AppRuleState) this.states.get(str);
        if (appRuleState != null) {
            return appRuleState;
        }
        AppRuleState appRuleState2 = new AppRuleState();
        appRuleState2.initialized = new AtomicBoolean(false);
        appRuleState2.initialScheduled = new AtomicBoolean(false);
        appRuleState2.prefilterEnabled = true;
        appRuleState2.debugMode = false;
        appRuleState2.lastSyncedDuid = "";
        appRuleState2.latestObservedDuid = "";
        appRuleState2.rules = Collections.EMPTY_MAP;
        appRuleState2.pendingDuid = "";
        appRuleState2.pendingReason = "unknown";
        appRuleState2.duidChangeWindowStartMs = System.currentTimeMillis();
        appRuleState2.droppedByStatusCount = new AtomicInteger(0);
        appRuleState2.droppedBySamplingCount = new AtomicInteger(0);
        appRuleState2.appId = str;
        VarHandle.storeStoreFence();
        AppRuleState appRuleState3 = (AppRuleState) this.states.putIfAbsent(str, appRuleState2);
        return appRuleState3 != null ? appRuleState3 : appRuleState2;
    }

    public final void init(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        int i = 0;
        int i2 = 1;
        if (this.receiverRegistered.compareAndSet(false, true)) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.oplus.framework.network.drs.action.DEBUG_MODE_CHANGED");
            context.registerReceiver(this.ruleUpdateReceiver, intentFilter, 2);
        }
        AppRuleState orCreateState = getOrCreateState(str);
        if (orCreateState.initialized.compareAndSet(false, true)) {
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("init rule manager state, appId=", str, ", appStateCount=");
            sbM.append(this.states.size());
            LogUtil.i("DRS_SDK_COMMON_SdkRuleManager", sbM.toString());
            if (orCreateState.initialScheduled.compareAndSet(false, true)) {
                ScheduledExecutorService scheduledExecutorService = EXECUTOR;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(i);
                anonymousClass3.this$0 = this;
                anonymousClass3.val$state = orCreateState;
                VarHandle.storeStoreFence();
                scheduledExecutorService.execute(anonymousClass3);
            }
            long j = this.periodicSyncIntervalMs;
            synchronized (orCreateState) {
                try {
                    if (orCreateState.periodicFuture == null) {
                        ScheduledExecutorService scheduledExecutorService2 = EXECUTOR;
                        AnonymousClass3 anonymousClass32 = new AnonymousClass3(i2);
                        anonymousClass32.this$0 = this;
                        anonymousClass32.val$state = orCreateState;
                        VarHandle.storeStoreFence();
                        orCreateState.periodicFuture = scheduledExecutorService2.scheduleWithFixedDelay(anonymousClass32, j, j, TimeUnit.MILLISECONDS);
                        LogUtil.i("DRS_SDK_COMMON_SdkRuleManager", "schedulePeriodicSync appId=" + orCreateState.appId + ", intervalMs=" + j);
                    }
                } finally {
                }
            }
            if (this.filterReportScheduled.compareAndSet(false, true)) {
                ScheduledExecutorService scheduledExecutorService3 = EXECUTOR;
                AnonymousClass7 anonymousClass7 = new AnonymousClass7();
                anonymousClass7.this$0 = this;
                VarHandle.storeStoreFence();
                scheduledExecutorService3.scheduleWithFixedDelay(anonymousClass7, 60000L, 60000L, TimeUnit.MILLISECONDS);
            }
        }
    }

    public final void onRequestFinished(AppRuleState appRuleState) {
        boolean z;
        synchronized (appRuleState) {
            if (appRuleState.refreshPending) {
                z = true;
            } else {
                z = false;
                appRuleState.requestQueuedOrRunning = false;
            }
        }
        if (z) {
            scheduleLatestRequest(appRuleState);
        }
    }

    public final void requestRules(AppRuleState appRuleState, String str, boolean z, String str2) {
        boolean z2;
        if (appRuleState == null || TextUtils.isEmpty(appRuleState.appId)) {
            return;
        }
        synchronized (appRuleState) {
            try {
                appRuleState.pendingDuid = str;
                z2 = false;
                appRuleState.pendingForceFull = appRuleState.pendingForceFull || z;
                appRuleState.pendingReason = str2;
                if (appRuleState.requestQueuedOrRunning) {
                    appRuleState.refreshPending = true;
                } else {
                    appRuleState.requestQueuedOrRunning = true;
                    z2 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            scheduleLatestRequest(appRuleState);
        }
    }

    public final void scheduleLatestRequest(AppRuleState appRuleState) {
        String str;
        boolean z;
        String str2;
        synchronized (appRuleState) {
            str = appRuleState.pendingDuid;
            z = appRuleState.pendingForceFull;
            str2 = appRuleState.pendingReason;
            appRuleState.refreshPending = false;
            appRuleState.pendingForceFull = false;
        }
        ScheduledExecutorService scheduledExecutorService = EXECUTOR;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        anonymousClass6.val$state = appRuleState;
        anonymousClass6.val$duid = str;
        anonymousClass6.val$forceFull = z;
        anonymousClass6.val$reason = str2;
        VarHandle.storeStoreFence();
        scheduledExecutorService.execute(anonymousClass6);
    }

    public final boolean shouldUpload(String str, String str2, String str3, String str4) {
        boolean z;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("shouldUpload: pass, empty params, appId=", str, ", group=", str2, ", eventId=");
            sbM.append(str3);
            LogUtil.d("DRS_SDK_COMMON_SdkRuleManager", sbM.toString());
            return true;
        }
        AppRuleState appRuleState = (AppRuleState) this.states.get(str);
        if (appRuleState == null) {
            LogUtil.d("DRS_SDK_COMMON_SdkRuleManager", "shouldUpload: pass, no state for appId=" + str);
            return true;
        }
        if (isValidDuid(str4)) {
            appRuleState.latestObservedDuid = str4;
        }
        if (appRuleState.debugMode) {
            StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("shouldUpload: pass, DRS debugMode active, appId=", str, ", group=", str2, ", eventId=");
            sbM2.append(str3);
            LogUtil.d("DRS_SDK_COMMON_SdkRuleManager", sbM2.toString());
            return true;
        }
        if (!appRuleState.prefilterEnabled) {
            StringBuilder sbM3 = ExifInterface$$ExternalSyntheticOutline1.m("shouldUpload: pass, prefilter disabled, appId=", str, ", group=", str2, ", eventId=");
            sbM3.append(str3);
            LogUtil.d("DRS_SDK_COMMON_SdkRuleManager", sbM3.toString());
            return true;
        }
        Map map = appRuleState.rules;
        StringBuilder sb = new StringBuilder();
        sb.append(str2 == null ? "" : str2);
        sb.append("#");
        sb.append(str3 != null ? str3 : "");
        Rule rule = (Rule) map.get(sb.toString());
        if (rule == null) {
            StringBuilder sbM4 = ExifInterface$$ExternalSyntheticOutline1.m("shouldUpload: pass, rule not found, appId=", str, ", group=", str2, ", eventId=");
            sbM4.append(str3);
            sbM4.append(", ruleMapSize=");
            sbM4.append(map.size());
            sbM4.append(", duidValid=");
            sbM4.append(isValidDuid(str4));
            sbM4.append(", lastSyncedDuidValid=");
            sbM4.append(isValidDuid(appRuleState.lastSyncedDuid));
            LogUtil.d("DRS_SDK_COMMON_SdkRuleManager", sbM4.toString());
            return true;
        }
        if (rule.dropByStatus) {
            StringBuilder sbM5 = ExifInterface$$ExternalSyntheticOutline1.m("shouldUpload: DROP by statusDecision, appId=", str, ", group=", str2, ", eventId=");
            sbM5.append(str3);
            LogUtil.d("DRS_SDK_COMMON_SdkRuleManager", sbM5.toString());
            appRuleState.droppedByStatusCount.incrementAndGet();
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (appRuleState) {
            try {
                if (jCurrentTimeMillis - appRuleState.duidChangeWindowStartMs >= 7200000) {
                    appRuleState.duidChangeWindowStartMs = jCurrentTimeMillis;
                    appRuleState.duidChangeFullSyncCount = 0;
                    z = false;
                } else {
                    z = appRuleState.duidChangeFullSyncCount >= 3;
                }
            } finally {
            }
        }
        if (z) {
            StringBuilder sbM6 = ExifInterface$$ExternalSyntheticOutline1.m("shouldUpload: pass, duid sampling suppressed, appId=", str, ", group=", str2, ", eventId=");
            sbM6.append(str3);
            LogUtil.d("DRS_SDK_COMMON_SdkRuleManager", sbM6.toString());
            return true;
        }
        if (!isValidDuid(str4)) {
            StringBuilder sbM7 = ExifInterface$$ExternalSyntheticOutline1.m("shouldUpload: pass, duid is empty or invalid, appId=", str, ", group=", str2, ", eventId=");
            sbM7.append(str3);
            sbM7.append(", dropBySampling=");
            sbM7.append(rule.dropBySampling);
            LogUtil.d("DRS_SDK_COMMON_SdkRuleManager", sbM7.toString());
            return true;
        }
        if (TextUtils.equals(str4, appRuleState.lastSyncedDuid)) {
            if (!rule.dropBySampling) {
                StringBuilder sbM8 = ExifInterface$$ExternalSyntheticOutline1.m("shouldUpload: pass, rule allows, appId=", str, ", group=", str2, ", eventId=");
                sbM8.append(str3);
                LogUtil.d("DRS_SDK_COMMON_SdkRuleManager", sbM8.toString());
                return true;
            }
            StringBuilder sbM9 = ExifInterface$$ExternalSyntheticOutline1.m("shouldUpload: DROP by samplingDecision, appId=", str, ", group=", str2, ", eventId=");
            sbM9.append(str3);
            sbM9.append(", duidValid=");
            sbM9.append(isValidDuid(str4));
            LogUtil.d("DRS_SDK_COMMON_SdkRuleManager", sbM9.toString());
            appRuleState.droppedBySamplingCount.incrementAndGet();
            return false;
        }
        StringBuilder sbM10 = ExifInterface$$ExternalSyntheticOutline1.m("shouldUpload: pass, duid mismatch, appId=", str, ", group=", str2, ", eventId=");
        sbM10.append(str3);
        sbM10.append(", duidValid=");
        sbM10.append(isValidDuid(str4));
        sbM10.append(", lastSyncedDuidValid=");
        sbM10.append(isValidDuid(appRuleState.lastSyncedDuid));
        LogUtil.d("DRS_SDK_COMMON_SdkRuleManager", sbM10.toString());
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        synchronized (appRuleState) {
            try {
                if (jCurrentTimeMillis2 - appRuleState.duidChangeWindowStartMs >= 7200000) {
                    appRuleState.duidChangeWindowStartMs = jCurrentTimeMillis2;
                    appRuleState.duidChangeFullSyncCount = 0;
                }
                int i = appRuleState.duidChangeFullSyncCount;
                if (i >= 3) {
                    LogUtil.w("DRS_SDK_COMMON_SdkRuleManager", "duid change full sync suppressed, appId=" + appRuleState.appId + ", duidValid=" + isValidDuid(str4) + ", syncCount=" + appRuleState.duidChangeFullSyncCount + ", windowMs=7200000");
                    return true;
                }
                appRuleState.duidChangeFullSyncCount = i + 1;
                LogUtil.i("DRS_SDK_COMMON_SdkRuleManager", "duid change full sync granted, appId=" + appRuleState.appId + ", duidValid=" + isValidDuid(str4) + ", syncCount=" + appRuleState.duidChangeFullSyncCount + ", windowMs=7200000");
                if (TextUtils.isEmpty(str)) {
                    return true;
                }
                requestRules(getOrCreateState(str), str4, true, "duid_changed");
                return true;
            } finally {
            }
        }
    }
}
