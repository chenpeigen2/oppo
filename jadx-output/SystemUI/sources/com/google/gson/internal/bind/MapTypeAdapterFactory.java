package com.google.gson.internal.bind;

import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Preconditions;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MapTypeAdapterFactory implements TypeAdapterFactory {
    public ConstructorConstructor constructorConstructor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Adapter<K, V> extends TypeAdapter {
        public ObjectConstructor constructor;
        public TypeAdapter keyTypeAdapter;
        public /* synthetic */ MapTypeAdapterFactory this$0;
        public TypeAdapter valueTypeAdapter;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        public final Object read(JsonReader jsonReader) throws IOException {
            TypeAdapter typeAdapter = this.valueTypeAdapter;
            TypeAdapter typeAdapter2 = this.keyTypeAdapter;
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Map map = (Map) this.constructor.construct();
            if (jsonTokenPeek == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    jsonReader.beginArray();
                    Object obj = ((TypeAdapterRuntimeTypeWrapper) typeAdapter2).delegate.read(jsonReader);
                    if (map.put(obj, ((TypeAdapterRuntimeTypeWrapper) typeAdapter).delegate.read(jsonReader)) != null) {
                        throw new JsonSyntaxException(OpaqueKey$$ExternalSyntheticOutline0.m(obj, "duplicate key: "));
                    }
                    jsonReader.endArray();
                }
                jsonReader.endArray();
                return map;
            }
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                JsonReader.AnonymousClass1.INSTANCE.getClass();
                JsonReader.AnonymousClass1.promoteNameToValue(jsonReader);
                Object obj2 = ((TypeAdapterRuntimeTypeWrapper) typeAdapter2).delegate.read(jsonReader);
                if (map.put(obj2, ((TypeAdapterRuntimeTypeWrapper) typeAdapter).delegate.read(jsonReader)) != null) {
                    throw new JsonSyntaxException(OpaqueKey$$ExternalSyntheticOutline0.m(obj2, "duplicate key: "));
                }
            }
            jsonReader.endObject();
            return map;
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, Object obj) throws IOException {
            Map map = (Map) obj;
            TypeAdapter typeAdapter = this.valueTypeAdapter;
            if (map == null) {
                jsonWriter.nullValue();
                return;
            }
            this.this$0.getClass();
            jsonWriter.beginObject();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                jsonWriter.name(String.valueOf(entry.getKey()));
                typeAdapter.write(jsonWriter, entry.getValue());
            }
            jsonWriter.endObject();
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final TypeAdapter create(Gson gson, TypeToken typeToken) throws NoSuchMethodException, SecurityException {
        Type[] actualTypeArguments;
        Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        if (!Map.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type[] typeArr = C$Gson$Types.EMPTY_TYPE_ARRAY;
        if (type == Properties.class) {
            actualTypeArguments = new Type[]{String.class, String.class};
        } else {
            if (type instanceof WildcardType) {
                type = ((WildcardType) type).getUpperBounds()[0];
            }
            C$Gson$Preconditions.checkArgument(Map.class.isAssignableFrom(rawType));
            Type typeResolve = C$Gson$Types.resolve(type, rawType, C$Gson$Types.getGenericSupertype(type, rawType, Map.class), new HashMap());
            actualTypeArguments = typeResolve instanceof ParameterizedType ? ((ParameterizedType) typeResolve).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type2 = actualTypeArguments[0];
        TypeAdapter adapter = (type2 == Boolean.TYPE || type2 == Boolean.class) ? TypeAdapters.BOOLEAN_AS_STRING : gson.getAdapter(new TypeToken(type2));
        TypeAdapter adapter2 = gson.getAdapter(new TypeToken(actualTypeArguments[1]));
        ObjectConstructor objectConstructor = this.constructorConstructor.get(typeToken);
        Type type3 = actualTypeArguments[0];
        Type type4 = actualTypeArguments[1];
        Adapter adapter3 = new Adapter();
        adapter3.this$0 = this;
        adapter3.keyTypeAdapter = new TypeAdapterRuntimeTypeWrapper(gson, adapter, type3);
        adapter3.valueTypeAdapter = new TypeAdapterRuntimeTypeWrapper(gson, adapter2, type4);
        adapter3.constructor = objectConstructor;
        VarHandle.storeStoreFence();
        return adapter3;
    }
}
