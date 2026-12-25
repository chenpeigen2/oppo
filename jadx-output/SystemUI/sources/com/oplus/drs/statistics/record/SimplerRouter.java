package com.oplus.drs.statistics.record;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.core.util.XORUtils;
import com.oplus.drs.statistics.OTrackContext;
import com.oplus.drs.statistics.comm.AppCxt;
import com.oplus.drs.statistics.comm.provider.ProviderIpcClient;
import com.oplus.drs.statistics.comm.rule.SdkRuleManager;
import com.oplus.drs.statistics.comm.sender.SendResult;
import com.oplus.drs.statistics.comm.util.FBEUtil;
import com.oplus.drs.statistics.comm.util.NetworkUtil;
import com.oplus.drs.statistics.comm.util.ProcessUtil;
import com.oplus.drs.statistics.comm.util.UserTokenHelper;
import com.oplus.drs.statistics.data.AppLogBean;
import com.oplus.drs.statistics.data.AppStartBean;
import com.oplus.drs.statistics.data.CommonBatchBean;
import com.oplus.drs.statistics.data.CommonBean;
import com.oplus.drs.statistics.data.ExceptionBean;
import com.oplus.drs.statistics.data.PageVisitBean;
import com.oplus.drs.statistics.data.PeriodDataBean;
import com.oplus.drs.statistics.data.SettingKeyBean;
import com.oplus.drs.statistics.data.SettingKeyDataBean;
import com.oplus.drs.statistics.data.TrackEvent;
import com.oplus.drs.statistics.strategy.WorkThread;
import com.oplus.drs.statistics.util.ApkInfoUtil;
import com.oplus.drs.statistics.util.LogUtil;
import com.oplus.drs.statistics.util.VersionUtil;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SimplerRouter implements IRecorder {
    public static final String APP_KEY = XORUtils.encrypt("9<0<:80889");
    public static final String APP_SECRET = XORUtils.encrypt("\\a\u007fk=M\u007fK[`;ZC`O=");
    public volatile boolean drsChannelOn;
    public volatile boolean drsRecheckInProgress;
    public volatile boolean hasServerTimeOffset;
    public Map initialStateCache;
    public volatile long lastDrsRecheckTimeMs;
    public volatile long lastNtpSyncTimeMs;
    public volatile IRecorder mDcsRecorder;
    public volatile long serverTimeOffsetMs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.record.SimplerRouter$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ String val$appCode;
        public /* synthetic */ Object val$context;
        public /* synthetic */ Object val$oTrackEvent;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.$r8$classId;
            boolean z = true;
            SendResult.Code code = SendResult.Code.OK;
            switch (i) {
                case 0:
                    try {
                        SendResult sendResultInsertTrack = ProviderIpcClient.getInstance((Context) this.val$context).insertTrack(("[" + ((OTrackEvent) this.val$oTrackEvent).toJson() + "]").getBytes(StandardCharsets.UTF_8), UUID.randomUUID().toString());
                        if (sendResultInsertTrack.code != code) {
                            z = false;
                        }
                        if (z) {
                            LogUtil.d("SimplerRouter", "insertTrack OK appCode=" + this.val$appCode + " group=" + ((OTrackEvent) this.val$oTrackEvent).event_group + " eventId=" + ((OTrackEvent) this.val$oTrackEvent).event_id);
                        } else {
                            LogUtil.w("SimplerRouter", "insertTrack failed, dropped. result=" + sendResultInsertTrack + " appCode=" + this.val$appCode);
                        }
                        break;
                    } catch (Throwable th) {
                        LogUtil.e("SimplerRouter", "insertTrack exception, dropped. appCode=" + this.val$appCode + " err=" + th);
                        return;
                    }
                case 1:
                    try {
                        SendResult sendResultInsertTrack2 = ProviderIpcClient.getInstance((Context) this.val$context).insertTrack(("[" + ((OTrackEvent) this.val$oTrackEvent).toJson() + "]").getBytes(StandardCharsets.UTF_8), UUID.randomUUID().toString());
                        if (sendResultInsertTrack2.code != code) {
                            z = false;
                        }
                        if (!z) {
                            LogUtil.w("SimplerRouter", "batch item DRS failed, dropped. result=" + sendResultInsertTrack2 + " appCode=" + this.val$appCode);
                            break;
                        } else {
                            break;
                        }
                    } catch (Throwable th2) {
                        LogUtil.e("SimplerRouter", "batch item exception, dropped. appCode=" + this.val$appCode + " err=" + th2);
                    }
                default:
                    try {
                        ((Boolean[]) this.val$oTrackEvent)[0] = ((ProviderIpcClient) this.val$context).getSwitchConfigDcsSync(this.val$appCode);
                        Boolean[] boolArr = (Boolean[]) this.val$oTrackEvent;
                        if (boolArr[0] == null) {
                            boolArr[0] = ((ProviderIpcClient) this.val$context).getSwitchConfigSync(this.val$appCode);
                            break;
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.record.SimplerRouter$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass4 implements Runnable {
        public /* synthetic */ SimplerRouter this$0;
        public /* synthetic */ Context val$context;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                boolean zCheckDrsChannel = SimplerRouter.checkDrsChannel(this.val$context);
                if (zCheckDrsChannel != this.this$0.drsChannelOn) {
                    LogUtil.d("SimplerRouter", "DRS channel recheck: " + this.this$0.drsChannelOn + " -> " + zCheckDrsChannel);
                    this.this$0.drsChannelOn = zCheckDrsChannel;
                }
                SimplerRouter simplerRouter = this.this$0;
                if (zCheckDrsChannel) {
                    simplerRouter.refreshServerTimeOffset(this.val$context, false);
                } else {
                    simplerRouter.hasServerTimeOffset = false;
                }
            } catch (Throwable unused) {
            }
            this.this$0.drsRecheckInProgress = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class SingletonHolder {
        public static final SimplerRouter instance;

        static {
            SimplerRouter simplerRouter = new SimplerRouter();
            simplerRouter.initialStateCache = new ConcurrentHashMap();
            VarHandle.storeStoreFence();
            instance = simplerRouter;
        }
    }

    public static OTrackEvent buildCommonOTrackEvent(Context context, String str, String str2, String str3, Map map) {
        Object obj;
        String strExtractEventAccess = extractEventAccess(context, map);
        String strExtractUserId = extractUserId(map);
        try {
            obj = map.get("feedbackRegion");
        } catch (Exception e) {
            LogUtil.e("SimplerRouter", "extractFeedbackRegion error: " + e.getMessage());
        }
        String strValueOf = obj != null ? String.valueOf(obj) : null;
        String strExtractClientId = extractClientId(map);
        int iExtractClientType = extractClientType(map);
        String strExtractUserToken = extractUserToken(context);
        OTrackEvent.Builder pkgVersionCode = new OTrackEvent.Builder(str2, str3, map, str, TrackType.DCS, 40303).setAppKey(APP_KEY).setAppSecret(APP_SECRET).setPkgVersionName(ApkInfoUtil.getVersionName(context)).setPkgVersionCode(ApkInfoUtil.getVersionCode(context));
        if (!TextUtils.isEmpty(strExtractEventAccess)) {
            pkgVersionCode.setEventAccess(strExtractEventAccess);
        }
        if (!TextUtils.isEmpty(strExtractUserId)) {
            pkgVersionCode.setUserId(strExtractUserId);
        }
        if (!TextUtils.isEmpty(null)) {
            pkgVersionCode.setCustomClientId(null);
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            pkgVersionCode.setFeedbackRegion(strValueOf);
        }
        if (!TextUtils.isEmpty(strExtractClientId)) {
            pkgVersionCode.setClientId(strExtractClientId);
        }
        if (iExtractClientType > 0) {
            pkgVersionCode.setClientType(iExtractClientType);
        }
        if (!TextUtils.isEmpty(strExtractUserToken)) {
            pkgVersionCode.setUserToken(strExtractUserToken);
        }
        pkgVersionCode.getClass();
        return new OTrackEvent(pkgVersionCode, 0);
    }

    public static OTrackEvent buildFromAppLogBean(Context context, String str, AppLogBean appLogBean) {
        HashMap map = new HashMap(appLogBean.getTrackInfo());
        String strValueOf = String.valueOf(map.get("eventBody"));
        String strOptString = "";
        if (!TextUtils.isEmpty(strValueOf)) {
            try {
                strOptString = new JSONObject(strValueOf).optString("eventID", "");
            } catch (JSONException e) {
                LogUtil.e("SimplerRouter", "buildFromAppLogBean parse eventBody error: " + e.getMessage());
            }
        }
        String str2 = strOptString;
        String strExtractEventAccess = extractEventAccess(context, map);
        String strExtractUserId = extractUserId(map);
        OTrackEvent.Builder pkgVersionCode = new OTrackEvent.Builder("KVEvent", str2, map, str, TrackType.DCS, 40303).setAppKey(APP_KEY).setAppSecret(APP_SECRET).setPkgVersionName(ApkInfoUtil.getVersionName(context)).setPkgVersionCode(ApkInfoUtil.getVersionCode(context));
        if (!TextUtils.isEmpty(strExtractEventAccess)) {
            pkgVersionCode.setEventAccess(strExtractEventAccess);
        }
        if (!TextUtils.isEmpty(strExtractUserId)) {
            pkgVersionCode.setUserId(strExtractUserId);
        }
        if (!TextUtils.isEmpty(null)) {
            pkgVersionCode.setCustomClientId(null);
        }
        pkgVersionCode.getClass();
        return new OTrackEvent(pkgVersionCode, 0);
    }

    public static OTrackEvent buildOTrackEventWithFields(Context context, String str, String str2, String str3, Map map, boolean z) {
        OTrackEvent.Builder pkgVersionCode = new OTrackEvent.Builder(str2, str3, map, str, TrackType.DCS, 40303).setAppKey(APP_KEY).setAppSecret(APP_SECRET).setPkgVersionName(ApkInfoUtil.getVersionName(context)).setPkgVersionCode(ApkInfoUtil.getVersionCode(context));
        if (z) {
            String strExtractEventAccess = extractEventAccess(context, map);
            String strExtractUserId = extractUserId(map);
            String strExtractClientId = extractClientId(map);
            int iExtractClientType = extractClientType(map);
            String strExtractUserToken = extractUserToken(context);
            if (!TextUtils.isEmpty(strExtractEventAccess)) {
                pkgVersionCode.setEventAccess(strExtractEventAccess);
            }
            if (!TextUtils.isEmpty(strExtractUserId)) {
                pkgVersionCode.setUserId(strExtractUserId);
            }
            if (!TextUtils.isEmpty(null)) {
                pkgVersionCode.setCustomClientId(null);
            }
            if (!TextUtils.isEmpty(strExtractClientId)) {
                pkgVersionCode.setClientId(strExtractClientId);
            }
            if (iExtractClientType > 0) {
                pkgVersionCode.setClientType(iExtractClientType);
            }
            if (!TextUtils.isEmpty(strExtractUserToken)) {
                pkgVersionCode.setUserToken(strExtractUserToken);
            }
        } else {
            String strExtractUserId2 = extractUserId(map);
            if (!TextUtils.isEmpty(strExtractUserId2)) {
                pkgVersionCode.setUserId(strExtractUserId2);
            }
        }
        pkgVersionCode.getClass();
        return new OTrackEvent(pkgVersionCode, 0);
    }

    public static boolean checkDrsChannel(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ProviderIpcClient providerIpcClient = ProviderIpcClient.getInstance(context);
            String packageName = context.getPackageName();
            Boolean[] boolArr = {null};
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2);
            anonymousClass2.val$oTrackEvent = boolArr;
            anonymousClass2.val$context = providerIpcClient;
            anonymousClass2.val$appCode = packageName;
            VarHandle.storeStoreFence();
            Thread thread = new Thread(anonymousClass2, "simpler-drs-check");
            thread.setDaemon(true);
            thread.start();
            thread.join(2000L);
            Boolean bool = boolArr[0];
            if (bool != null) {
                if (bool.booleanValue()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static void enrichFieldsForSend(Context context, OTrackEvent oTrackEvent) {
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                if (TextUtils.isEmpty(oTrackEvent.app_key)) {
                    oTrackEvent.app_key = APP_KEY;
                }
                if (TextUtils.isEmpty(oTrackEvent.app_secret)) {
                    oTrackEvent.app_secret = APP_SECRET;
                }
                if (TextUtils.isEmpty(oTrackEvent.pkgName)) {
                    oTrackEvent.pkgName = context.getPackageName();
                }
                if (TextUtils.isEmpty(oTrackEvent.pkgVersionName)) {
                    oTrackEvent.pkgVersionName = ApkInfoUtil.getVersionName(context);
                }
                if (oTrackEvent.pkgVersionCode == 0) {
                    oTrackEvent.pkgVersionCode = ApkInfoUtil.getVersionCode(context);
                }
                if (TextUtils.isEmpty(oTrackEvent.uuid)) {
                    oTrackEvent.uuid = UUID.randomUUID().toString();
                }
            } catch (Throwable th) {
                LogUtil.e("SimplerRouter", "enrichFieldsForSend error: " + th.getMessage());
            }
        }
    }

    public static String extractClientId(Map map) {
        try {
            Object obj = map.get("clientID");
            if (obj == null || TextUtils.isEmpty(String.valueOf(obj))) {
                return null;
            }
            return String.valueOf(obj);
        } catch (Exception e) {
            LogUtil.e("SimplerRouter", "extractClientId error: " + e.getMessage());
            return null;
        }
    }

    public static int extractClientType(Map map) {
        try {
            Object obj = map.get("clientType");
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            if (obj instanceof String) {
                return Integer.parseInt((String) obj);
            }
            return 0;
        } catch (Exception e) {
            LogUtil.e("SimplerRouter", "extractClientType error: " + e.getMessage());
            return 0;
        }
    }

    public static String extractEventAccess(Context context, Map map) {
        String str;
        try {
            Object obj = map.get("logMap");
            if (obj != null) {
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    if (obj instanceof Map) {
                        Map map2 = (Map) obj;
                        Object obj2 = map2.get("network");
                        if (obj2 != null) {
                            return String.valueOf(obj2);
                        }
                        Object obj3 = map2.get("event_access");
                        if (obj3 != null) {
                            return String.valueOf(obj3);
                        }
                    }
                    str = null;
                }
                if (str != null && str.startsWith("{")) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.has("network")) {
                            return jSONObject.optString("network");
                        }
                        if (jSONObject.has("event_access")) {
                            return jSONObject.optString("event_access");
                        }
                    } catch (JSONException unused) {
                    }
                }
            }
            return NetworkUtil.getNetworkType(context);
        } catch (Exception e) {
            LogUtil.e("SimplerRouter", "extractEventAccess error: " + e.getMessage());
            return null;
        }
    }

    public static String extractUserId(Map map) {
        try {
            Object obj = map.get("ssoid");
            if (obj != null) {
                return String.valueOf(obj);
            }
            return null;
        } catch (Exception e) {
            LogUtil.e("SimplerRouter", "extractUserId error: " + e.getMessage());
            return null;
        }
    }

    public static String extractUserToken(Context context) {
        try {
            String userToken = UserTokenHelper.getUserToken(context);
            if (TextUtils.isEmpty(userToken)) {
                return null;
            }
            return userToken;
        } catch (Exception e) {
            LogUtil.e("SimplerRouter", "extractUserToken error: " + e.getMessage());
            return null;
        }
    }

    public static SimplerRouter getInstance() {
        return SingletonHolder.instance;
    }

    @Override // com.oplus.drs.statistics.record.IRecorder
    public void addTrackEvent(Context context, String str, TrackEvent trackEvent) {
        Class<?> cls;
        if (this.initialStateCache.get(str) == null) {
            if (OTrackContext.get(str) == null) {
                a$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("call OplusTrack.init for appId[", str, "] first."));
                return;
            }
            LogUtil.d("SimplerRouter", "initIfNeeded appCode:" + str);
            if (this.initialStateCache.isEmpty()) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context;
                }
                boolean zIsDeviceProtectedStorage = applicationContext.isDeviceProtectedStorage();
                if (applicationContext instanceof Application) {
                    AppCxt.context = applicationContext;
                } else {
                    Context applicationContext2 = applicationContext.getApplicationContext();
                    if (applicationContext2 != null) {
                        applicationContext = applicationContext2;
                    }
                    if (zIsDeviceProtectedStorage) {
                        LogUtil.d("FBE", "currentBuildVersion is " + Build.VERSION.SDK_INT + ", isFBEVersion:" + FBEUtil.isFBEVersion());
                        if (FBEUtil.isFBEVersion()) {
                            applicationContext = applicationContext.createDeviceProtectedStorageContext();
                        }
                    }
                    AppCxt.context = applicationContext;
                }
                AppCxt.context.isDeviceProtectedStorage();
                ProcessUtil.isMainProcess(AppCxt.context);
                this.drsChannelOn = checkDrsChannel(context);
                if (this.drsChannelOn) {
                    refreshServerTimeOffset(context, true);
                }
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("initIfNeeded appCode:", str, " drsChannelOn:");
                sbM.append(this.drsChannelOn);
                LogUtil.d("SimplerRouter", sbM.toString());
            }
            if (this.mDcsRecorder == null) {
                String str2 = VersionUtil.DCS_PKG_NAME;
                if (ContentProviderRecorder.isSupport(context)) {
                    this.mDcsRecorder = new ContentProviderRecorder();
                } else {
                    this.mDcsRecorder = new ServiceRecorder();
                }
            }
            this.initialStateCache.put(str, Boolean.TRUE);
        }
        trackEvent.initBaseTrackInfo(context, str);
        if (!this.drsRecheckInProgress) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.lastDrsRecheckTimeMs >= 300000) {
                this.lastDrsRecheckTimeMs = jCurrentTimeMillis;
                this.drsRecheckInProgress = true;
                AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                anonymousClass4.this$0 = this;
                anonymousClass4.val$context = context;
                VarHandle.storeStoreFence();
                new Thread(anonymousClass4, "SimplerRecheckDrs").start();
            }
        }
        if (!this.drsChannelOn || (CommonBean.class != (cls = trackEvent.getClass()) && CommonBatchBean.class != cls && PageVisitBean.class != cls && ExceptionBean.class != cls && AppStartBean.class != cls && PeriodDataBean.class != cls && SettingKeyDataBean.class != cls && AppLogBean.class != cls)) {
            this.mDcsRecorder.addTrackEvent(context, str, trackEvent);
            return;
        }
        int i = 0;
        if (trackEvent instanceof CommonBatchBean) {
            CommonBatchBean commonBatchBean = (CommonBatchBean) trackEvent;
            String logMap = commonBatchBean.getLogMap();
            if (TextUtils.isEmpty(logMap)) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray(logMap);
                while (i < jSONArray.length()) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        HashMap map = new HashMap(commonBatchBean.getTrackInfo());
                        map.remove("mapList");
                        map.put("logMap", jSONObjectOptJSONObject.toString());
                        sendBatchItemViaDrs(context, str, buildCommonOTrackEvent(context, str, commonBatchBean.getLogTag(), commonBatchBean.getEventID(), map));
                    }
                    i++;
                }
                return;
            } catch (Exception e) {
                StringBuilder sbM2 = ActivityResultRegistry$$ExternalSyntheticOutline0.m("sendBatchViaDrs error, dropped. appCode=", str, " err=");
                sbM2.append(e.getMessage());
                LogUtil.e("SimplerRouter", sbM2.toString());
                return;
            }
        }
        OTrackEvent oTrackEventBuildFromAppLogBean = null;
        try {
            if (!(trackEvent instanceof CommonBatchBean)) {
                if (trackEvent instanceof PeriodDataBean) {
                    HashMap map2 = new HashMap(trackEvent.getTrackInfo());
                    map2.put("eventType", "period_data");
                    oTrackEventBuildFromAppLogBean = buildOTrackEventWithFields(context, str, String.valueOf(map2.get("logTag")), String.valueOf(map2.get("eventID")), map2, false);
                } else if (trackEvent instanceof SettingKeyDataBean) {
                    HashMap map3 = new HashMap(trackEvent.getTrackInfo());
                    map3.put("eventType", SettingKeyBean.SETTING_KEY);
                    oTrackEventBuildFromAppLogBean = buildOTrackEventWithFields(context, str, String.valueOf(map3.get("logTag")), String.valueOf(map3.get("eventID")), map3, false);
                } else if (trackEvent instanceof CommonBean) {
                    CommonBean commonBean = (CommonBean) trackEvent;
                    oTrackEventBuildFromAppLogBean = buildCommonOTrackEvent(context, str, commonBean.getLogTag(), commonBean.getEventID(), commonBean.getTrackInfo());
                } else if (trackEvent instanceof PageVisitBean) {
                    HashMap map4 = new HashMap(trackEvent.getTrackInfo());
                    map4.put("eventType", "page_visit");
                    oTrackEventBuildFromAppLogBean = buildOTrackEventWithFields(context, str, "page_visit", "page_visit", map4, true);
                } else if (trackEvent instanceof ExceptionBean) {
                    oTrackEventBuildFromAppLogBean = buildOTrackEventWithFields(context, str, "APPException", "APPException", new HashMap(trackEvent.getTrackInfo()), true);
                } else if (trackEvent instanceof AppStartBean) {
                    oTrackEventBuildFromAppLogBean = buildOTrackEventWithFields(context, str, "ClientStart", "ClientStart", new HashMap(trackEvent.getTrackInfo()), true);
                } else if (trackEvent instanceof AppLogBean) {
                    oTrackEventBuildFromAppLogBean = buildFromAppLogBean(context, str, (AppLogBean) trackEvent);
                }
            }
        } catch (Throwable th) {
            LogUtil.e("SimplerRouter", "buildOTrackEvent error: " + th);
        }
        if (oTrackEventBuildFromAppLogBean == null) {
            LogUtil.w("SimplerRouter", "buildOTrackEvent failed, dropped. appCode=" + str);
            return;
        }
        enrichFieldsForSend(context, oTrackEventBuildFromAppLogBean);
        applyCachedNtpTime(oTrackEventBuildFromAppLogBean);
        SdkRuleManager.getInstance().init(context, str);
        if (!SdkRuleManager.getInstance().shouldUpload(str, oTrackEventBuildFromAppLogBean.event_group, oTrackEventBuildFromAppLogBean.event_id, oTrackEventBuildFromAppLogBean.duid)) {
            StringBuilder sbM3 = ActivityResultRegistry$$ExternalSyntheticOutline0.m("event filtered by SdkRuleManager, dropped. appCode=", str, " group=");
            sbM3.append(oTrackEventBuildFromAppLogBean.event_group);
            sbM3.append(" eventId=");
            sbM3.append(oTrackEventBuildFromAppLogBean.event_id);
            LogUtil.i("SimplerRouter", sbM3.toString());
            return;
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
        anonymousClass2.val$oTrackEvent = oTrackEventBuildFromAppLogBean;
        anonymousClass2.val$context = context;
        anonymousClass2.val$appCode = str;
        VarHandle.storeStoreFence();
        WorkThread.execute(anonymousClass2);
    }

    public final void applyCachedNtpTime(OTrackEvent oTrackEvent) {
        long jCurrentTimeMillis = oTrackEvent.event_time;
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (this.hasServerTimeOffset) {
            oTrackEvent.event_time = jCurrentTimeMillis + this.serverTimeOffsetMs;
            oTrackEvent.event_time_type = 1;
        } else {
            oTrackEvent.event_time = jCurrentTimeMillis;
            oTrackEvent.event_time_type = 2;
        }
    }

    public final void refreshServerTimeOffset(Context context, boolean z) {
        if (context == null || !this.drsChannelOn) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z || jCurrentTimeMillis - this.lastNtpSyncTimeMs >= 300000) {
            try {
                Long serverTimeSync = ProviderIpcClient.getInstance(context).getServerTimeSync();
                this.lastNtpSyncTimeMs = jCurrentTimeMillis;
                if (serverTimeSync == null || serverTimeSync.longValue() <= 0) {
                    this.hasServerTimeOffset = false;
                    LogUtil.w("SimplerRouter", "refreshServerTimeOffset failed: empty server time");
                    return;
                }
                this.serverTimeOffsetMs = serverTimeSync.longValue() - jCurrentTimeMillis;
                this.hasServerTimeOffset = true;
                LogUtil.d("SimplerRouter", "refreshServerTimeOffset success, offsetMs=" + this.serverTimeOffsetMs);
            } catch (Throwable th) {
                this.lastNtpSyncTimeMs = jCurrentTimeMillis;
                this.hasServerTimeOffset = false;
                LogUtil.w("SimplerRouter", "refreshServerTimeOffset error: " + th.getMessage());
            }
        }
    }

    public final void sendBatchItemViaDrs(Context context, String str, OTrackEvent oTrackEvent) {
        enrichFieldsForSend(context, oTrackEvent);
        applyCachedNtpTime(oTrackEvent);
        SdkRuleManager.getInstance().init(context, str);
        if (SdkRuleManager.getInstance().shouldUpload(str, oTrackEvent.event_group, oTrackEvent.event_id, oTrackEvent.duid)) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
            anonymousClass2.val$oTrackEvent = oTrackEvent;
            anonymousClass2.val$context = context;
            anonymousClass2.val$appCode = str;
            VarHandle.storeStoreFence();
            WorkThread.execute(anonymousClass2);
        }
    }
}
