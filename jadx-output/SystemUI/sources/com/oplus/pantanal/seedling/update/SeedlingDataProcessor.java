package com.oplus.pantanal.seedling.update;

import android.os.SystemClock;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.pantanal.seedling.convertor.ConvertorFactory;
import com.oplus.pantanal.seedling.convertor.JsonToSeedlingCardOptionsConvertor;
import com.oplus.pantanal.seedling.translator.SeedlingDataTranslator;
import com.oplus.pantanal.seedling.util.Logger;
import com.oplus.pantanal.seedling.util.StringCompressor;
import kotlin.Pair;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeedlingDataProcessor implements ISeedlingDataProcessor {
    private static final String CARD_UNIQUE_KEY = "card_unique_key";
    public static final Companion Companion = new Companion();
    private static final String KEY_BUSINESS_DATA = "ui_data";
    private static final String KEY_CARD_DATA = "options";
    private static final String KEY_TIMESTAMP = "timestamp";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.oplus.pantanal.seedling.update.ISeedlingDataProcessor
    public byte[] processData(SeedlingCard seedlingCard, JSONObject jSONObject, SeedlingCardOptions seedlingCardOptions) throws JSONException {
        Pair pair;
        JSONObject jSONObject2;
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(KEY_TIMESTAMP, SystemClock.elapsedRealtimeNanos());
        jSONObject3.put("card_unique_key", SeedlingCard.getCardUniqueKey$seedling_support_manualRelease$default(seedlingCard, false, 1, null));
        if (seedlingCardOptions != null && (jSONObject2 = (JSONObject) ConvertorFactory.INSTANCE.get(JsonToSeedlingCardOptionsConvertor.class).from(seedlingCardOptions)) != null) {
            jSONObject3.put(KEY_CARD_DATA, jSONObject2);
        }
        Logger logger = Logger.INSTANCE;
        logger.i(Constants.TAG, SeedlingCard.getPrintKey$seedling_support_manualRelease$default(seedlingCard, false, 1, null) + " processData options=" + jSONObject3);
        if (jSONObject != null) {
            jSONObject3.put(KEY_BUSINESS_DATA, jSONObject);
        }
        String string = jSONObject3.toString();
        logger.i(Constants.TAG, "buildByteData#card = " + seedlingCard);
        int length = string.length();
        if (length >= 2000) {
            if (length > 20000) {
                logger.e(Constants.TAG, "checkDataSizeAllow error:not allow to post data of size over 20000 Bytes");
            }
            pair = new Pair(StringCompressor.INSTANCE.encompress(string), 1);
        } else {
            logger.d(Constants.TAG, "no need to compress origin source size is " + string.length());
            pair = new Pair(string, 0);
        }
        return SeedlingDataTranslator.INSTANCE.encodeSeedlingUpdateData(new SeedlingUpdateData(seedlingCard.getCardId(), (String) pair.getFirst(), ((Number) pair.getSecond()).intValue(), true));
    }
}
