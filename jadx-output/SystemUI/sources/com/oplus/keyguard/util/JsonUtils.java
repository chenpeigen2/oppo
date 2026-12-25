package com.oplus.keyguard.util;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.gson.GsonBuilder;
import com.google.gson.stream.JsonReader;
import com.heytap.accessory.bean.FlowControlConfig$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.keyguard.CommonConstants;
import com.oplus.keyguard.comm.Comm;
import com.oplus.keyguard.compat.content.CompatContext;
import com.oplus.keyguard.config.BaseUiStyleConfig;
import com.oplus.keyguard.config.BaseUiStyleConfigTypeAdapter;
import com.oplus.keyguard.config.ConfigKt;
import com.oplus.keyguard.util.ext.ContextExtKt;
import java.io.StringReader;
import java.lang.reflect.Constructor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class JsonUtils {
    private static final String BASE_UI_STYLE_CONFIG = "baseUiStyleConfig";
    private static final String ENSURE_WIDGET_LOADED_REASON = "ensureWidgetCommImplLoaded";
    private static final String TAG = "JsonUtils";
    private static final String UPDATE_WIDGET_REASON = "updateWidgetCommImpl";
    private static final String WIDGET_STYLE_CONFIG = "widgetStyleConfig";
    private static volatile Object widgetCommImpl;
    private static volatile Context widgetPluginContext;
    public static final JsonUtils INSTANCE = new JsonUtils();
    private static final Object lock = new Object();

    /* JADX WARN: Multi-variable type inference failed */
    public static final String addEscapeForStyleData(Context context, String str) {
        String strM10817constructorimpl;
        if (str == null || str.length() == 0) {
            return str;
        }
        String strExtractWidgetStyleConfig = extractWidgetStyleConfig(str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (strExtractWidgetStyleConfig != null && strExtractWidgetStyleConfig.length() > 0) {
                String strAddEscapeForWidgetStyleConfig = addEscapeForWidgetStyleConfig(context, strExtractWidgetStyleConfig);
                if (!strAddEscapeForWidgetStyleConfig.equals(strExtractWidgetStyleConfig)) {
                    jSONObject.put(WIDGET_STYLE_CONFIG, strAddEscapeForWidgetStyleConfig);
                    Log.d(TAG, "addEscapeForStyleData: replaced WIDGET_STYLE_CONFIG with escaped string");
                }
            }
            if (jSONObject.has(BASE_UI_STYLE_CONFIG) && !jSONObject.isNull(BASE_UI_STYLE_CONFIG)) {
                Object obj = jSONObject.get(BASE_UI_STYLE_CONFIG);
                if (obj instanceof JSONObject) {
                    String strBaseUiStyleConfigJsonObjectToString = baseUiStyleConfigJsonObjectToString((JSONObject) obj);
                    if (strBaseUiStyleConfigJsonObjectToString.length() > 0) {
                        jSONObject.put(BASE_UI_STYLE_CONFIG, strBaseUiStyleConfigJsonObjectToString);
                        Log.d(TAG, "addEscapeForStyleData: replaced BASE_UI_STYLE_CONFIG from JSONObject to string");
                    } else {
                        Log.w(TAG, "addEscapeForStyleData: failed to convert BASE_UI_STYLE_CONFIG JSONObject to string");
                    }
                }
            }
            strM10817constructorimpl = Result.m10817constructorimpl(jSONObject.toString());
        } catch (Throwable th) {
            strM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(strM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Log.e(TAG, "addEscapeForStyleData: process error: " + thM10818exceptionOrNullimpl.getMessage(), thM10818exceptionOrNullimpl);
        }
        if (!(strM10817constructorimpl instanceof Result.Failure)) {
            str = strM10817constructorimpl;
        }
        return str;
    }

    public static final String addEscapeForWidgetStyleConfig(Context context, String str) {
        boolean zDoLoadWidgetCommImpl;
        Object obj;
        String string;
        if (context == null) {
            Log.w(TAG, "ensureWidgetCommImplLoaded: context is null, cannot load");
            zDoLoadWidgetCommImpl = false;
        } else {
            synchronized (lock) {
                zDoLoadWidgetCommImpl = doLoadWidgetCommImpl(context, ENSURE_WIDGET_LOADED_REASON);
            }
        }
        if (!zDoLoadWidgetCommImpl) {
            Log.w(TAG, "addEscapeForWidgetStyleConfig: widgetCommImpl not loaded, return original data");
            return str;
        }
        synchronized (lock) {
            obj = widgetCommImpl;
        }
        if (obj == null) {
            Log.w(TAG, "addEscapeForWidgetStyleConfig: widgetCommImpl is null after loading, return original data");
            return str;
        }
        Bundle bundleM = FlowControlConfig$$ExternalSyntheticOutline0.m(CommonConstants.UNESCAPE_STYLE_DATA, str);
        Comm.CommDelegate commDelegate = Comm.Companion.get(obj);
        Bundle bundleCall = commDelegate != null ? commDelegate.call(CommonConstants.ADD_ESCAPE_METHOD, bundleM) : null;
        return (bundleCall == null || (string = bundleCall.getString(CommonConstants.NEW_STYLE_DATA)) == null) ? str : string;
    }

    public static final String baseUiStyleConfigJsonObjectToString(JSONObject jSONObject) {
        Object objM10817constructorimpl;
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(jSONObject.toString()));
            BaseUiStyleConfig baseUiStyleConfig = new BaseUiStyleConfigTypeAdapter().read(jsonReader);
            jsonReader.close();
            String jsonString = ConfigKt.toJsonString(baseUiStyleConfig, new Function1() { // from class: com.oplus.keyguard.util.JsonUtils$baseUiStyleConfigJsonObjectToString$1$1
                public final void invoke(GsonBuilder gsonBuilder) {
                    gsonBuilder.registerTypeAdapter(new BaseUiStyleConfigTypeAdapter(), BaseUiStyleConfig.class);
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((GsonBuilder) obj);
                    return Unit.INSTANCE;
                }
            });
            if (jsonString == null) {
                jsonString = "";
            }
            objM10817constructorimpl = Result.m10817constructorimpl(jsonString);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Log.e(TAG, "baseUiStyleConfigJsonObjectToString: convert error: " + thM10818exceptionOrNullimpl.getMessage(), thM10818exceptionOrNullimpl);
        }
        return (String) (objM10817constructorimpl instanceof Result.Failure ? "" : objM10817constructorimpl);
    }

    public static final String copyClockStyleExcludeColor(String str, String str2) {
        if (str == null || str2 == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray(CommonConstants.PRIMARY_COLOR_DEPTH_HSL);
            int i = jSONObject.getInt(CommonConstants.PRIMARY_COLOR);
            int i2 = jSONObject.getInt(CommonConstants.COLORING_TYPE);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(CommonConstants.MATERIAL_RES_TINT_COLOR_DEPTH_HSL);
            int iOptInt = jSONObject.optInt(CommonConstants.MATERIAL_RES_COLORING_TYPE);
            int iOptInt2 = jSONObject.optInt(CommonConstants.MATERIAL_RES_TINTCOLOR);
            JSONObject jSONObject2 = new JSONObject(str2);
            jSONObject2.put(CommonConstants.PRIMARY_COLOR_DEPTH_HSL, jSONArray);
            jSONObject2.put(CommonConstants.PRIMARY_COLOR, i);
            jSONObject2.put(CommonConstants.COLORING_TYPE, i2);
            jSONObject2.put(CommonConstants.MATERIAL_RES_TINT_COLOR_DEPTH_HSL, jSONArrayOptJSONArray);
            jSONObject2.put(CommonConstants.MATERIAL_RES_COLORING_TYPE, iOptInt);
            jSONObject2.put(CommonConstants.MATERIAL_RES_TINTCOLOR, iOptInt2);
            return jSONObject2.toString();
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM != null) {
                Log.e(TAG, "copyClockStyleExcludeColor: jsonException= " + thM.getMessage());
            }
            return "";
        }
    }

    public static final String copyClockStyleExcludePortFontHeight(String str, String str2) {
        if (str == null || str2 == null) {
            return "";
        }
        try {
            int i = new JSONObject(str).getInt(CommonConstants.PORT_TIME_FONT_HEIGHT);
            JSONObject jSONObject = new JSONObject(str2);
            jSONObject.put(CommonConstants.PORT_TIME_FONT_HEIGHT, i);
            return jSONObject.toString();
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM != null) {
                Log.e(TAG, "copyClockStyleExcludePortFontHeight: jsonException= " + thM.getMessage());
            }
            return str2;
        }
    }

    public static final boolean doLoadWidgetCommImpl(Context context, String str) {
        Object objM10817constructorimpl;
        Object obj = widgetCommImpl;
        Context context2 = widgetPluginContext;
        boolean z = true;
        if (obj != null && context2 != null) {
            Log.d(TAG, str.concat(": widgetCommImpl already loaded, skip"));
            return true;
        }
        if (context == null) {
            Log.w(TAG, str.concat(": context is null, cannot load"));
            return false;
        }
        try {
            Context contextCreatePackageContextCompat = widgetPluginContext;
            if (contextCreatePackageContextCompat == null) {
                contextCreatePackageContextCompat = ContextExtKt.createPackageContextCompat(context, CommonConstants.WIDGETS_PLUGIN_PKG_NAME, CompatContext.getUserId(context));
            }
            if (contextCreatePackageContextCompat != null) {
                if (widgetPluginContext == null) {
                    widgetPluginContext = contextCreatePackageContextCompat;
                    Log.d(TAG, str.concat(": created and cached plugin context"));
                }
                if (widgetCommImpl == null) {
                    Class[] clsArr = new Class[0];
                    Constructor<?> constructor = contextCreatePackageContextCompat.getClassLoader().loadClass(CommonConstants.WIDGETS_COMM_CLASS_NAME).getConstructor(null);
                    constructor.setAccessible(true);
                    widgetCommImpl = constructor.newInstance(null);
                    Log.d(TAG, str.concat(": widgetCommImpl loaded successfully"));
                }
            } else {
                Log.e(TAG, str.concat(": failed to create plugin context"));
                z = false;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Log.e(TAG, str + ": error:" + thM10818exceptionOrNullimpl.getMessage(), thM10818exceptionOrNullimpl);
            synchronized (lock) {
                widgetCommImpl = null;
                widgetPluginContext = null;
            }
        }
        Boolean bool = Boolean.FALSE;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = bool;
        }
        return ((Boolean) objM10817constructorimpl).booleanValue();
    }

    public static final String extractWidgetStyleConfig(String str) {
        Object objM10817constructorimpl;
        String string = "";
        if (str == null || str.length() == 0) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.isNull(WIDGET_STYLE_CONFIG) && jSONObject.has(WIDGET_STYLE_CONFIG)) {
                Object obj = jSONObject.get(WIDGET_STYLE_CONFIG);
                string = obj instanceof String ? (String) obj : obj instanceof JSONObject ? obj.toString() : obj.toString();
            }
            objM10817constructorimpl = Result.m10817constructorimpl(string);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Log.e(TAG, "extractWidgetStyleConfig parse error: " + thM10818exceptionOrNullimpl.getMessage(), thM10818exceptionOrNullimpl);
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        return (String) objM10817constructorimpl;
    }

    public static final boolean isUnescapeAboutStyleData(String str) {
        if (str != null) {
            return StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) CommonConstants.UNESCAPE_CONTENT, false);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String removeEscapeForStyleData(android.content.Context r5, java.lang.String r6) {
        /*
            if (r6 == 0) goto Ldf
            int r0 = r6.length()
            if (r0 != 0) goto La
            goto Ldf
        La:
            java.lang.String r0 = extractWidgetStyleConfig(r6)
            if (r0 == 0) goto Ld7
            int r1 = r0.length()
            if (r1 != 0) goto L18
            goto Ld7
        L18:
            if (r5 != 0) goto L23
            java.lang.String r5 = "JsonUtils"
            java.lang.String r1 = "ensureWidgetCommImplLoaded: context is null, cannot load"
            android.util.Log.w(r5, r1)
            r5 = 0
            goto L2d
        L23:
            java.lang.Object r1 = com.oplus.keyguard.util.JsonUtils.lock
            monitor-enter(r1)
            java.lang.String r2 = "ensureWidgetCommImplLoaded"
            boolean r5 = doLoadWidgetCommImpl(r5, r2)     // Catch: java.lang.Throwable -> Ld4
            monitor-exit(r1)
        L2d:
            if (r5 != 0) goto L39
            java.lang.String r5 = "JsonUtils"
            java.lang.String r1 = "removeEscapeForWidgetStyleConfig: widgetCommImpl not loaded, return original data"
            android.util.Log.w(r5, r1)
        L37:
            r5 = r0
            goto L6d
        L39:
            java.lang.Object r5 = com.oplus.keyguard.util.JsonUtils.lock
            monitor-enter(r5)
            java.lang.Object r1 = com.oplus.keyguard.util.JsonUtils.widgetCommImpl     // Catch: java.lang.Throwable -> Ld1
            monitor-exit(r5)
            if (r1 != 0) goto L4a
            java.lang.String r5 = "JsonUtils"
            java.lang.String r1 = "removeEscapeForWidgetStyleConfig: widgetCommImpl is null after loading, return original data"
            android.util.Log.w(r5, r1)
            goto L37
        L4a:
            java.lang.String r5 = "escapeStyleData"
            android.os.Bundle r5 = com.heytap.accessory.bean.FlowControlConfig$$ExternalSyntheticOutline0.m(r5, r0)
            com.oplus.keyguard.comm.Comm$Companion r2 = com.oplus.keyguard.comm.Comm.Companion
            com.oplus.keyguard.comm.Comm$CommDelegate r1 = r2.get(r1)
            if (r1 == 0) goto L60
            java.lang.String r2 = "removeEscape"
            android.os.Bundle r5 = r1.call(r2, r5)
            goto L61
        L60:
            r5 = 0
        L61:
            if (r5 == 0) goto L37
            java.lang.String r1 = "newStyleData"
            java.lang.String r5 = r5.getString(r1)
            if (r5 != 0) goto L6d
            goto L37
        L6d:
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L7c
            java.lang.String r5 = "JsonUtils"
            java.lang.String r0 = "removeEscapeForStyleData: widgetStyleConfig not processed, return original data"
            android.util.Log.d(r5, r0)
            return r6
        L7c:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L92
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L92
            org.json.JSONObject r5 = stringToJsonObject(r5)     // Catch: java.lang.Throwable -> L92
            if (r5 == 0) goto L94
            java.lang.String r1 = "widgetStyleConfig"
            r0.put(r1, r5)     // Catch: java.lang.Throwable -> L92
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Throwable -> L92
            goto L9d
        L92:
            r5 = move-exception
            goto La2
        L94:
            java.lang.String r5 = "JsonUtils"
            java.lang.String r0 = "removeEscapeForStyleData: failed to parse processedWidgetConfig to JSONObject, return original data"
            android.util.Log.w(r5, r0)     // Catch: java.lang.Throwable -> L92
            r5 = r6
        L9d:
            java.lang.Object r5 = kotlin.Result.m10817constructorimpl(r5)     // Catch: java.lang.Throwable -> L92
            goto Laa
        La2:
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m10817constructorimpl(r5)
        Laa:
            java.lang.Throwable r0 = kotlin.Result.m10818exceptionOrNullimpl(r5)
            if (r0 == 0) goto Lc8
            java.lang.String r1 = "JsonUtils"
            java.lang.String r2 = r0.getMessage()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "removeEscapeForStyleData: replace field error: "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            android.util.Log.e(r1, r2, r0)
        Lc8:
            boolean r0 = r5 instanceof kotlin.Result.Failure
            if (r0 == 0) goto Lcd
            goto Lce
        Lcd:
            r6 = r5
        Lce:
            java.lang.String r6 = (java.lang.String) r6
            return r6
        Ld1:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        Ld4:
            r5 = move-exception
            monitor-exit(r1)
            throw r5
        Ld7:
            java.lang.String r5 = "JsonUtils"
            java.lang.String r0 = "removeEscapeForStyleData: widgetStyleConfig is null or empty, return original data"
            android.util.Log.d(r5, r0)
        Ldf:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.util.JsonUtils.removeEscapeForStyleData(android.content.Context, java.lang.String):java.lang.String");
    }

    public static final JSONObject stringToJsonObject(String str) {
        Object objM10817constructorimpl;
        if (str.length() == 0) {
            return null;
        }
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(new JSONObject(str));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Log.e(TAG, "stringToJsonObject: parse error: " + thM10818exceptionOrNullimpl.getMessage(), thM10818exceptionOrNullimpl);
        }
        return (JSONObject) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
    }

    public static final void updateWidgetCommImpl(Context context) {
        if (context != null) {
            synchronized (lock) {
                widgetCommImpl = null;
                widgetPluginContext = null;
                doLoadWidgetCommImpl(context, UPDATE_WIDGET_REASON);
            }
        }
    }
}
