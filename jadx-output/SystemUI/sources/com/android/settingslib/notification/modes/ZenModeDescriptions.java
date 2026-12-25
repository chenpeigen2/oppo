package com.android.settingslib.notification.modes;

import android.content.Context;
import android.service.notification.ZenModeConfig;
import com.android.settingslib.internal.resource.InternalResourceLoadImpl;
import com.google.common.base.Platform;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ZenModeDescriptions {
    public final Context mContext;

    public ZenModeDescriptions(Context context) {
        this.mContext = context;
    }

    public final String getTriggerDescription(ZenMode zenMode) {
        if (zenMode.isManualDnd() && zenMode.isActive()) {
            long jTryParseCountdownConditionId = ZenModeConfig.tryParseCountdownConditionId(zenMode.getRule().getConditionId());
            if (jTryParseCountdownConditionId > 0) {
                CharSequence formattedTime = ZenModeConfig.getFormattedTime(this.mContext, jTryParseCountdownConditionId, ZenModeConfig.isToday(jTryParseCountdownConditionId), this.mContext.getUserId());
                Context context = this.mContext;
                return context.getString(InternalResourceLoadImpl.getIdentifier(context, "zen_mode_until", "string"), formattedTime);
            }
        }
        String triggerDescription = zenMode.getTriggerDescription();
        if (Platform.stringIsNullOrEmpty(triggerDescription)) {
            return null;
        }
        return triggerDescription;
    }
}
