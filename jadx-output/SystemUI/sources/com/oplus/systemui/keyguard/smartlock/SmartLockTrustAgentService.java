package com.oplus.systemui.keyguard.smartlock;

import android.content.Intent;
import android.service.trust.TrustAgentService;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SmartLockTrustAgentService extends TrustAgentService {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SmartLockTrustAgentService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public int onStartCommand(Intent intent, int i, int i2) {
        String stringExtra;
        if (intent != null) {
            try {
                stringExtra = intent.getStringExtra(OplusSmartlockController.REQUEST_TRUST_AGENT_CMD);
            } catch (RuntimeException e) {
                KgdLogUtil.w(TAG, "Fail to onStartCommand: " + e.getMessage());
                stringExtra = "";
            }
            KgdLogUtil.i(TAG, "execute command " + stringExtra);
            if (OplusSmartlockController.CMD_GRANT_TRUST.equals(stringExtra)) {
                setManagingTrust(true);
                grantTrust("", 3600000L, 0);
            } else if (OplusSmartlockController.CMD_REVOKE_TRUST.equals(stringExtra)) {
                revokeTrust();
            }
        }
        return super.onStartCommand(intent, i, i2);
    }
}
