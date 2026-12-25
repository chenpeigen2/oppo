package com.oplus.keyguard.config;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WidgetsStyleConfigTypeAdapter extends TypeAdapter {
    private final WidgetsStyleConfig defConfig;

    public /* synthetic */ WidgetsStyleConfigTypeAdapter(WidgetsStyleConfig widgetsStyleConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : widgetsStyleConfig);
    }

    @Override // com.google.gson.TypeAdapter
    public WidgetsStyleConfig read(JsonReader jsonReader) throws IOException {
        WidgetsStyleConfig widgetsStyleConfig = this.defConfig;
        String styleWidgetsConfig = widgetsStyleConfig != null ? widgetsStyleConfig.getStyleWidgetsConfig() : "";
        if (jsonReader != null) {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (Intrinsics.areEqual(jsonReader.nextName(), "styleWidgetsConfig")) {
                    styleWidgetsConfig = jsonReader.nextString();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        }
        return new WidgetsStyleConfig(styleWidgetsConfig);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, WidgetsStyleConfig widgetsStyleConfig) throws IOException {
        if (jsonWriter != null) {
            if (widgetsStyleConfig == null && (widgetsStyleConfig = this.defConfig) == null) {
                widgetsStyleConfig = new WidgetsStyleConfig(null, 1, null);
            }
            jsonWriter.beginObject();
            jsonWriter.name("styleWidgetsConfig").value(widgetsStyleConfig.getStyleWidgetsConfig());
            jsonWriter.endObject();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WidgetsStyleConfigTypeAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public WidgetsStyleConfigTypeAdapter(WidgetsStyleConfig widgetsStyleConfig) {
        this.defConfig = widgetsStyleConfig;
    }
}
