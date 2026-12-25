package com.oplus.systemui.scenario.host.impl.data.util;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.google.gson.Gson;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioInfo;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileActionInfo;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileInfo;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileInlineActionInfo;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileIntentActionInfo;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTilePluginActionInfo;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileProviderActionInfo;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileSettingsActionInfo;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileStatisticInfo;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioDataTransformUtil {
    public static final String ACTIVITY = "Activity";
    public static final String CLICK = "click";
    public static final String INLINE = "Inline";
    private static final String KEY_ICON_ACTIVE_BYTE_ARRAY = "functionSelectedIcon";
    private static final String KEY_ICON_INACTIVE_BYTE_ARRAY = "functionIcon";
    private static final String KEY_MAP_JSON = "extraInfo";
    private static final String KEY_SCENARIO_ANIM = "sceneAnimationUri";
    private static final String KEY_SCENARIO_ANIM_BG = "sceneAnimationBgUri";
    private static final String KEY_SCENARIO_TITLE = "sceneTitle";
    private static final String KEY_SCENARIO_TITLE_TRANSLATED = "sceneTitleTranslated";
    private static final String KEY_SCENE_NAME = "sceneName";
    private static final String KEY_TILE_ALIAS_NAME = "aliasName";
    private static final String KEY_TILE_NAME = "nameTranslated";
    private static final String KEY_TILE_TYPE = "functionType";
    public static final String LONG_CLICK = "longClick";
    public static final String PLUGIN = "Plugin";
    public static final String PROVIDER = "Provider";
    public static final String SECONDARY_CLICK = "secondaryClick";
    public static final String SERVICE = "Service";
    public static final String SETTINGS = "Settings";
    public static final String STATE = "state";
    public static final String STATISTIC = "statistic";
    private static final String TAG = "ScenarioDataTransformUtil";
    public static final String TYPE = "type";
    public static final ScenarioDataTransformUtil INSTANCE = new ScenarioDataTransformUtil();
    private static final Gson gson = new Gson();

    public static List parseScenarioTiles(Context context, Cursor cursor) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ScenarioTileInfo scenarioTileInfo;
        Cursor cursor2 = cursor;
        ArrayList arrayList = new ArrayList();
        int columnIndex = cursor2.getColumnIndex(KEY_TILE_ALIAS_NAME);
        int columnIndex2 = cursor2.getColumnIndex(KEY_TILE_NAME);
        int columnIndex3 = cursor2.getColumnIndex(KEY_TILE_TYPE);
        int columnIndex4 = cursor2.getColumnIndex(KEY_ICON_ACTIVE_BYTE_ARRAY);
        int columnIndex5 = cursor2.getColumnIndex(KEY_ICON_INACTIVE_BYTE_ARRAY);
        int columnIndex6 = cursor2.getColumnIndex(KEY_MAP_JSON);
        while (cursor2.moveToNext()) {
            String string = cursor2.isNull(columnIndex) ? null : cursor2.getString(columnIndex);
            String string2 = cursor2.isNull(columnIndex2) ? null : cursor2.getString(columnIndex2);
            Integer numValueOf = cursor2.isNull(columnIndex3) ? null : Integer.valueOf(cursor2.getInt(columnIndex3));
            byte[] blob = cursor2.isNull(columnIndex4) ? null : cursor2.getBlob(columnIndex4);
            byte[] blob2 = cursor2.isNull(columnIndex5) ? null : cursor2.getBlob(columnIndex5);
            String string3 = cursor2.isNull(columnIndex6) ? null : cursor2.getString(columnIndex6);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sb = new StringBuilder("ScenarioDataTransformUtil-->");
                i = columnIndex;
                boolean z = blob == null;
                i2 = columnIndex2;
                boolean z2 = blob2 == null;
                i3 = columnIndex3;
                boolean z3 = string3 == null;
                i4 = columnIndex4;
                i5 = columnIndex5;
                i6 = columnIndex6;
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("transformTileInfo: aliasName = ", string, ", label = ", string2, ", tileType = ");
                sbM.append(numValueOf);
                sbM.append(", activeIconByteArray.isNull = ");
                sbM.append(z);
                sbM.append(", inactiveIconByteArray.isNull = ");
                sbM.append(z2);
                sbM.append(", jsonStr.isNull = ");
                sbM.append(z3);
                sb.append(sbM.toString());
                Log.d("SystemUi--QuickSettings", sb.toString());
            } else {
                i = columnIndex;
                i2 = columnIndex2;
                i3 = columnIndex3;
                i4 = columnIndex4;
                i5 = columnIndex5;
                i6 = columnIndex6;
            }
            if (string == null || string2 == null || numValueOf == null || blob == null || blob2 == null || string3 == null) {
                scenarioTileInfo = null;
            } else {
                BitmapFactory.Options options = new BitmapFactory.Options();
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                options.inPreferredConfig = config;
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(blob, 0, blob.length, options);
                bitmapDecodeByteArray.getClass();
                BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmapDecodeByteArray);
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inPreferredConfig = config;
                Bitmap bitmapDecodeByteArray2 = BitmapFactory.decodeByteArray(blob2, 0, blob2.length, options2);
                bitmapDecodeByteArray2.getClass();
                BitmapDrawable bitmapDrawable2 = new BitmapDrawable(context.getResources(), bitmapDecodeByteArray2);
                JSONObject jSONObject = new JSONObject(string3);
                Gson gson2 = gson;
                ScenarioTileActionInfo scenarioTileActionInfoTransformJsonToActionInfo = transformJsonToActionInfo(gson2, jSONObject.optJSONObject("click"));
                ScenarioTileActionInfo scenarioTileActionInfoTransformJsonToActionInfo2 = transformJsonToActionInfo(gson2, jSONObject.optJSONObject("state"));
                ScenarioTileActionInfo scenarioTileActionInfoTransformJsonToActionInfo3 = transformJsonToActionInfo(gson2, jSONObject.optJSONObject("longClick"));
                ScenarioTileActionInfo scenarioTileActionInfoTransformJsonToActionInfo4 = transformJsonToActionInfo(gson2, jSONObject.optJSONObject(SECONDARY_CLICK));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(STATISTIC);
                ScenarioTileStatisticInfo scenarioTileStatisticInfo = jSONObjectOptJSONObject != null ? (ScenarioTileStatisticInfo) gson2.fromJson(ScenarioTileStatisticInfo.class, jSONObjectOptJSONObject.toString()) : null;
                if (scenarioTileStatisticInfo == null) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Log.d("SystemUi--QuickSettings", "ScenarioDataTransformUtil-->".concat("transformTileInfo: statistic = " + scenarioTileStatisticInfo));
                    }
                    scenarioTileInfo = null;
                } else {
                    scenarioTileInfo = new ScenarioTileInfo(string, string2, numValueOf.intValue(), bitmapDrawable, bitmapDrawable2, scenarioTileActionInfoTransformJsonToActionInfo, scenarioTileActionInfoTransformJsonToActionInfo2, scenarioTileActionInfoTransformJsonToActionInfo3, scenarioTileActionInfoTransformJsonToActionInfo4, scenarioTileStatisticInfo);
                }
            }
            if (scenarioTileInfo != null) {
                arrayList.add(scenarioTileInfo);
            }
            cursor2 = cursor;
            columnIndex = i;
            columnIndex2 = i2;
            columnIndex3 = i3;
            columnIndex4 = i4;
            columnIndex5 = i5;
            columnIndex6 = i6;
        }
        return arrayList;
    }

    public static Drawable transformAnimBgFile(Context context, String str) {
        Object objM10817constructorimpl;
        BitmapDrawable bitmapDrawable;
        InputStream inputStreamOpenInputStream;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver == null || (inputStreamOpenInputStream = contentResolver.openInputStream(Uri.parse(str))) == null) {
                bitmapDrawable = null;
            } else {
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, new BitmapFactory.Options());
                    bitmapDrawable = bitmapDecodeStream != null ? new BitmapDrawable(context.getResources(), bitmapDecodeStream) : null;
                    CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                } finally {
                }
            }
            objM10817constructorimpl = Result.m10817constructorimpl(bitmapDrawable);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.w$default(LogUtil.TAG_QS, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("transformAnimBgFile: error = ", thM10818exceptionOrNullimpl), null, 8);
        }
        return (BitmapDrawable) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
    }

    public static String transformAnimUri(Context context, String str) {
        Object objM10817constructorimpl;
        String text;
        InputStream inputStreamOpenInputStream;
        if (str == null) {
            return null;
        }
        try {
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver == null || (inputStreamOpenInputStream = contentResolver.openInputStream(Uri.parse(str))) == null) {
                text = null;
            } else {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenInputStream, Charsets.UTF_8), 8192);
                    try {
                        text = TextStreamsKt.readText(bufferedReader);
                        CloseableKt.closeFinally(bufferedReader, null);
                        CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                    } finally {
                    }
                } finally {
                }
            }
            objM10817constructorimpl = Result.m10817constructorimpl(text);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.w$default(LogUtil.TAG_QS, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("transformAnimUri: error = ", thM10818exceptionOrNullimpl), null, 8);
        }
        return (String) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
    }

    public static ScenarioTileActionInfo transformJsonToActionInfo(Gson gson2, JSONObject jSONObject) {
        String string;
        if (jSONObject == null || (string = jSONObject.getString("type")) == null) {
            return null;
        }
        switch (string.hashCode()) {
            case -2100130119:
                if (string.equals(INLINE)) {
                    return (ScenarioTileActionInfo) gson2.fromJson(ScenarioTileInlineActionInfo.class, jSONObject.toString());
                }
                return null;
            case -1901307053:
                if (string.equals(PLUGIN)) {
                    return (ScenarioTileActionInfo) gson2.fromJson(ScenarioTilePluginActionInfo.class, jSONObject.toString());
                }
                return null;
            case -1591322833:
                if (!string.equals(ACTIVITY)) {
                    return null;
                }
                Object objFromJson = gson2.fromJson(ScenarioTileIntentActionInfo.class, jSONObject.toString());
                ((ScenarioTileIntentActionInfo) objFromJson).setActivity(true);
                return (ScenarioTileActionInfo) objFromJson;
            case -922850799:
                if (string.equals(PROVIDER)) {
                    return (ScenarioTileActionInfo) gson2.fromJson(ScenarioTileProviderActionInfo.class, jSONObject.toString());
                }
                return null;
            case -646160747:
                if (string.equals(SERVICE)) {
                    return (ScenarioTileActionInfo) gson2.fromJson(ScenarioTileIntentActionInfo.class, jSONObject.toString());
                }
                return null;
            case 1499275331:
                if (string.equals(SETTINGS)) {
                    return (ScenarioTileActionInfo) gson2.fromJson(ScenarioTileSettingsActionInfo.class, jSONObject.toString());
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ScenarioInfo transformCursor(Context context, Cursor cursor) {
        Object objM10817constructorimpl;
        String strTransformAnimUri;
        String string;
        String string2;
        String string3;
        Throwable th;
        if (cursor != null) {
            ArrayList arrayList = new ArrayList();
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            try {
                try {
                    if (cursor.moveToNext()) {
                        int columnIndex = cursor.getColumnIndex(KEY_SCENARIO_TITLE);
                        string3 = cursor.isNull(columnIndex) ? null : cursor.getString(columnIndex);
                        try {
                            int columnIndex2 = cursor.getColumnIndex(KEY_SCENARIO_TITLE_TRANSLATED);
                            string2 = cursor.isNull(columnIndex2) ? null : cursor.getString(columnIndex2);
                            try {
                                int columnIndex3 = cursor.getColumnIndex(KEY_SCENE_NAME);
                                string = cursor.isNull(columnIndex3) ? null : cursor.getString(columnIndex3);
                            } catch (Throwable th2) {
                                th = th2;
                                string = null;
                                strTransformAnimUri = string;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    CloseableKt.closeFinally(cursor, th);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            string2 = null;
                            string = string2;
                            strTransformAnimUri = string;
                            throw th;
                        }
                        try {
                            int columnIndex4 = cursor.getColumnIndex(KEY_SCENARIO_ANIM);
                            strTransformAnimUri = transformAnimUri(context, cursor.isNull(columnIndex4) ? null : cursor.getString(columnIndex4));
                            try {
                                int columnIndex5 = cursor.getColumnIndex(KEY_SCENARIO_ANIM_BG);
                                String string4 = cursor.isNull(columnIndex5) ? null : cursor.getString(columnIndex5);
                                ref$ObjectRef.element = string4 != null ? transformAnimBgFile(context, string4) : 0;
                            } catch (Throwable th5) {
                                th = th5;
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            strTransformAnimUri = null;
                            throw th;
                        }
                    } else {
                        string3 = null;
                        string2 = null;
                        string = null;
                        strTransformAnimUri = null;
                    }
                    boolean zAddAll = arrayList.addAll(parseScenarioTiles(context, cursor));
                    CloseableKt.closeFinally(cursor, null);
                    objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(zAddAll));
                } catch (Throwable th7) {
                    th = th7;
                    string3 = null;
                    string2 = null;
                }
            } catch (Throwable th8) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th8));
            }
            String str = string2;
            String str2 = string3;
            String str3 = strTransformAnimUri;
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                LogUtil.w$default(LogUtil.TAG_QS, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("transformCursor: error = ", thM10818exceptionOrNullimpl), null, 8);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sb = new StringBuilder("ScenarioDataTransformUtil-->");
                boolean z = ref$ObjectRef.element == 0;
                boolean z2 = str3 == null;
                boolean zIsEmpty = arrayList.isEmpty();
                boolean z3 = string == null;
                StringBuilder sb2 = new StringBuilder("transformCursor: scenarioTitle = ");
                sb2.append((Object) str2);
                sb2.append(", scenarioName = ");
                sb2.append((Object) str);
                sb2.append(", scenarioAnimBg.isNull == ");
                KeyguardLogger$$ExternalSyntheticOutline0.m(", scenarioAnim.isNull = ", ", scenarioTiles.isEmpty() = ", sb2, z, z2);
                sb2.append(zIsEmpty);
                sb2.append(", scenarioNameAndStatic.isEmpty() = ");
                sb2.append(z3);
                sb.append(sb2.toString());
                Log.d("SystemUi--QuickSettings", sb.toString());
            }
            String strSubstringAfterLast = string != null ? StringsKt__StringsKt.substringAfterLast(string, "_", string) : null;
            if (strSubstringAfterLast != null && strSubstringAfterLast.length() != 0 && str2 != null && str2.length() != 0 && str != null && str.length() != 0 && !arrayList.isEmpty()) {
                return new ScenarioInfo(str, str2, string, strSubstringAfterLast, (Drawable) ref$ObjectRef.element, str3, arrayList, R.drawable.scenario_assistant_icon);
            }
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "ScenarioDataTransformUtil-->transformCursor: cursor = null");
            return null;
        }
        return null;
    }
}
