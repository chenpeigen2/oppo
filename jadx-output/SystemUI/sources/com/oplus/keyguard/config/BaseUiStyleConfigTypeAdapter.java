package com.oplus.keyguard.config;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BaseUiStyleConfigTypeAdapter extends TypeAdapter {
    private final AffordanceConfigTypeAdapter affordanceConfigAdapter = new AffordanceConfigTypeAdapter(null, 1, null);

    @Override // com.google.gson.TypeAdapter
    public BaseUiStyleConfig read(JsonReader jsonReader) throws IOException {
        AffordanceConfig affordanceConfig;
        AffordanceConfig affordanceConfig2 = null;
        AffordanceConfigTypeAdapter affordanceConfigTypeAdapter = new AffordanceConfigTypeAdapter(null, 1, null);
        if (jsonReader != null) {
            jsonReader.beginObject();
            affordanceConfig = null;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (Intrinsics.areEqual(strNextName, "slotStartAffordanceConfig")) {
                    affordanceConfig2 = affordanceConfigTypeAdapter.read(jsonReader);
                } else if (Intrinsics.areEqual(strNextName, "slotEndAffordanceConfig")) {
                    affordanceConfig = affordanceConfigTypeAdapter.read(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        } else {
            affordanceConfig = null;
        }
        return new BaseUiStyleConfig(affordanceConfig2, affordanceConfig);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, BaseUiStyleConfig baseUiStyleConfig) throws IOException {
        if (jsonWriter != null) {
            jsonWriter.beginObject();
            jsonWriter.name("slotStartAffordanceConfig");
            this.affordanceConfigAdapter.write(jsonWriter, baseUiStyleConfig.getSlotStartAffordanceConfig());
            jsonWriter.name("slotEndAffordanceConfig");
            this.affordanceConfigAdapter.write(jsonWriter, baseUiStyleConfig.getSlotEndAffordanceConfig());
            jsonWriter.endObject();
        }
    }
}
