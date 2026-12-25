package com.oplus.systemui.common.settings.feature;

import android.content.Context;
import android.net.Uri;
import com.android.settingslib.messageentry.MessageEntryAgent;
import com.oplusos.systemui.common.util.CommonLog;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SettingsFeatureProxyManager$sendMsgs$1$1 implements Consumer {
    public /* synthetic */ Context $context;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        AbsSettingsFeatureProxy absSettingsFeatureProxy = (AbsSettingsFeatureProxy) obj;
        if (absSettingsFeatureProxy.isAvailable(this.$context) && !absSettingsFeatureProxy.getShownState(this.$context) && absSettingsFeatureProxy.shouldSendMessage(this.$context)) {
            try {
                Uri uriSendMessage = MessageEntryAgent.sendMessage(this.$context, absSettingsFeatureProxy.buildMessageEntry(this.$context));
                absSettingsFeatureProxy.updateSendMessageCount(this.$context);
                CommonLog.Companion.normal("SettingsFeatureProxyManager", "sendMsgs, msg=" + absSettingsFeatureProxy.getMsgId() + ", uri=" + uriSendMessage);
                return;
            } catch (Exception e) {
                CommonLog.Companion.error("SettingsFeatureProxyManager", "sendMsgs", e);
                return;
            }
        }
        if (absSettingsFeatureProxy.isAvailable(this.$context) || absSettingsFeatureProxy.getShownState(this.$context) || absSettingsFeatureProxy.shouldSendMessage(this.$context)) {
            return;
        }
        try {
            Context context = this.$context;
            String msgId = absSettingsFeatureProxy.getMsgId();
            String pkgName = absSettingsFeatureProxy.getPkgName(this.$context);
            Uri uri = MessageEntryAgent.MESSAGE_ENTRY_URI;
            if (context.getContentResolver().delete(MessageEntryAgent.MESSAGE_ENTRY_URI, "message_id = ? AND package_name = ?", new String[]{msgId, pkgName}) <= 0) {
                CommonLog.Companion.normal("SettingsFeatureProxyManager", "sendMsgs, not available, deleteMessage fail");
            } else {
                absSettingsFeatureProxy.clearSendMessageCount(this.$context);
                CommonLog.Companion.normal("SettingsFeatureProxyManager", "sendMsgs, not available, clearSendMessageCount");
            }
        } catch (Exception e2) {
            CommonLog.Companion.error("SettingsFeatureProxyManager", "sendMsgs not available ", e2);
        }
    }
}
