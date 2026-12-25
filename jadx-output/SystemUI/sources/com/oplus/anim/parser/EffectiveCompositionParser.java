package com.oplus.anim.parser;

import android.graphics.Rect;
import androidx.collection.ArraySet;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.oplus.anim.EffectiveAnimationComposition;
import com.oplus.anim.EffectiveImageAsset;
import com.oplus.anim.PerformanceTracker;
import com.oplus.anim.model.Font;
import com.oplus.anim.model.FontCharacter;
import com.oplus.anim.model.Marker;
import com.oplus.anim.model.content.ShapeGroup;
import com.oplus.anim.model.layer.Layer;
import com.oplus.anim.parser.moshi.JsonEncodingException;
import com.oplus.anim.parser.moshi.JsonReader;
import com.oplus.anim.parser.moshi.JsonUtf8Reader;
import com.oplus.anim.utils.Logger;
import com.oplus.anim.utils.Utils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import java.io.EOFException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class EffectiveCompositionParser {
    public static final JsonReader.Options NAMES = JsonReader.Options.of(HangViewsConstants.JSON_ITEM_WHITE, "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static final JsonReader.Options ASSETS_NAMES = JsonReader.Options.of(PictorialAppInfo.ID, "layers", HangViewsConstants.JSON_ITEM_WHITE, "h", HangViewsConstants.JSON_ITEM_PACKAGE, "u");
    public static final JsonReader.Options FONT_NAMES = JsonReader.Options.of("list");
    public static final JsonReader.Options MARKER_NAMES = JsonReader.Options.of("cm", "tm", "dr");

    public static EffectiveAnimationComposition parse(JsonUtf8Reader jsonUtf8Reader) throws NumberFormatException, JsonEncodingException, EOFException {
        HashMap map;
        HashMap map2;
        ArrayList arrayList;
        float f;
        float f2;
        ArrayList arrayList2;
        float f3;
        int i;
        int i2;
        float f4;
        ArrayList arrayList3;
        HashMap map3;
        HashMap map4;
        ArrayList arrayList4;
        HashMap map5;
        float f5;
        int i3;
        float fDpScale = Utils.dpScale();
        LongSparseArray longSparseArray = new LongSparseArray((Object) null);
        ArrayList arrayList5 = new ArrayList();
        HashMap map6 = new HashMap();
        HashMap map7 = new HashMap();
        HashMap map8 = new HashMap();
        ArrayList arrayList6 = new ArrayList();
        SparseArrayCompat sparseArrayCompat = new SparseArrayCompat(0);
        EffectiveAnimationComposition effectiveAnimationComposition = new EffectiveAnimationComposition();
        PerformanceTracker performanceTracker = new PerformanceTracker();
        performanceTracker.enabled = false;
        performanceTracker.frameListeners = new ArraySet(0);
        performanceTracker.layerRenderTimes = new HashMap();
        performanceTracker.floatComparator = new PerformanceTracker.AnonymousClass1();
        VarHandle.storeStoreFence();
        effectiveAnimationComposition.performanceTracker = performanceTracker;
        effectiveAnimationComposition.warnings = new HashSet();
        effectiveAnimationComposition.maskAndMatteCount = 0;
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
                    map = map6;
                    iNextInt = jsonUtf8Reader.nextInt();
                    break;
                case 1:
                    map = map6;
                    iNextInt2 = jsonUtf8Reader.nextInt();
                    break;
                case 2:
                    map = map6;
                    map2 = map8;
                    arrayList = arrayList6;
                    fNextDouble2 = (float) jsonUtf8Reader.nextDouble();
                    arrayList6 = arrayList;
                    map8 = map2;
                    break;
                case 3:
                    f = fDpScale;
                    map = map6;
                    map2 = map8;
                    arrayList = arrayList6;
                    fNextDouble = ((float) jsonUtf8Reader.nextDouble()) - 0.01f;
                    arrayList5 = arrayList5;
                    fDpScale = f;
                    arrayList6 = arrayList;
                    map8 = map2;
                    break;
                case 4:
                    f = fDpScale;
                    map = map6;
                    map2 = map8;
                    arrayList = arrayList6;
                    fNextDouble3 = (float) jsonUtf8Reader.nextDouble();
                    fDpScale = f;
                    arrayList6 = arrayList;
                    map8 = map2;
                    break;
                case 5:
                    f2 = fDpScale;
                    map = map6;
                    map2 = map8;
                    arrayList2 = arrayList6;
                    f3 = fNextDouble;
                    i = iNextInt;
                    i2 = iNextInt2;
                    f4 = fNextDouble2;
                    arrayList3 = arrayList5;
                    String[] strArrSplit = jsonUtf8Reader.nextString().split("\\.");
                    int i4 = Integer.parseInt(strArrSplit[0]);
                    int i5 = Integer.parseInt(strArrSplit[1]);
                    int i6 = Integer.parseInt(strArrSplit[2]);
                    if (i4 < 4 || (i4 <= 4 && (i5 < 4 || (i5 <= 4 && i6 < 0)))) {
                        effectiveAnimationComposition.addWarning("EffectiveAnimation only supports bodymovin >= 4.4.0");
                    }
                    arrayList5 = arrayList3;
                    iNextInt2 = i2;
                    fNextDouble2 = f4;
                    fDpScale = f2;
                    arrayList6 = arrayList2;
                    fNextDouble = f3;
                    iNextInt = i;
                    map8 = map2;
                    break;
                case 6:
                    f2 = fDpScale;
                    ArrayList arrayList7 = arrayList5;
                    map = map6;
                    map2 = map8;
                    arrayList2 = arrayList6;
                    f3 = fNextDouble;
                    i = iNextInt;
                    i2 = iNextInt2;
                    f4 = fNextDouble2;
                    jsonUtf8Reader.beginArray();
                    int i7 = 0;
                    while (jsonUtf8Reader.hasNext()) {
                        Layer layer = LayerParser.parse(jsonUtf8Reader, effectiveAnimationComposition);
                        if (layer.getLayerType() == Layer.LayerType.IMAGE) {
                            i7++;
                        }
                        ArrayList arrayList8 = arrayList7;
                        arrayList8.add(layer);
                        longSparseArray.put(layer.getId(), layer);
                        if (i7 > 4) {
                            Logger.warning("You have " + i7 + " images. EffectiveAnimation should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                        arrayList7 = arrayList8;
                    }
                    arrayList3 = arrayList7;
                    jsonUtf8Reader.endArray();
                    arrayList5 = arrayList3;
                    iNextInt2 = i2;
                    fNextDouble2 = f4;
                    fDpScale = f2;
                    arrayList6 = arrayList2;
                    fNextDouble = f3;
                    iNextInt = i;
                    map8 = map2;
                    break;
                case 7:
                    f2 = fDpScale;
                    arrayList2 = arrayList6;
                    f3 = fNextDouble;
                    i = iNextInt;
                    i2 = iNextInt2;
                    f4 = fNextDouble2;
                    jsonUtf8Reader.beginArray();
                    while (jsonUtf8Reader.hasNext()) {
                        ArrayList arrayList9 = new ArrayList();
                        LongSparseArray longSparseArray2 = new LongSparseArray((Object) null);
                        jsonUtf8Reader.beginObject();
                        String strNextString = null;
                        String strNextString2 = null;
                        String strNextString3 = null;
                        int iNextInt3 = 0;
                        int iNextInt4 = 0;
                        while (jsonUtf8Reader.hasNext()) {
                            int iSelectName = jsonUtf8Reader.selectName(ASSETS_NAMES);
                            if (iSelectName != 0) {
                                map4 = map8;
                                if (iSelectName == 1) {
                                    jsonUtf8Reader.beginArray();
                                    while (jsonUtf8Reader.hasNext()) {
                                        Layer layer2 = LayerParser.parse(jsonUtf8Reader, effectiveAnimationComposition);
                                        longSparseArray2.put(layer2.getId(), layer2);
                                        arrayList9.add(layer2);
                                        arrayList5 = arrayList5;
                                        map6 = map6;
                                    }
                                    arrayList4 = arrayList5;
                                    map5 = map6;
                                    jsonUtf8Reader.endArray();
                                } else if (iSelectName == 2) {
                                    iNextInt3 = jsonUtf8Reader.nextInt();
                                } else if (iSelectName == 3) {
                                    iNextInt4 = jsonUtf8Reader.nextInt();
                                } else if (iSelectName == 4) {
                                    strNextString = jsonUtf8Reader.nextString();
                                } else if (iSelectName != 5) {
                                    jsonUtf8Reader.skipName();
                                    jsonUtf8Reader.skipValue();
                                    arrayList4 = arrayList5;
                                    map5 = map6;
                                } else {
                                    strNextString3 = jsonUtf8Reader.nextString();
                                }
                                arrayList5 = arrayList4;
                                map8 = map4;
                                map6 = map5;
                            } else {
                                map4 = map8;
                                strNextString2 = jsonUtf8Reader.nextString();
                            }
                            map8 = map4;
                        }
                        ArrayList arrayList10 = arrayList5;
                        HashMap map9 = map6;
                        HashMap map10 = map8;
                        jsonUtf8Reader.endObject();
                        if (strNextString != null) {
                            EffectiveImageAsset effectiveImageAsset = new EffectiveImageAsset();
                            effectiveImageAsset.width = iNextInt3;
                            effectiveImageAsset.height = iNextInt4;
                            effectiveImageAsset.id = strNextString2;
                            effectiveImageAsset.fileName = strNextString;
                            effectiveImageAsset.dirName = strNextString3;
                            VarHandle.storeStoreFence();
                            map7.put(effectiveImageAsset.getId(), effectiveImageAsset);
                            map3 = map9;
                        } else {
                            map3 = map9;
                            map3.put(strNextString2, arrayList9);
                        }
                        map6 = map3;
                        arrayList5 = arrayList10;
                        map8 = map10;
                    }
                    map = map6;
                    map2 = map8;
                    jsonUtf8Reader.endArray();
                    arrayList3 = arrayList5;
                    arrayList5 = arrayList3;
                    iNextInt2 = i2;
                    fNextDouble2 = f4;
                    fDpScale = f2;
                    arrayList6 = arrayList2;
                    fNextDouble = f3;
                    iNextInt = i;
                    map8 = map2;
                    break;
                case 8:
                    f2 = fDpScale;
                    arrayList2 = arrayList6;
                    f3 = fNextDouble;
                    i = iNextInt;
                    i2 = iNextInt2;
                    f4 = fNextDouble2;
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
                                map8.put(font.getName(), font);
                            }
                            jsonUtf8Reader.endArray();
                        }
                    }
                    jsonUtf8Reader.endObject();
                    map = map6;
                    map2 = map8;
                    arrayList3 = arrayList5;
                    arrayList5 = arrayList3;
                    iNextInt2 = i2;
                    fNextDouble2 = f4;
                    fDpScale = f2;
                    arrayList6 = arrayList2;
                    fNextDouble = f3;
                    iNextInt = i;
                    map8 = map2;
                    break;
                case 9:
                    f2 = fDpScale;
                    int i8 = iNextInt2;
                    float f6 = fNextDouble2;
                    jsonUtf8Reader.beginArray();
                    while (jsonUtf8Reader.hasNext()) {
                        JsonReader.Options options2 = FontCharacterParser.NAMES;
                        ArrayList arrayList11 = new ArrayList();
                        jsonUtf8Reader.beginObject();
                        double dNextDouble = 0.0d;
                        int i9 = i8;
                        ArrayList arrayList12 = arrayList6;
                        float f7 = f6;
                        char cCharAt = 0;
                        String strNextString7 = null;
                        String strNextString8 = null;
                        while (jsonUtf8Reader.hasNext()) {
                            float f8 = fNextDouble;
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
                                                arrayList11.add((ShapeGroup) ContentModelParser.parse(jsonUtf8Reader, effectiveAnimationComposition));
                                            }
                                            jsonUtf8Reader.endArray();
                                        }
                                    }
                                    jsonUtf8Reader.endObject();
                                }
                                fNextDouble = f8;
                                iNextInt = i10;
                            } else {
                                cCharAt = jsonUtf8Reader.nextString().charAt(0);
                                fNextDouble = f8;
                            }
                        }
                        float f9 = fNextDouble;
                        jsonUtf8Reader.endObject();
                        FontCharacter fontCharacter = new FontCharacter();
                        fontCharacter.shapes = arrayList11;
                        fontCharacter.character = cCharAt;
                        fontCharacter.width = dNextDouble;
                        fontCharacter.style = strNextString8;
                        fontCharacter.fontFamily = strNextString7;
                        VarHandle.storeStoreFence();
                        sparseArrayCompat.put(fontCharacter.hashCode(), fontCharacter);
                        i8 = i9;
                        f6 = f7;
                        arrayList6 = arrayList12;
                        fNextDouble = f9;
                    }
                    i2 = i8;
                    arrayList2 = arrayList6;
                    f4 = f6;
                    f3 = fNextDouble;
                    i = iNextInt;
                    jsonUtf8Reader.endArray();
                    map = map6;
                    map2 = map8;
                    arrayList3 = arrayList5;
                    arrayList5 = arrayList3;
                    iNextInt2 = i2;
                    fNextDouble2 = f4;
                    fDpScale = f2;
                    arrayList6 = arrayList2;
                    fNextDouble = f3;
                    iNextInt = i;
                    map8 = map2;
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
                                f5 = fDpScale;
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
                                f5 = fDpScale;
                                strNextString9 = jsonUtf8Reader.nextString();
                            }
                            fDpScale = f5;
                        }
                        float f10 = fDpScale;
                        int i11 = iNextInt2;
                        jsonUtf8Reader.endObject();
                        Marker marker = new Marker();
                        marker.name = strNextString9;
                        marker.durationFrames = fNextDouble6;
                        marker.startFrame = fNextDouble5;
                        VarHandle.storeStoreFence();
                        arrayList6.add(marker);
                        iNextInt2 = i11;
                        fDpScale = f10;
                    }
                    f2 = fDpScale;
                    jsonUtf8Reader.endArray();
                    i2 = iNextInt2;
                    map = map6;
                    map2 = map8;
                    arrayList2 = arrayList6;
                    f4 = fNextDouble2;
                    f3 = fNextDouble;
                    i = iNextInt;
                    arrayList3 = arrayList5;
                    arrayList5 = arrayList3;
                    iNextInt2 = i2;
                    fNextDouble2 = f4;
                    fDpScale = f2;
                    arrayList6 = arrayList2;
                    fNextDouble = f3;
                    iNextInt = i;
                    map8 = map2;
                    break;
                default:
                    jsonUtf8Reader.skipName();
                    jsonUtf8Reader.skipValue();
                    f2 = fDpScale;
                    map = map6;
                    map2 = map8;
                    arrayList2 = arrayList6;
                    f3 = fNextDouble;
                    i = iNextInt;
                    i2 = iNextInt2;
                    f4 = fNextDouble2;
                    arrayList3 = arrayList5;
                    arrayList5 = arrayList3;
                    iNextInt2 = i2;
                    fNextDouble2 = f4;
                    fDpScale = f2;
                    arrayList6 = arrayList2;
                    fNextDouble = f3;
                    iNextInt = i;
                    map8 = map2;
                    break;
            }
            map6 = map;
        }
        float f11 = fDpScale;
        effectiveAnimationComposition.bounds = new Rect(0, 0, (int) (iNextInt * f11), (int) (iNextInt2 * f11));
        effectiveAnimationComposition.startFrame = fNextDouble2;
        effectiveAnimationComposition.endFrame = fNextDouble;
        effectiveAnimationComposition.frameRate = fNextDouble3;
        effectiveAnimationComposition.layers = arrayList5;
        effectiveAnimationComposition.layerMap = longSparseArray;
        effectiveAnimationComposition.precomps = map6;
        effectiveAnimationComposition.images = map7;
        effectiveAnimationComposition.characters = sparseArrayCompat;
        effectiveAnimationComposition.fonts = map8;
        effectiveAnimationComposition.markers = arrayList6;
        return effectiveAnimationComposition;
    }
}
