package com.oplus.pantanal.seedling.intent;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.communal.data.db.CommunalWidgetItem$$ExternalSyntheticOutline0;
import com.heytap.accessory.bean.FlowControlConfig$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.channel.client.utils.LogUtil;
import com.oplus.pantanal.seedling.bean.SeedlingIntent;
import com.oplus.pantanal.seedling.bean.SeedlingIntentFlagEnum;
import com.oplus.pantanal.seedling.clientstate.CardClientInitUtils;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.pantanal.seedling.convertor.ConvertorFactory;
import com.oplus.pantanal.seedling.convertor.JsonToSeedlingCardOptionsConvertor;
import com.oplus.pantanal.seedling.util.ExtsKt;
import com.oplus.pantanal.seedling.util.Logger;
import com.oplus.pantanal.seedling.utrace.IntentManagerWrapper;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IntentManager implements IIntentManager {
    private static final String AUTHORITIES = "com.oplus.pantanal.ums.IntentProvider";
    private static final String KEY_ACTION = "action";
    public static final String KEY_CALL_RESULT = "result";
    private static final String KEY_CARD_OPTIONS = "card_options";
    private static final String KEY_DATA = "data";
    private static final String KEY_FLAG = "flag";
    private static final String KEY_INSTANCE_ID = "instance_id";
    public static final String KEY_INTENT_VALUE = "intentValue";
    private static final String KEY_IS_SUPPORT_MULTI_INSTANCE = "isSupportMultiInstance";
    private static final String KEY_META_SUPPORT_MESSENGER = "isSupportMessenger";
    private static final String KEY_OPTIONS = "options";
    public static final String KEY_RESULT_CALLBACK_INTENT = "result_callback";
    public static final String KEY_RESULT_CODE = "resultCode";
    private static final String KEY_SERVICE_INSTANCE_ID = "serviceInstanceId";
    private static final String KEY_TIMESTAMP = "timestamp";
    public static final String START_INTENTS = "content://com.oplus.pantanal.ums.IntentProvider";
    public static final String START_INTENTS_METHOD = "start_intents";
    private static Long lastCacheTime;
    private BroadcastReceiver callBackBroadcastReceiver;
    private Messenger resultCallBackMessenger;
    public static final Companion Companion = new Companion();
    private static final ConcurrentHashMap<String, IIntentResultCallBack> callBackResultMap = new ConcurrentHashMap<>();
    private static final Lazy INSTANCE$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.pantanal.seedling.intent.IntentManager$Companion$INSTANCE$2
        @Override // kotlin.jvm.functions.Function0
        public final IntentManager invoke() {
            return new IntentManager();
        }
    });

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final IntentManager getINSTANCE() {
            return (IntentManager) IntentManager.INSTANCE$delegate.getValue();
        }
    }

    public IntentManager() {
        final Looper mainLooper = Looper.getMainLooper();
        this.resultCallBackMessenger = new Messenger(new Handler(mainLooper) { // from class: com.oplus.pantanal.seedling.intent.IntentManager$createResultCallBackMessenger$1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i != 0) {
                    Logger.INSTANCE.e(Constants.TAG, "createResultCallBackMessenger,current msg not supported,msg.what=" + i);
                    return;
                }
                Bundle data = message.getData();
                String string = data.getString("action", null);
                long j = data.getLong("timestamp", 0L);
                int i2 = data.getInt("flag", 0);
                String callBackMapKey = IntentManager.getCallBackMapKey(Long.valueOf(j), data.getString("action"));
                IIntentResultCallBack iIntentResultCallBack = (IIntentResultCallBack) IntentManager.callBackResultMap.getOrDefault(callBackMapKey, null);
                int i3 = data.getInt(IntentManager.KEY_RESULT_CODE);
                Logger.INSTANCE.i(Constants.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("createResultCallBackMessenger,call back to user.action=", string, ",flag=", i2));
                IntentManager.access$callBackToUser(this.this$0, i3, callBackMapKey, iIntentResultCallBack, string, i2, j);
            }
        });
        this.callBackBroadcastReceiver = new BroadcastReceiver() { // from class: com.oplus.pantanal.seedling.intent.IntentManager$createResultCallBackBroadCastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Logger logger = Logger.INSTANCE;
                logger.d(Constants.TAG, "onReceive: " + intent);
                if (intent != null) {
                    IntentManager intentManager = this.this$0;
                    long longExtra = intent.getLongExtra("timestamp", 0L);
                    int intExtra = intent.getIntExtra("flag", 0);
                    String callBackMapKey = IntentManager.getCallBackMapKey(Long.valueOf(longExtra), intent.getAction());
                    IIntentResultCallBack iIntentResultCallBack = (IIntentResultCallBack) IntentManager.callBackResultMap.getOrDefault(callBackMapKey, null);
                    int resultCode = getResultCode();
                    logger.i(Constants.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("createResultCallBackBroadCastReceiver,call back to user.action=", intent.getAction(), ",flag=", intExtra));
                    IntentManager.access$callBackToUser(intentManager, resultCode, callBackMapKey, iIntentResultCallBack, intent.getAction(), intExtra, longExtra);
                }
            }
        };
    }

    public static final void access$callBackToUser(IntentManager intentManager, int i, String str, IIntentResultCallBack iIntentResultCallBack, String str2, int i2, long j) {
        Unit unit;
        Logger logger = Logger.INSTANCE;
        ConcurrentHashMap<String, IIntentResultCallBack> concurrentHashMap = callBackResultMap;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "callBackToUser: resultCode = ", ",key = ", str, ",callBackMap = ");
        sbM.append(concurrentHashMap);
        logger.i(Constants.TAG, sbM.toString());
        if (iIntentResultCallBack == null) {
            StringBuilder sbM2 = SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(j, "createCallBack: callBack = null,key = ", str, ",timestamp=");
            sbM2.append(",flag=");
            sbM2.append(i2);
            sbM2.append(",map = ");
            sbM2.append(concurrentHashMap);
            logger.i(Constants.TAG, sbM2.toString());
            return;
        }
        if (str2 != null) {
            if (i == 0) {
                iIntentResultCallBack.onIntentResult(str2, i2, true);
            } else if (i == 1 || i != 2) {
                iIntentResultCallBack.onIntentResult(str2, i2, false);
            } else {
                iIntentResultCallBack.onIntentResult(str2, i2, true);
            }
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i2, "createCallBack,action = ", str2, ",flag=", ",resultCode=");
            sbM4621m.append(i);
            LogUtil.i(Constants.TAG, sbM4621m.toString());
            iIntentResultCallBack.onIntentResultCodeCallBack(str2, i2, i);
            if (concurrentHashMap.containsKey(str)) {
                concurrentHashMap.remove(str);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            logger.i(Constants.TAG, "createCallBack: action = null");
        }
    }

    public static String getCallBackMapKey(Long l, String str) {
        return str + "_" + l;
    }

    public static JSONObject intentToJson(SeedlingIntent seedlingIntent) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(KEY_TIMESTAMP, seedlingIntent.getTimestamp());
        jSONObject.put("action", seedlingIntent.getAction());
        jSONObject.put(KEY_FLAG, seedlingIntent.getFlag().getFlag());
        jSONObject.put("data", seedlingIntent.getData());
        jSONObject.put(KEY_OPTIONS, seedlingIntent.getOptions());
        jSONObject.put(KEY_INSTANCE_ID, seedlingIntent.getTimestamp());
        jSONObject.put(KEY_SERVICE_INSTANCE_ID, seedlingIntent.getServiceInstanceId());
        jSONObject.put("isSupportMultiInstance", seedlingIntent.isSupportMultiInstance());
        if (seedlingIntent.getCardOptions() != null) {
            jSONObject.put(KEY_CARD_OPTIONS, (JSONObject) ConvertorFactory.INSTANCE.get(JsonToSeedlingCardOptionsConvertor.class).from(seedlingIntent.getCardOptions()));
        }
        return jSONObject;
    }

    public final PendingIntent buildCallBackPendingIntent$seedling_support_manualRelease(SeedlingIntent seedlingIntent, Context context, IIntentResultCallBack iIntentResultCallBack) {
        long jNanoTime = System.nanoTime();
        Intent intent = new Intent();
        intent.setAction(seedlingIntent.getAction());
        intent.putExtra(KEY_TIMESTAMP, jNanoTime);
        intent.putExtra(KEY_FLAG, seedlingIntent.getFlag().getFlag());
        intent.setIdentifier(getCallBackMapKey(Long.valueOf(jNanoTime), seedlingIntent.getAction()));
        intent.setPackage(context.getPackageName());
        registerCallBackListener(seedlingIntent.getAction(), jNanoTime, iIntentResultCallBack);
        Logger logger = Logger.INSTANCE;
        String action = seedlingIntent.getAction();
        SeedlingIntentFlagEnum flag = seedlingIntent.getFlag();
        StringBuilder sbM = CommunalWidgetItem$$ExternalSyntheticOutline0.m(jNanoTime, "buildCallBackPendingIntent,timestamp=", ",action=", action);
        sbM.append(",flag=");
        sbM.append(flag);
        logger.i(Constants.TAG, sbM.toString());
        return PendingIntent.getBroadcast(context, 0, intent, 67108864);
    }

    public final void createCallBackAndRegisterListener(IIntentResultCallBack iIntentResultCallBack, Context context, SeedlingIntent seedlingIntent, IntentManager intentManager, Bundle bundle) {
        Object objM10817constructorimpl;
        boolean z;
        if (iIntentResultCallBack != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = lastCacheTime;
            if (l == null || Math.abs(jCurrentTimeMillis - l.longValue()) >= 10000) {
                boolean z2 = false;
                try {
                    z2 = context.getPackageManager().getApplicationInfo("com.oplus.pantanal.ums", 128).metaData.getBoolean(KEY_META_SUPPORT_MESSENGER);
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    Logger.INSTANCE.e(Constants.TAG, "getBooleanMetaValue error:" + thM10818exceptionOrNullimpl);
                }
                Logger logger = Logger.INSTANCE;
                logger.i(Constants.TAG, "getBooleanMetaValue, key = isSupportMessenger, value = " + z2);
                if (z2) {
                    lastCacheTime = Long.valueOf(jCurrentTimeMillis);
                }
                logger.i(Constants.TAG, "isSupportNewMessenger = " + z2);
                z = z2;
            } else {
                Logger.INSTANCE.i(Constants.TAG, "isSupportNewMessenger true, lastCacheTime=" + lastCacheTime);
                z = true;
            }
            if (z) {
                intentManager.registerCallBackListener(seedlingIntent.getAction(), seedlingIntent.getTimestamp(), iIntentResultCallBack);
                Messenger messenger = this.resultCallBackMessenger;
                if (messenger != null) {
                    bundle.putBinder(KeyBaseController.VALUE_START_RESULT_REPLY, messenger.getBinder());
                }
                Logger.INSTANCE.i(Constants.TAG, "createCallBackAndRegisterListener with Messenger");
                return;
            }
            PendingIntent pendingIntentBuildCallBackPendingIntent$seedling_support_manualRelease = intentManager.buildCallBackPendingIntent$seedling_support_manualRelease(seedlingIntent, context, iIntentResultCallBack);
            Logger.INSTANCE.d(Constants.TAG, "createCallBackAndRegisterListener with PendingIntent：" + pendingIntentBuildCallBackPendingIntent$seedling_support_manualRelease);
            bundle.putParcelable(KEY_RESULT_CALLBACK_INTENT, pendingIntentBuildCallBackPendingIntent$seedling_support_manualRelease);
        }
    }

    public final Bundle getIntentBundleValues$seedling_support_manualRelease(String str) {
        return FlowControlConfig$$ExternalSyntheticOutline0.m(KEY_INTENT_VALUE, str);
    }

    public final String intentToJsonString$seedling_support_manualRelease(SeedlingIntent seedlingIntent) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(intentToJson(seedlingIntent));
        return jSONArray.toString();
    }

    public final String intentsToJsonString$seedling_support_manualRelease(List<SeedlingIntent> list) {
        JSONArray jSONArray = new JSONArray();
        Iterator<SeedlingIntent> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(intentToJson(it.next()));
        }
        return jSONArray.toString();
    }

    public final String logMessage$seedling_support_manualRelease(Bundle bundle) {
        try {
            JSONArray jSONArray = new JSONArray(bundle.getString(KEY_INTENT_VALUE));
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject != null) {
                    jSONObject.remove("data");
                    jSONObject.remove(KEY_OPTIONS);
                }
            }
            return jSONArray.toString();
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM == null) {
                return "";
            }
            Logger.INSTANCE.e(Constants.TAG, "logMessage error:" + thM);
            return "";
        }
    }

    public final void registerCallBackListener(String str, long j, IIntentResultCallBack iIntentResultCallBack) {
        callBackResultMap.put(getCallBackMapKey(Long.valueOf(j), str), iIntentResultCallBack);
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public void registerResultCallBack(Context context, String[] strArr) {
        IntentFilter intentFilter = new IntentFilter();
        for (String str : strArr) {
            intentFilter.addAction(str);
        }
        Logger.INSTANCE.d(Constants.TAG, "registerResultCallBack,actions = " + strArr);
        BroadcastReceiver broadcastReceiver = this.callBackBroadcastReceiver;
        if (broadcastReceiver != null) {
            ExtsKt.registerExportedReceiver(context, broadcastReceiver, intentFilter);
        }
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public int sendSeedling(Context context, SeedlingIntent seedlingIntent, IIntentResultCallBack iIntentResultCallBack) {
        if (CardClientInitUtils.isInitSuccess()) {
            return IntentManagerWrapper.INSTANCE.sendSeedling$seedling_support_manualRelease(context, seedlingIntent, iIntentResultCallBack);
        }
        Logger.INSTANCE.i(Constants.TAG, "sendSeedling current client not support");
        if (iIntentResultCallBack != null) {
            iIntentResultCallBack.onIntentResultCodeCallBack(seedlingIntent.getAction(), seedlingIntent.getFlag().getFlag(), 0);
        }
        return 0;
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public int sendSeedlings(Context context, List<SeedlingIntent> list) {
        if (CardClientInitUtils.isInitSuccess()) {
            return IntentManagerWrapper.INSTANCE.sendSeedlings$seedling_support_manualRelease(context, list);
        }
        Logger.INSTANCE.i(Constants.TAG, "sendSeedlings current client not support");
        return 0;
    }

    @Override // com.oplus.pantanal.seedling.intent.IIntentManager
    public void unRegisterResultCallBack(Context context) {
        Logger.INSTANCE.d(Constants.TAG, "unRegisterResultCallBack");
        context.unregisterReceiver(this.callBackBroadcastReceiver);
        callBackResultMap.clear();
    }
}
