package com.oplus.systemui.common.settings.feature;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.settingslib.messageentry.MessageEntryAgent;
import com.oplusos.systemui.common.util.CommonLog;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SettingsFeatureProxyManager$deleteMsg$1$1 implements Predicate {
    public /* synthetic */ Context $context;
    public /* synthetic */ String $msgId;
    public /* synthetic */ String $pkgName;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        AbsSettingsFeatureProxy absSettingsFeatureProxy = (AbsSettingsFeatureProxy) obj;
        CommonLog.Companion companion = CommonLog.Companion;
        companion.normal("SettingsFeatureProxyManager", Fragment$5$$ExternalSyntheticOutline0.m(absSettingsFeatureProxy.getMsgId(), ", getPkgName=", absSettingsFeatureProxy.getPkgName(this.$context), ExifInterface$$ExternalSyntheticOutline1.m("deleteMsg, msgId=", this.$msgId, ", pkgName=", this.$pkgName, ", getMsgId=")));
        if (!TextUtils.equals(absSettingsFeatureProxy.getMsgId(), this.$msgId) || !TextUtils.equals(absSettingsFeatureProxy.getPkgName(this.$context), this.$pkgName)) {
            return false;
        }
        try {
            Context context = this.$context;
            String str = this.$msgId;
            String str2 = this.$pkgName;
            Uri uri = MessageEntryAgent.MESSAGE_ENTRY_URI;
            if (context.getContentResolver().delete(MessageEntryAgent.MESSAGE_ENTRY_URI, "message_id = ? AND package_name = ?", new String[]{str, str2}) <= 0) {
                return false;
            }
            absSettingsFeatureProxy.updateShownState(this.$context, true);
            companion.normal("SettingsFeatureProxyManager", "remove msg success");
            return true;
        } catch (Exception e) {
            CommonLog.Companion.error("SettingsFeatureProxyManager", "deleteMsg", e);
            return false;
        }
    }
}
