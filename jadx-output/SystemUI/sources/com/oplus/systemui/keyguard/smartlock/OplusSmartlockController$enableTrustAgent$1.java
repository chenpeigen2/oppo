package com.oplus.systemui.keyguard.smartlock;

import android.content.ComponentName;
import android.content.SharedPreferences;
import android.os.UserHandle;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSmartlockController$enableTrustAgent$1 implements Runnable {
    public /* synthetic */ boolean $forceUpdate;
    public /* synthetic */ OplusSmartlockController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        SharedPreferences sharedPreferences = this.this$0.mContext.getSharedPreferences("sp_smart_lock_mediator", 0);
        int iMyUserId = UserHandle.myUserId();
        boolean z = sharedPreferences.getBoolean("key_enable_trust_agent_finished", false);
        OplusChargeAnimController$$ExternalSyntheticOutline0.m("OplusSmartlockController", KeyguardLogger$$ExternalSyntheticOutline0.m("enable trust agent start userId : ", iMyUserId, ", enabled:", ", forceUpdate:", z), this.$forceUpdate);
        if (!z || this.$forceUpdate) {
            LockPatternUtils lockPatternUtils = new LockPatternUtils(this.this$0.mContext);
            List enabledTrustAgents = lockPatternUtils.getEnabledTrustAgents(iMyUserId);
            if (enabledTrustAgents == null) {
                enabledTrustAgents = new ArrayList();
            }
            ComponentName componentName = new ComponentName("com.android.systemui", "com.oplus.systemui.keyguard.smartlock.SmartLockTrustAgentService");
            if (enabledTrustAgents.contains(componentName)) {
                KgdLogUtil.i("OplusSmartlockController", "contains smartlock trust agent, list:" + enabledTrustAgents);
            } else {
                KgdLogUtil.i("OplusSmartlockController", "enable smartlock trust agent, list:" + enabledTrustAgents);
                enabledTrustAgents.add(componentName);
                lockPatternUtils.setEnabledTrustAgents(enabledTrustAgents, iMyUserId);
            }
            sharedPreferences.edit().putBoolean("key_enable_trust_agent_finished", true).apply();
        }
    }
}
