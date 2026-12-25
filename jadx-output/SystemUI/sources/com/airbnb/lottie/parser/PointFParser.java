package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PointFParser implements ValueParser {
    public static final PointFParser INSTANCE = new PointFParser();

    @Override // com.airbnb.lottie.parser.ValueParser
    public final Object parse(JsonReader jsonReader, float f) {
        JsonReader.Token tokenPeek = jsonReader.peek();
        if (tokenPeek != JsonReader.Token.BEGIN_ARRAY && tokenPeek != JsonReader.Token.BEGIN_OBJECT) {
            if (tokenPeek != JsonReader.Token.NUMBER) {
                Gson$$ExternalSyntheticBUOutline0.m(tokenPeek, "Cannot convert json to point. Next token is ");
                return null;
            }
            PointF pointF = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
            while (jsonReader.hasNext()) {
                jsonReader.skipValue();
            }
            return pointF;
        }
        return JsonUtils.jsonToPoint(jsonReader, f);
    }
}
