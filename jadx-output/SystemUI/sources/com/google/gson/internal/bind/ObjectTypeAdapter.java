package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import com.google.gson.ToNumberPolicy;
import com.google.gson.ToNumberStrategy;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ObjectTypeAdapter extends TypeAdapter {
    public static final TypeAdapterFactory DOUBLE_FACTORY = newFactory(ToNumberPolicy.DOUBLE);
    public Gson gson;
    public ToNumberStrategy toNumberStrategy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.gson.internal.bind.ObjectTypeAdapter$1, reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements TypeAdapterFactory {
        public /* synthetic */ ToNumberStrategy val$toNumberStrategy;

        @Override // com.google.gson.TypeAdapterFactory
        public final TypeAdapter create(Gson gson, TypeToken typeToken) {
            if (typeToken.getRawType() != Object.class) {
                return null;
            }
            ToNumberStrategy toNumberStrategy = this.val$toNumberStrategy;
            ObjectTypeAdapter objectTypeAdapter = new ObjectTypeAdapter();
            objectTypeAdapter.gson = gson;
            objectTypeAdapter.toNumberStrategy = toNumberStrategy;
            VarHandle.storeStoreFence();
            return objectTypeAdapter;
        }
    }

    public static TypeAdapterFactory newFactory(ToNumberStrategy toNumberStrategy) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.val$toNumberStrategy = toNumberStrategy;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    @Override // com.google.gson.TypeAdapter
    public final Object read(JsonReader jsonReader) throws IOException {
        Object arrayList;
        Object arrayList2;
        JsonToken jsonTokenPeek = jsonReader.peek();
        int iOrdinal = jsonTokenPeek.ordinal();
        if (iOrdinal == 0) {
            jsonReader.beginArray();
            arrayList = new ArrayList();
        } else if (iOrdinal != 2) {
            arrayList = null;
        } else {
            jsonReader.beginObject();
            arrayList = new LinkedTreeMap();
        }
        if (arrayList == null) {
            return readTerminal(jsonReader, jsonTokenPeek);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (jsonReader.hasNext()) {
                String strNextName = arrayList instanceof Map ? jsonReader.nextName() : null;
                JsonToken jsonTokenPeek2 = jsonReader.peek();
                int iOrdinal2 = jsonTokenPeek2.ordinal();
                if (iOrdinal2 == 0) {
                    jsonReader.beginArray();
                    arrayList2 = new ArrayList();
                } else if (iOrdinal2 != 2) {
                    arrayList2 = null;
                } else {
                    jsonReader.beginObject();
                    arrayList2 = new LinkedTreeMap();
                }
                boolean z = arrayList2 != null;
                if (arrayList2 == null) {
                    arrayList2 = readTerminal(jsonReader, jsonTokenPeek2);
                }
                if (arrayList instanceof List) {
                    ((List) arrayList).add(arrayList2);
                } else {
                    ((Map) arrayList).put(strNextName, arrayList2);
                }
                if (z) {
                    arrayDeque.addLast(arrayList);
                    arrayList = arrayList2;
                }
            } else {
                if (arrayList instanceof List) {
                    jsonReader.endArray();
                } else {
                    jsonReader.endObject();
                }
                if (arrayDeque.isEmpty()) {
                    return arrayList;
                }
                arrayList = arrayDeque.removeLast();
            }
        }
    }

    public final Object readTerminal(JsonReader jsonReader, JsonToken jsonToken) throws IOException {
        int iOrdinal = jsonToken.ordinal();
        if (iOrdinal == 5) {
            return jsonReader.nextString();
        }
        if (iOrdinal == 6) {
            return this.toNumberStrategy.readNumber(jsonReader);
        }
        if (iOrdinal == 7) {
            return Boolean.valueOf(jsonReader.nextBoolean());
        }
        if (iOrdinal == 8) {
            jsonReader.nextNull();
            return null;
        }
        Gson$$ExternalSyntheticBUOutline0.m$1(jsonToken, "Unexpected token: ");
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Object obj) throws IOException {
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        Gson gson = this.gson;
        Class<?> cls = obj.getClass();
        gson.getClass();
        TypeAdapter adapter = gson.getAdapter(new TypeToken(cls));
        if (!(adapter instanceof ObjectTypeAdapter)) {
            adapter.write(jsonWriter, obj);
        } else {
            jsonWriter.beginObject();
            jsonWriter.endObject();
        }
    }
}
