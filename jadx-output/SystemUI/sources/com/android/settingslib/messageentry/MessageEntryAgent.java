package com.android.settingslib.messageentry;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.utrace.lib.HLogConst;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MessageEntryAgent {
    public static final Uri MESSAGE_ENTRY_URI = Uri.parse("content://com.android.settings.outward.provider/message_entries");

    public static Uri sendMessage(Context context, MessageEntry messageEntry) {
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = MESSAGE_ENTRY_URI;
        ContentValues contentValues = new ContentValues();
        contentValues.put("message_id", messageEntry.getMsgId());
        contentValues.put("package_name", messageEntry.getPkgName());
        contentValues.put(HLogConst.KEY_MODULE_NAME, messageEntry.getModule());
        contentValues.put("module_res_name", messageEntry.getModuleResName());
        contentValues.put(ItemInfo.KEY_TITLE, messageEntry.getTitle());
        contentValues.put("title_res_name", messageEntry.getTitleResName());
        contentValues.put("display_order", Integer.valueOf(messageEntry.getDisplayOrder()));
        contentValues.put("target_action", messageEntry.getTargetAction());
        contentValues.put("target_package_name", messageEntry.getTargetPackageName());
        contentValues.put("entrance_path", messageEntry.getEntrancePath());
        contentValues.put("recommend", Integer.valueOf(messageEntry.getRecommend()));
        return contentResolver.insert(uri, contentValues);
    }
}
