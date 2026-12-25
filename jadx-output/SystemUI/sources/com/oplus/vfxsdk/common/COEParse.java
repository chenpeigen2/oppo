package com.oplus.vfxsdk.common;

import android.os.Trace;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.window.reflection.WindowExtensionsConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import com.oplus.systemui.qs.slider.detail.data.EarphoneController;
import com.oplus.vfxsdk.common.perf.FileStat;
import com.oplus.vfxsdk.common.perf.StatUtil;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes4.dex */
public final class COEParse {
    public static final Companion Companion = new Companion();
    private static final Map<String, String> builtinAnimLineMap = MapsKt__MapsKt.mapOf(TuplesKt.to("_translate_", "builtin_translate"), TuplesKt.to("_scale_", "builtin_scale"), TuplesKt.to("_layout_", "builtin_layout"), TuplesKt.to("_rotate_", "builtin_rotate"));
    private final String TAG = "COEParse";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Map<String, String> getBuiltinAnimLineMap() {
            return COEParse.builtinAnimLineMap;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UniformType.values().length];
            try {
                UniformType uniformType = UniformType.Vec2;
                iArr[4] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                UniformType uniformType2 = UniformType.Vec2;
                iArr[5] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                UniformType uniformType3 = UniformType.Vec2;
                iArr[6] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                UniformType uniformType4 = UniformType.Vec2;
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                UniformType uniformType5 = UniformType.Vec2;
                iArr[0] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                UniformType uniformType6 = UniformType.Vec2;
                iArr[1] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                UniformType uniformType7 = UniformType.Vec2;
                iArr[2] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                UniformType uniformType8 = UniformType.Vec2;
                iArr[9] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                UniformType uniformType9 = UniformType.Vec2;
                iArr[10] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final int getId(JSONObject jSONObject) {
        try {
            return jSONObject.optInt(PictorialAppInfo.ID);
        } catch (Error unused) {
            return 0;
        }
    }

    private final boolean parseAnimKey(JSONObject jSONObject, String str, ArrayList<AnimKey> arrayList) throws JSONException {
        if (jSONObject.optJSONArray(str) == null) {
            return false;
        }
        int length = jSONObject.getJSONArray(str).length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = jSONObject.getJSONArray(str).getJSONObject(i);
            float fOptDouble = (float) jSONObject2.optDouble("time");
            float fOptDouble2 = (float) jSONObject2.optDouble("value");
            String strOptString = jSONObject2.optString("type");
            String strOptString2 = jSONObject2.optString("expr", null);
            String strOptString3 = jSONObject2.optString("ipol", "bezier");
            float[] floatArray = parseFloatArray(jSONObject2, "bezier", COEParseKt.getDefaultBezier());
            float[] floatArray2 = parseFloatArray(jSONObject2, "spring", COEParseKt.getDefaultSpring());
            COEParseKt.correctBezier(floatArray);
            strOptString.getClass();
            strOptString3.getClass();
            arrayList.add(new AnimKey(fOptDouble, fOptDouble2, strOptString, fOptDouble2, strOptString3, floatArray, floatArray2, strOptString2, null, 256, null));
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x029a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.HashMap<java.lang.String, com.oplus.vfxsdk.common.AnimatorValue> parseAnimator(org.json.JSONArray r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.vfxsdk.common.COEParse.parseAnimator(org.json.JSONArray):java.util.HashMap");
    }

    private final Effect[] parseEffects(JSONArray jSONArray, boolean z, HashMap<String, Object> map) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return new Effect[0];
        }
        int length = jSONArray.length();
        Effect[] effectArr = new Effect[length];
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String strOptString = jSONObject.optString("cs");
            int iOptInt = jSONObject.optInt("value");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("uniforms");
            HashMap map2 = new HashMap();
            if (jSONArrayOptJSONArray != null) {
                int length2 = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                    jSONObject2.getClass();
                    Pair<String, Uniform> uniform = parseUniform(jSONObject2, z, map);
                    map2.put((String) uniform.component1(), (Uniform) uniform.component2());
                }
            }
            effectArr[i] = new Effect(iOptInt, strOptString, map2);
        }
        return effectArr;
    }

    private final HashMap<String, String[]> parseExprRecord(JSONObject jSONObject) throws JSONException {
        Pair pair;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("exprRecord");
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator it = intRangeUntil.iterator();
        while (it.hasNext()) {
            JSONArray jSONArray = jSONArrayOptJSONArray.getJSONArray(((IntIterator) it).nextInt());
            if (jSONArray.length() >= 2) {
                ArrayList arrayList2 = new ArrayList();
                int length = jSONArray.length();
                for (int i = 1; i < length; i++) {
                    arrayList2.add(jSONArray.get(i).toString());
                }
                pair = TuplesKt.to(jSONArray.getString(0), arrayList2.toArray(new String[0]));
            } else {
                pair = null;
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return (HashMap) MapsKt__MapsKt.toMutableMap(MapsKt__MapsKt.toMap(arrayList));
    }

    private final float[] parseFloatArray(JSONObject jSONObject, String str, float[] fArr) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return fArr;
        }
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf((float) jSONArrayOptJSONArray.getDouble(((IntIterator) it).nextInt())));
        }
        return CollectionsKt___CollectionsKt.toFloatArray(arrayList);
    }

    private final Layer parseLayer(JSONObject jSONObject, boolean z, HashMap<String, Object> map, int i) throws JSONException {
        HashMap<String, PassParams[]> params;
        boolean zOptBoolean = jSONObject.optBoolean("enableBlend", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("enable", true);
        int iOptInt = jSONObject.optInt("blendSfactor");
        int iOptInt2 = jSONObject.optInt("blendDfactor");
        boolean zOptBoolean3 = jSONObject.optBoolean("enableBlendA", false);
        int iOptInt3 = zOptBoolean3 ? jSONObject.optInt("blendSfactorA") : iOptInt;
        int iOptInt4 = zOptBoolean3 ? jSONObject.optInt("blendDfactorA") : iOptInt2;
        String strOptString = jSONObject.optString(PictorialAppInfo.ID, "");
        String strOptString2 = jSONObject.optString("type", "Node");
        String strOptString3 = jSONObject.optString(EarphoneController.COLUMN_NAME, "");
        int iOptInt5 = jSONObject.optInt("order", i);
        TransformData transform = parseTransform(jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("postProcessor");
        PostProcessorData[] postProcessor = jSONArrayOptJSONArray != null ? parsePostProcessor(jSONArrayOptJSONArray) : null;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("render");
        RendPass[] renders = jSONArrayOptJSONArray2 != null ? parseRenders(jSONArrayOptJSONArray2, z, map) : null;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
        if (jSONObjectOptJSONObject != null) {
            renders.getClass();
            params = parseParams(jSONObjectOptJSONObject, renders);
        } else {
            params = null;
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("animators");
        HashMap<String, AnimatorValue> animator = jSONArrayOptJSONArray3 != null ? parseAnimator(jSONArrayOptJSONArray3) : null;
        strOptString.getClass();
        strOptString3.getClass();
        strOptString2.getClass();
        renders.getClass();
        return new Layer(strOptString, strOptString3, strOptString2, transform, postProcessor, renders, params, animator, zOptBoolean, zOptBoolean2, iOptInt, iOptInt2, iOptInt3, iOptInt4, iOptInt5);
    }

    public static /* synthetic */ Layer parseLayer$default(COEParse cOEParse, JSONObject jSONObject, boolean z, HashMap map, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return cOEParse.parseLayer(jSONObject, z, map, i);
    }

    private final HashMap<String, PassParams[]> parseParams(JSONObject jSONObject, RendPass[] rendPassArr) throws JSONException {
        Iterator<String> itKeys;
        String str;
        String str2;
        UniformValue uniformValue;
        JSONObject jSONObject2 = jSONObject;
        String str3 = "bezier";
        HashMap map = jSONObject2 != null ? new HashMap() : null;
        if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArray = jSONObject2.getJSONArray(next);
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                int i = 0;
                while (i < length) {
                    ArrayList arrayList2 = new ArrayList();
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    Iterator<String> itKeys2 = jSONObject3.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        try {
                            Uniform uniform = rendPassArr[i].getUniforms().get(next2);
                            UniformType type = uniform != null ? uniform.getType() : null;
                            JSONObject jSONObject4 = jSONObject3.getJSONObject(next2);
                            int iOptInt = jSONObject4.optInt("delay");
                            long jOptLong = jSONObject4.optLong("duration");
                            String strOptString = jSONObject4.optString("ipol", str3);
                            float[] floatArray = parseFloatArray(jSONObject4, str3, COEParseKt.getDefaultBezier());
                            COEParseKt.correctBezier(floatArray);
                            str = str3;
                            try {
                                float[] floatArray2 = parseFloatArray(jSONObject4, "spring", COEParseKt.getDefaultSpring());
                                Object[] uniformValue2 = parseUniformValue(type, jSONObject4);
                                if (!(uniformValue2.length == 0) && type != null) {
                                    next2.getClass();
                                    strOptString.getClass();
                                    try {
                                        uniformValue = new UniformValue(next2, type, uniformValue2, iOptInt, jOptLong, strOptString, floatArray, floatArray2);
                                        str2 = next2;
                                    } catch (JSONException e) {
                                        e = e;
                                        str2 = next2;
                                    } catch (Exception e2) {
                                        e = e2;
                                        str2 = next2;
                                    }
                                    try {
                                        arrayList2.add(uniformValue);
                                    } catch (JSONException e3) {
                                        e = e3;
                                        e.printStackTrace();
                                        Log.e(Utils.TAG, this.TAG + "=>Error parsing JSON for uniform " + str2, e);
                                        str3 = str;
                                    } catch (Exception e4) {
                                        e = e4;
                                        e.printStackTrace();
                                        Log.e(Utils.TAG, this.TAG + "=>Error processing uniform " + str2, e);
                                        str3 = str;
                                    }
                                }
                            } catch (JSONException e5) {
                                e = e5;
                                str2 = next2;
                                e.printStackTrace();
                                Log.e(Utils.TAG, this.TAG + "=>Error parsing JSON for uniform " + str2, e);
                                str3 = str;
                            } catch (Exception e6) {
                                e = e6;
                                str2 = next2;
                                e.printStackTrace();
                                Log.e(Utils.TAG, this.TAG + "=>Error processing uniform " + str2, e);
                                str3 = str;
                            }
                        } catch (JSONException e7) {
                            e = e7;
                            str = str3;
                        } catch (Exception e8) {
                            e = e8;
                            str = str3;
                        }
                        str3 = str;
                    }
                    arrayList.add(new PassParams((UniformValue[]) arrayList2.toArray(new UniformValue[0])));
                    i++;
                    str3 = str3;
                }
                String str4 = str3;
                if (map != null) {
                    next.getClass();
                    map.put(next, arrayList.toArray(new PassParams[0]));
                }
                jSONObject2 = jSONObject;
                str3 = str4;
            }
        }
        return map;
    }

    private final PostProcessorData[] parsePostProcessor(JSONArray jSONArray) throws JSONException {
        if (jSONArray.length() == 0) {
            return null;
        }
        int length = jSONArray.length();
        PostProcessorData[] postProcessorDataArr = new PostProcessorData[length];
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String strOptString = jSONObject.optString(PictorialAppInfo.ID);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("properties");
            HashMap map = new HashMap();
            if (jSONArrayOptJSONArray != null) {
                int length2 = jSONArrayOptJSONArray.length();
                Unit[] unitArr = new Unit[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                    jSONObject2.getClass();
                    Pair uniform$default = parseUniform$default(this, jSONObject2, false, null, 4, null);
                    map.put((String) uniform$default.component1(), (Uniform) uniform$default.component2());
                    unitArr[i2] = Unit.INSTANCE;
                }
            }
            strOptString.getClass();
            postProcessorDataArr[i] = new PostProcessorData(strOptString, map);
        }
        return postProcessorDataArr;
    }

    private final RendPass parseRender(JSONObject jSONObject, boolean z, HashMap<String, Object> map, int i) throws JSONException {
        String str;
        String str2;
        int i2;
        String str3;
        StatusAnim[] statusAnimArr;
        String strOptString = jSONObject.optString("vs");
        String strOptString2 = jSONObject.optString("fs");
        String strOptString3 = jSONObject.optString("cs");
        int iOptInt = jSONObject.optInt("order", i);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("uniforms");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("status");
        Effect[] effects = parseEffects(jSONObject.optJSONArray("effects"), z, map);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONArrayOptJSONArray2 != null) {
            int length = jSONArrayOptJSONArray2.length();
            statusAnimArr = new StatusAnim[length];
            int i3 = 0;
            while (i3 < length) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i3);
                String strOptString4 = jSONObject2.optString(EarphoneController.COLUMN_NAME);
                JSONArray jSONArray = jSONArrayOptJSONArray2;
                JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("anims");
                int length2 = jSONArrayOptJSONArray3.length();
                String str4 = strOptString;
                Anim[] animArr = new Anim[length2];
                String str5 = strOptString2;
                int i4 = 0;
                while (i4 < length2) {
                    int i5 = iOptInt;
                    JSONObject jSONObject3 = jSONArrayOptJSONArray3.getJSONObject(i4);
                    JSONArray jSONArray2 = jSONArrayOptJSONArray3;
                    String strOptString5 = jSONObject3.optString("uniformName");
                    String strOptString6 = jSONObject3.optString("type");
                    JSONArray jSONArrayOptJSONArray4 = jSONObject3.optJSONArray("beizer");
                    int i6 = i4;
                    Object objOpt = jSONObject3.opt("value");
                    long jOptLong = jSONObject3.optLong("duration");
                    int length3 = jSONArrayOptJSONArray4.length();
                    Float[] fArr = new Float[length3];
                    int i7 = 0;
                    while (i7 < length3) {
                        fArr[i7] = Float.valueOf((float) jSONArrayOptJSONArray4.getDouble(i7));
                        i7++;
                        strOptString3 = strOptString3;
                        length = length;
                    }
                    strOptString5.getClass();
                    strOptString6.getClass();
                    objOpt.getClass();
                    animArr[i6] = new Anim(strOptString5, strOptString6, fArr, objOpt, jOptLong);
                    i4 = i6 + 1;
                    iOptInt = i5;
                    jSONArrayOptJSONArray3 = jSONArray2;
                }
                strOptString4.getClass();
                statusAnimArr[i3] = new StatusAnim(strOptString4, animArr);
                i3++;
                jSONArrayOptJSONArray2 = jSONArray;
                strOptString = str4;
                strOptString2 = str5;
            }
            str = strOptString;
            str2 = strOptString2;
            i2 = iOptInt;
            str3 = strOptString3;
        } else {
            str = strOptString;
            str2 = strOptString2;
            i2 = iOptInt;
            str3 = strOptString3;
            statusAnimArr = null;
        }
        StatusAnim[] statusAnimArr2 = statusAnimArr;
        if (jSONArrayOptJSONArray != null) {
            int length4 = jSONArrayOptJSONArray.length();
            for (int i8 = 0; i8 < length4; i8++) {
                JSONObject jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i8);
                jSONObject4.getClass();
                Pair<String, Uniform> uniform = parseUniform(jSONObject4, z, map);
                linkedHashMap.put((String) uniform.component1(), (Uniform) uniform.component2());
            }
        }
        str.getClass();
        str2.getClass();
        return new RendPass(str, str2, i2, linkedHashMap, statusAnimArr2, str3, effects);
    }

    public static /* synthetic */ RendPass parseRender$default(COEParse cOEParse, JSONObject jSONObject, boolean z, HashMap map, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return cOEParse.parseRender(jSONObject, z, map, i);
    }

    private final RendPass[] parseRenders(JSONArray jSONArray, boolean z, HashMap<String, Object> map) throws JSONException {
        int length = jSONArray.length();
        RendPass[] rendPassArr = new RendPass[length];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            jSONObject.getClass();
            rendPassArr[i] = parseRender(jSONObject, z, map, i2);
            i++;
            i2++;
        }
        return rendPassArr;
    }

    private final TransformData parseTransform(JSONObject jSONObject) {
        Float[] fArr;
        String[] strArr;
        Float[] fArr2;
        Float[] fArr3;
        Float[] fArr4;
        Float[] fArr5;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(WindowExtensionsConstants.LAYOUT_PACKAGE);
        if (jSONArrayOptJSONArray != null) {
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(Float.valueOf((float) jSONArrayOptJSONArray.getDouble(((IntIterator) it).nextInt())));
            }
            fArr = (Float[]) arrayList.toArray(new Float[0]);
        } else {
            fArr = null;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("layout_expr");
        if (jSONArrayOptJSONArray2 != null) {
            IntRange intRangeUntil2 = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray2.length());
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil2, 10));
            Iterator it2 = intRangeUntil2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(jSONArrayOptJSONArray2.optString(((IntIterator) it2).nextInt()));
            }
            strArr = (String[]) arrayList2.toArray(new String[0]);
        } else {
            strArr = null;
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray(SurfaceAnimValueHolder.PROPERTY_SCALE);
        if (jSONArrayOptJSONArray3 != null) {
            IntRange intRangeUntil3 = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray3.length());
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil3, 10));
            Iterator it3 = intRangeUntil3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(Float.valueOf((float) jSONArrayOptJSONArray3.getDouble(((IntIterator) it3).nextInt())));
            }
            fArr2 = (Float[]) arrayList3.toArray(new Float[0]);
        } else {
            fArr2 = null;
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("rotate");
        if (jSONArrayOptJSONArray4 != null) {
            IntRange intRangeUntil4 = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray4.length());
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil4, 10));
            Iterator it4 = intRangeUntil4.iterator();
            while (it4.hasNext()) {
                arrayList4.add(Float.valueOf((float) jSONArrayOptJSONArray4.getDouble(((IntIterator) it4).nextInt())));
            }
            fArr3 = (Float[]) arrayList4.toArray(new Float[0]);
        } else {
            fArr3 = null;
        }
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("margin");
        if (jSONArrayOptJSONArray5 != null) {
            IntRange intRangeUntil5 = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray5.length());
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil5, 10));
            Iterator it5 = intRangeUntil5.iterator();
            while (it5.hasNext()) {
                arrayList5.add(Float.valueOf((float) jSONArrayOptJSONArray5.getDouble(((IntIterator) it5).nextInt())));
            }
            fArr4 = (Float[]) arrayList5.toArray(new Float[0]);
        } else {
            fArr4 = null;
        }
        JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray("padding");
        if (jSONArrayOptJSONArray6 != null) {
            IntRange intRangeUntil6 = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray6.length());
            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil6, 10));
            Iterator it6 = intRangeUntil6.iterator();
            while (it6.hasNext()) {
                arrayList6.add(Float.valueOf((float) jSONArrayOptJSONArray6.getDouble(((IntIterator) it6).nextInt())));
            }
            fArr5 = (Float[]) arrayList6.toArray(new Float[0]);
        } else {
            fArr5 = null;
        }
        String strOptString = jSONObject.optString("positionType", null);
        String strOptString2 = jSONObject.optString("valign", null);
        String strOptString3 = jSONObject.optString("halign", null);
        if (fArr == null || fArr2 == null || fArr3 == null) {
            return null;
        }
        return new TransformData(fArr, strArr, fArr2, fArr3, fArr4, fArr5, strOptString, strOptString2, strOptString3);
    }

    private final Pair<String, Uniform> parseUniform(JSONObject jSONObject, boolean z, HashMap<String, Object> map) {
        float f;
        Object objValueOf;
        float f2;
        Float fValueOf = Float.valueOf(0.0f);
        int id = getId(jSONObject);
        String strOptString = jSONObject.optString("uniformName");
        UniformType uniformType = parseUniformType(jSONObject);
        int iOptInt = jSONObject.optInt(HangViewsConstants.JSON_ITEM_WHITE);
        if (iOptInt == 0) {
            iOptInt = jSONObject.optInt("width");
        }
        int iOptInt2 = jSONObject.optInt("h");
        if (iOptInt2 == 0) {
            iOptInt2 = jSONObject.optInt("height");
        }
        float fOptDouble = (float) jSONObject.optDouble(SurfaceAnimValueHolder.PROPERTY_X);
        float fOptDouble2 = (float) jSONObject.optDouble(SurfaceAnimValueHolder.PROPERTY_Y);
        float fOptDouble3 = (float) jSONObject.optDouble("z");
        float fOptDouble4 = (float) jSONObject.optDouble(HangViewsConstants.JSON_ITEM_WHITE);
        int iOptInt3 = jSONObject.optInt("format", 0);
        boolean zOptBoolean = jSONObject.optBoolean("flip", true);
        int iOptInt4 = jSONObject.optInt("wrapMode", 10497);
        String strOptString2 = jSONObject.optString("mediaType");
        int iOptInt5 = jSONObject.optInt("colorMode", 32856);
        int iOrdinal = uniformType.ordinal();
        if (iOrdinal != 3) {
            if (iOrdinal == 4) {
                objValueOf = Integer.valueOf(jSONObject.optInt("value", 0));
            } else if (iOrdinal != 9) {
                objValueOf = iOrdinal != 10 ? Float.valueOf((float) jSONObject.optDouble("value")) : parseFloatArray(jSONObject, "value", ArraysKt___ArraysKt.toFloatArray(new Float[]{fValueOf, fValueOf, fValueOf, fValueOf}));
            } else if (z) {
                String strOptString3 = jSONObject.optString("value");
                objValueOf = (strOptString3 == null || !StringsKt__StringsJVMKt.startsWith(strOptString3, "url://id/", false) || map == null) ? null : map.get(strOptString3.substring(9));
            } else {
                objValueOf = jSONObject.optString("value");
            }
            f2 = fOptDouble2;
            f = fOptDouble4;
        } else {
            fOptDouble = (float) jSONObject.optDouble(SurfaceAnimValueHolder.PROPERTY_X);
            float fOptDouble5 = (float) jSONObject.optDouble(SurfaceAnimValueHolder.PROPERTY_Y);
            fOptDouble3 = (float) jSONObject.optDouble("z");
            float fOptDouble6 = (float) jSONObject.optDouble(HangViewsConstants.JSON_ITEM_WHITE);
            f = fOptDouble6;
            objValueOf = new Float[]{Float.valueOf(fOptDouble), Float.valueOf(fOptDouble5), Float.valueOf(fOptDouble3), Float.valueOf(fOptDouble6)};
            f2 = fOptDouble5;
        }
        if (uniformType == UniformType.FBO) {
            if (iOptInt == 0) {
                iOptInt = 100;
            }
            if (iOptInt2 == 0) {
                iOptInt2 = 100;
            }
        }
        strOptString.getClass();
        Integer numValueOf = Integer.valueOf(iOptInt4);
        strOptString2.getClass();
        return new Pair<>(strOptString, new Uniform(id, strOptString, uniformType, objValueOf, fOptDouble, f2, fOptDouble3, f, iOptInt, iOptInt2, iOptInt3, zOptBoolean, numValueOf, strOptString2, null, Integer.valueOf(iOptInt5), FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Pair parseUniform$default(COEParse cOEParse, JSONObject jSONObject, boolean z, HashMap map, int i, Object obj) {
        if ((i & 4) != 0) {
            map = null;
        }
        return cOEParse.parseUniform(jSONObject, z, map);
    }

    private final UniformType parseUniformType(JSONObject jSONObject) {
        UniformType uniformType;
        String lowerCase = jSONObject.optString("type").toLowerCase(Locale.ROOT);
        UniformType[] uniformTypeArrValues = UniformType.values();
        int length = uniformTypeArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                uniformType = null;
                break;
            }
            uniformType = uniformTypeArrValues[i];
            if (Intrinsics.areEqual(uniformType.name().toLowerCase(Locale.ROOT), lowerCase)) {
                break;
            }
            i++;
        }
        return uniformType == null ? UniformType.Float : uniformType;
    }

    private final Object[] parseUniformValue(UniformType uniformType, JSONObject jSONObject) throws JSONException {
        switch (uniformType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[uniformType.ordinal()]) {
            case 1:
                return new Object[]{Integer.valueOf(jSONObject.getInt("value"))};
            case 2:
            case 3:
                return new Object[]{Float.valueOf((float) jSONObject.getDouble("value"))};
            case 4:
                JSONArray jSONArray = jSONObject.getJSONArray("value");
                return new Object[]{Float.valueOf((float) jSONArray.getDouble(0)), Float.valueOf((float) jSONArray.getDouble(1)), Float.valueOf((float) jSONArray.getDouble(2)), Float.valueOf((float) jSONArray.getDouble(3))};
            case 5:
                JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                return new Object[]{Float.valueOf((float) jSONArray2.getDouble(0)), Float.valueOf((float) jSONArray2.getDouble(1))};
            case 6:
                JSONArray jSONArray3 = jSONObject.getJSONArray("value");
                return new Object[]{Float.valueOf((float) jSONArray3.getDouble(0)), Float.valueOf((float) jSONArray3.getDouble(1)), Float.valueOf((float) jSONArray3.getDouble(2))};
            case 7:
                JSONArray jSONArray4 = jSONObject.getJSONArray("value");
                return new Object[]{Float.valueOf((float) jSONArray4.getDouble(0)), Float.valueOf((float) jSONArray4.getDouble(1)), Float.valueOf((float) jSONArray4.getDouble(2)), Float.valueOf((float) jSONArray4.getDouble(3))};
            default:
                return new Object[0];
        }
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final COEData parse(byte[] bArr, boolean z) throws JSONException {
        HashMap<String, AnimatorValue> animator;
        int length;
        int i;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject;
        JSONArray jSONArray3;
        String str;
        Layer layer;
        Trace.beginSection("parseProtocl");
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, Object> map = new HashMap<>();
        String str2 = "";
        if (z) {
            ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bArr));
            while (true) {
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        break;
                    }
                    if (!nextEntry.isDirectory()) {
                        String name = nextEntry.getName();
                        if ("data".equals(name)) {
                            StringBuilder sb = new StringBuilder();
                            byte[] bArr2 = new byte[20480];
                            while (true) {
                                int i2 = zipInputStream.read(bArr2);
                                if (i2 <= 0) {
                                    break;
                                }
                                sb.append(new String(bArr2, 0, i2, StandardCharsets.UTF_8));
                            }
                            str2 = StringsKt__StringsJVMKt.decodeToString(Base64.decode(sb.toString().substring(2), 0));
                        } else if (((int) nextEntry.getSize()) != 0) {
                            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((int) nextEntry.getSize());
                            Channels.newChannel(zipInputStream).read(byteBufferAllocateDirect);
                            name.getClass();
                            byteBufferAllocateDirect.getClass();
                            map.put(name, byteBufferAllocateDirect);
                        }
                    }
                    zipInputStream.closeEntry();
                } finally {
                }
            }
            CloseableKt.closeFinally(zipInputStream, null);
        }
        if (!z) {
            str2 = new String(bArr, Charsets.UTF_8);
        }
        JSONObject jSONObject2 = new JSONObject(str2);
        String strOptString = jSONObject2.optString(EarphoneController.COLUMN_NAME);
        int iOptInt = jSONObject2.optInt("v");
        int iOptInt2 = jSONObject2.optInt("mV");
        long jOptLong = jSONObject2.optLong("cT");
        long jOptLong2 = jSONObject2.optLong("coeV");
        TransformData transform = parseTransform(jSONObject2);
        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("postProcessor");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("render");
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("params");
        JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("animators");
        HashMap<String, String[]> exprRecord = parseExprRecord(jSONObject2);
        JSONArray jSONArrayOptJSONArray4 = jSONObject2.optJSONArray("layers");
        if (jSONArrayOptJSONArray2 != null) {
            length = 1;
            animator = null;
        } else {
            animator = parseAnimator(jSONArrayOptJSONArray3);
            length = 0;
        }
        if (jSONArrayOptJSONArray4 != null) {
            length = jSONArrayOptJSONArray4.length() + length;
        }
        Layer[] layerArr = new Layer[length];
        int i3 = 0;
        int i4 = 0;
        while (i4 < length) {
            if (i4 != 0 || jSONArrayOptJSONArray2 == null) {
                i = iOptInt;
                jSONArray = jSONArrayOptJSONArray;
                jSONArray2 = jSONArrayOptJSONArray2;
                jSONObject = jSONObjectOptJSONObject;
                jSONArray3 = jSONArrayOptJSONArray3;
                str = strOptString;
                jSONArrayOptJSONArray4.getClass();
                layer = parseLayer(jSONArrayOptJSONArray4.getJSONObject(i4), z, map, i3);
                i3++;
            } else {
                PostProcessorData[] postProcessor = jSONArrayOptJSONArray != null ? parsePostProcessor(jSONArrayOptJSONArray) : null;
                i = iOptInt;
                RendPass[] renders = parseRenders(jSONArrayOptJSONArray2, z, map);
                HashMap<String, PassParams[]> params = parseParams(jSONObjectOptJSONObject, renders);
                HashMap<String, AnimatorValue> animator2 = parseAnimator(jSONArrayOptJSONArray3);
                strOptString.getClass();
                JSONArray jSONArray4 = jSONArrayOptJSONArray2;
                str = strOptString;
                jSONArray2 = jSONArray4;
                jSONObject = jSONObjectOptJSONObject;
                jSONArray = jSONArrayOptJSONArray;
                jSONArray3 = jSONArrayOptJSONArray3;
                layer = new Layer("", str, "Node", transform, postProcessor, renders, params, animator2, false, false, 0, 0, 0, 0, 0, 32256, null);
            }
            layerArr[i4] = layer;
            i4++;
            jSONArrayOptJSONArray3 = jSONArray3;
            strOptString = str;
            iOptInt = i;
            jSONArrayOptJSONArray2 = jSONArray2;
            jSONObjectOptJSONObject = jSONObject;
            jSONArrayOptJSONArray = jSONArray;
        }
        int i5 = iOptInt;
        String str3 = strOptString;
        map.clear();
        Log.d(Utils.TAG, this.TAG + "=>parse time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        StatUtil.Companion companion = StatUtil.Companion;
        str3.getClass();
        FileStat fileStat = companion.getFileStat(str3);
        if (fileStat != null) {
            fileStat.setFileName(str3);
            fileStat.setFileSize(bArr.length);
            fileStat.setLoadProtocolTime((int) (System.currentTimeMillis() - jCurrentTimeMillis));
        }
        Trace.endSection();
        return new COEData(str3, i5, iOptInt2, jOptLong, jOptLong2, layerArr, new COEExpressions(exprRecord), animator);
    }
}
