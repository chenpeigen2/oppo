package com.oplus.pantanal.seedling.convertor;

import com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.bean.CancelPanelActionConfigEnum;
import com.oplus.pantanal.seedling.bean.PanelActionEnum;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import com.oplus.pantanal.seedling.intelligent.IntelligentManager;
import com.oplus.pantanal.seedling.update.SeedlingCardOptions;
import com.oplus.pantanal.seedling.util.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class JsonToSeedlingCardOptionsConvertor implements IConvertor<JSONObject, SeedlingCardOptions> {
    public static final Companion Companion = new Companion(null);
    public static final String KEY_CANCEL_PANEL_ACTION_CONFIG = "cancelPanelActionConfig";
    public static final String KEY_CONTROL_ACTION = "controlAction";
    public static final String KEY_DATA_SOURCE_PKG_NAME = "dataSourcePkgName";
    public static final String KEY_EXTENSIBLE_ACTION = "extensibleAction";
    public static final String KEY_EXTENSIBLE_ACTION_IN_UPK = "extensibleActionMap";
    public static final String KEY_FOCUS_TIMESTAMP = "focus_timestamp";
    public static final String KEY_FOCUS_TIMESTAMP_IN_UPK = "focusTimestamp";
    public static final String KEY_GRADE = "importance";
    public static final String KEY_GRADE_IN_UPK = "grade";
    public static final String KEY_IS_MILESTONE = "isMilestone";
    public static final String KEY_LOCK_SCREEN_SHOW_HOST_MAP = "lockScreenShowHostMap";
    public static final String KEY_NOTIFICATION_ID_LIST = "notificationIdList";
    public static final String KEY_PAGE_ID = "pageId";
    public static final String KEY_PANEL_ACTION_CONFIG_MAP = "panelActionConfigMap";
    public static final String KEY_REMIND_TYPE_IN_UPK = "remindType";
    public static final String KEY_REQUEST_HIDE_STATUS_BAR = "requestHideStatusBar";
    public static final String KEY_REQUEST_SHOW_PANEL = "requestShowPanel";
    public static final String KEY_SHOULD_FOCUS = "should_focus";
    public static final String KEY_SHOULD_FOCUS_IN_UPK = "shouldFocus";
    public static final String KEY_SHOW_HOST_MAP = "showHostMap";
    public static final String TAG = "JsonToSeedlingCardOptionsConvertor";

    private final <T, K, V> Map<String, T> enumToStringMap(Map<K, ? extends V> map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            if ((key instanceof PanelActionEnum) && (value instanceof CancelPanelActionConfigEnum)) {
                ((CancelPanelActionConfigEnum) value).getAction();
                Intrinsics.throwUndefinedForReified();
                throw null;
            }
            if (key instanceof SeedlingHostEnum) {
                Intrinsics.throwUndefinedForReified();
                throw null;
            }
        }
        return map2;
    }

    private final <T, K, V> Map<K, V> stringToEnumMap(Map<String, ? extends T> map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, ? extends T> entry : map.entrySet()) {
            T value = entry.getValue();
            if (value instanceof Integer) {
                PanelActionEnum.Companion.create(Integer.parseInt(entry.getKey()));
                CancelPanelActionConfigEnum.Companion.create(((Number) value).intValue());
                Intrinsics.throwUndefinedForReified();
                throw null;
            }
            if (value instanceof Boolean) {
                SeedlingHostEnum.Companion.create(Integer.parseInt(entry.getKey()));
                Intrinsics.throwUndefinedForReified();
                throw null;
            }
        }
        return map2;
    }

    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public JSONObject from(SeedlingCardOptions seedlingCardOptions) throws JSONException {
        HashMap map;
        HashMap map2;
        JSONObject jSONObject = new JSONObject();
        String pageId = seedlingCardOptions.getPageId();
        if (pageId != null) {
            jSONObject.put(KEY_PAGE_ID, pageId);
        }
        jSONObject.put("isMilestone", seedlingCardOptions.isMilestone());
        Boolean requestShowPanel = seedlingCardOptions.getRequestShowPanel();
        if (requestShowPanel != null) {
            jSONObject.put(KEY_REQUEST_SHOW_PANEL, requestShowPanel.booleanValue());
        }
        jSONObject.put(KEY_REQUEST_HIDE_STATUS_BAR, seedlingCardOptions.getRequestHideStatusBar());
        Integer grade = seedlingCardOptions.getGrade();
        if (grade != null) {
            jSONObject.put(KEY_GRADE, grade.intValue());
        }
        String dataSourcePkgName = seedlingCardOptions.getDataSourcePkgName();
        if (dataSourcePkgName != null) {
            jSONObject.put(KEY_DATA_SOURCE_PKG_NAME, dataSourcePkgName);
        }
        List<Integer> notificationIdList = seedlingCardOptions.getNotificationIdList();
        if (notificationIdList != null) {
            jSONObject.put(KEY_NOTIFICATION_ID_LIST, notificationIdList);
        }
        Map<SeedlingHostEnum, Boolean> showHostMap = seedlingCardOptions.getShowHostMap();
        HashMap map3 = null;
        if (showHostMap == null) {
            map = null;
        } else {
            map = new HashMap();
            for (Map.Entry<SeedlingHostEnum, Boolean> entry : showHostMap.entrySet()) {
                SeedlingHostEnum key = entry.getKey();
                Object value = entry.getValue();
                if ((key instanceof PanelActionEnum) && (value instanceof CancelPanelActionConfigEnum)) {
                    ((CancelPanelActionConfigEnum) value).getAction();
                }
                if ((key instanceof SeedlingHostEnum) && (value instanceof Boolean)) {
                    map.put(String.valueOf(key.getHostId()), value);
                }
            }
        }
        if (map != null) {
            jSONObject.put(KEY_SHOW_HOST_MAP, new JSONObject(map));
        }
        Map<SeedlingHostEnum, Boolean> lockScreenShowHostMap = seedlingCardOptions.getLockScreenShowHostMap();
        if (lockScreenShowHostMap == null) {
            map2 = null;
        } else {
            map2 = new HashMap();
            for (Map.Entry<SeedlingHostEnum, Boolean> entry2 : lockScreenShowHostMap.entrySet()) {
                SeedlingHostEnum key2 = entry2.getKey();
                Object value2 = entry2.getValue();
                if ((key2 instanceof PanelActionEnum) && (value2 instanceof CancelPanelActionConfigEnum)) {
                    ((CancelPanelActionConfigEnum) value2).getAction();
                }
                if ((key2 instanceof SeedlingHostEnum) && (value2 instanceof Boolean)) {
                    map2.put(String.valueOf(key2.getHostId()), value2);
                }
            }
        }
        if (map2 != null) {
            jSONObject.put(KEY_LOCK_SCREEN_SHOW_HOST_MAP, new JSONObject(map2));
        }
        CancelPanelActionConfigEnum cancelPanelActionConfig = seedlingCardOptions.getCancelPanelActionConfig();
        if (cancelPanelActionConfig != null) {
            jSONObject.put(KEY_CANCEL_PANEL_ACTION_CONFIG, cancelPanelActionConfig.getAction());
        }
        Map<PanelActionEnum, CancelPanelActionConfigEnum> panelActionConfigMap = seedlingCardOptions.getPanelActionConfigMap();
        if (panelActionConfigMap != null) {
            map3 = new HashMap();
            for (Map.Entry<PanelActionEnum, CancelPanelActionConfigEnum> entry3 : panelActionConfigMap.entrySet()) {
                Enum key3 = entry3.getKey();
                CancelPanelActionConfigEnum value3 = entry3.getValue();
                if ((key3 instanceof PanelActionEnum) && (value3 instanceof CancelPanelActionConfigEnum)) {
                    CancelPanelActionConfigEnum cancelPanelActionConfigEnum = value3;
                    cancelPanelActionConfigEnum.getAction();
                    map3.put(String.valueOf(((PanelActionEnum) key3).getAction()), Integer.valueOf(cancelPanelActionConfigEnum.getAction()));
                } else if ((key3 instanceof SeedlingHostEnum) && (value3 instanceof Integer)) {
                    map3.put(String.valueOf(((SeedlingHostEnum) key3).getHostId()), value3);
                }
            }
        }
        if (map3 != null) {
            jSONObject.put(KEY_PANEL_ACTION_CONFIG_MAP, new JSONObject(map3));
        }
        Integer controlAction = seedlingCardOptions.getControlAction();
        if (controlAction != null) {
            jSONObject.put(KEY_CONTROL_ACTION, controlAction.intValue());
        }
        jSONObject.put(IntelligentManager.KEY_REMIND_TYPE, seedlingCardOptions.getRemindType());
        jSONObject.put(KEY_SHOULD_FOCUS, seedlingCardOptions.getShouldFocus());
        Long focusTimestamp = seedlingCardOptions.getFocusTimestamp();
        jSONObject.put(KEY_FOCUS_TIMESTAMP, focusTimestamp != null ? focusTimestamp.longValue() : System.currentTimeMillis());
        Map<String, Object> extensibleActionMap = seedlingCardOptions.getExtensibleActionMap();
        if (extensibleActionMap != null) {
            JSONObject jSONObject2 = new JSONObject();
            Iterator<T> it = extensibleActionMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry4 = (Map.Entry) it.next();
                jSONObject2.put((String) entry4.getKey(), entry4.getValue());
            }
            jSONObject.put(KEY_EXTENSIBLE_ACTION, jSONObject2);
        }
        return jSONObject;
    }

    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public SeedlingCardOptions to(JSONObject jSONObject) {
        SeedlingHostEnum seedlingHostEnumCreate;
        SeedlingHostEnum seedlingHostEnumCreate2;
        SeedlingCardOptions seedlingCardOptions = new SeedlingCardOptions(null, null, false, null, false, null, null, null, null, null, null, null, 0, false, null, null, 65535, null);
        seedlingCardOptions.setPageId(jSONObject.optString(KEY_PAGE_ID));
        seedlingCardOptions.setMilestone(jSONObject.optBoolean("isMilestone"));
        seedlingCardOptions.setRequestShowPanel(Boolean.valueOf(jSONObject.optBoolean(KEY_REQUEST_SHOW_PANEL)));
        seedlingCardOptions.setRequestHideStatusBar(jSONObject.optBoolean(KEY_REQUEST_HIDE_STATUS_BAR));
        seedlingCardOptions.setGrade(Integer.valueOf(jSONObject.optInt(KEY_GRADE)));
        seedlingCardOptions.setDataSourcePkgName(jSONObject.optString(KEY_DATA_SOURCE_PKG_NAME));
        Object objOpt = jSONObject.opt(KEY_NOTIFICATION_ID_LIST);
        seedlingCardOptions.setNotificationIdList(objOpt instanceof List ? (List) objOpt : null);
        Object objOpt2 = jSONObject.opt(KEY_SHOW_HOST_MAP);
        Map map = objOpt2 instanceof Map ? (Map) objOpt2 : null;
        if (map != null) {
            HashMap map2 = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof Integer) {
                    PanelActionEnum.Companion.create(Integer.parseInt((String) entry.getKey()));
                    CancelPanelActionConfigEnum.Companion.create(((Number) value).intValue());
                } else if ((value instanceof Boolean) && (seedlingHostEnumCreate2 = SeedlingHostEnum.Companion.create(Integer.parseInt((String) entry.getKey()))) != null) {
                    map2.put(seedlingHostEnumCreate2, value);
                }
            }
            seedlingCardOptions.setShowHostMap(map2);
        }
        Object objOpt3 = jSONObject.opt(KEY_LOCK_SCREEN_SHOW_HOST_MAP);
        Map map3 = objOpt3 instanceof Map ? (Map) objOpt3 : null;
        if (map3 != null) {
            HashMap map4 = new HashMap();
            for (Map.Entry entry2 : map3.entrySet()) {
                Object value2 = entry2.getValue();
                if (value2 instanceof Integer) {
                    PanelActionEnum.Companion.create(Integer.parseInt((String) entry2.getKey()));
                    CancelPanelActionConfigEnum.Companion.create(((Number) value2).intValue());
                } else if ((value2 instanceof Boolean) && (seedlingHostEnumCreate = SeedlingHostEnum.Companion.create(Integer.parseInt((String) entry2.getKey()))) != null) {
                    map4.put(seedlingHostEnumCreate, value2);
                }
            }
            seedlingCardOptions.setLockScreenShowHostMap(map4);
        }
        Object objOpt4 = jSONObject.opt(KEY_CANCEL_PANEL_ACTION_CONFIG);
        String str = objOpt4 instanceof String ? (String) objOpt4 : null;
        if (str != null) {
            seedlingCardOptions.setCancelPanelActionConfig(CancelPanelActionConfigEnum.Companion.create(Integer.parseInt(str)));
        }
        Object objOpt5 = jSONObject.opt(KEY_PANEL_ACTION_CONFIG_MAP);
        Map map5 = objOpt5 instanceof Map ? (Map) objOpt5 : null;
        if (map5 != null) {
            HashMap map6 = new HashMap();
            for (Map.Entry entry3 : map5.entrySet()) {
                Object value3 = entry3.getValue();
                if (value3 instanceof Integer) {
                    PanelActionEnum panelActionEnumCreate = PanelActionEnum.Companion.create(Integer.parseInt((String) entry3.getKey()));
                    CancelPanelActionConfigEnum cancelPanelActionConfigEnumCreate = CancelPanelActionConfigEnum.Companion.create(((Number) value3).intValue());
                    if (panelActionEnumCreate != null && cancelPanelActionConfigEnumCreate != null) {
                        map6.put(panelActionEnumCreate, cancelPanelActionConfigEnumCreate);
                    }
                } else if (value3 instanceof Boolean) {
                    SeedlingHostEnum.Companion.create(Integer.parseInt((String) entry3.getKey()));
                }
            }
            seedlingCardOptions.setPanelActionConfigMap(map6);
        }
        if (jSONObject.has(KEY_CONTROL_ACTION)) {
            seedlingCardOptions.setControlAction(Integer.valueOf(jSONObject.optInt(KEY_CONTROL_ACTION)));
        }
        seedlingCardOptions.setRemindType(jSONObject.optInt(IntelligentManager.KEY_REMIND_TYPE, 0));
        seedlingCardOptions.setShouldFocus(jSONObject.optBoolean(KEY_SHOULD_FOCUS, false));
        seedlingCardOptions.setFocusTimestamp(Long.valueOf(jSONObject.optLong(KEY_FOCUS_TIMESTAMP, System.currentTimeMillis())));
        Object objOpt6 = jSONObject.opt(KEY_EXTENSIBLE_ACTION);
        seedlingCardOptions.setExtensibleActionMap(objOpt6 instanceof Map ? (Map) objOpt6 : null);
        return seedlingCardOptions;
    }

    public final SeedlingCardOptions upkJsToOptions(JSONObject jSONObject) throws NumberFormatException {
        SeedlingCardOptions seedlingCardOptions = new SeedlingCardOptions(null, null, false, null, false, null, null, null, null, null, null, null, 0, false, null, null, 65535, null);
        if (jSONObject.has(KEY_PAGE_ID)) {
            seedlingCardOptions.setPageId(jSONObject.optString(KEY_PAGE_ID));
        }
        if (jSONObject.has(KEY_DATA_SOURCE_PKG_NAME)) {
            seedlingCardOptions.setDataSourcePkgName(jSONObject.optString(KEY_DATA_SOURCE_PKG_NAME));
        }
        if (jSONObject.has("isMilestone")) {
            seedlingCardOptions.setMilestone(jSONObject.optBoolean("isMilestone"));
        }
        if (jSONObject.has(KEY_REQUEST_SHOW_PANEL)) {
            seedlingCardOptions.setRequestShowPanel(Boolean.valueOf(jSONObject.optBoolean(KEY_REQUEST_SHOW_PANEL)));
        }
        if (jSONObject.has(KEY_REQUEST_HIDE_STATUS_BAR)) {
            seedlingCardOptions.setRequestHideStatusBar(jSONObject.optBoolean(KEY_REQUEST_HIDE_STATUS_BAR));
        }
        if (jSONObject.has(KEY_GRADE_IN_UPK)) {
            seedlingCardOptions.setGrade(Integer.valueOf(jSONObject.optInt(KEY_GRADE_IN_UPK)));
        }
        if (jSONObject.has(KEY_NOTIFICATION_ID_LIST)) {
            try {
                JSONArray jSONArray = (JSONArray) jSONObject.opt(KEY_NOTIFICATION_ID_LIST);
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add((Integer) jSONArray.get(i));
                }
                seedlingCardOptions.setNotificationIdList(arrayList);
            } catch (Exception e) {
                SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("upkJsToOptions KEY_NOTIFICATION_ID_LIST ", e.getMessage(), Logger.INSTANCE, TAG);
            }
        }
        if (jSONObject.has(KEY_SHOW_HOST_MAP)) {
            try {
                JSONObject jSONObject2 = (JSONObject) jSONObject.opt(KEY_SHOW_HOST_MAP);
                Iterator<String> itKeys = jSONObject2.keys();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Boolean bool = (Boolean) jSONObject2.opt(next);
                    bool.booleanValue();
                    next.getClass();
                    linkedHashMap.put(SeedlingHostEnum.Companion.create(Integer.parseInt(next)), bool);
                }
                seedlingCardOptions.setShowHostMap(linkedHashMap);
            } catch (Exception e2) {
                SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("upkJsToOptions KEY_SHOW_HOST_MAP ", e2.getMessage(), Logger.INSTANCE, TAG);
            }
        }
        if (jSONObject.has(KEY_LOCK_SCREEN_SHOW_HOST_MAP)) {
            try {
                JSONObject jSONObject3 = (JSONObject) jSONObject.opt(KEY_LOCK_SCREEN_SHOW_HOST_MAP);
                Iterator<String> itKeys2 = jSONObject3.keys();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    Boolean bool2 = (Boolean) jSONObject3.opt(next2);
                    bool2.booleanValue();
                    next2.getClass();
                    linkedHashMap2.put(SeedlingHostEnum.Companion.create(Integer.parseInt(next2)), bool2);
                }
                seedlingCardOptions.setLockScreenShowHostMap(linkedHashMap2);
            } catch (Exception e3) {
                SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("upkJsToOptions KEY_LOCK_SCREEN_SHOW_HOST_MAP ", e3.getMessage(), Logger.INSTANCE, TAG);
            }
        }
        if (jSONObject.has(KEY_PANEL_ACTION_CONFIG_MAP)) {
            try {
                JSONObject jSONObject4 = (JSONObject) jSONObject.opt(KEY_PANEL_ACTION_CONFIG_MAP);
                Iterator<String> itKeys3 = jSONObject4.keys();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    int iIntValue = ((Integer) jSONObject4.opt(next3)).intValue();
                    next3.getClass();
                    linkedHashMap3.put(PanelActionEnum.Companion.create(Integer.parseInt(next3)), CancelPanelActionConfigEnum.Companion.create(iIntValue));
                }
                seedlingCardOptions.setPanelActionConfigMap(linkedHashMap3);
            } catch (Exception e4) {
                SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("upkJsToOptions KEY_PANEL_ACTION_CONFIG_MAP ", e4.getMessage(), Logger.INSTANCE, TAG);
            }
        }
        if (jSONObject.has(KEY_CONTROL_ACTION)) {
            seedlingCardOptions.setControlAction(Integer.valueOf(jSONObject.optInt(KEY_CONTROL_ACTION)));
        }
        if (jSONObject.has(KEY_REMIND_TYPE_IN_UPK)) {
            seedlingCardOptions.setRemindType(jSONObject.optInt(KEY_REMIND_TYPE_IN_UPK, 0));
        }
        if (jSONObject.has(KEY_SHOULD_FOCUS_IN_UPK)) {
            seedlingCardOptions.setShouldFocus(jSONObject.optBoolean(KEY_SHOULD_FOCUS_IN_UPK, false));
        }
        if (jSONObject.has(KEY_FOCUS_TIMESTAMP_IN_UPK)) {
            seedlingCardOptions.setFocusTimestamp(Long.valueOf(jSONObject.optLong(KEY_FOCUS_TIMESTAMP_IN_UPK, System.currentTimeMillis())));
        }
        if (jSONObject.has(KEY_EXTENSIBLE_ACTION_IN_UPK)) {
            try {
                JSONObject jSONObject5 = (JSONObject) jSONObject.opt(KEY_EXTENSIBLE_ACTION_IN_UPK);
                Iterator<String> itKeys4 = jSONObject5.keys();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                while (itKeys4.hasNext()) {
                    String next4 = itKeys4.next();
                    Object objOpt = jSONObject5.opt(next4);
                    next4.getClass();
                    linkedHashMap4.put(next4, objOpt);
                }
                seedlingCardOptions.setExtensibleActionMap(linkedHashMap4);
            } catch (Exception e5) {
                SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("upkJsToOptions KEY_EXTENSIBLE_ACTION_IN_UPK ", e5.getMessage(), Logger.INSTANCE, TAG);
            }
        }
        return seedlingCardOptions;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
