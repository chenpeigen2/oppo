package com.oplus.keyguard.config;

import com.android.wm.shell.transition.Transitions;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import com.oplus.keyguard.CommonConstants;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClockStyleConfigTypeAdapter extends TypeAdapter {
    private final ClockStyleConfig defConfig;

    public /* synthetic */ ClockStyleConfigTypeAdapter(ClockStyleConfig clockStyleConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : clockStyleConfig);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0157 A[PHI: r17
  0x0157: PHI (r17v3 java.lang.String) = 
  (r17v4 java.lang.String)
  (r17v5 java.lang.String)
  (r17v6 java.lang.String)
  (r17v7 java.lang.String)
  (r17v8 java.lang.String)
  (r17v9 java.lang.String)
  (r17v10 java.lang.String)
 binds: [B:14:0x008f, B:60:0x014f, B:56:0x013f, B:52:0x012f, B:48:0x011f, B:43:0x010c, B:38:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.gson.TypeAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.oplus.keyguard.config.ClockStyleConfig read(com.google.gson.stream.JsonReader r18) throws java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.config.ClockStyleConfigTypeAdapter.read(com.google.gson.stream.JsonReader):com.oplus.keyguard.config.ClockStyleConfig");
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, ClockStyleConfig clockStyleConfig) throws IOException {
        if (jsonWriter != null) {
            if (clockStyleConfig == null && (clockStyleConfig = this.defConfig) == null) {
                clockStyleConfig = new ClockStyleConfig(0, null, 0, 0, 0, 0, 0, 0, null, 0, Transitions.TRANSIT_MOVE_LETTERBOX_REACHABILITY, null);
            }
            jsonWriter.beginObject();
            jsonWriter.name("clockStyle").value(Integer.valueOf(clockStyleConfig.getClockStyle()));
            jsonWriter.name("timeFamilyName").value(clockStyleConfig.getTimeFamilyName());
            jsonWriter.name("timeFontWeight").value(Integer.valueOf(clockStyleConfig.getTimeFontWeight()));
            jsonWriter.name(CommonConstants.COLORING_TYPE).value(Integer.valueOf(clockStyleConfig.getColoringType()));
            jsonWriter.name(CommonConstants.PRIMARY_COLOR).value(Integer.valueOf(clockStyleConfig.getPrimaryColor()));
            jsonWriter.name("darkWallpaperColor").value(Integer.valueOf(clockStyleConfig.getDarkWallpaperColor()));
            jsonWriter.name("lightWallpaperColor").value(Integer.valueOf(clockStyleConfig.getLightWallpaperColor()));
            jsonWriter.name("extraMessageType").value(Integer.valueOf(clockStyleConfig.getExtraMessageType()));
            jsonWriter.name("versionCode").value(Integer.valueOf(clockStyleConfig.getVersionCode()));
            jsonWriter.name(CommonConstants.PRIMARY_COLOR_DEPTH_HSL);
            jsonWriter.beginArray();
            for (float f : clockStyleConfig.getPrimaryColorDepthHSL()) {
                if (Float.isNaN(f) || Float.isInfinite(f)) {
                    jsonWriter.value(0.0f);
                } else {
                    jsonWriter.value(f);
                }
            }
            jsonWriter.endArray();
            jsonWriter.endObject();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ClockStyleConfigTypeAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ClockStyleConfigTypeAdapter(ClockStyleConfig clockStyleConfig) {
        this.defConfig = clockStyleConfig;
    }
}
