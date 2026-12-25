package com.heytap.mcs.extend.hangviews.config;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.heytap.mcs.extend.hangviews.util.HangViewsLog;
import com.heytap.mcs.extend.hangviews.util.HangViewsWorker;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HangViewsConfigRepository {
    public static final Uri URI_BUTTON_CONFIGURE = Settings.Global.getUriFor(HangViewsConstants.KEY_GROUP_SILENT_BUTTON_CONFIGURE);
    public static final Uri URI_CHANNEL_WHITELIST = Settings.Global.getUriFor(HangViewsConstants.KEY_GROUP_SILENT_CHANNEL_WHITELIST);
    public final Context appContext;
    public final GroupNotificationHangViewsConfig config;
    public final AnonymousClass1 observer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.heytap.mcs.extend.hangviews.config.HangViewsConfigRepository$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContentObserver {
        public AnonymousClass1() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            HangViewsConfigRepository$1$$ExternalSyntheticLambda0 hangViewsConfigRepository$1$$ExternalSyntheticLambda0 = new HangViewsConfigRepository$1$$ExternalSyntheticLambda0();
            hangViewsConfigRepository$1$$ExternalSyntheticLambda0.f$0 = this;
            hangViewsConfigRepository$1$$ExternalSyntheticLambda0.f$1 = uri;
            VarHandle.storeStoreFence();
            ((ThreadPoolExecutor) HangViewsWorker.EXECUTOR).execute(hangViewsConfigRepository$1$$ExternalSyntheticLambda0);
        }
    }

    public HangViewsConfigRepository(Context context) {
        GroupNotificationHangViewsConfig groupNotificationHangViewsConfig = new GroupNotificationHangViewsConfig();
        groupNotificationHangViewsConfig.deviceTotalHangAmount = 0;
        groupNotificationHangViewsConfig.deviceTotalAmount = 0;
        groupNotificationHangViewsConfig.itemConfigs = new GroupNotificationHangViewsItemConfig[0];
        this.config = groupNotificationHangViewsConfig;
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        applicationContext.getContentResolver().registerContentObserver(URI_BUTTON_CONFIGURE, false, anonymousClass1);
        applicationContext.getContentResolver().registerContentObserver(URI_CHANNEL_WHITELIST, false, anonymousClass1);
        reloadButtonConfigure();
        reloadWhitelist();
    }

    public GroupNotificationHangViewsConfig getConfig() {
        return this.config;
    }

    public final String readGlobalString(String str) {
        try {
            return Settings.Global.getString(this.appContext.getContentResolver(), str);
        } catch (Throwable th) {
            HangViewsLog.e("Settings.Global.getString failed key=".concat(str), th);
            return null;
        }
    }

    public final void reloadButtonConfigure() {
        int i;
        int iOptInt;
        JSONObject jSONObject;
        String globalString = readGlobalString(HangViewsConstants.KEY_GROUP_SILENT_BUTTON_CONFIGURE);
        int iOptInt2 = 0;
        if (globalString == null || globalString.trim().isEmpty()) {
            i = 0;
        } else {
            try {
                jSONObject = new JSONObject(globalString.trim());
                iOptInt = jSONObject.optInt(HangViewsConstants.JSON_DEVICE_TOTAL_AMOUNT, 0);
            } catch (Exception e) {
                e = e;
                iOptInt = 0;
            }
            try {
                iOptInt2 = jSONObject.optInt(HangViewsConstants.JSON_NUMBER_APP_BUTTON, 0);
            } catch (Exception e2) {
                e = e2;
                HangViewsLog.e("parse device limit failed", e);
                i = iOptInt2;
                iOptInt2 = iOptInt;
                this.config.deviceTotalAmount = iOptInt2;
                this.config.deviceTotalHangAmount = i;
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("reload button configure raw=", globalString, " deviceTotalAmount=");
                sbM.append(this.config.deviceTotalAmount);
                sbM.append(" deviceTotalHangAmount=");
                sbM.append(this.config.deviceTotalHangAmount);
                HangViewsLog.d(sbM.toString());
            }
            i = iOptInt2;
            iOptInt2 = iOptInt;
        }
        this.config.deviceTotalAmount = iOptInt2;
        this.config.deviceTotalHangAmount = i;
        StringBuilder sbM2 = ActivityResultRegistry$$ExternalSyntheticOutline0.m("reload button configure raw=", globalString, " deviceTotalAmount=");
        sbM2.append(this.config.deviceTotalAmount);
        sbM2.append(" deviceTotalHangAmount=");
        sbM2.append(this.config.deviceTotalHangAmount);
        HangViewsLog.d(sbM2.toString());
    }

    public final void reloadWhitelist() {
        GroupNotificationHangViewsItemConfig[] groupNotificationHangViewsItemConfigArr;
        JSONArray jSONArray;
        String globalString = readGlobalString(HangViewsConstants.KEY_GROUP_SILENT_CHANNEL_WHITELIST);
        GroupNotificationHangViewsConfig groupNotificationHangViewsConfig = this.config;
        if (globalString == null || globalString.trim().isEmpty()) {
            groupNotificationHangViewsItemConfigArr = new GroupNotificationHangViewsItemConfig[0];
        } else {
            try {
                Object objNextValue = new JSONTokener(globalString.trim()).nextValue();
                if (objNextValue instanceof JSONArray) {
                    jSONArray = (JSONArray) objNextValue;
                } else if (objNextValue instanceof JSONObject) {
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(objNextValue);
                    jSONArray = jSONArray2;
                } else {
                    jSONArray = null;
                }
                if (jSONArray == null) {
                    groupNotificationHangViewsItemConfigArr = new GroupNotificationHangViewsItemConfig[0];
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            arrayList.add(HangViewsConfigParser.parseItem(jSONObjectOptJSONObject));
                        }
                    }
                    groupNotificationHangViewsItemConfigArr = (GroupNotificationHangViewsItemConfig[]) arrayList.toArray(new GroupNotificationHangViewsItemConfig[0]);
                }
            } catch (Exception e) {
                HangViewsLog.e("parse whitelist failed", e);
                groupNotificationHangViewsItemConfigArr = new GroupNotificationHangViewsItemConfig[0];
            }
        }
        groupNotificationHangViewsConfig.itemConfigs = groupNotificationHangViewsItemConfigArr;
        HangViewsLog.d("whitelist raw=" + globalString);
        HangViewsLog.d("whitelist size=" + this.config.itemConfigs.length);
        for (GroupNotificationHangViewsItemConfig groupNotificationHangViewsItemConfig : this.config.itemConfigs) {
            HangViewsLog.d("whitelist item pkg=" + groupNotificationHangViewsItemConfig.packageName + " countOneDay=" + groupNotificationHangViewsItemConfig.countOneDay + " duration=" + groupNotificationHangViewsItemConfig.duration + " minNumber=" + groupNotificationHangViewsItemConfig.minNumber + " white=" + groupNotificationHangViewsItemConfig.newChannelWhitelist + " black=" + groupNotificationHangViewsItemConfig.newChannelBlacklist + " other=" + groupNotificationHangViewsItemConfig.otherEnabled);
        }
    }
}
