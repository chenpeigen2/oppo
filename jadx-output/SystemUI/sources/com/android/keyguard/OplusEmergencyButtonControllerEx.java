package com.android.keyguard;

import android.content.Context;
import android.content.Intent;
import android.telecom.TelecomManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusEmergencyButtonControllerEx {
    public Intent createLaunchEmergencyDialerIntent(TelecomManager telecomManager, Context context) {
        return telecomManager.createLaunchEmergencyDialerIntent(null).setFlags(343932928).putExtra("com.android.phone.EmergencyDialer.extra.ENTRY_TYPE", 1);
    }

    public boolean shouldBlockLaunchEmergencyDialer() {
        return false;
    }
}
