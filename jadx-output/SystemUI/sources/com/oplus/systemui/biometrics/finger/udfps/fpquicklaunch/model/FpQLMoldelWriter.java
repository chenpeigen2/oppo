package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model;

import android.content.Context;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLMoldelWriter {
    public static final Companion Companion = new Companion();
    public static final String KEY_FPQL_FIRST_ENTER = "fp_ql_first_enter_flag_key";
    public static final String KEY_FPQL_ITEM_POSITION_PREFIX = "fp_ql_item_key_item_position_key_";
    public static final String PROPERTY_DEBUG_FIRST_ENTER = "debug.fingerprint_quick_launch.first_enter";
    public static final String PROPERTY_DEBUG_MODE = "debug.fingerprint_quick_launch";
    public static final String TAG = "FpQLMoldelWriter";
    private Context mContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public FpQLMoldelWriter(Context context) {
        this.mContext = context;
    }

    public static ItemInfo parseToItemInfo(JsonObject jsonObject) {
        if (jsonObject == null) {
            return null;
        }
        ItemInfo itemInfo = new ItemInfo(0, 0);
        JsonElement jsonElement = jsonObject.get("packageName");
        if (jsonElement != null) {
            itemInfo.setPackageName(jsonElement.getAsString());
        }
        JsonElement jsonElement2 = jsonObject.get(ItemInfo.KEY_CLASS_NAME);
        if (jsonElement2 != null) {
            itemInfo.setClassName(jsonElement2.getAsString());
        }
        JsonElement jsonElement3 = jsonObject.get(ItemInfo.KEY_SHORTCUT_ID);
        if (jsonElement3 != null) {
            itemInfo.setShortcutId(jsonElement3.getAsString());
        }
        JsonElement jsonElement4 = jsonObject.get(ItemInfo.KEY_USER_IDENTIFIER);
        if (jsonElement4 != null) {
            itemInfo.setUserId(jsonElement4.getAsInt());
        }
        JsonElement jsonElement5 = jsonObject.get(ItemInfo.KEY_POSITION);
        if (jsonElement5 != null) {
            itemInfo.setPreviewPosition(jsonElement5.getAsInt());
        }
        JsonElement jsonElement6 = jsonObject.get(ItemInfo.KEY_VIEW_TYPE);
        if (jsonElement6 != null) {
            itemInfo.setViewType(jsonElement6.getAsInt());
        }
        return itemInfo;
    }

    public void addOrUpdateItemToProvider(ItemInfo itemInfo, int i) {
        setItemJsonString(i, String.valueOf(itemInfo.toJsonObject()));
    }

    public String buildProviderKey(int i) {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(i, KEY_FPQL_ITEM_POSITION_PREFIX);
    }

    public ArrayList<ItemInfo> getAllItemFromProvider() {
        Context context;
        ArrayList<ItemInfo> arrayList = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            ItemInfo itemInfo = getItemInfo(i);
            if (itemInfo != null) {
                if (itemInfo.getViewType() == 3 && ((context = this.mContext) == null || !FpQLHelper.Companion.getInstance(context).isQuickFunctionIntentAvailable(itemInfo))) {
                    itemInfo = new ItemInfo(0, i);
                }
                arrayList.add(itemInfo);
            } else {
                arrayList.add(new ItemInfo(0, i));
            }
        }
        return arrayList;
    }

    public ItemInfo getItemByPackageName(String str) {
        for (int i = 0; i < 5; i++) {
            ItemInfo itemInfo = getItemInfo(i);
            if (itemInfo != null && TextUtils.equals(str, itemInfo.getPackageName())) {
                return itemInfo;
            }
        }
        return null;
    }

    public ItemInfo getItemInfo(int i) {
        return itemJsonToItem(i, getItemJsonString(i));
    }

    public String getItemJsonString(int i) {
        String strBuildProviderKey = buildProviderKey(i);
        Context context = this.mContext;
        return Settings.System.getStringForUser(context != null ? context.getContentResolver() : null, strBuildProviderKey, -2);
    }

    public final boolean isFirstEnter() {
        if (SystemProperties.getBoolean(PROPERTY_DEBUG_MODE, false)) {
            return SystemProperties.getBoolean(PROPERTY_DEBUG_FIRST_ENTER, false);
        }
        Context context = this.mContext;
        return Settings.System.getIntForUser(context != null ? context.getContentResolver() : null, KEY_FPQL_FIRST_ENTER, 0, -2) == 0;
    }

    public ItemInfo itemJsonToItem(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return new ItemInfo(0, i);
        }
        try {
            JsonObject asJsonObject = JsonParser.parseString(str).getAsJsonObject();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FpQLMoldelWriter-->".concat("getItemInfo, jsonObject = " + asJsonObject));
            }
            return parseToItemInfo(asJsonObject);
        } catch (Exception e) {
            Log.e(TAG, "getItemInfo, e: " + e.getMessage());
            return null;
        }
    }

    public int removeItemInProvider(ItemInfo itemInfo) {
        for (int i = 0; i < 5; i++) {
            ItemInfo itemInfo2 = getItemInfo(i);
            if (TextUtils.equals(itemInfo2 != null ? itemInfo2.getPackageName() : null, itemInfo.getPackageName())) {
                if (TextUtils.equals(itemInfo2 != null ? itemInfo2.getClassName() : null, itemInfo.getClassName()) && itemInfo2 != null && itemInfo2.getUserId() == itemInfo.getUserId()) {
                    String strBuildProviderKey = buildProviderKey(itemInfo2.getPreviewPosition());
                    Context context = this.mContext;
                    Settings.System.getStringForUser(context != null ? context.getContentResolver() : null, strBuildProviderKey, -2);
                    return itemInfo2.getPreviewPosition();
                }
            }
        }
        return -1;
    }

    public void setIsFirstEnter(boolean z) {
        Context context = this.mContext;
        Settings.System.putIntForUser(context != null ? context.getContentResolver() : null, KEY_FPQL_FIRST_ENTER, !z ? 1 : 0, -2);
    }

    public void setItemJsonString(int i, String str) {
        String strBuildProviderKey = buildProviderKey(i);
        Context context = this.mContext;
        Settings.System.putStringForUser(context != null ? context.getContentResolver() : null, strBuildProviderKey, str, -2);
    }
}
