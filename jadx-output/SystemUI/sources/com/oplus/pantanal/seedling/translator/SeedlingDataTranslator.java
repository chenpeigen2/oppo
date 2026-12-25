package com.oplus.pantanal.seedling.translator;

import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingCardEvent;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.pantanal.seedling.convertor.ConvertorFactory;
import com.oplus.pantanal.seedling.convertor.JsonToSeedlingCardConvertor;
import com.oplus.pantanal.seedling.update.SeedlingUpdateData;
import com.oplus.pantanal.seedling.util.ExtsKt;
import com.oplus.pantanal.seedling.util.Logger;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SeedlingDataTranslator {
    public static final SeedlingDataTranslator INSTANCE = new SeedlingDataTranslator();
    private static final String KEY_ACTION = "action";
    private static final String KEY_PARAM = "param";
    private static final String TAG_CARD_DATA = "data";
    private static final String TAG_COMPRESS = "compress";
    private static final String TAG_FORCE_CHANGE = "forceChangeCardUI";
    private static final String TAG_WIDGET_CODE = "cardId";

    public final SeedlingCardEvent decodeSeedlingCardEvent(byte[] bArr) {
        Logger logger = Logger.INSTANCE;
        logger.i(Constants.TAG, "use json to decode,size = " + bArr.length);
        JSONObject jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
        int iOptInt = jSONObject.optInt("action");
        JSONObject jSONObject2 = jSONObject.has(KEY_PARAM) ? jSONObject.getJSONObject(KEY_PARAM) : new JSONObject();
        logger.i(Constants.TAG, "card = " + jSONObject + "  action = " + iOptInt);
        jSONObject2.getClass();
        ExtsKt.copyValue(jSONObject, jSONObject2, JsonToSeedlingCardConvertor.KEY_SERVICE_ID, JsonToSeedlingCardConvertor.KEY_SUBSCRIBE_TYPE, JsonToSeedlingCardConvertor.KEY_CARD_SIZE, JsonToSeedlingCardConvertor.KEY_SEEDLING_ENTRANCE, JsonToSeedlingCardConvertor.KEY_PAGE_ID, JsonToSeedlingCardConvertor.KEY_UPK_VERSION_CODE, JsonToSeedlingCardConvertor.KEY_TRACE_CONTEXT, "service_instance_id", JsonToSeedlingCardConvertor.KEY_CARD_UNIQUE_KEY);
        return new SeedlingCardEvent((SeedlingCard) ConvertorFactory.INSTANCE.get(JsonToSeedlingCardConvertor.class).to(jSONObject), iOptInt, jSONObject2);
    }

    public final byte[] encodeSeedlingCardEvent(SeedlingCardEvent seedlingCardEvent) throws JSONException {
        Logger.INSTANCE.i(Constants.TAG, "encodeSeedlingCardEvent card=" + seedlingCardEvent.getCard());
        JSONObject jSONObject = (JSONObject) ConvertorFactory.INSTANCE.get(JsonToSeedlingCardConvertor.class).from(seedlingCardEvent.getCard());
        jSONObject.put("action", seedlingCardEvent.getAction());
        jSONObject.put(KEY_PARAM, seedlingCardEvent.getParams());
        return StringsKt__StringsJVMKt.encodeToByteArray(jSONObject.toString());
    }

    public final byte[] encodeSeedlingUpdateData(SeedlingUpdateData seedlingUpdateData) throws JSONException {
        Logger.INSTANCE.i(Constants.TAG, "use json to encode");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(TAG_WIDGET_CODE, seedlingUpdateData.getCardId());
        jSONObject.put("data", seedlingUpdateData.getData());
        jSONObject.put(TAG_COMPRESS, seedlingUpdateData.getCompress());
        jSONObject.put(TAG_FORCE_CHANGE, seedlingUpdateData.getForceUpdate());
        return StringsKt__StringsJVMKt.encodeToByteArray(jSONObject.toString());
    }
}
