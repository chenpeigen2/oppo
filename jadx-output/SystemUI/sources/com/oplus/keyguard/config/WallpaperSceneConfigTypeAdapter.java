package com.oplus.keyguard.config;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WallpaperSceneConfigTypeAdapter extends TypeAdapter {
    private final WallpaperBitmapOption wallpaperBitmapOption;

    public /* synthetic */ WallpaperSceneConfigTypeAdapter(WallpaperBitmapOption wallpaperBitmapOption, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : wallpaperBitmapOption);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.google.gson.TypeAdapter
    public WallpaperBitmapOption read(JsonReader jsonReader) throws IOException, NumberFormatException {
        int iNextInt;
        int iNextInt2;
        int iNextInt3;
        int iNextInt4;
        WallpaperBitmapOption wallpaperBitmapOption = this.wallpaperBitmapOption;
        if (wallpaperBitmapOption != null) {
            iNextInt = wallpaperBitmapOption.getWallpaperColor();
            iNextInt3 = this.wallpaperBitmapOption.getDarkWallpaperColor();
            iNextInt4 = this.wallpaperBitmapOption.getLightWallpaperColor();
            iNextInt2 = this.wallpaperBitmapOption.getWallpaperScene();
        } else {
            iNextInt = 0;
            iNextInt2 = 0;
            iNextInt3 = 0;
            iNextInt4 = 0;
        }
        if (jsonReader != null) {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (strNextName != null) {
                    switch (strNextName.hashCode()) {
                        case -1979382473:
                            if (!strNextName.equals("lightWallpaperColor")) {
                                break;
                            } else {
                                iNextInt4 = jsonReader.nextInt();
                                break;
                            }
                        case -1828674943:
                            if (!strNextName.equals("wallpaperColor")) {
                                break;
                            } else {
                                iNextInt = jsonReader.nextInt();
                                break;
                            }
                        case -1814262870:
                            if (!strNextName.equals("wallpaperScene")) {
                                break;
                            } else {
                                iNextInt2 = jsonReader.nextInt();
                                break;
                            }
                        case -1303701609:
                            if (!strNextName.equals("darkWallpaperColor")) {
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
        }
        return new WallpaperBitmapOption(iNextInt, iNextInt3, iNextInt4, iNextInt2);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, WallpaperBitmapOption wallpaperBitmapOption) throws IOException {
        if (jsonWriter != null) {
            if (wallpaperBitmapOption == null && (wallpaperBitmapOption = this.wallpaperBitmapOption) == null) {
                wallpaperBitmapOption = new WallpaperBitmapOption(0, 0, 0, 0, 15, null);
            }
            jsonWriter.beginObject();
            jsonWriter.name("wallpaperColor").value(Integer.valueOf(wallpaperBitmapOption.getWallpaperColor()));
            jsonWriter.name("darkWallpaperColor").value(Integer.valueOf(wallpaperBitmapOption.getDarkWallpaperColor()));
            jsonWriter.name("lightWallpaperColor").value(Integer.valueOf(wallpaperBitmapOption.getLightWallpaperColor()));
            jsonWriter.name("wallpaperScene").value(Integer.valueOf(wallpaperBitmapOption.getWallpaperScene()));
            jsonWriter.endObject();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WallpaperSceneConfigTypeAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public WallpaperSceneConfigTypeAdapter(WallpaperBitmapOption wallpaperBitmapOption) {
        this.wallpaperBitmapOption = wallpaperBitmapOption;
    }
}
