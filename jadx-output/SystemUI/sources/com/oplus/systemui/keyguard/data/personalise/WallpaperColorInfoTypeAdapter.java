package com.oplus.systemui.keyguard.data.personalise;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WallpaperColorInfoTypeAdapter extends TypeAdapter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // com.google.gson.TypeAdapter
    public WallpaperColorInfo read(JsonReader jsonReader) throws IOException, NumberFormatException {
        int iNextInt;
        int iNextInt2;
        int iNextInt3;
        int iNextInt4 = 0;
        if (jsonReader != null) {
            jsonReader.beginObject();
            iNextInt = 0;
            iNextInt2 = 0;
            iNextInt3 = 0;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (strNextName != null) {
                    switch (strNextName.hashCode()) {
                        case -1979382473:
                            if (!strNextName.equals("lightWallpaperColor")) {
                                break;
                            } else {
                                iNextInt2 = jsonReader.nextInt();
                                break;
                            }
                        case -1828674943:
                            if (!strNextName.equals("wallpaperColor")) {
                                break;
                            } else {
                                iNextInt4 = jsonReader.nextInt();
                                break;
                            }
                        case -1303701609:
                            if (!strNextName.equals("darkWallpaperColor")) {
                                break;
                            } else {
                                iNextInt = jsonReader.nextInt();
                                break;
                            }
                        case 1980893300:
                            if (!strNextName.equals("colorSeed")) {
                                break;
                            } else {
                                iNextInt3 = jsonReader.nextInt();
                                break;
                            }
                    }
                }
                jsonReader.skipValue();
            }
            jsonReader.endObject();
        } else {
            iNextInt = 0;
            iNextInt2 = 0;
            iNextInt3 = 0;
        }
        return new WallpaperColorInfo(iNextInt4, iNextInt, iNextInt2, iNextInt3);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, WallpaperColorInfo wallpaperColorInfo) throws IOException {
        if (jsonWriter != null) {
            if (wallpaperColorInfo == null) {
                wallpaperColorInfo = new WallpaperColorInfo(0, 0, 0, Integer.MIN_VALUE);
            }
            jsonWriter.beginObject();
            jsonWriter.name("wallpaperColor").value(Integer.valueOf(wallpaperColorInfo.getWallpaperColor()));
            jsonWriter.name("darkWallpaperColor").value(Integer.valueOf(wallpaperColorInfo.getDarkWallpaperColor()));
            jsonWriter.name("lightWallpaperColor").value(Integer.valueOf(wallpaperColorInfo.getLightWallpaperColor()));
            jsonWriter.name("colorSeed").value(Integer.valueOf(wallpaperColorInfo.getColorSeed()));
            jsonWriter.endObject();
        }
    }
}
