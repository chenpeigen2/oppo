package io.grpc.internal;

import com.google.common.base.Preconditions;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class JsonParser {
    public static final Logger logger = Logger.getLogger(JsonParser.class.getName());

    public static Object parseRecursive(JsonReader jsonReader) throws IOException {
        Preconditions.checkState(jsonReader.hasNext(), "unexpected end of JSON");
        int iOrdinal = jsonReader.peek().ordinal();
        if (iOrdinal == 0) {
            jsonReader.beginArray();
            ArrayList arrayList = new ArrayList();
            while (jsonReader.hasNext()) {
                arrayList.add(parseRecursive(jsonReader));
            }
            Preconditions.checkState(jsonReader.peek() == JsonToken.END_ARRAY, "Bad token: " + jsonReader.getPath());
            jsonReader.endArray();
            return Collections.unmodifiableList(arrayList);
        }
        if (iOrdinal == 2) {
            jsonReader.beginObject();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (jsonReader.hasNext()) {
                linkedHashMap.put(jsonReader.nextName(), parseRecursive(jsonReader));
            }
            Preconditions.checkState(jsonReader.peek() == JsonToken.END_OBJECT, "Bad token: " + jsonReader.getPath());
            jsonReader.endObject();
            return Collections.unmodifiableMap(linkedHashMap);
        }
        if (iOrdinal == 5) {
            return jsonReader.nextString();
        }
        if (iOrdinal == 6) {
            return Double.valueOf(jsonReader.nextDouble());
        }
        if (iOrdinal == 7) {
            return Boolean.valueOf(jsonReader.nextBoolean());
        }
        if (iOrdinal == 8) {
            jsonReader.nextNull();
            return null;
        }
        JsonUtil$$ExternalSyntheticBUOutline0.m(jsonReader.getPath(), "Bad token: ");
        return null;
    }
}
