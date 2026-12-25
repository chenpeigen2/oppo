package com.oplus.keyguard.config;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AffordanceConfigTypeAdapter extends TypeAdapter {
    private final AffordanceConfig defConfig;

    public /* synthetic */ AffordanceConfigTypeAdapter(AffordanceConfig affordanceConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : affordanceConfig);
    }

    @Override // com.google.gson.TypeAdapter
    public AffordanceConfig read(JsonReader jsonReader) throws IOException {
        AffordanceConfig affordanceConfig = this.defConfig;
        String affordanceId = affordanceConfig != null ? affordanceConfig.getAffordanceId() : "";
        if (jsonReader != null) {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (Intrinsics.areEqual(jsonReader.nextName(), "affordanceId")) {
                    affordanceId = jsonReader.nextString();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        }
        return new AffordanceConfig(affordanceId);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, AffordanceConfig affordanceConfig) throws IOException {
        if (jsonWriter != null) {
            if (affordanceConfig == null && (affordanceConfig = this.defConfig) == null) {
                affordanceConfig = new AffordanceConfig(null, 1, null);
            }
            jsonWriter.beginObject();
            jsonWriter.name("affordanceId").value(affordanceConfig.getAffordanceId());
            jsonWriter.endObject();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AffordanceConfigTypeAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public AffordanceConfigTypeAdapter(AffordanceConfig affordanceConfig) {
        this.defConfig = affordanceConfig;
    }
}
