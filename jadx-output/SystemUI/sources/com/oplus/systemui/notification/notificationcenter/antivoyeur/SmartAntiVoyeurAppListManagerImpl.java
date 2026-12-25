package com.oplus.systemui.notification.notificationcenter.antivoyeur;

import android.content.Context;
import android.provider.Settings;
import android.util.Log;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.oplus.app.OPlusAccessControlManager;
import com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SmartAntiVoyeurAppListManagerImpl implements SmartAntiVoyeurAppListManager {
    public static final Companion Companion = new Companion();
    private static final String SMART_ANTI_VOYEUR_APP_LIST = "smart_anti_voyeur_app_list";
    private static final String TAG = "SmartAntiVoyeurAppListManager";
    private final AntiVoyeurConfig config;
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public SmartAntiVoyeurAppListManagerImpl(Context context, AntiVoyeurConfig antiVoyeurConfig) {
        this.context = context;
        this.config = antiVoyeurConfig;
    }

    private final String getAppListStr() {
        return Settings.Secure.getStringForUser(this.context.getContentResolver(), SMART_ANTI_VOYEUR_APP_LIST, -2);
    }

    private final void setAppListStr(String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(this.context.getUserId(), "appListStr(", "):changed", "SmartAntiVoyeurAppListManager-->", "SystemUi--Notification");
        }
        Settings.Secure.putStringForUser(this.context.getContentResolver(), SMART_ANTI_VOYEUR_APP_LIST, str, -2);
    }

    public final Map<String, Boolean> getAllAntiVoyeurAppsMap() {
        String appListStr = getAppListStr();
        if (appListStr == null) {
            appListStr = "{}";
        }
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(appListStr);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, Boolean.valueOf(jSONObject.getBoolean(next)));
            }
            return map;
        } catch (JSONException unused) {
            LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, "loadString is illegal!", null, 8);
            return map;
        }
    }

    public final boolean getAppEncryptSwitchState() {
        OPlusAccessControlManager oPlusAccessControlManager = OPlusAccessControlManager.getInstance();
        int i = OPlusAccessControlManager.USER_CURRENT;
        return oPlusAccessControlManager.getAccessControlEnabled("type_encrypt", i) && !OPlusAccessControlManager.getInstance().getAccessControlAppsInfo("type_encrypt", i).isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b2  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.oplus.systemui.statusbar.phone.OplusOnePartProvider$failedBundle$1] */
    /* JADX WARN: Type inference failed for: r10v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void notifyEncryptAppsChange() {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.notificationcenter.antivoyeur.SmartAntiVoyeurAppListManagerImpl.notifyEncryptAppsChange():void");
    }

    @Override // com.oplus.systemui.notification.notificationcenter.antivoyeur.SmartAntiVoyeurAppListManager
    public void notifyPkgRemoved(String str, boolean z) {
        JSONObject jSONObject;
        List listEmptyList;
        List listEmptyList2;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", KeyguardSettingProvider$$ExternalSyntheticOutline0.m("notifyPkgRemoved:: pkg = ", str, ", isMultiApps = ", z, "SmartAntiVoyeurAppListManager-->"));
        }
        String appListStr = getAppListStr();
        try {
            jSONObject = appListStr == null ? new JSONObject() : new JSONObject(appListStr);
        } catch (JSONException unused) {
            LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, "loadString is illegal!", null, 8);
            jSONObject = null;
        }
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                next.getClass();
                List<String> listSplit = new Regex(" ").split(next, 0);
                if (listSplit.isEmpty()) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                } else {
                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                    while (listIterator.hasPrevious()) {
                        if (listIterator.previous().length() != 0) {
                            listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                String str2 = ((String[]) listEmptyList.toArray(new String[0]))[0];
                List<String> listSplit2 = new Regex(" ").split(next, 0);
                if (listSplit2.isEmpty()) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                } else {
                    ListIterator<String> listIterator2 = listSplit2.listIterator(listSplit2.size());
                    while (listIterator2.hasPrevious()) {
                        if (listIterator2.previous().length() != 0) {
                            listEmptyList2 = CollectionsKt___CollectionsKt.take(listSplit2, listIterator2.nextIndex() + 1);
                            break;
                        }
                    }
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                int i = Integer.parseInt(((String[]) listEmptyList2.toArray(new String[0]))[1]) / 100000;
                boolean zStartsWith = str != null ? StringsKt__StringsJVMKt.startsWith(str2, str, false) : false;
                if (zStartsWith && !z) {
                    itKeys.remove();
                } else if (zStartsWith && i == 999) {
                    itKeys.remove();
                }
            }
            setAppListStr(jSONObject.toString());
        }
    }

    public final void removeAllEncryptedAppFromSettings() {
        String appListStr = getAppListStr();
        try {
            JSONObject jSONObject = appListStr != null ? new JSONObject(appListStr) : new JSONObject();
            Iterator it = jSONObject.keySet().iterator();
            while (it.hasNext()) {
                if (jSONObject.getBoolean((String) it.next())) {
                    it.remove();
                }
            }
            setAppListStr(jSONObject.toString());
        } catch (JSONException unused) {
            LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, "loadString is illegal!", null, 8);
        }
    }

    public final void setAllAntiVoyeurApps(List<AppInfo> list, boolean z) throws JSONException {
        String appListStr = getAppListStr();
        try {
            JSONObject jSONObject = appListStr != null ? new JSONObject(appListStr) : new JSONObject();
            for (AppInfo appInfo : list) {
                if (z) {
                    jSONObject.put(appInfo.getPackageAndUid(), appInfo.isEncrypted);
                } else {
                    jSONObject.remove(appInfo.getPackageAndUid());
                }
            }
            setAppListStr(jSONObject.toString());
        } catch (JSONException unused) {
            LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, "loadString is illegal!", null, 8);
        }
    }
}
