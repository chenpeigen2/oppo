package com.oplus.keyguard.config;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WidgetsDataConfigTypeAdapter extends TypeAdapter {
    private final WidgetsDataConfig defConfig;

    public /* synthetic */ WidgetsDataConfigTypeAdapter(WidgetsDataConfig widgetsDataConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : widgetsDataConfig);
    }

    @Override // com.google.gson.TypeAdapter
    public WidgetsDataConfig read(JsonReader jsonReader) throws IOException, NumberFormatException {
        Pair pair = new Pair(0, 0);
        String strNextString = "";
        if (jsonReader != null) {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (Intrinsics.areEqual(strNextName, "containerSize")) {
                    jsonReader.beginObject();
                    int iNextInt = 1;
                    int iNextInt2 = 4;
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        if (Intrinsics.areEqual(strNextName2, "containerRows")) {
                            iNextInt = jsonReader.nextInt();
                        } else if (Intrinsics.areEqual(strNextName2, "containerCols")) {
                            iNextInt2 = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    pair = new Pair(Integer.valueOf(iNextInt), Integer.valueOf(iNextInt2));
                } else if (Intrinsics.areEqual(strNextName, "gridDataString")) {
                    strNextString = jsonReader.nextString();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        }
        return new WidgetsDataConfig(pair, strNextString);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, WidgetsDataConfig widgetsDataConfig) throws IOException {
        if (jsonWriter != null) {
            if (widgetsDataConfig == null && (widgetsDataConfig = this.defConfig) == null) {
                widgetsDataConfig = new WidgetsDataConfig(null, null, 3, null);
            }
            jsonWriter.beginObject();
            jsonWriter.name("containerSize");
            jsonWriter.beginObject();
            jsonWriter.name("containerRows").value(widgetsDataConfig.getContainerSize().getFirst());
            jsonWriter.name("containerCols").value(widgetsDataConfig.getContainerSize().getSecond());
            jsonWriter.endObject();
            jsonWriter.name("gridDataString").value(widgetsDataConfig.getGridDataString());
            jsonWriter.endObject();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WidgetsDataConfigTypeAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public WidgetsDataConfigTypeAdapter(WidgetsDataConfig widgetsDataConfig) {
        this.defConfig = widgetsDataConfig;
    }
}
