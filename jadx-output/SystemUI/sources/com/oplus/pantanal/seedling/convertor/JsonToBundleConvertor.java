package com.oplus.pantanal.seedling.convertor;

import android.os.Bundle;
import com.oplus.pantanal.seedling.util.Logger;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class JsonToBundleConvertor implements IConvertor<JSONObject, Bundle> {
    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public JSONObject from(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            Object objFrom = bundle.get(str);
            if (objFrom instanceof Bundle) {
                objFrom = ConvertorFactory.INSTANCE.get(JsonToBundleConvertor.class).from(objFrom);
            }
            jSONObject.put(str, JSONObject.wrap(objFrom));
        }
        return jSONObject;
    }

    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public Bundle to(JSONObject jSONObject) throws JSONException {
        Object objM10817constructorimpl;
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof String) {
                bundle.putString(next, (String) obj);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(next, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(next, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(next, ((Number) obj).longValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(next, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(next, ((Number) obj).doubleValue());
            } else if (obj instanceof JSONObject) {
                bundle.putBundle(next, (Bundle) ConvertorFactory.INSTANCE.get(JsonToBundleConvertor.class).to(obj));
            } else if (obj instanceof JSONArray) {
                bundle.putString(next, obj.toString());
                Logger.INSTANCE.i("JsonToBundleConvertor", " JsonToBundleConvertor is not support JSONArray, JSONArray convert to String");
            } else {
                try {
                    bundle.putString(next, obj.toString());
                    Logger.INSTANCE.i("JsonToBundleConvertor", "JsonToBundleConvertor is not support type, convert to String");
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    Logger.INSTANCE.i("JsonToBundleConvertor error", thM10818exceptionOrNullimpl.toString());
                }
            }
        }
        return bundle;
    }
}
