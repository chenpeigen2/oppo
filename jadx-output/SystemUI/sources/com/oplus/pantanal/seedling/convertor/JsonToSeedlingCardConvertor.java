package com.oplus.pantanal.seedling.convertor;

import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingCardSizeEnum;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import com.oplus.pantanal.seedling.bean.SeedlingSubscribeTypeEnum;
import com.oplus.pantanal.seedling.util.ExtsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class JsonToSeedlingCardConvertor implements IConvertor<JSONObject, SeedlingCard> {
    public static final Companion Companion = new Companion(null);
    private static final String KEY_CARD_ID = "cardType";
    private static final String KEY_CARD_INDEX = "cardId";
    public static final String KEY_CARD_SIZE = "card_size";
    public static final String KEY_CARD_UNIQUE_KEY = "card_unique_key";
    private static final String KEY_HOST_ID = "hostId";
    public static final String KEY_PAGE_ID = "page_id";
    public static final String KEY_SEEDLING_ENTRANCE = "seedling_entrance";
    public static final String KEY_SERVICE_ID = "service_id";
    public static final String KEY_SERVICE_INSTANCE_ID = "service_instance_id";
    public static final String KEY_SUBSCRIBE_TYPE = "card_create_type";
    public static final String KEY_TRACE_CONTEXT = "SecondTermTraceContext";
    public static final String KEY_UPK_VERSION_CODE = "upk_version_code";

    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public JSONObject from(SeedlingCard seedlingCard) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(KEY_SERVICE_ID, seedlingCard.getServiceId());
        jSONObject.put(KEY_CARD_ID, seedlingCard.getCardId());
        jSONObject.put(KEY_CARD_INDEX, seedlingCard.getCardIndex());
        jSONObject.put(KEY_HOST_ID, seedlingCard.getHostId$seedling_support_manualRelease());
        jSONObject.put(KEY_SEEDLING_ENTRANCE, seedlingCard.getHost().getHostId());
        jSONObject.put(KEY_SUBSCRIBE_TYPE, seedlingCard.getSubscribeType().getTypeCode());
        jSONObject.put(KEY_CARD_SIZE, seedlingCard.getSize().getSizeCode());
        jSONObject.put(KEY_PAGE_ID, seedlingCard.getPageId());
        jSONObject.put(KEY_UPK_VERSION_CODE, seedlingCard.getUpkVersionCode());
        jSONObject.put("service_instance_id", seedlingCard.getServiceInstanceId());
        jSONObject.put(KEY_CARD_UNIQUE_KEY, seedlingCard.getCardUniqueKey$seedling_support_manualRelease());
        return jSONObject;
    }

    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public SeedlingCard to(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(KEY_SERVICE_ID);
        int iOptInt = jSONObject.optInt(KEY_CARD_ID);
        int iOptInt2 = jSONObject.optInt(KEY_CARD_INDEX);
        int iOptInt3 = jSONObject.optInt(KEY_HOST_ID);
        int iOptInt4 = jSONObject.optInt(KEY_SUBSCRIBE_TYPE);
        int iOptInt5 = jSONObject.optInt(KEY_CARD_SIZE);
        int iOptInt6 = jSONObject.optInt(KEY_SEEDLING_ENTRANCE);
        String strOptString2 = jSONObject.optString(KEY_PAGE_ID);
        long jOptLong = jSONObject.optLong(KEY_UPK_VERSION_CODE);
        String strOptString3 = jSONObject.optString("service_instance_id");
        String strOptString4 = jSONObject.optString(KEY_CARD_UNIQUE_KEY);
        strOptString.getClass();
        SeedlingHostEnum seedlingHostEnumCreate = SeedlingHostEnum.Companion.create(iOptInt6);
        SeedlingSubscribeTypeEnum seedlingSubscribeTypeEnumCreate = SeedlingSubscribeTypeEnum.Companion.create(iOptInt4);
        SeedlingCardSizeEnum seedlingCardSizeEnumCreate = SeedlingCardSizeEnum.Companion.create(iOptInt5);
        strOptString2.getClass();
        strOptString3.getClass();
        SeedlingCard seedlingCard = new SeedlingCard(strOptString, iOptInt, iOptInt2, iOptInt3, seedlingHostEnumCreate, seedlingSubscribeTypeEnumCreate, seedlingCardSizeEnumCreate, strOptString2, jOptLong, strOptString3);
        strOptString4.getClass();
        seedlingCard.setCardUniqueKey$seedling_support_manualRelease(strOptString4);
        ExtsKt.copyValue(seedlingCard.getExtraData(), jSONObject, KEY_TRACE_CONTEXT);
        return seedlingCard;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
