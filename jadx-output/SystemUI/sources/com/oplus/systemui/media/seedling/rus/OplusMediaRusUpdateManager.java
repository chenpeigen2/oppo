package com.oplus.systemui.media.seedling.rus;

import android.annotation.SuppressLint;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.RemoteException;
import android.provider.Settings;
import com.android.systemui.DependencyEx;
import com.android.systemui.media.controls.models.OplusMediaDataModel;
import com.android.systemui.recordissue.IssueRecordingState;
import com.oplus.systemui.media.controls.pipeline.MediaActionPrioritySelector;
import com.oplus.systemui.media.controls.pipeline.MediaActionPrioritySelectorImpl;
import com.oplus.systemui.media.seedling.OplusMediaSeedlingController$mediaDataUpdateListener$1$$ExternalSyntheticOutline0;
import com.oplus.systemui.receiver.RomUpdateReceiver;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusMediaRusUpdateManager {
    private static final String ACTION_ROM_UPDATE_CONFIG_SUCCESS = "oplus.intent.action.ROM_UPDATE_CONFIG_SUCCESS";
    private static final String COLUMN_NAME_VERSION = "version";
    private static final String COLUMN_NAME_XML = "xml";
    private static final String COMPONENT_SAFE_PERMISSION = "oplus.permission.OPLUS_COMPONENT_SAFE";
    private static final String DEFAULT_XML_VALUE = "";
    private static final String KEY_MEDIA_SEEDLING_SPECTRUM_DISABLE_ANIM = "media_fluid_disable_anim";
    public static final String OPLUS_MEDIA_CONTROLLER_CONFIG = "app_systemui_oplus_media_controller_config";
    private static final String OPLUS_MEDIA_CONTROLLER_CONFIG_SP = "oplus_media_controller_config_sp";
    private static final String ROM_UPDATE_CONFIG_LIST = "ROM_UPDATE_CONFIG_LIST";
    private static final String RUS_ACTION_INDEX_KEY = "rus_action_index_key";
    private static final String RUS_ACTION_RULE_KEY = "rus_action_rule_key";
    private static final String RUS_ACTION_RULE_QS_KEY = "rus_action_rule_qs_key";
    private static final String RUS_BLACKLIST_KEY = "rus_blacklist_key";
    private static final String RUS_IMMERSIVE_FULL_BG_KEY = "rus_immersive_full_bg_key";
    private static final String RUS_LOCATION_VERSION_KEY = "rus_location_version_key";
    private static final String RUS_LYRIC_ENABLE_KEY = "rus_lyric_enable_key";
    private static final String RUS_LYRIC_ENTRANCE_KEY = "rus_lyric_entrance_key";
    private static final String RUS_OPLUS_ACTION_CONFIG_KEY = "rus_oplus_action_config_key";
    private static final String RUS_WHITELIST_KEY = "rus_content_key";
    public static final String TAG = "OplusMediaRusUpdateManager";
    private static final String TAG_BLACKLIST = "excludeList";
    private static final String TAG_CONFIG = "config";
    private static final String TAG_PACKAGENAME = "packageName";
    private static final String TAG_POLICY = "policy";
    private static final String TAG_VERSION = "version";
    private static final String TAG_WHITELIST = "whitelist";

    @SuppressLint({"StaticFieldLeak"})
    private static volatile OplusMediaRusUpdateManager instance;
    private Handler mBgHandler = SystemUIThreadUtil.getWorkHandler();
    private final IReceiverListener mRomUpdateReceiver;
    public static final Companion Companion = new Companion();
    public static final Uri ROM_UPDATE_CONTENT_URI = Uri.parse("content://com.oplus.romupdate.provider.db/update_list");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusMediaRusUpdateManager getInstance() {
            OplusMediaRusUpdateManager oplusMediaRusUpdateManager;
            OplusMediaRusUpdateManager oplusMediaRusUpdateManager2 = OplusMediaRusUpdateManager.instance;
            if (oplusMediaRusUpdateManager2 != null) {
                return oplusMediaRusUpdateManager2;
            }
            synchronized (this) {
                oplusMediaRusUpdateManager = OplusMediaRusUpdateManager.instance;
                if (oplusMediaRusUpdateManager == null) {
                    oplusMediaRusUpdateManager = new OplusMediaRusUpdateManager();
                    OplusMediaRusUpdateManager.instance = oplusMediaRusUpdateManager;
                }
            }
            return oplusMediaRusUpdateManager;
        }
    }

    public OplusMediaRusUpdateManager() {
        OplusMediaRusUpdateManager$mRomUpdateReceiver$1 oplusMediaRusUpdateManager$mRomUpdateReceiver$1 = new OplusMediaRusUpdateManager$mRomUpdateReceiver$1();
        oplusMediaRusUpdateManager$mRomUpdateReceiver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRomUpdateReceiver = oplusMediaRusUpdateManager$mRomUpdateReceiver$1;
    }

    public static final String access$getDataFromProvider(OplusMediaRusUpdateManager oplusMediaRusUpdateManager, Context context) {
        String[] strArr = {"version", COLUMN_NAME_XML};
        String[] strArr2 = {OPLUS_MEDIA_CONTROLLER_CONFIG};
        try {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                Uri uri = ROM_UPDATE_CONTENT_URI;
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                cursorQuery = contentProviderClientAcquireUnstableContentProviderClient != null ? contentProviderClientAcquireUnstableContentProviderClient.query(uri, strArr, "filtername=?", strArr2, null) : null;
            } catch (RemoteException e) {
                OplusNotificationLogger.logMediaSeedling(TAG, "We can not get Filtrate app data from provider,because of " + e.getMessage());
                if (0 != 0) {
                    cursorQuery.close();
                }
            }
            if (cursorQuery == null || cursorQuery.getCount() <= 0) {
                OplusNotificationLogger.logMediaSeedling(TAG, "The Filtrate app cursor is null !!!");
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return "";
                }
                return "";
            }
            int columnIndex = cursorQuery.getColumnIndex(COLUMN_NAME_XML);
            cursorQuery.moveToNext();
            String string = cursorQuery.getString(columnIndex);
            cursorQuery.close();
            return string;
        } finally {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:0|2|(5:162|3|152|4|5)|(8:7|(2:9|(5:11|109|141|110|111)(10:12|145|13|14|15|16|109|141|110|111))(9:21|160|22|(3:24|25|26)(1:15)|16|109|141|110|111)|127|(1:129)|130|(1:132)(1:133)|134|(2:136|137)(1:165))|164|112|143|113|114|147|115|116|(0)(0)|134|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x024c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x024f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0250, code lost:
    
        r1 = r23;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$parseAndPostApply(com.oplus.systemui.media.seedling.rus.OplusMediaRusUpdateManager r24, android.content.Context r25, int r26, java.lang.String r27, java.lang.String r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.seedling.rus.OplusMediaRusUpdateManager.access$parseAndPostApply(com.oplus.systemui.media.seedling.rus.OplusMediaRusUpdateManager, android.content.Context, int, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        r0 = java.lang.Integer.parseInt(r3.nextText());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int access$parseVersion(com.oplus.systemui.media.seedling.rus.OplusMediaRusUpdateManager r5, java.lang.String r6) throws java.lang.Throwable {
        /*
            r5 = 1
            r0 = 0
            if (r6 == 0) goto Ld
            int r1 = r6.length()
            if (r1 != 0) goto Lb
            goto Ld
        Lb:
            r1 = r0
            goto Le
        Ld:
            r1 = r5
        Le:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "parseVersion "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "OplusMediaRusUpdateManager"
            com.oplusos.systemui.notification.logger.OplusNotificationLogger.logMediaSeedling(r2, r1)
            if (r6 == 0) goto La2
            int r1 = r6.length()
            if (r1 != 0) goto L2c
            goto La2
        L2c:
            r1 = 0
            org.xmlpull.v1.XmlPullParserFactory r3 = org.xmlpull.v1.XmlPullParserFactory.newInstance()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
            org.xmlpull.v1.XmlPullParser r3 = r3.newPullParser()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
            java.io.StringReader r4 = new java.io.StringReader     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6a
            r3.setInput(r4)     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c
            r6 = -1
        L3e:
            if (r6 == r5) goto L64
            r1 = 2
            if (r6 != r1) goto L5f
            java.lang.String r6 = r3.getName()     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c
            java.lang.String r1 = "version"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c
            if (r6 == 0) goto L5f
            java.lang.String r5 = r3.nextText()     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c
            int r0 = java.lang.Integer.parseInt(r5)     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c
            goto L64
        L59:
            r5 = move-exception
            r1 = r4
            goto L9c
        L5c:
            r5 = move-exception
            r1 = r4
            goto L6b
        L5f:
            int r6 = r3.next()     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c
            goto L3e
        L64:
            r4.close()
            goto L89
        L68:
            r5 = move-exception
            goto L9c
        L6a:
            r5 = move-exception
        L6b:
            java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L68
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L68
            r6.<init>()     // Catch: java.lang.Throwable -> L68
            java.lang.String r3 = "parseXML exception: "
            r6.append(r3)     // Catch: java.lang.Throwable -> L68
            r6.append(r5)     // Catch: java.lang.Throwable -> L68
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Throwable -> L68
            com.oplusos.systemui.notification.logger.OplusNotificationLogger.logMediaSeedling(r2, r5)     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L89
            r1.close()
        L89:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "parseVersion result: "
            r5.<init>(r6)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            com.oplusos.systemui.notification.logger.OplusNotificationLogger.logMediaSeedling(r2, r5)
            return r0
        L9c:
            if (r1 == 0) goto La1
            r1.close()
        La1:
            throw r5
        La2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.seedling.rus.OplusMediaRusUpdateManager.access$parseVersion(com.oplus.systemui.media.seedling.rus.OplusMediaRusUpdateManager, java.lang.String):int");
    }

    public static final void access$updateRusData(OplusMediaRusUpdateManager oplusMediaRusUpdateManager, Context context, List list) {
        Handler handler = oplusMediaRusUpdateManager.mBgHandler;
        if (handler != null) {
            OplusMediaRusUpdateManager$updateRusData$1 oplusMediaRusUpdateManager$updateRusData$1 = new OplusMediaRusUpdateManager$updateRusData$1();
            oplusMediaRusUpdateManager$updateRusData$1.$configList = list;
            oplusMediaRusUpdateManager$updateRusData$1.this$0 = oplusMediaRusUpdateManager;
            oplusMediaRusUpdateManager$updateRusData$1.$context = context;
            VarHandle.storeStoreFence();
            handler.post(oplusMediaRusUpdateManager$updateRusData$1);
        }
    }

    public static void applyConfig(MediaRusConfig mediaRusConfig) {
        if (!mediaRusConfig.getBlackList().isEmpty()) {
            ((OplusMediaDataModel) DependencyEx.sDependency.getDependency(OplusMediaDataModel.class)).setMediaControlBlackList(mediaRusConfig.getBlackList());
        }
        ((MediaActionPrioritySelectorImpl) MediaActionPrioritySelector.Companion.getInstance()).updatePkgActionsRule(mediaRusConfig.getPkgRuleMap(), mediaRusConfig.getPkgRuleQsMap(), mediaRusConfig.getActionIndexMap(), mediaRusConfig.getLyricEntranceMap(), mediaRusConfig.getActionConfigMap(), mediaRusConfig.getLyricEnableMap(), mediaRusConfig.getImmersiveFullBgMap());
        OplusNotificationLogger.logMediaSeedling(TAG, "applyConfig version=" + mediaRusConfig.getVersion());
    }

    public static void dealEndTag(String str, Set set, Set set2, List list, List list2, Map map, Map map2, Map map3, Map map4, Map map5, Map map6) {
        if (TAG_BLACKLIST.equals(str) && !list2.isEmpty()) {
            set.add(list2.toString());
            OplusNotificationLogger.logMediaSeedling(TAG, "parseSaveXmlValue blackList: " + list2);
            return;
        }
        if (TAG_WHITELIST.equals(str) && !list.isEmpty()) {
            OplusNotificationLogger.logMediaSeedling(TAG, "parseSaveXmlValue whiteList: " + list);
            set2.add(list.toString());
            return;
        }
        if (TAG_POLICY.equals(str)) {
            OplusNotificationLogger.logMediaSeedling(TAG, "parseSaveXmlValue pkgRuleMap: " + map + ", pkgRuleQsMap: " + map2 + " pkgIndexMap: " + map3 + " pkgLyricEntranceMap: " + map4 + " pkgLyricEnableMap:" + map5 + " pkgImmersiveFullBgMap:" + map6);
        }
    }

    public static Map getMapJSONFromSP(SharedPreferences sharedPreferences, String str) {
        String string = sharedPreferences.getString(str, "");
        if (string == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObject.getString(next));
            }
            return linkedHashMap;
        } catch (JSONException e) {
            OplusNotificationLogger.logMediaSeedling(TAG, "getMapJSONFromSP error key:" + str + IssueRecordingState.TAG_TITLE_DELIMITER + e.getMessage());
            return MapsKt__MapsKt.emptyMap();
        }
    }

    public static List parsePackageListFromStringSet(Set set) {
        int i;
        if (set == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, StringsKt__StringsKt.split$default(StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace((String) it.next(), "[", "", false), "]", "", false), " ", "", false), new String[]{","}, 0, 6));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static void saveDisableanimFromXml(Context context, XmlPullParser xmlPullParser) throws NumberFormatException {
        int i;
        String attributeValue = xmlPullParser.getAttributeValue(null, "disableAnim");
        OplusMediaSeedlingController$mediaDataUpdateListener$1$$ExternalSyntheticOutline0.m("disableAnim: ", attributeValue, TAG);
        try {
            attributeValue.getClass();
            i = Integer.parseInt(attributeValue);
        } catch (NumberFormatException e) {
            OplusMediaSeedlingController$mediaDataUpdateListener$1$$ExternalSyntheticOutline0.m("parse config fail ", e.getMessage(), TAG);
            i = 0;
        }
        Settings.Global.putInt(context.getContentResolver(), KEY_MEDIA_SEEDLING_SPECTRUM_DISABLE_ANIM, i);
    }

    public static void saveListToSP(Context context, Set set, Set set2, Map map, Map map2, Map map3, Map map4, Map map5, Map map6, Map map7, int i) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(OPLUS_MEDIA_CONTROLLER_CONFIG_SP, 0).edit();
        editorEdit.putStringSet(RUS_WHITELIST_KEY, set);
        editorEdit.putStringSet(RUS_BLACKLIST_KEY, set2);
        editorEdit.putString(RUS_ACTION_RULE_KEY, new JSONObject(map).toString());
        editorEdit.putString(RUS_ACTION_RULE_QS_KEY, new JSONObject(map2).toString());
        editorEdit.putString(RUS_ACTION_INDEX_KEY, new JSONObject(map3).toString());
        editorEdit.putString(RUS_LYRIC_ENTRANCE_KEY, new JSONObject(map4).toString());
        editorEdit.putString(RUS_LYRIC_ENABLE_KEY, new JSONObject(map5).toString());
        editorEdit.putString(RUS_IMMERSIVE_FULL_BG_KEY, new JSONObject(map6).toString());
        editorEdit.putString(RUS_OPLUS_ACTION_CONFIG_KEY, new JSONObject(map7).toString());
        editorEdit.putInt(RUS_LOCATION_VERSION_KEY, i);
        editorEdit.apply();
    }

    public final void initWhiteAndBlackListData(Context context) {
        OplusNotificationLogger.logMediaSeedling(TAG, "initWhiteListData");
        Handler handler = this.mBgHandler;
        if (handler != null) {
            OplusMediaRusUpdateManager$checkAndInitLocalData$1 oplusMediaRusUpdateManager$checkAndInitLocalData$1 = new OplusMediaRusUpdateManager$checkAndInitLocalData$1();
            oplusMediaRusUpdateManager$checkAndInitLocalData$1.this$0 = this;
            oplusMediaRusUpdateManager$checkAndInitLocalData$1.$context = context;
            VarHandle.storeStoreFence();
            handler.post(oplusMediaRusUpdateManager$checkAndInitLocalData$1);
        }
        RomUpdateReceiver companion = RomUpdateReceiver.Companion.getInstance();
        if (companion != null) {
            companion.addListener(this.mRomUpdateReceiver);
        }
        OplusNotificationLogger.logMediaSeedling(TAG, "the rusBroadcastReceiver Registered");
    }
}
