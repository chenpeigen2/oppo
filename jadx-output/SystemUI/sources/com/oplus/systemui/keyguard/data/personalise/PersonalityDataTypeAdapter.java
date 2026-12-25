package com.oplus.systemui.keyguard.data.personalise;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import com.oplus.keyguard.CommonConstants;
import java.io.IOException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PersonalityDataTypeAdapter extends TypeAdapter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0155 A[PHI: r17
  0x0155: PHI (r17v5 java.lang.String) = 
  (r17v2 java.lang.String)
  (r17v7 java.lang.String)
  (r17v8 java.lang.String)
  (r17v9 java.lang.String)
  (r17v10 java.lang.String)
  (r17v11 java.lang.String)
  (r17v12 java.lang.String)
  (r17v13 java.lang.String)
  (r17v14 java.lang.String)
  (r17v15 java.lang.String)
  (r17v16 java.lang.String)
  (r17v17 java.lang.String)
  (r17v18 java.lang.String)
  (r17v19 java.lang.String)
  (r17v20 java.lang.String)
  (r17v21 java.lang.String)
  (r17v22 java.lang.String)
 binds: [B:11:0x0034, B:75:0x014c, B:71:0x013b, B:67:0x012a, B:63:0x0118, B:59:0x0107, B:55:0x00f5, B:51:0x00e3, B:47:0x00d1, B:43:0x00c0, B:35:0x009a, B:31:0x0089, B:27:0x0078, B:23:0x0067, B:19:0x0056, B:13:0x0040, B:85:0x0155] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.gson.TypeAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.oplus.systemui.keyguard.data.personalise.PersonalityData read(com.google.gson.stream.JsonReader r37) throws java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.data.personalise.PersonalityDataTypeAdapter.read(com.google.gson.stream.JsonReader):com.oplus.systemui.keyguard.data.personalise.PersonalityData");
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, PersonalityData personalityData) throws IOException {
        if (jsonWriter != null) {
            if (personalityData == null) {
                personalityData = new PersonalityData(null, 0, 0L, false, false, false, 0, null, null, null, 65535);
            }
            jsonWriter.beginObject();
            jsonWriter.name(CommonConstants.STYLE_DATA).value(personalityData.getStyleData());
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
