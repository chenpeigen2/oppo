package com.google.gson.internal.bind;

import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import androidx.media3.common.Timeline$$ExternalSyntheticBUOutline0;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonWriter;
import io.grpc.internal.JsonUtil$$ExternalSyntheticBUOutline0;
import java.io.IOException;
import java.io.Writer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class JsonTreeWriter extends JsonWriter {
    public static final JsonPrimitive SENTINEL_CLOSED;
    public static final AnonymousClass1 UNWRITABLE_WRITER = new Writer() { // from class: com.google.gson.internal.bind.JsonTreeWriter.1
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public final void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    };
    public String pendingName;
    public JsonElement product;
    public List stack;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.gson.internal.bind.JsonTreeWriter$1] */
    static {
        JsonPrimitive jsonPrimitive = new JsonPrimitive();
        jsonPrimitive.value = "closed";
        VarHandle.storeStoreFence();
        SENTINEL_CLOSED = jsonPrimitive;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void beginArray() {
        JsonArray jsonArray = new JsonArray();
        put(jsonArray);
        this.stack.add(jsonArray);
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void beginObject() {
        JsonObject jsonObject = new JsonObject();
        put(jsonObject);
        this.stack.add(jsonObject);
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.stack.isEmpty()) {
            this.stack.add(SENTINEL_CLOSED);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$2("Incomplete document");
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void endArray() {
        if (this.stack.isEmpty() || this.pendingName != null) {
            Timeline$$ExternalSyntheticBUOutline0.m();
        } else if (!(peek() instanceof JsonArray)) {
            Timeline$$ExternalSyntheticBUOutline0.m();
        } else {
            this.stack.remove(((ArrayList) r1).size() - 1);
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void endObject() {
        if (this.stack.isEmpty() || this.pendingName != null) {
            Timeline$$ExternalSyntheticBUOutline0.m();
        } else if (!(peek() instanceof JsonObject)) {
            Timeline$$ExternalSyntheticBUOutline0.m();
        } else {
            this.stack.remove(((ArrayList) r1).size() - 1);
        }
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Flushable
    public final void flush() {
    }

    public JsonElement get() {
        if (this.stack.isEmpty()) {
            return this.product;
        }
        JsonUtil$$ExternalSyntheticBUOutline0.m(this.stack, "Expected one JSON element but was ");
        return null;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter name(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.stack.isEmpty() || this.pendingName != null) {
            Timeline$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        if (peek() instanceof JsonObject) {
            this.pendingName = str;
            return this;
        }
        Timeline$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    @Override // com.google.gson.stream.JsonWriter
    public final JsonWriter nullValue() {
        put(JsonNull.INSTANCE);
        return this;
    }

    public final JsonElement peek() {
        return (JsonElement) ((ArrayList) this.stack).get(((ArrayList) r1).size() - 1);
    }

    public final void put(JsonElement jsonElement) {
        if (this.pendingName != null) {
            if (!(jsonElement instanceof JsonNull) || getSerializeNulls()) {
                JsonObject jsonObject = (JsonObject) peek();
                jsonObject.members.put(this.pendingName, jsonElement);
            }
            this.pendingName = null;
            return;
        }
        if (this.stack.isEmpty()) {
            this.product = jsonElement;
            return;
        }
        JsonElement jsonElementPeek = peek();
        if (jsonElementPeek instanceof JsonArray) {
            ((JsonArray) jsonElementPeek).elements.add(jsonElement);
        } else {
            Timeline$$ExternalSyntheticBUOutline0.m();
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void value(Number number) {
        if (number == null) {
            put(JsonNull.INSTANCE);
            return;
        }
        if (!this.lenient) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                Gson$$ExternalSyntheticBUOutline0.m(number, "JSON forbids NaN and infinities: ");
                return;
            }
        }
        JsonPrimitive jsonPrimitive = new JsonPrimitive();
        jsonPrimitive.value = number;
        put(jsonPrimitive);
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void value(Boolean bool) {
        if (bool == null) {
            put(JsonNull.INSTANCE);
            return;
        }
        JsonPrimitive jsonPrimitive = new JsonPrimitive();
        jsonPrimitive.value = bool;
        put(jsonPrimitive);
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void value(String str) {
        if (str == null) {
            put(JsonNull.INSTANCE);
            return;
        }
        JsonPrimitive jsonPrimitive = new JsonPrimitive();
        jsonPrimitive.value = str;
        put(jsonPrimitive);
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void value(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        JsonPrimitive jsonPrimitive = new JsonPrimitive();
        jsonPrimitive.value = boolValueOf;
        put(jsonPrimitive);
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void value(long j) {
        Long lValueOf = Long.valueOf(j);
        JsonPrimitive jsonPrimitive = new JsonPrimitive();
        jsonPrimitive.value = lValueOf;
        put(jsonPrimitive);
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void value(double d) {
        if (!this.lenient && (Double.isNaN(d) || Double.isInfinite(d))) {
            Gson$$ExternalSyntheticBUOutline0.m("JSON forbids NaN and infinities: ", d);
            return;
        }
        Double dValueOf = Double.valueOf(d);
        JsonPrimitive jsonPrimitive = new JsonPrimitive();
        jsonPrimitive.value = dValueOf;
        put(jsonPrimitive);
    }

    @Override // com.google.gson.stream.JsonWriter
    public final void value(float f) {
        if (!this.lenient && (Float.isNaN(f) || Float.isInfinite(f))) {
            Path$$ExternalSyntheticBUOutline0.m(Protection$$ExternalSyntheticOutline0.m(f, "JSON forbids NaN and infinities: "));
            return;
        }
        Float fValueOf = Float.valueOf(f);
        JsonPrimitive jsonPrimitive = new JsonPrimitive();
        jsonPrimitive.value = fValueOf;
        put(jsonPrimitive);
    }
}
