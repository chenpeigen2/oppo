package com.oplus.systemui.keyguard.data.personalise;

import android.content.Context;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import com.oplus.keyguard.CommonConstants;
import com.oplus.keyguard.util.JsonUtils;
import java.io.IOException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PersonalityDataForSaveSettingTypeAdapter extends TypeAdapter {
    private final Context context;

    public PersonalityDataForSaveSettingTypeAdapter(Context context) {
        this.context = context;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0164 A[PHI: r18
  0x0164: PHI (r18v4 java.lang.String) = 
  (r18v1 java.lang.String)
  (r18v6 java.lang.String)
  (r18v7 java.lang.String)
  (r18v8 java.lang.String)
  (r18v9 java.lang.String)
  (r18v10 java.lang.String)
  (r18v11 java.lang.String)
  (r18v12 java.lang.String)
  (r18v13 java.lang.String)
  (r18v14 java.lang.String)
  (r18v15 java.lang.String)
  (r18v16 java.lang.String)
  (r18v17 java.lang.String)
  (r18v18 java.lang.String)
  (r18v19 java.lang.String)
  (r18v20 java.lang.String)
  (r18v21 java.lang.String)
 binds: [B:11:0x0034, B:77:0x015b, B:73:0x014a, B:69:0x0139, B:65:0x0127, B:61:0x0116, B:57:0x0104, B:53:0x00f2, B:49:0x00e0, B:45:0x00ce, B:37:0x00a8, B:33:0x0097, B:29:0x0086, B:25:0x0075, B:19:0x0056, B:13:0x0040, B:88:0x0164] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.gson.TypeAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.oplus.systemui.keyguard.data.personalise.PersonalityData read(com.google.gson.stream.JsonReader r38) throws java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.data.personalise.PersonalityDataForSaveSettingTypeAdapter.read(com.google.gson.stream.JsonReader):com.oplus.systemui.keyguard.data.personalise.PersonalityData");
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, PersonalityData personalityData) throws IOException {
        if (jsonWriter != null) {
            if (personalityData == null) {
                personalityData = new PersonalityData(null, 0, 0L, false, false, false, 0, null, null, null, 65535);
            }
            jsonWriter.beginObject();
            JsonWriter jsonWriterName = jsonWriter.name(CommonConstants.STYLE_DATA);
            String strRemoveEscapeForStyleData = JsonUtils.removeEscapeForStyleData(this.context, personalityData.getStyleData());
            if (strRemoveEscapeForStyleData == null) {
                strRemoveEscapeForStyleData = personalityData.getStyleData();
            }
            jsonWriterName.value(strRemoveEscapeForStyleData);
            jsonWriter.name("deepSceneryState").value(Integer.valueOf(personalityData.getDeepSceneryState()));
            jsonWriter.name("materialState").value(Integer.valueOf(personalityData.getMaterialState()));
            jsonWriter.name("landMaterialState").value(Integer.valueOf(personalityData.getLandMaterialState()));
            jsonWriter.name("lastModifyTime").value(personalityData.getLastModifyTime());
            jsonWriter.name("isDefaultConfig").value(personalityData.isDefaultConfig);
            jsonWriter.name("isVerticalShowDepth").value(personalityData.isVerticalShowDepth);
            jsonWriter.name("isHorizontalShowDepth").value(personalityData.isHorizontalShowDepth);
            jsonWriter.name("curScreenState").value(Integer.valueOf(personalityData.getCurScreenState()));
            jsonWriter.name("lockWallpaperMatrix").value(personalityData.getLockWallpaperMatrix());
            jsonWriter.name("otherLockWallpaperMatrix").value(personalityData.getOtherLockWallpaperMatrix());
            jsonWriter.name("verticalWallpaperColorInfo").value(personalityData.getVerticalWallpaperColorInfo());
            jsonWriter.name("horizontalWallpaperColorInfo").value(personalityData.getHorizontalWallpaperColorInfo());
            jsonWriter.name("isBlurOrFiltered").value(personalityData.isBlurOrFiltered);
            jsonWriter.name("isMaterialNeedScalable").value(personalityData.isMaterialNeedScalable);
            jsonWriter.name("liveClockType").value(personalityData.getLiveClockType());
            jsonWriter.endObject();
        }
    }
}
