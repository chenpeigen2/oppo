package com.oplus.systemui.common.settings.feature;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.settingslib.messageentry.MessageEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AbsSettingsFeatureProxy {
    public static final Companion Companion = new Companion();
    private static final String SP_KEY_SEND_MESSAGE_COUNT_PREFIX = "sp_key_send_message_count_";
    private static final String SP_NAME = "sp_settings_feature";
    public String TAG;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MessageEntry buildMessageEntry(Context context) {
        String msgId = getMsgId();
        String pkgName = getPkgName(context);
        String module = getModule(context);
        String moduleResName = getModuleResName(context);
        String title = getTitle(context);
        String titleResName = getTitleResName();
        String targetAction = getTargetAction();
        String targetPkgName = getTargetPkgName(context);
        int displayOrder = getDisplayOrder();
        String entrancePath = getEntrancePath();
        MessageEntry messageEntry = new MessageEntry();
        messageEntry.msgId = msgId;
        messageEntry.title = title;
        messageEntry.titleResName = titleResName;
        messageEntry.module = module;
        messageEntry.moduleResName = moduleResName;
        messageEntry.displayOrder = displayOrder;
        messageEntry.pkgName = pkgName;
        messageEntry.targetAction = targetAction;
        messageEntry.targetPackageName = targetPkgName;
        messageEntry.entrancePath = entrancePath;
        return messageEntry;
    }

    public void clearSendMessageCount(Context context) {
        context.getSharedPreferences(SP_NAME, 0).edit().putInt(getSendMessageCountKey(), 0).apply();
    }

    public abstract int getDisplayOrder();

    public abstract String getEntrancePath();

    public abstract String getModule(Context context);

    public abstract String getModuleResName(Context context);

    public abstract String getMsgId();

    public abstract String getPkgName(Context context);

    public int getSendMessageCount(Context context) {
        return context.getSharedPreferences(SP_NAME, 0).getInt(getSendMessageCountKey(), 0);
    }

    public String getSendMessageCountKey() {
        return FileProvider$$ExternalSyntheticOutline0.m(SP_KEY_SEND_MESSAGE_COUNT_PREFIX, getMsgId());
    }

    public boolean getShownState(Context context) {
        return context.getSharedPreferences(SP_NAME, 0).getBoolean(getMsgId(), false);
    }

    public final String getTAG() {
        return this.TAG;
    }

    public abstract String getTargetAction();

    public abstract String getTargetPkgName(Context context);

    public abstract String getTitle(Context context);

    public abstract String getTitleResName();

    public abstract boolean isAvailable(Context context);

    public boolean shouldSendMessage(Context context) {
        return getSendMessageCount(context) == 0;
    }

    public void updateSendMessageCount(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SP_NAME, 0);
        sharedPreferences.edit().putInt(getSendMessageCountKey(), sharedPreferences.getInt(getSendMessageCountKey(), 0) + 1).apply();
    }

    public void updateShownState(Context context, boolean z) {
        context.getSharedPreferences(SP_NAME, 0).edit().putBoolean(getMsgId(), z).apply();
    }
}
