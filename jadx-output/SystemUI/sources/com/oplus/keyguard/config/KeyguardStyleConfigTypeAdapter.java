package com.oplus.keyguard.config;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.oplus.keyguard.CommonConstants;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardStyleConfigTypeAdapter extends TypeAdapter {
    private final KeyguardStyleConfig defConfig;

    public /* synthetic */ KeyguardStyleConfigTypeAdapter(KeyguardStyleConfig keyguardStyleConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : keyguardStyleConfig);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.google.gson.TypeAdapter
    public KeyguardStyleConfig read(JsonReader jsonReader) throws IOException {
        String strNextString;
        String strNextString2;
        String strNextString3;
        String strNextString4;
        KeyguardStyleConfig keyguardStyleConfig = this.defConfig;
        if (keyguardStyleConfig != null) {
            strNextString2 = keyguardStyleConfig.getPkg();
            strNextString = this.defConfig.getClockStyleConfig();
            strNextString4 = this.defConfig.getWidgetStyleConfig();
            strNextString3 = this.defConfig.getBaseUiStyleConfig();
        } else {
            strNextString = "";
            strNextString2 = "com.oplus.keyguard.clock.digital";
            strNextString3 = "";
            strNextString4 = strNextString3;
        }
        if (jsonReader != null) {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (strNextName != null) {
                    switch (strNextName.hashCode()) {
                        case -1118954651:
                            if (!strNextName.equals(CommonConstants.CLOCK_STYLE_CONFIG)) {
                                break;
                            } else {
                                strNextString = jsonReader.nextString();
                                break;
                            }
                        case -903168145:
                            if (!strNextName.equals("widgetStyleConfig")) {
                                break;
                            } else {
                                strNextString4 = jsonReader.nextString();
                                break;
                            }
                        case 111052:
                            if (!strNextName.equals("pkg")) {
                                break;
                            } else {
                                strNextString2 = jsonReader.nextString();
                                break;
                            }
                        case 1660534222:
                            if (!strNextName.equals("baseUiStyleConfig")) {
                                break;
                            } else {
                                strNextString3 = jsonReader.nextString();
                                break;
                            }
                    }
                }
                jsonReader.skipValue();
            }
            jsonReader.endObject();
        }
        return new KeyguardStyleConfig(strNextString2, strNextString, strNextString4, strNextString3);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, KeyguardStyleConfig keyguardStyleConfig) throws IOException {
        if (jsonWriter != null) {
            if (keyguardStyleConfig == null && (keyguardStyleConfig = this.defConfig) == null) {
                keyguardStyleConfig = new KeyguardStyleConfig(null, null, null, null, 15, null);
            }
            jsonWriter.beginObject();
            jsonWriter.name("pkg").value(keyguardStyleConfig.getPkg());
            jsonWriter.name(CommonConstants.CLOCK_STYLE_CONFIG).value(keyguardStyleConfig.getClockStyleConfig());
            jsonWriter.name("widgetStyleConfig").value(keyguardStyleConfig.getWidgetStyleConfig());
            jsonWriter.name("baseUiStyleConfig").value(keyguardStyleConfig.getBaseUiStyleConfig());
            jsonWriter.endObject();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public KeyguardStyleConfigTypeAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public KeyguardStyleConfigTypeAdapter(KeyguardStyleConfig keyguardStyleConfig) {
        this.defConfig = keyguardStyleConfig;
    }
}
