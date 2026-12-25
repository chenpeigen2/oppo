package com.airbnb.lottie.parser;

import android.graphics.Rect;
import androidx.collection.ArraySet;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.PerformanceTracker;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonEncodingException;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.parser.moshi.JsonUtf8Reader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import java.io.EOFException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class LottieCompositionMoshiParser {
    public static final JsonReader.Options NAMES = JsonReader.Options.of(HangViewsConstants.JSON_ITEM_WHITE, "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static final JsonReader.Options ASSETS_NAMES = JsonReader.Options.of(PictorialAppInfo.ID, "layers", HangViewsConstants.JSON_ITEM_WHITE, "h", HangViewsConstants.JSON_ITEM_PACKAGE, "u");
    public static final JsonReader.Options FONT_NAMES = JsonReader.Options.of("list");
    public static final JsonReader.Options MARKER_NAMES = JsonReader.Options.of("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0072. Please report as an issue. */
    public static LottieComposition parse(JsonUtf8Reader jsonUtf8Reader) throws JsonEncodingException, NumberFormatException, EOFException {
        ArrayList arrayList;
        Object obj;
        ArrayList arrayList2;
        float f;
        int i;
        float f2;
        int i2;
        float f3;
        Object obj2;
        float f4;
        int i3;
        float fDpScale = Utils.dpScale();
        LongSparseArray longSparseArray = new LongSparseArray((Object) null);
        ArrayList arrayList3 = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        SparseArrayCompat sparseArrayCompat = new SparseArrayCompat(0);
        LottieComposition lottieComposition = new LottieComposition();
        PerformanceTracker performanceTracker = new PerformanceTracker();
        performanceTracker.enabled = false;
        performanceTracker.frameListeners = new ArraySet(0);
        performanceTracker.layerRenderTimes = new HashMap();
        performanceTracker.floatComparator = new PerformanceTracker.AnonymousClass1();
        VarHandle.storeStoreFence();
        lottieComposition.performanceTracker = performanceTracker;
        lottieComposition.warnings = new HashSet();
        lottieComposition.maskAndMatteCount = 0;
        VarHandle.storeStoreFence();
        jsonUtf8Reader.beginObject();
        int iNextInt = 0;
        int iNextInt2 = 0;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        while (jsonUtf8Reader.hasNext()) {
            switch (jsonUtf8Reader.selectName(NAMES)) {
                case 0:
                    arrayList = arrayList4;
                    obj = null;
                    iNextInt = jsonUtf8Reader.nextInt();
                    arrayList4 = arrayList;
                    break;
                case 1:
                    arrayList = arrayList4;
                    obj = null;
                    iNextInt2 = jsonUtf8Reader.nextInt();
                    arrayList4 = arrayList;
                    break;
                case 2:
                    arrayList2 = arrayList4;
                    f = fNextDouble;
                    i = iNextInt;
                    fNextDouble2 = (float) jsonUtf8Reader.nextDouble();
                    arrayList4 = arrayList2;
                    fNextDouble = f;
                    iNextInt = i;
                    break;
                case 3:
                    i = iNextInt;
                    fNextDouble = ((float) jsonUtf8Reader.nextDouble()) - 0.01f;
                    fDpScale = fDpScale;
                    arrayList4 = arrayList4;
                    iNextInt = i;
                    break;
                case 4:
                    f2 = fDpScale;
                    arrayList2 = arrayList4;
                    f = fNextDouble;
                    i = iNextInt;
                    fNextDouble3 = (float) jsonUtf8Reader.nextDouble();
                    fDpScale = f2;
                    arrayList4 = arrayList2;
                    fNextDouble = f;
                    iNextInt = i;
                    break;
                case 5:
                    f2 = fDpScale;
                    arrayList2 = arrayList4;
                    f = fNextDouble;
                    i = iNextInt;
                    i2 = iNextInt2;
                    f3 = fNextDouble2;
                    obj2 = null;
                    String[] strArrSplit = jsonUtf8Reader.nextString().split("\\.");
                    int i4 = Integer.parseInt(strArrSplit[0]);
                    int i5 = Integer.parseInt(strArrSplit[1]);
                    int i6 = Integer.parseInt(strArrSplit[2]);
                    if (i4 < 4 || (i4 <= 4 && (i5 < 4 || (i5 <= 4 && i6 < 0)))) {
                        lottieComposition.addWarning("Lottie only supports bodymovin >= 4.4.0");
                    }
                    iNextInt2 = i2;
                    fNextDouble2 = f3;
                    fDpScale = f2;
                    arrayList4 = arrayList2;
                    fNextDouble = f;
                    iNextInt = i;
                    break;
                case 6:
                    f2 = fDpScale;
                    arrayList2 = arrayList4;
                    f = fNextDouble;
                    i = iNextInt;
                    i2 = iNextInt2;
                    f3 = fNextDouble2;
                    obj2 = null;
                    jsonUtf8Reader.beginArray();
                    int i7 = 0;
                    while (jsonUtf8Reader.hasNext()) {
                        Layer layer = LayerParser.parse(jsonUtf8Reader, lottieComposition);
                        if (layer.getLayerType() == Layer.LayerType.IMAGE) {
                            i7++;
                        }
                        arrayList3.add(layer);
                        longSparseArray.put(layer.getId(), layer);
                        if (i7 > 4) {
                            Logger.warning("You have " + i7 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                    }
                    jsonUtf8Reader.endArray();
                    iNextInt2 = i2;
                    fNextDouble2 = f3;
                    fDpScale = f2;
                    arrayList4 = arrayList2;
                    fNextDouble = f;
                    iNextInt = i;
                    break;
                case 7:
                    f2 = fDpScale;
                    arrayList2 = arrayList4;
                    f = fNextDouble;
                    i = iNextInt;
                    i2 = iNextInt2;
                    f3 = fNextDouble2;
                    jsonUtf8Reader.beginArray();
                    while (jsonUtf8Reader.hasNext()) {
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray2 = new LongSparseArray((Object) null);
                        jsonUtf8Reader.beginObject();
                        String strNextString = null;
                        String strNextString2 = null;
                        String strNextString3 = null;
                        int iNextInt3 = 0;
                        int iNextInt4 = 0;
                        while (jsonUtf8Reader.hasNext()) {
                            int iSelectName = jsonUtf8Reader.selectName(ASSETS_NAMES);
                            if (iSelectName == 0) {
                                strNextString = jsonUtf8Reader.nextString();
                            } else if (iSelectName == 1) {
                                jsonUtf8Reader.beginArray();
                                while (jsonUtf8Reader.hasNext()) {
                                    Layer layer2 = LayerParser.parse(jsonUtf8Reader, lottieComposition);
                                    longSparseArray2.put(layer2.getId(), layer2);
                                    arrayList5.add(layer2);
                                }
                                jsonUtf8Reader.endArray();
                            } else if (iSelectName == 2) {
                                iNextInt3 = jsonUtf8Reader.nextInt();
                            } else if (iSelectName == 3) {
                                iNextInt4 = jsonUtf8Reader.nextInt();
                            } else if (iSelectName == 4) {
                                strNextString2 = jsonUtf8Reader.nextString();
                            } else if (iSelectName != 5) {
                                jsonUtf8Reader.skipName();
                                jsonUtf8Reader.skipValue();
                            } else {
                                strNextString3 = jsonUtf8Reader.nextString();
                            }
                        }
                        jsonUtf8Reader.endObject();
                        if (strNextString2 != null) {
                            LottieImageAsset lottieImageAsset = new LottieImageAsset(strNextString, iNextInt3, iNextInt4, strNextString2, strNextString3);
                            map2.put(lottieImageAsset.getId(), lottieImageAsset);
                        } else {
                            map.put(strNextString, arrayList5);
                        }
                    }
                    obj2 = null;
                    jsonUtf8Reader.endArray();
                    iNextInt2 = i2;
                    fNextDouble2 = f3;
                    fDpScale = f2;
                    arrayList4 = arrayList2;
                    fNextDouble = f;
                    iNextInt = i;
                    break;
                case 8:
                    f2 = fDpScale;
                    arrayList2 = arrayList4;
                    f = fNextDouble;
                    i = iNextInt;
                    i2 = iNextInt2;
                    f3 = fNextDouble2;
                    jsonUtf8Reader.beginObject();
                    while (jsonUtf8Reader.hasNext()) {
                        if (jsonUtf8Reader.selectName(FONT_NAMES) != 0) {
                            jsonUtf8Reader.skipName();
                            jsonUtf8Reader.skipValue();
                        } else {
                            jsonUtf8Reader.beginArray();
                            while (jsonUtf8Reader.hasNext()) {
                                JsonReader.Options options = FontParser.NAMES;
                                jsonUtf8Reader.beginObject();
                                String strNextString4 = null;
                                String strNextString5 = null;
                                String strNextString6 = null;
                                float fNextDouble4 = 0.0f;
                                while (jsonUtf8Reader.hasNext()) {
                                    int iSelectName2 = jsonUtf8Reader.selectName(FontParser.NAMES);
                                    if (iSelectName2 == 0) {
                                        strNextString4 = jsonUtf8Reader.nextString();
                                    } else if (iSelectName2 == 1) {
                                        strNextString5 = jsonUtf8Reader.nextString();
                                    } else if (iSelectName2 == 2) {
                                        strNextString6 = jsonUtf8Reader.nextString();
                                    } else if (iSelectName2 != 3) {
                                        jsonUtf8Reader.skipName();
                                        jsonUtf8Reader.skipValue();
                                    } else {
                                        fNextDouble4 = (float) jsonUtf8Reader.nextDouble();
                                    }
                                }
                                jsonUtf8Reader.endObject();
                                Font font = new Font();
                                font.family = strNextString4;
                                font.name = strNextString5;
                                font.style = strNextString6;
                                font.ascent = fNextDouble4;
                                VarHandle.storeStoreFence();
                                map3.put(font.getName(), font);
                            }
                            jsonUtf8Reader.endArray();
                        }
                    }
                    jsonUtf8Reader.endObject();
                    obj2 = null;
                    iNextInt2 = i2;
                    fNextDouble2 = f3;
                    fDpScale = f2;
                    arrayList4 = arrayList2;
                    fNextDouble = f;
                    iNextInt = i;
                    break;
                case 9:
                    f2 = fDpScale;
                    int i8 = iNextInt2;
                    float f5 = fNextDouble2;
                    jsonUtf8Reader.beginArray();
                    while (jsonUtf8Reader.hasNext()) {
                        JsonReader.Options options2 = FontCharacterParser.NAMES;
                        ArrayList arrayList6 = new ArrayList();
                        jsonUtf8Reader.beginObject();
                        double dNextDouble = 0.0d;
                        int i9 = i8;
                        ArrayList arrayList7 = arrayList4;
                        float f6 = f5;
                        char cCharAt = 0;
                        String strNextString7 = null;
                        String strNextString8 = null;
                        while (jsonUtf8Reader.hasNext()) {
                            float f7 = fNextDouble;
                            int iSelectName3 = jsonUtf8Reader.selectName(FontCharacterParser.NAMES);
                            if (iSelectName3 != 0) {
                                int i10 = iNextInt;
                                if (iSelectName3 == 1) {
                                    jsonUtf8Reader.nextDouble();
                                } else if (iSelectName3 == 2) {
                                    dNextDouble = jsonUtf8Reader.nextDouble();
                                } else if (iSelectName3 == 3) {
                                    strNextString8 = jsonUtf8Reader.nextString();
                                } else if (iSelectName3 == 4) {
                                    strNextString7 = jsonUtf8Reader.nextString();
                                } else if (iSelectName3 != 5) {
                                    jsonUtf8Reader.skipName();
                                    jsonUtf8Reader.skipValue();
                                } else {
                                    jsonUtf8Reader.beginObject();
                                    while (jsonUtf8Reader.hasNext()) {
                                        if (jsonUtf8Reader.selectName(FontCharacterParser.DATA_NAMES) != 0) {
                                            jsonUtf8Reader.skipName();
                                            jsonUtf8Reader.skipValue();
                                        } else {
                                            jsonUtf8Reader.beginArray();
                                            while (jsonUtf8Reader.hasNext()) {
                                                arrayList6.add((ShapeGroup) ContentModelParser.parse(jsonUtf8Reader, lottieComposition));
                                            }
                                            jsonUtf8Reader.endArray();
                                        }
                                    }
                                    jsonUtf8Reader.endObject();
                                }
                                fNextDouble = f7;
                                iNextInt = i10;
                            } else {
                                cCharAt = jsonUtf8Reader.nextString().charAt(0);
                                fNextDouble = f7;
                            }
                        }
                        float f8 = fNextDouble;
                        jsonUtf8Reader.endObject();
                        FontCharacter fontCharacter = new FontCharacter();
                        fontCharacter.shapes = arrayList6;
                        fontCharacter.character = cCharAt;
                        fontCharacter.width = dNextDouble;
                        fontCharacter.style = strNextString8;
                        fontCharacter.fontFamily = strNextString7;
                        VarHandle.storeStoreFence();
                        sparseArrayCompat.put(fontCharacter.hashCode(), fontCharacter);
                        i8 = i9;
                        f5 = f6;
                        arrayList4 = arrayList7;
                        fNextDouble = f8;
                    }
                    i2 = i8;
                    arrayList2 = arrayList4;
                    f3 = f5;
                    f = fNextDouble;
                    i = iNextInt;
                    jsonUtf8Reader.endArray();
                    obj2 = null;
                    iNextInt2 = i2;
                    fNextDouble2 = f3;
                    fDpScale = f2;
                    arrayList4 = arrayList2;
                    fNextDouble = f;
                    iNextInt = i;
                    break;
                case 10:
                    jsonUtf8Reader.beginArray();
                    while (jsonUtf8Reader.hasNext()) {
                        jsonUtf8Reader.beginObject();
                        String strNextString9 = null;
                        float fNextDouble5 = 0.0f;
                        float fNextDouble6 = 0.0f;
                        while (jsonUtf8Reader.hasNext()) {
                            int iSelectName4 = jsonUtf8Reader.selectName(MARKER_NAMES);
                            if (iSelectName4 != 0) {
                                f4 = fDpScale;
                                if (iSelectName4 == 1) {
                                    i3 = iNextInt2;
                                    fNextDouble2 = fNextDouble2;
                                    fNextDouble5 = (float) jsonUtf8Reader.nextDouble();
                                } else if (iSelectName4 != 2) {
                                    jsonUtf8Reader.skipName();
                                    jsonUtf8Reader.skipValue();
                                } else {
                                    i3 = iNextInt2;
                                    fNextDouble2 = fNextDouble2;
                                    fNextDouble6 = (float) jsonUtf8Reader.nextDouble();
                                }
                                iNextInt2 = i3;
                            } else {
                                f4 = fDpScale;
                                strNextString9 = jsonUtf8Reader.nextString();
                            }
                            fDpScale = f4;
                        }
                        float f9 = fDpScale;
                        int i11 = iNextInt2;
                        jsonUtf8Reader.endObject();
                        Marker marker = new Marker();
                        marker.name = strNextString9;
                        marker.durationFrames = fNextDouble6;
                        marker.startFrame = fNextDouble5;
                        VarHandle.storeStoreFence();
                        arrayList4.add(marker);
                        iNextInt2 = i11;
                        fDpScale = f9;
                    }
                    f2 = fDpScale;
                    jsonUtf8Reader.endArray();
                    i2 = iNextInt2;
                    arrayList2 = arrayList4;
                    f3 = fNextDouble2;
                    f = fNextDouble;
                    i = iNextInt;
                    obj2 = null;
                    iNextInt2 = i2;
                    fNextDouble2 = f3;
                    fDpScale = f2;
                    arrayList4 = arrayList2;
                    fNextDouble = f;
                    iNextInt = i;
                    break;
                default:
                    jsonUtf8Reader.skipName();
                    jsonUtf8Reader.skipValue();
                    f2 = fDpScale;
                    arrayList2 = arrayList4;
                    f = fNextDouble;
                    i = iNextInt;
                    i2 = iNextInt2;
                    f3 = fNextDouble2;
                    obj2 = null;
                    iNextInt2 = i2;
                    fNextDouble2 = f3;
                    fDpScale = f2;
                    arrayList4 = arrayList2;
                    fNextDouble = f;
                    iNextInt = i;
                    break;
            }
        }
        float f10 = fDpScale;
        ArrayList arrayList8 = arrayList4;
        int i12 = iNextInt;
        int i13 = iNextInt2;
        Rect rect = new Rect(0, 0, (int) (i12 * f10), (int) (i13 * f10));
        float fDpScale2 = Utils.dpScale();
        lottieComposition.bounds = rect;
        lottieComposition.startFrame = fNextDouble2;
        lottieComposition.endFrame = fNextDouble;
        lottieComposition.frameRate = fNextDouble3;
        lottieComposition.layers = arrayList3;
        lottieComposition.layerMap = longSparseArray;
        lottieComposition.precomps = map;
        lottieComposition.images = map2;
        lottieComposition.imagesDpScale = fDpScale2;
        lottieComposition.characters = sparseArrayCompat;
        lottieComposition.fonts = map3;
        lottieComposition.markers = arrayList8;
        lottieComposition.unscaledWidth = i12;
        lottieComposition.unscaledHeight = i13;
        return lottieComposition;
    }
}
