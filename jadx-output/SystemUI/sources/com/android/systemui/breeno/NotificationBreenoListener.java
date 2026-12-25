package com.android.systemui.breeno;

import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import android.util.Log;
import com.android.settingslib.metadata.UtilsKt$$ExternalSyntheticOutline0;
import com.oplus.ovoiceskillservice.Autowired;
import com.oplus.ovoiceskillservice.ISkillSession;
import com.oplus.ovoiceskillservice.RegAction;
import com.oplus.ovoiceskillservice.SkillActionListener;
import com.oplus.ovoiceskillservice.SkillActions;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@SkillActions(path = "Clean_all_notification")
/* loaded from: classes6.dex */
public final class NotificationBreenoListener extends SkillActionListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationBreenoListener";

    @Autowired
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @RegAction("SystemUI.CleanAllNotification")
    public final void cleanAllNotification(ISkillSession iSkillSession, String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "NotificationBreenoListener-->cleanAllNotification form Breeno");
        }
        Context context = this.context;
        Context contextCreateContextAsUser = context != null ? context.createContextAsUser(UserHandle.SYSTEM, 1) : null;
        Intent intentM = UtilsKt$$ExternalSyntheticOutline0.m(NotificationBreenoReceiver.ACTION_BREENO_NOTIFICATION_CLEAN_ALL, "com.android.systemui");
        if (contextCreateContextAsUser != null) {
            contextCreateContextAsUser.sendBroadcast(intentM);
        }
    }
}
