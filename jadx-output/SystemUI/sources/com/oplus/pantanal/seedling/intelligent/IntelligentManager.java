package com.oplus.pantanal.seedling.intelligent;

import android.content.ContentProviderClient;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.pantanal.seedling.convertor.ConvertorFactory;
import com.oplus.pantanal.seedling.convertor.JsonToSeedlingCardOptionsConvertor;
import com.oplus.pantanal.seedling.update.SeedlingCardOptions;
import com.oplus.pantanal.seedling.util.Logger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IntelligentManager implements IIntelligent {
    public static final Companion Companion = new Companion();
    private static final Lazy INSTANCE$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.pantanal.seedling.intelligent.IntelligentManager$Companion$INSTANCE$2
        @Override // kotlin.jvm.functions.Function0
        public final IntelligentManager invoke() {
            return new IntelligentManager();
        }
    });
    private static final String INTENT_PARAMS = "intent_params";
    private static final String KEY_BUSINESS_DATA = "business_data";
    private static final String KEY_CARD_OPTIONS = "card_options";
    private static final String KEY_EVENT = "event";
    private static final String KEY_EVENT_CODE = "event_code";
    private static final String KEY_EVENT_PARAMS = "params";
    private static final String KEY_INSTANCE_ID = "instance_id";
    private static final String KEY_INTELLIGENT_DATA = "data_json";
    private static final String KEY_OUTER_EVENT = "outer_event";
    public static final String KEY_REMIND_TYPE = "remind_type";
    private static final String KEY_SERVICE_INSTANCE_ID = "serviceInstanceId";
    private static final String KEY_TIMESTAMP = "timestamp";
    private static final String URL = "content://intelligent_data_expositor/data";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final IntelligentManager getINSTANCE() {
            return (IntelligentManager) IntelligentManager.INSTANCE$delegate.getValue();
        }
    }

    @Override // com.oplus.pantanal.seedling.intelligent.IIntelligent
    public void updateIntelligentData(Context context, IntelligentData intelligentData) throws JSONException {
        Object objM10817constructorimpl;
        Unit unit;
        Logger logger = Logger.INSTANCE;
        logger.i(Constants.TAG, "updateIntelligentData： instanceId:" + intelligentData.getTimestamp());
        if (intelligentData.getData() == null) {
            intelligentData.setData(new JSONObject());
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(KEY_EVENT_CODE, intelligentData.getEventCode());
        jSONObject.put(KEY_EVENT, intelligentData.getEvent());
        JSONObject data = intelligentData.getData();
        if (data == null) {
            data = new JSONObject();
        }
        SeedlingCardOptions seedlingCardOptions = intelligentData.getSeedlingCardOptions();
        if (seedlingCardOptions != null) {
            data.put(KEY_CARD_OPTIONS, ((JSONObject) ConvertorFactory.INSTANCE.get(JsonToSeedlingCardOptionsConvertor.class).from(seedlingCardOptions)).toString());
        }
        data.put(KEY_INSTANCE_ID, intelligentData.getTimestamp());
        String serviceInstanceId = intelligentData.getServiceInstanceId();
        if (serviceInstanceId != null) {
            data.put(KEY_SERVICE_INSTANCE_ID, serviceInstanceId);
        }
        SeedlingCardOptions seedlingCardOptions2 = intelligentData.getSeedlingCardOptions();
        if (seedlingCardOptions2 != null) {
            data.put(KEY_REMIND_TYPE, seedlingCardOptions2.getRemindType());
            data.put(JsonToSeedlingCardOptionsConvertor.KEY_SHOULD_FOCUS, seedlingCardOptions2.getShouldFocus());
            Long focusTimestamp = seedlingCardOptions2.getFocusTimestamp();
            data.put(JsonToSeedlingCardOptionsConvertor.KEY_FOCUS_TIMESTAMP, focusTimestamp != null ? focusTimestamp.longValue() : System.currentTimeMillis());
        }
        JSONObject jSONObject2 = new JSONObject(data.toString());
        if (jSONObject2.has(INTENT_PARAMS)) {
            jSONObject2.remove(INTENT_PARAMS);
        }
        logger.i(Constants.TAG, "buildIntelligentParams,paramsJSON:" + jSONObject2);
        JSONObject businessData = intelligentData.getBusinessData();
        if (businessData != null) {
            data.put("business_data", businessData.toString());
        }
        jSONObject.put("params", data);
        long timestamp = intelligentData.getTimestamp();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(KEY_TIMESTAMP, timestamp);
        jSONObject3.put(KEY_OUTER_EVENT, jSONObject);
        String string = jSONObject3.toString();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(KEY_INTELLIGENT_DATA, string);
            logger.i(Constants.TAG, "sendToIntelligent start.parentTraceCtxJson");
            Uri uri = Uri.parse(URL);
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.insert(uri, contentValues);
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(unit);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Logger.INSTANCE.i(Constants.TAG, "sendToIntelligent: error = " + thM10818exceptionOrNullimpl.getMessage());
        }
    }
}
