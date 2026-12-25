package com.oplus.keyguard.config;

import com.oplus.keyguard.CommonConstants;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GraffitiStyleDataMigrator {
    private static final String DEFAULT_COZ_TYPE = "";
    private static final float DEFAULT_HSL_H = 0.0f;
    private static final float DEFAULT_HSL_L = 1.0f;
    private static final float DEFAULT_HSL_S = 0.0f;
    private static final int DEFAULT_MATERIAL_RES_COLORING_TYPE;
    private static final int DEFAULT_MATERIAL_RES_TINT_COLOR;
    private static final JSONArray DEFAULT_MATERIAL_RES_TINT_COLOR_DEPTH_HSL;
    private static final int HSL_COMPONENT_COUNT = 3;
    public static final GraffitiStyleDataMigrator INSTANCE;
    private static final String KEY_COZ_TYPE = "cozType";
    private static final String KEY_LEGACY_CLOCK_TYPE = "legacyClockType";
    private static final String KEY_MATERIAL_IS_BRIGHT = "materialIsBright";
    private static final String KEY_MATERIAL_RES_COLORING_TYPE = "materialResColoringType";
    private static final String KEY_MATERIAL_RES_TINT_COLOR = "materialResTintColor";
    private static final String KEY_MATERIAL_RES_TINT_COLOR_DEPTH_HSL = "materialResTintColorDepthHSL";

    static {
        GraffitiStyleDataMigrator graffitiStyleDataMigrator = new GraffitiStyleDataMigrator();
        INSTANCE = graffitiStyleDataMigrator;
        DEFAULT_MATERIAL_RES_COLORING_TYPE = 3;
        DEFAULT_MATERIAL_RES_TINT_COLOR = -1;
        DEFAULT_MATERIAL_RES_TINT_COLOR_DEPTH_HSL = graffitiStyleDataMigrator.createDefaultMaterialResTintColorDepthHsl();
    }

    private GraffitiStyleDataMigrator() {
    }

    private final JSONArray createDefaultMaterialResTintColorDepthHsl() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(0.0d);
        jSONArray.put(0.0d);
        jSONArray.put(1.0d);
        return jSONArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String migrateStyleData(String str, int i, int i2, JSONArray jSONArray, boolean z, String str2) {
        String strM10817constructorimpl;
        JSONObject jSONObject;
        String strOptString;
        if (str == null || str.length() == 0) {
            return str;
        }
        GraffitiStyleDataMigrator graffitiStyleDataMigrator = INSTANCE;
        try {
            jSONObject = new JSONObject(str);
            strOptString = jSONObject.optString(CommonConstants.CLOCK_STYLE_CONFIG);
            strOptString.getClass();
        } catch (Throwable th) {
            strM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (strOptString.length() == 0) {
            return str;
        }
        jSONObject.put(CommonConstants.CLOCK_STYLE_CONFIG, graffitiStyleDataMigrator.patchClockStyleConfig(strOptString, i, i2, jSONArray, z, str2));
        jSONObject.put("pkg", SmoothTransitionController.KEYGUARD_TEXT_CLOCK);
        strM10817constructorimpl = Result.m10817constructorimpl(jSONObject.toString());
        if (!(strM10817constructorimpl instanceof Result.Failure)) {
            str = strM10817constructorimpl;
        }
        return str;
    }

    public static /* synthetic */ String migrateStyleData$default(String str, int i, int i2, JSONArray jSONArray, boolean z, String str2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = DEFAULT_MATERIAL_RES_COLORING_TYPE;
        }
        if ((i3 & 4) != 0) {
            i2 = DEFAULT_MATERIAL_RES_TINT_COLOR;
        }
        if ((i3 & 8) != 0) {
            jSONArray = DEFAULT_MATERIAL_RES_TINT_COLOR_DEPTH_HSL;
        }
        if ((i3 & 16) != 0) {
            z = false;
        }
        if ((i3 & 32) != 0) {
            str2 = "";
        }
        String str3 = str2;
        JSONArray jSONArray2 = jSONArray;
        return migrateStyleData(str, i, i2, jSONArray2, z, str3);
    }

    private final JSONArray normalizeHslJsonArray(JSONArray jSONArray) throws JSONException {
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < 3; i++) {
            jSONArray2.put(jSONArray.optDouble(i, 0.0d));
        }
        return jSONArray2;
    }

    private final String patchClockStyleConfig(String str, int i, int i2, JSONArray jSONArray, boolean z, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        jSONObject.put(KEY_LEGACY_CLOCK_TYPE, LegacyClockType.GRAFFITI.getType());
        jSONObject.put("materialResColoringType", i);
        jSONObject.put("materialResTintColor", i2);
        jSONObject.put("materialResTintColorDepthHSL", normalizeHslJsonArray(jSONArray));
        jSONObject.put(KEY_MATERIAL_IS_BRIGHT, z);
        String string = str2 != null ? StringsKt__StringsKt.trim(str2).toString() : null;
        if (string == null) {
            string = "";
        }
        jSONObject.put(KEY_COZ_TYPE, string);
        return jSONObject.toString();
    }

    public static final String migrateStyleData(String str, int i) {
        return migrateStyleData$default(str, i, 0, null, false, null, 60, null);
    }

    public static final String migrateStyleData(String str, int i, int i2) {
        return migrateStyleData$default(str, i, i2, null, false, null, 56, null);
    }

    public static final String migrateStyleData(String str, int i, int i2, JSONArray jSONArray) {
        return migrateStyleData$default(str, i, i2, jSONArray, false, null, 48, null);
    }

    public static final String migrateStyleData(String str, int i, int i2, JSONArray jSONArray, boolean z) {
        return migrateStyleData$default(str, i, i2, jSONArray, z, null, 32, null);
    }

    public static final String migrateStyleData(String str) {
        return migrateStyleData$default(str, 0, 0, null, false, null, 62, null);
    }
}
